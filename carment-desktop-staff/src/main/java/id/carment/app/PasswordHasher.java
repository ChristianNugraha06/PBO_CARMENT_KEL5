package id.carment.app;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.mindrot.jbcrypt.BCrypt;

public final class PasswordHasher {

    private PasswordHasher() {
    }

    public static boolean verify(String plainPassword, String storedHash) {
        if (plainPassword == null || storedHash == null || storedHash.isBlank()) {
            return false;
        }
        String normalized = storedHash.trim();
        if (normalized.startsWith("$2a$") || normalized.startsWith("$2b$") || normalized.startsWith("$2y$")) {
            String bcryptHash = normalized.startsWith("$2y$")
                    ? "$2a$" + normalized.substring(4)
                    : normalized;
            try {
                return BCrypt.checkpw(plainPassword, bcryptHash);
            } catch (IllegalArgumentException ex) {
                return false;
            }
        }
        if (normalized.startsWith("sha256:")) {
            return sha256Hex(plainPassword).equalsIgnoreCase(normalized.substring(7));
        }
        return MessageDigest.isEqual(
                plainPassword.getBytes(StandardCharsets.UTF_8),
                normalized.getBytes(StandardCharsets.UTF_8)
        );
    }

    public static String hashBcrypt(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(10));
    }

    private static String sha256Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 tidak tersedia", ex);
        }
    }
}
