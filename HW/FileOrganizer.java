import java.util.*;

public class FileOrganizer {
    public static String getExtension(String filename) {
        int dot = filename.lastIndexOf('.');
        return (dot == -1) ? "" : filename.substring(dot + 1);
    }

    public static String categorize(String ext) {
        if (ext.equals("txt") || ext.equals("doc")) return "Document";
        if (ext.equals("jpg") || ext.equals("png")) return "Image";
        if (ext.equals("mp3") || ext.equals("wav")) return "Audio";
        return "Unknown";
    }

    public static String newName(String category, String filename, int count) {
        return category + "_" + count + "_" + filename;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> files = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            files.add(line);
        }
        Map<String,Integer> counts = new HashMap<>();
        for (String f : files) {
            String ext = getExtension(f);
            String cat = categorize(ext);
            counts.put(cat, counts.getOrDefault(cat,0)+1);
            String newName = newName(cat, f, counts.get(cat));
            System.out.printf("%-20s %-15s %-20s\n", f, cat, newName);
        }
    }
}
