import java.util.*;

public class CSVAnalyzer {
    public static String[][] parseCSV(String input) {
        List<String[]> rows = new ArrayList<>();
        int start = 0; List<String> fields = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ',' || c == '\n') {
                fields.add(input.substring(start, i).trim());
                start = i + 1;
                if (c == '\n') { rows.add(fields.toArray(new String[0])); fields.clear(); }
            }
        }
        fields.add(input.substring(start).trim());
        rows.add(fields.toArray(new String[0]));
        return rows.toArray(new String[0][]);
    }

    public static void analyze(String[][] data) {
        int rows = data.length, cols = data[0].length;
        for (int j = 0; j < cols; j++) {
            boolean numeric = true; List<Double> nums = new ArrayList<>();
            for (int i = 1; i < rows; i++) {
                try { nums.add(Double.parseDouble(data[i][j])); }
                catch (Exception e) { numeric = false; }
            }
            if (numeric) {
                double min = Collections.min(nums), max = Collections.max(nums);
                double avg = nums.stream().mapToDouble(x -> x).average().getAsDouble();
                System.out.println(data[0][j] + ": Min=" + min + " Max=" + max + " Avg=" + avg);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            sb.append(line).append("\n");
        }
        String[][] data = parseCSV(sb.toString());
        analyze(data);
    }
}
