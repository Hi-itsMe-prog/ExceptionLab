import java.util.Scanner;

public class WolfAccessDeniedException extends SecurityException {
    public String userType;
    public String attemptedAction;
    public int carrotLevel;

    public WolfAccessDeniedException(String userType, String attemptedAction) {
        super(createMessage(userType, attemptedAction));
        this.userType = userType;
        this.attemptedAction = attemptedAction;
    }

    private static String createMessage(String userType, String action) {
        return String.format("🚫 Доступ запрещен! %s не может %s. " +
                        "Только зайцы допускаются в эту зону!",
                userType, action);
    }

    public boolean isUserABunny() {
        return carrotLevel > 50;
    }

    public String getAccessRequirements() {
        return "Для доступа необходимо:\n" +
                "✓ Длинные уши\n" +
                "✓ Пушистый хвост\n" +
                "✓ Любовь к морковке\n" +
                "✗ Отсутствие волчьих повадков";
    }

}