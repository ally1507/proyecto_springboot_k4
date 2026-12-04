const API = "http://localhost:8080";
const E = {
  productos: { t: "Productos", sing: "producto", ruta: "/api/producto",
    campos: [["nombre","Nombre","text"],["marca","Marca","text"],["precioCompra","Precio de compra","number"],["precioVenta","Precio de venta","number"],["stock","Stock","number"]],
    cols: [["id","Id"],["nombre","Nombre"],["marca","Marca"],["precioCompra","Compra",1],["precioVenta","Venta",1],["stock","Stock"]],
    aForm: r => r },
  ventas: { t: "Ventas", sing: "venta", ruta: "/api/venta",
    campos: [["cliente","Id del cliente","number"],["total","Total","number"],["vueltos","Vueltos (opcional)","number",1]],
    cols: [["id","Id"],["cliente","Cliente"],["total","Total",1],["vueltos","Vueltos",1]],
    aForm: r => r },
  detalles: { t: "Detalles de venta", sing: "detalle", ruta: "/api/detalleventa",
    campos: [["productoId","Id del producto","number"],["ventaId","Id de la venta","number"],["cantidad","Cantidad","number"],["subtotal","Subtotal","number"]],
    cols: [["id","Id"],["p","Producto",0,r=>r.producto?.nombre],["v","Venta",0,r=>r.venta ? "#" + r.venta.id : ""],["cantidad","Cantidad"],["subtotal","Subtotal",1]],
    aForm: r => ({ productoId: r.producto?.id, ventaId: r.venta?.id, cantidad: r.cantidad, subtotal: r.subtotal }) }
};
const porId = { l: "Buscar por id", c: [["id","Id","number"]], u: v => "/" + v.id, t: "uno" };
E.productos.extras = [porId,
  { l: "Precio de compra mayor que", c: [["precio","Precio","number"]], u: v => "/precioCompra?precio=" + v.precio, t: "lista" },
  { l: "Filtro variado", c: [["nombre","Nombre","text"],["precioVenta","Precio de venta mayor que","number"],["marca","Marca","text"]], u: v => "/filtroVariado?" + new URLSearchParams(v), t: "lista" }];
E.ventas.extras = [porId,
  { l: "Ventas de un cliente", c: [["cliente","Id del cliente","number"]], u: v => "/cliente/" + v.cliente, t: "lista" },
  { l: "Total mayor que", c: [["total","Total","number"]], u: v => "/total-mayor?total=" + v.total, t: "lista" },
  { l: "Total entre", c: [["total1","Desde","number"],["total2","Hasta","number"]], u: v => "/total-entre?total1=" + v.total1 + "&total2=" + v.total2, t: "lista" },
  { l: "Cantidad de ventas del cliente", c: [["cliente","Id del cliente","number"]], u: v => "/contar/" + v.cliente, t: "valor" },
  { l: "Suma total de ventas", c: [], u: () => "/total-ventas", t: "valor", m: 1 }];
