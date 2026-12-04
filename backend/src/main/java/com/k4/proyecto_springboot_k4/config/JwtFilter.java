package com.k4.proyecto_springboot_k4.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends GenericFilter {
    private final JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        //haremos la conversion del request generico en un HttpServletRequest
        HttpServletRequest http=(HttpServletRequest) request;

        //Obtenemos del json header su autorizacion
        String header= http.getHeader("Authorization");

        /*
         * Verificar que el header exista y que por supuesto empieze con Bearer
         * */
        if(header !=null && header.startsWith("Bearer ")){
            //Quitamos el espacio de bearer
            String token = header.substring(7);

            //Validamos que el token sea el correcto haciendo uso del servicio
            String username=jwtService.validarToken(token);

            /*
             * Si en caso dato el username tiene datos o sea, no es nulo solo puede significar
             * lo siguiente:
             *
             * Que la firma es válida.
             * Que el token no esta vencido.
             */
            if(username!=null){
                /**
                 * Creamos un objeto para autenticación.
                 * Luego decimos lo siguiente:
                 * "El usuario ... ya se encuentra autenticado"
                 *
                 * NO es necesario pasar la contraseña ni nada de eso porque en el JWT ya figura
                 * toda la infomración de login.
                 * (Tampoco pasaremos roles, pasaremos una simple lista vacia)
                 **/
                UsernamePasswordAuthenticationToken auth=
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.emptyList()//NO LLEVA ROLES.
                        );
                /*
                 * Le decimos en este espacio a Spring security:
                 * "El usuario ... se encuentra autenticado en esta peticion.
                 **/
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        /**
         * NOTA IMPORTANTE:
         * Siempre se debe continuar la cadena de filtros.
         * SI NO HACEN EL LLAMADO A chain.doFilter, la peticion se bloquea.
         */
        chain.doFilter(request, response);
    }
}