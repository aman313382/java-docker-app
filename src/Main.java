import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");

        // Current date and time in India
        LocalDateTime now = LocalDateTime.now(indiaZone);

        // Greeting logic
        int hour = now.getHour();
        String greeting;

        if (hour >= 4 && hour < 12) {
            greeting = "Good Morning";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening";
        } else {
            greeting = "Good Night";
        }

        // Date & Time formatting
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        // Final Output
        System.out.println(greeting + ", Aman! 👋");
        System.out.println("Current Date & Time (IST): " + now.format(formatter));
    }
}

