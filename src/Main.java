import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.StandardOpenOption;

public class Main {
    public static void main(String[] args) {
        Path inputPath = Path.of("input.txt");
        Path outputPath = Path.of("output.txt");

        try {
            if (!Files.exists(inputPath)) {
                System.err.println("Файл input.txt не найден!");
                return;
            }

            String content = Files.readString(inputPath).trim();

            int maxLen = 0;
            int curLen = 0;

            for (char ch : content.toCharArray()) {
                if (ch == 'X') {
                    curLen++;
                } else {
                    if (curLen > maxLen) maxLen = curLen;
                    curLen = 0;
                }
            }

            if (curLen > maxLen) maxLen = curLen;
            Files.writeString(
                    outputPath,
                    String.valueOf(maxLen),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

            Files.writeString(outputPath, String.valueOf(maxLen));
            System.out.println("Результат записан в output.txt");

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }
}