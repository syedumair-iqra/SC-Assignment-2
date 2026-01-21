import java.io.File;
import java.util.Scanner;

public class SettingsService {

    private UserType userType = UserType.REGULAR;
    private PaymentType paymentType = PaymentType.CASH;

    public void loadSettings() {
        try {
            Scanner scanner = new Scanner(new File("settings.conf"));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.startsWith("U")) {
                    userType = UserType.valueOf(line.substring(2));
                }
                if (line.startsWith("P")) {
                    paymentType = PaymentType.valueOf(line.substring(2));
                }
            }
        } catch (Exception e) {
            System.out.println("Settings not loaded");
        }
    }

    public UserType getUserType() {
        return userType;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }
}
