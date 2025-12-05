package com.evoedu.backend.Jwt;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.evoedu.backend.User.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${security.jwt.secret-key}")
    private String SECRET_KEY;
    
    public String getToken(UserDetails user) {
        return getToken(new HashMap<>(),user);
    }
        
    private String getToken(Map<String,Object> extraClaims, UserDetails user) {
        String role = user.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.joining());

        extraClaims.put("role", role);  // Añadir el prefijo "ROLE_"
        return Jwts.builder()
        .setClaims(extraClaims)
        .setSubject(((User) user).getEmail()) 
        .setIssuedAt(new Date(System.currentTimeMillis()))
        .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*12))
        .signWith(getKey(),SignatureAlgorithm.HS256)
        .compact();
    }

    private Key getKey() {
        byte[] keyBytes=Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String getMailFromToken(String token) {
        return getCLaim(token, Claims::getSubject);
    }

    public String getRoleFromToken(String token) {
        return getCLaim(token, claims -> claims.get("role", String.class));
    }
    
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username=getMailFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        
    }

    private Claims getAllClaims(String token){
        return Jwts.parserBuilder()
        .setSigningKey(getKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
    }

    public <T> T getCLaim(String token, Function<Claims,T> ClaimsResolver){
        final Claims claims=getAllClaims(token);
        return ClaimsResolver.apply(claims);
    }   
    
    private Date getExpiration(String token){
        return getCLaim(token, Claims::getExpiration);
    }

    private boolean isTokenExpired(String token){
        return getExpiration(token).before(new Date());
    }
}
