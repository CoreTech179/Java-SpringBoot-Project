package com.firstProject.journalApplication.implementJwt;

import com.firstProject.journalApplication.services.LoadUserByUsernameFromDbImplementation;
import com.firstProject.journalApplication.utilJWT.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ImplementJwtByRemovingHttpBasicAuthentication extends OncePerRequestFilter {

    @Autowired
    private LoadUserByUsernameFromDbImplementation loadUserByUsernameFromDbImplementationReference;

    @Autowired
    private JwtUtil jwtUtilReference;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String getAuthorizationHeaderValue = request.getHeader("Authorization"), userName = null, jwt = null;

        if(getAuthorizationHeaderValue != null && getAuthorizationHeaderValue.startsWith("Bearer ")){
//            1st get the entire JWT token & save it into a variable name "jwt"
            jwt = getAuthorizationHeaderValue.substring(7);
//            2nd extract the userName from the jwt token
            userName = jwtUtilReference.extractUsername(jwt);
        }

        if(userName != null){
            UserDetails getAllDataOfAUser = loadUserByUsernameFromDbImplementationReference.loadUserByUsername(userName);
            if(jwtUtilReference.validateToken(jwt)){
                UsernamePasswordAuthenticationToken authReference = new UsernamePasswordAuthenticationToken(getAllDataOfAUser, null, getAllDataOfAUser.getAuthorities());
                authReference.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authReference);
            }
        }

        filterChain.doFilter(request, response);

    }
}
