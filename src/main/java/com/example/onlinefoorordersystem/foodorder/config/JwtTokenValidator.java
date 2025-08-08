package com.example.onlinefoorordersystem.foodorder.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class JwtTokenValidator extends OncePerRequestFilter {

    private String secretKey="sfhsoafssdnfosfoasieiqwertyuiosdfghjbjsbaoqqppnisihfdsdfhnxwfehiuwnhiuwqnirnzwqeriwzurunwoqoweozryqwi";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader(JwtConstants.JWT_HEADER);
        String userName = null;
        String jwtToken = null;
        if (header != null && header.contains("Bearer")) {
            jwtToken = header.substring(7);
            try {
                SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
                Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwtToken).getPayload();

                String email = String.valueOf(claims.get("email"));
                String authorities = String.valueOf((claims.get("authorities")));
//                authorities like ROLE_CUSTOMER  and => convert them into grantauhtorities
                List<GrantedAuthority> auth = AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);

                Authentication authentication = new UsernamePasswordAuthenticationToken(email,null, auth);
                SecurityContextHolder.getContext().setAuthentication(authentication);

            } catch (Exception ex) {
                throw new BadCredentialsException("Invalid Token.......");
            }
        }

        filterChain.doFilter(request, response);
    }
}
