import java.util.random
   
   public class RandomStringGenerator {
        public static String generateRandomString(int length) {
            String characterSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            Random random = new Random();
            StringBuilder sb = new StringBuilder(length);

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(characterSet.length());
                sb.append(characterSet.charAt(index));
            }
            return sb.toString();
        }

        public static void main(String[] args) {
            System.out.println("Random String: " + generateRandomString(10));
        }
    }

		
		
	}
}
		
		
		
		
