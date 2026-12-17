import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        Path path = Path.of("employees.txt");
        Set<String> employees = new TreeSet<>();

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    employees.add(line.trim());
                }
            }
        } catch (NoSuchFileException e) {
            System.err.println("File not found: " + path.toAbsolutePath());
            return;
        } catch (IOException e) {
            System.err.println("Error while reading the file: " + e.getMessage());
            return;
        }

        System.out.println("Number of employees: " + employees.size());

        System.out.println("\n--- for loop ---");
        String[] employeeArray = employees.toArray(new String[0]);
        for (int i = 0; i < employeeArray.length; i++) {
            System.out.println(employeeArray[i]);
        }

        System.out.println("\n--- for-each loop ---");
        for (String employee : employees) {
            System.out.println(employee);
        }

        System.out.println("\n--- Iterator ---");
        Iterator<String> iterator = employees.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}