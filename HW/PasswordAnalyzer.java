
    import java.util.*;

    public class PasswordAnalyzer {
        public static int[] analyzePassword(String pwd) {
            int upper = 0, lower = 0, digit = 0, special = 0;
            for (int i = 0; i < pwd.length(); i++) {
                char c = pwd.charAt(i);
                if (c >= 65 && c <= 90) upper++;
                else if (c >= 97 && c <= 122) lower++;
                else if (c >= 48 && c <= 57) digit++;
                else special++;
            }
            return new int[]{upper, lower, digit, special};
        }

        public static int calculateScore(String pwd) {
            int[] counts = analyzePassword(pwd);
            int score = 0;
            if (pwd.length() > 8) score += (pwd.length() - 8) * 2;
            for (int c : counts) if (c > 0) score += 10;
            if (pwd.contains("123") || pwd.contains("abc") || pwd.contains("qwerty")) score -= 10;
            return score;
        }

        public static String strengthLevel(int score) {
            if (score <= 20) return "Weak";
            if (score <= 50) return "Medium";
            return "Strong";
        }

        public static String generatePassword(int length) {
            String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            String lower = "abcdefghijklmnopqrstuvwxyz";
            String digits = "0123456789";
            String special = "!@#$%^&*()_+";
            String all = upper + lower + digits + special;
            Random rand = new Random();
            StringBuilder sb = new StringBuilder();
            sb.append(upper.charAt(rand.nextInt(upper.length())));
            sb.append(lower.charAt(rand.nextInt(lower.length())));
            sb.append(digits.charAt(rand.nextInt(digits.length())));
            sb.append(special.charAt(rand.nextInt(special.length())));
            for (int i = 4; i < length; i++) sb.append(all.charAt(rand.nextInt(all.length())));
            List<Character> list = new ArrayList<>();
            for (char c : sb.toString().toCharArray()) list.add(c);
            Collections.shuffle(list);
            StringBuilder shuffled = new StringBuilder();
            for (char c : list) shuffled.append(c);
            return shuffled.toString();
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = Integer.parseInt(sc.nextLine());
            for (int i = 0; i < n; i++) {
                String pwd = sc.nextLine();
                int score = calculateScore(pwd);
                int[] counts = analyzePassword(pwd);
                System.out.printf("%-15s %-10d %-10d %-10d %-10d %-10d %-10s\n", pwd, pwd.length(), counts[0], counts[1], counts[2], counts[3], strengthLevel(score));
            }
            System.out.println(generatePassword(12));
        }
    }


