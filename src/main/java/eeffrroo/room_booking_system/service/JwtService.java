package eeffrroo.room_booking_system.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface JwtService {
    String generateToken(UserDetails user);
    boolean validateToken(String token);
    String getUsernameFromToken(String token);
    List<GrantedAuthority> getAuthoritiesFromToken(String token);
}
