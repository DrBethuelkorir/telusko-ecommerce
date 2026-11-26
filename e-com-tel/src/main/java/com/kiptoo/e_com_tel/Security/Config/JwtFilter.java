package com.kiptoo.e_com_tel.Security.Config;
import com.kiptoo.e_com_tel.Security.JwtService;
import com.kiptoo.e_com_tel.Security.models.MyUserDetailsService; // adjust package if needed
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component// Must be a Spring component to be picked up!
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private ApplicationContext context;
    // Using ApplicationContext to get the Bean just like in the screenshot,
    // to prevent circular dependencies. Alternatively, you can just @Autowired MyUserDetailsService directly.

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String jwtToken = null;
        String userName = null;

        // 1. Extract Token and Username
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtToken = authHeader.substring(7);
            try {
                userName = jwtService.extractUserName(jwtToken);
            } catch (ExpiredJwtException e) {
                // Token is expired, we can log it and let the request continue (it will fail auth)
                logger.warn("JWT Token has expired");
            } catch (Exception e) {
                logger.error("Error parsing JWT Token: " + e.getMessage());
            }
        }

        // 2. Validate Token and set Security Context
        // We only do this if username is present AND there is no existing authentication in the context
        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Get the UserDetailsService from the context (as shown in your screenshot)
            MyUserDetailsService userDetailsService = context.getBean(MyUserDetailsService.class);
            UserDetails userDetails = userDetailsService.loadUserByUsername(userName);

            // 3. Validate the token against the UserDetails
            if (jwtService.validateToken(jwtToken, userDetails)) {

                // Create authentication token
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

                // Set request details (IP address, session ID, etc.)
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Set the authentication in the SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 4. Continue the filter chain
        filterChain.doFilter(request, response);
    }
}