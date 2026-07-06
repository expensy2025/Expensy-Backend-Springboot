package expensy.backendProgram.serviceImplementations;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private static final String SECRETKEY = "MYSECRETFOREXPENSY2025APPISABHISHEK@2025";

    private final SecretKey key = Keys.hmacShaKeyFor(SECRETKEY.getBytes(StandardCharsets.UTF_8));

    public Object generateJWT(String email) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("email", email);

        return Jwts.builder()
                .claims(payload)
                .issuedAt(new Date())
                .signWith(key)
                .compact();
    }

    public String extractEmail(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.get("email", String.class);
    }

    public Object verifyJWT(String token) {
        Map<String, Object> response = new HashMap<>();

        try {
            Claims claims = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            response.put("code", 200);
            response.put("email", claims.get("email", String.class));
            response.put("response", "Valid Jwt");

            return response;

        } catch (Exception e) {
            response.put("code", 500);
            response.put("response", "Invalid Jwt");
            return response;
        }
    }
}