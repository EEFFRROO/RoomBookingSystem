package eeffrroo.room_booking_system.service.impl;

import eeffrroo.room_booking_system.config.JwtConfig;
import eeffrroo.room_booking_system.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class JwtServiceImpl implements JwtService {

    public static String USERNAME_KEY = "username";
    public static String ROLES_KEY = "roles";

    private final SecretKeySpec secretKey;
    private final long expiration;

    public JwtServiceImpl(JwtConfig jwtConfig) {
        this.secretKey = new SecretKeySpec(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        this.expiration = jwtConfig.getExpiration();
    }

    public String generateToken(UserDetails user) {
        return Jwts.builder()
            .claim("roles", user.getAuthorities())
            .subject(user.getUsername())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + this.expiration))
            .signWith(secretKey)
            .compact();
    }

    public boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (JwtException ex) {
            log.error("Invalid JWT: {}", ex.getMessage());
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return parseToken(token).getSubject();
    }

    public List<GrantedAuthority> getAuthoritiesFromToken(String token) {
        List<Map<String, String>> result = parseToken(token).get(ROLES_KEY, List.class);
        return result.stream()
                .map(x -> new SimpleGrantedAuthority(x.get("authority")))
                .collect(Collectors.toList());
    }

    private Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