E.detalles.extras = [porId];
let cur = "productos", editId = null, rows = [];
const $ = id => document.getElementById(id);
const esc = s => String(s ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
const money = v => v == null ? "" : Number(v).toLocaleString("es-CO", { style: "currency", currency: "COP", maximumFractionDigits: 0 });

function toast(msg, bad) {
  const t = $("toast"); t.textContent = msg; t.className = bad ? "bad" : ""; t.style.display = "block";
  clearTimeout(t.h); t.h = setTimeout(() => t.style.display = "none", 4500);
}
async function api(path, opt = {}) {
  const h = { "Content-Type": "application/json" }, tk = localStorage.getItem("token");
  if (tk) h.Authorization = "Bearer " + tk;
  let res;
  try { res = await fetch(API + path, { ...opt, headers: h }); }
  catch { throw new Error("No se pudo conectar con " + API + ". Revisa que la aplicación esté corriendo y que CORS permita este origen."); }
  if (res.status === 204) return null;
  const txt = await res.text(); let d = null;
  try { d = txt ? JSON.parse(txt) : null; } catch {}
  if (!res.ok) {
    if (res.status === 401 || res.status === 403) throw new Error("Sin permiso (" + res.status + "). Inicia sesión primero.");
    const m = d?.errors ? Object.entries(d.errors).map(([k, v]) => k + ": " + v).join(". ") : d?.message;
    throw new Error(m || "Error " + res.status);
  }
  return d;
}
function estado() {
  const ok = !!localStorage.getItem("token");
  $("estado").textContent = ok ? "Sesión iniciada" : "Sin sesión";
  $("estado").className = "pill" + (ok ? " ok" : "");
  $("salir").hidden = !ok; $("entrar").hidden = ok; $("u").hidden = $("p").hidden = ok;
}
async function login() {
  try {
    let r;
    try { r = await fetch(API + "/auth/login?username=" + encodeURIComponent($("u").value) + "&password=" + encodeURIComponent($("p").value), { method: "POST" }); }
    catch { throw new Error("No se pudo conectar con la API."); }
    if (!r.ok) throw new Error("Credenciales no válidas");
    localStorage.setItem("token", (await r.text()).trim());
    toast("Sesión iniciada"); estado(); cargar();
  } catch (e) { localStorage.removeItem("token"); estado(); toast(e.message, 1); }
}
function pintarForm() {
  const e = E[cur];
  $("form").innerHTML = e.campos.map(([k, l, t, o]) => `<label>${l}<input name="${k}" type="${t}" step="any" ${o ? "" : "required"}></label>`).join("")
    + `<div class="acts"><button class="pri">${editId ? "Guardar cambios" : "Crear " + e.sing}</button>${editId ? '<button type="button" class="sec" id="cancelar">Cancelar edición</button>' : ""}</div>`;
  if (editId) {
    const f = e.aForm(rows.find(r => r.id == editId) || {});
    e.campos.forEach(([k]) => $("form").elements[k].value = f[k] ?? "");
    $("cancelar").onclick = () => { editId = null; pintarForm(); };
  }
}
function pintarTabla() {
  const e = E[cur];
  if (!rows.length) { $("lista").innerHTML = `<div class="vacio">Aún no hay ${e.t.toLowerCase()}. Crea el primero con el formulario.</div>`; return; }
  $("lista").innerHTML = "<table><thead><tr>" + e.cols.map(c => `<th>${c[1]}</th>`).join("") + "<th></th></tr></thead><tbody>"
    + rows.map(r => "<tr>" + e.cols.map(([k, , m, fn]) => `<td>${esc(m ? money(r[k]) : fn ? fn(r) : r[k])}</td>`).join("")
    + `<td><button data-a="edit" data-id="${r.id}">Editar</button>${cur === "productos" ? `<button data-a="ren" data-id="${r.id}">Renombrar</button>` : ""}<button class="del" data-a="del" data-id="${r.id}">Eliminar</button></td></tr>`).join("") + "</tbody></table>";
}
function pintarExtras() {
  ($("extras").innerHTML = '<p id="res"></p>' + (E[cur].extras || []).map((x, i) => `<form class="extra" data-i="${i}"><b>${x.l}</b>` + x.c.map(([k, l, t]) => `<label>${l}<input name="${k}" type="${t}" step="any" required></label>`).join("") + '<button class="sec">Consultar</button></form>').join("") + '<div class="extra"><button class="sec" id="todos">Ver todos</button></div>');
  $("todos").onclick = cargar;
}
$("extras").onsubmit = async ev => {
  ev.preventDefault();
  const x = E[cur].extras[ev.target.dataset.i], v = Object.fromEntries(new FormData(ev.target));
  try {
    const d = await api(E[cur].ruta + x.u(v));
    if (x.t === "valor") $("res").textContent = x.l + ": " + (x.m ? money(d) : d);
    else { rows = Array.isArray(d) ? d : [d]; pintarTabla(); $("res").textContent = rows.length + " resultado(s): " + x.l; }
  } catch (err) { toast(err.message, 1); }
};
async function cargar() {
  $("titulo").textContent = E[cur].t;
  try { rows = await api(E[cur].ruta); } catch (e) { rows = []; toast(e.message, 1); }
  pintarForm(); pintarTabla(); pintarExtras();
}
$("form").onsubmit = async ev => {
  ev.preventDefault();
  const e = E[cur], body = {};
  e.campos.forEach(([k, , , o]) => { const v = ev.target.elements[k].value; if (v !== "") body[k] = Number.isNaN(Number(v)) || ev.target.elements[k].type === "text" ? v : Number(v); });
  try {
    await api(e.ruta + (editId ? "/" + editId : ""), { method: editId ? "PUT" : "POST", body: JSON.stringify(body) });
    toast(editId ? "Cambios guardados" : "Creado correctamente"); editId = null; cargar();
  } catch (err) { toast(err.message, 1); }
};
$("lista").onclick = async ev => {
  const b = ev.target.closest("button"); if (!b) return;
  if (b.dataset.a === "edit") { editId = b.dataset.id; pintarForm(); scrollTo({ top: 0 }); }
  if (b.dataset.a === "ren") {
    const n = prompt("Nuevo nombre del producto");
    if (n) try { await api(E[cur].ruta + "/" + b.dataset.id + "/nombre", { method: "PATCH", body: JSON.stringify({ nombre: n }) }); toast("Nombre actualizado"); cargar(); } catch (err) { toast(err.message, 1); }
  }
  if (b.dataset.a === "del" && confirm("¿Eliminar el registro " + b.dataset.id + "?")) {
    try { await api(E[cur].ruta + "/" + b.dataset.id, { method: "DELETE" }); toast("Eliminado"); cargar(); }
    catch (err) { toast(err.message, 1); }
  }
};
$("nav").innerHTML = Object.keys(E).map(k => `<button data-k="${k}">${E[k].t}</button>`).join("");
$("nav").onclick = ev => {
  const k = ev.target.dataset.k; if (!k) return;
  cur = k; editId = null;
  [...$("nav").children].forEach(b => b.classList.toggle("on", b.dataset.k === k));
  cargar();
};
$("nav").children[0].classList.add("on");
$("entrar").onclick = login;
$("salir").onclick = () => { localStorage.removeItem("token"); estado(); toast("Sesión cerrada"); };
estado(); cargar();
