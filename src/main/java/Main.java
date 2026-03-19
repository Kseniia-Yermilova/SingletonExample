public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("Message 1");

        Logger logger2 = Logger.getInstance();
        logger2.log("Message 2");

        System.out.println(logger1 == logger2);
        logger1.printLogs();
        logger2.printLogs();

        System.out.println("Hash code: " + Logger.getInstance().hashCode());
    }
}
