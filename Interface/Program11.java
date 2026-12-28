package Interface;
interface AppSettings {
    static final String APP_NAME = "Interface Demo";
    static final int MAX_USERS = 50;
}

public class Program11 {
    public static void main(String[] args) {
        System.out.println("Application: " + AppSettings.APP_NAME);
        System.out.println("Maximum users: " + AppSettings.MAX_USERS);
    }
}
