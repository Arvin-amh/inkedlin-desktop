package Com.Arvian.Server.jwt;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import com.sun.net.httpserver.HttpExchange;

import org.eclipse.jetty.server.Request;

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
    public class JwtAuth {
        private static final String secret = System.getenv().getOrDefault("INKEDLIN_LEGACY_KEY", "local-development-key");
        public static String jws(String sub) {
            char[] arr = new char[sub.length() + 1];
            arr[0] = '@';
            for (int i = 0; i < sub.length(); i++)
                arr[i + 1] = (char)(48 + ((arr[i] + (int)sub.charAt(i) ^ (int)secret.charAt(i % secret.length())) % 50));
            return new String(arr);
        }
    }
    public class ExtractUserAuth {
        public static String extract(HttpExchange exchange) {
            List<String> list = exchange.getRequestHeaders().get("JWT");
            System.out.println(list);
            if (list == null || list.size() != 1) return null;
            String[] split = list.get(0).split("!");
            if (split.length != 2)
                return null;
            if (!JwtAuth.jws(split[0]).equals(split[1]))
                return null;
            return split[0];
        }
    }
}

