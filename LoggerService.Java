import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class LoggerService {

    private List<String> logs = new ArrayList<>();

    public void log(String message) {
        logs.add(message);
    }

    public void exportLogs() {
        try (FileWriter writer = new FileWriter("logs.txt")) {
            for (String log : logs) {
                writer.write(log + "\n");
            }
        } catch (Exception e) {
            System.out.println("Log export error");
        }
    }
}
