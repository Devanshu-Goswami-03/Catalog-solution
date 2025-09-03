import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PolynomialSolver {

    static ArrayList<Long> roots = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        // Input.json read as plain text
        String content = new String(Files.readAllBytes(Paths.get("Input.json")));

        // Regex pattern to match base and value
        Pattern p = Pattern.compile("\"base\"\\s*:\\s*\"(\\d+)\"\\s*,\\s*\"value\"\\s*:\\s*\"(\\w+)\"");
        Matcher m = p.matcher(content);

        while (m.find()) {
            int base = Integer.parseInt(m.group(1));
            String valStr = m.group(2);
            long root = convertToDecimal(valStr, base);
            roots.add(root);
        }

        // Polynomial coefficients
        long[] poly = {1};
        for (long r : roots) {
            poly = multiply(poly, -r);
        }

        System.out.println("Polynomial Coefficients:");
        for (long c : poly) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static long convertToDecimal(String value, int base) {
        return Long.parseLong(value, base);
    }

    public static long[] multiply(long[] poly, long root) {
        long[] res = new long[poly.length + 1];
        for (int i = 0; i < poly.length; i++) {
            res[i] += poly[i];
            res[i + 1] += poly[i] * root;
        }
        return res;
    }
}
