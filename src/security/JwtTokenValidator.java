package security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.security.authentication.BadCredentialsException;

public class JwtTokenValidator {
    private final String secretKey;

    public JwtTokenValidator() {
        this("rikkei_secret_key_super_secure_do_not_share");
    }

    public JwtTokenValidator(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getUsernameFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getSubject();
        } catch (JwtException ex) {
            throw new BadCredentialsException("Invalid or expired token");
        }
    }
}
