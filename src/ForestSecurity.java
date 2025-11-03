public class WolfAccessDeniedException extends SecurityException {
    public String userType;
    public String attemptedAction;
    public int carrotLevel;

    public WolfAccessDeniedException(String userType, String attemptedAction) {
        super(createMessage(userType, attemptedAction));
        this.userType = userType;
        this.attemptedAction = attemptedAction;
        this.carrotLevel = calculateCarrotLevel(userType);
    }

    private static String createMessage(String userType, String action) {
        return String.format("🚫 Доступ запрещен! %s не может %s. " +
                        "Только зайцы допускаются в эту зону!",
                userType, action);
    }

    private int calculateCarrotLevel(String type) {
        return type.toLowerCase().contains("заяц") ? 100 :
                type.toLowerCase().contains("кролик") ? 90 : 0;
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

    public String getTransformationAdvice() {
        if (userType.toLowerCase().contains("волк")) {
            return "Совет: Попробуйте:\n" +
                    "1. Надеть заячьи уши\n" +
                    "2. Попрактиковаться в прыжках\n" +
                    "3. Пожевать морковку\n" +
                    "4. Перестать пугать зайцев";
        }
        return "Вы почти заяц! Нужно больше морковки!";
    }
}

public class ForestSecurity {
    public static final String[] ALLOWED_USERS = {"заяц", "кролик", "bunny", "rabbit"};

    public void enterCarrotGarden(String userType) {
        if (!isBunny(userType)) {
            throw new WolfAccessDeniedException(userType, "войти в морковный сад");
        }
        System.out.println("🥕 Добро пожаловать в сад! Морковка ждет!");
    }

    private boolean isBunny(String userType) {
        for (String allowed : ALLOWED_USERS) {
            if (userType.toLowerCase().contains(allowed)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ForestSecurity security = new ForestSecurity();

        try {
            security.enterCarrotGarden("волк в овечьей шкуре");
        } catch (WolfAccessDeniedException e) {
            System.out.println(e.getMessage());
            // Прямой доступ к полям!
            System.out.println("Тип пользователя: " + e.userType);
            System.out.println("Попытка действия: " + e.attemptedAction);
            System.out.println("Уровень морковности: " + e.carrotLevel);
            System.out.println(e.getTransformationAdvice());
        }

        // Можем даже создать и модифицировать исключение напрямую
        WolfAccessDeniedException exception = new WolfAccessDeniedException("лиса", "украсть морковку");
        exception.userType = "хитрая лиса"; // меняем поле напрямую!
        exception.carrotLevel = 25; // и это тоже!

        System.out.println("Обновленный тип: " + exception.userType);
        System.out.println("Новый уровень морковности: " + exception.carrotLevel);
    }
}