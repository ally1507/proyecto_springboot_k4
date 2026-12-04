package com.k4.proyecto_springboot_k4.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    //clave_super_secreta_para_clase_k4_2026
    /*
     * Esta es mi clave secreta.
     * Con esta clave se firma el token.
     * IMPORTANTE: En producción NO VA, no se pone en el codigo.
     * Se guarda comunmente en variables de entorno (.env)
     *
     * Como es academico se deja aqui en el codigo.
     * */
    private final String SECRET="zQvjQxHOoSVDl2b8OWUUKowpoaHCtjTzbpvOA2x20AA";
    /*
     * Archivos .env -> almacenar la clave secreta una opcion de inicio...
     * */

    /*
     * El tiempo de expiracion del token sera de 30 minutos
     * (1000 ms * 60) = 1 minuto * 30 = media hora.
     * */
    private final long EXPIRATION=1000*60*30; // 30 minutos

    /**
     * Este metodo o funcion permite que el String secreto se convierta en una key válida.
     * Para poder firmar mas adelante el documento o el token con un algoritmo ejemplo HS256.
     */
    private Key getKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    //Generar el token
    public String generateToken(String username){
        /*
         * En este espacio se construye el JWT.
         *
         * ¿Que tendrá el token?
         * - Subject -> el username
         * - Fecha de creacion
         * - Fecha de expiración
         * - Firma digital
         * */
        return Jwts.builder()
                //Da la informacion principal del token (que persona o usuario hará uso)
                .setSubject(username)
                //Fecha de la creacion del token
                .setIssuedAt(new Date())
                //Fecha en que expira el token.
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION))
                //Estamos firmando con el algoritmo HS256 usando de base la clave secreta en su equivalente a Bytes.
                .signWith(getKey(), SignatureAlgorithm.HS256)
                //Se construye todo el token final en un formato String
                .compact();
    }

    //Validacion del token que previamente se ha generado
    //quiere decir que, aqui no solo validamos que exista el token sino que continue activo
    public String validarToken(String token){
        /*
         * La funcion hace lo siguiente:
         * - Hace la verificación de que la firma sea la correcta (que no haya sido generado por fuera)
         * - Hace la verificacion del tiempo de expiración del token.
         * - Valida que si todo esta OK me da el username de quien lo quiere usar.
         *
         * Si algo llegase a fallar sea cual sea de las anteriores entrega el valor null.
         * */
        try {
            return Jwts.parserBuilder()
                    // le pasamos la misma clave con la que se firmó para validar si estamos hablando del mismo token
                    .setSigningKey(getKey())
                    .build()

                    //Aqui parseamos el token
                    .parseClaimsJws(token)
                    //Obtenemos el cuerpo de los claims
                    .getBody()

                    //Cuando todo ha funcionado correctamente nos dirigimos a obtener el username.
                    .getSubject();
        }catch (Exception e){
            return null;
        }
    }
}