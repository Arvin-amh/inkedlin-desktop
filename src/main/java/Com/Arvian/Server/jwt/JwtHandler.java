package Com.Arvian.Server.jwt;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

public class JwtHandler {
    private static final long EXPIRATION_TIME = 7200000; // 2 hour

    // Use the Singleton pattern to ensure the same secret key is reused
    private static SecretKey secretKeyInstance;

    private static SecretKey getSecretKey() {
        if (secretKeyInstance == null) {
            secretKeyInstance = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        }
        return secretKeyInstance;
    }

    public static String generateJwtToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSecretKey())
                .compact();
    }

    public static String getSubjectFromJwt(String jwt) {
        try {
            String[] jwtParts = jwt.split("\\.");

            if (jwtParts.length == 3) {
                String encodedPayload = jwtParts[1];
                byte[] decodedPayload = Base64.getUrlDecoder().decode(encodedPayload);
                String payloadJson = new String(decodedPayload, StandardCharsets.UTF_8);
                String sub = payloadJson.substring(payloadJson.indexOf("\"sub\":") + 7);
                sub = sub.substring(0, sub.indexOf("\""));

                return sub;
            } else {
                // Invalid JWT format
                throw new IllegalArgumentException("Invalid JWT!");
            }
        } catch (Exception e) {
            // Handle exception (e.g., invalid JWT format, decoding errors)
            e.printStackTrace();
            return null;
        }
    }

    public static String getJwtTokenFromHeader(String header) {
        return header.substring(7);
    }
}

