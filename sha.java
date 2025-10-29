import java.security.MessageDigest;

public class SHA {

    public static void main(String[] args) {
        String input = "Topics in Computer Science";
        
        String sha224Hash = getSHA(input, "SHA-224");
        System.out.println("SHA-224 Hash: " + sha224Hash);
        
        String sha256Hash = getSHA(input, "SHA-256");
        System.out.println("SHA-256 Hash: " + sha256Hash);
        
        String sha384Hash = getSHA(input, "SHA-384");
        System.out.println("SHA-384 Hash: " + sha384Hash);
        
        String sha512Hash = getSHA(input, "SHA-512");
        System.out.println("SHA-512 Hash: " + sha512Hash);
        
        String sha512_224Hash = getSHA(input, "SHA-512/224");
        System.out.println("SHA-512/224 Hash: " + sha512_224Hash);
        
        String sha512_256Hash = getSHA(input, "SHA-512/256");
        System.out.println("SHA-512/256 Hash: " + sha512_256Hash);
    }
    
    private static String getSHA(String input, String algorithm) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] hashBytes = md.digest(input.getBytes());
            
            StringBuilder hexString = new StringBuilder();
            for(byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}