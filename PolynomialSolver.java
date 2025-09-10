import java.nio.file.*;
import java.util.*;
import java.math.BigInteger;

public class PolynomialSolver {
    public static void main(String[] args) throws Exception {
        
        if (args.length < 1) {
            System.out.println("Usage: java PolynomialSolver <input.json>");
            return;
        }

        
        String jsonInput = new String(Files.readAllBytes(Paths.get(args[0])));

        
        int n = Integer.parseInt(jsonInput.replaceAll("(?s).*\"n\"\\s*:\\s*(\\d+).*", "$1"));
        int k = Integer.parseInt(jsonInput.replaceAll("(?s).*\"k\"\\s*:\\s*(\\d+).*", "$1"));

        
        List<BigInteger> roots = new ArrayList<>();
        String[] parts = jsonInput.split("\\},");
        for (String part : parts) {
            if (part.contains("\"base\"") && part.contains("\"value\"")) {
                String baseStr = part.replaceAll("(?s).*\"base\"\\s*:\\s*\"(\\d+)\".*", "$1");
                String valStr  = part.replaceAll("(?s).*\"value\"\\s*:\\s*\"([0-9A-Za-z]+)\".*", "$1");
                int base = Integer.parseInt(baseStr);

                BigInteger value = new BigInteger(valStr, base);
                roots.add(value);
            }
        }

        
        Collections.sort(roots);
        List<BigInteger> chosenRoots = roots.subList(0, k);

        
        BigInteger constant = BigInteger.ONE;
        for (BigInteger r : chosenRoots) {
            constant = constant.multiply(r.negate());
        }

        
        System.out.println("Constant term (c) = " + constant);
    }
}
