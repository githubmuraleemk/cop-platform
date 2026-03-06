package cop.microservices.cop_auth_service.security;

import java.util.Base64;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import cop.microservices.cop_auth_service.entity.AuthRole;
import cop.microservices.cop_auth_service.entity.AuthUser;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtTokenProvider {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpiration;
    
    private SecretKey getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    
    public String generateToken(AuthUser user) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpiration);

        List<String> roles = user.getRoles()
                .stream()
                .map(AuthRole::getRoleName)
                .toList();

        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("userId", user.getAuthUserId())
                .claim("roles", roles)
                .setIssuedAt(now)
                .setExpiration(expiry)
                //.signWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()), SignatureAlgorithm.HS256)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }      

    public Claims validateToken(String token) {
        return Jwts.parserBuilder()
                //.setSigningKey(jwtSecret.getBytes())
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}

