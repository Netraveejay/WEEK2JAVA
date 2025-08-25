import java.util.*;

public class TextCalculator {
    public static boolean isValid(String expr) {
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (!(Character.isDigit(c) || "+-*/() ".indexOf(c) >= 0)) return false;
        }
        return true;
    }

    public static int evaluate(String expr) {
        return new Object() {
            int pos = -1, ch;
            void nextChar() { ch = (++pos < expr.length()) ? expr.charAt(pos) : -1; }
            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }
            int parse() {
                nextChar(); int x = parseExpression();
                if (pos < expr.length()) throw new RuntimeException();
                return x;
            }
            int parseExpression() {
                int x = parseTerm();
                for (;;) {
                    if (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }
            int parseTerm() {
                int x = parseFactor();
                for (;;) {
                    if (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }
            int parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();
                int x;
                int startPos = this.pos;
                if (eat('(')) { x = parseExpression(); eat(')'); }
                else {
                    while ((ch >= '0' && ch <= '9')) nextChar();
                    x = Integer.parseInt(expr.substring(startPos, this.pos));
                }
                return x;
            }
        }.parse();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expr = sc.nextLine();
        if (isValid(expr)) System.out.println(evaluate(expr));
        else System.out.println("Invalid expression");
    }
}
