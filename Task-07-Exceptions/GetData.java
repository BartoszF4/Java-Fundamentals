import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GetData {
    private final Scanner scanner;
    private final LineParser lineParser;

    public GetData(Scanner scanner, LineParser lineParser) {
        this.scanner = scanner;
        this.lineParser = lineParser;
    }

    public List<NumberVector> readVectors(int count) {
        List<NumberVector> vectors = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.print("Enter vector " + i + ": ");
            vectors.add(lineParser.parse(scanner.nextLine()));
        }
        return vectors;
    }
}