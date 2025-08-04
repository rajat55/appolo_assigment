package com.appolo.appolo.Util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

   
    private static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000;

    
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

   
    public String generateToken(String subject) {
        return Jwts.builder()
                .setSubject(subject)
                .setIssuer("AppoloMusic") // just a name for reference
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

   
    public String validateTokenAndGetUsername(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                                .setSigningKey(key)
                                .build()
                                .parseClaimsJws(token)
                                .getBody();
            return claims.getSubject(); // usually the email or username
        } catch (JwtException e) {
            
            return null;
        }
    }
}
