import java.util.ArrayList;

public class Logger {
    private static Logger instance;
    private ArrayList<String> logs = new ArrayList<>();

    private Logger() {

    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logs.add(message);
        System.out.println("[LOG] " + message);
    }

    public void printLogs() {
        System.out.println("All logs: ");
        for (String log : logs) {
            System.out.println(log);
        }
    }

}
