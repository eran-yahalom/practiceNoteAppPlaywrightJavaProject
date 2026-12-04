package utils;

import com.github.javafaker.Faker;

public class GeneratorUtils {
    private static final ThreadLocal<Faker> faker =
            ThreadLocal.withInitial(Faker::new);

    public static String generateEmail() {
        int userLength = faker.get().number().numberBetween(4, 14); // 4 to 13 chars before @
        String username = faker.get().regexify("[a-z0-9]{" + userLength + "}");
        return username + "@test.com";
    }

    public static String generatePassword() {
        return faker.get().internet().password(8, 16);
    }

    public static double generateDouble(double min, double max) {
        return faker.get().number().randomDouble(2, (long) min, (long) max);
    }

    // מתודה עזר עשרונית בטווח ברירת מחדל לתשלומים (למשל בין 10 ל-500)
    public static double generatePaymentAmount() {
        return generateDouble(10.0, 500.0);
    }

    public static String generateFullName() {
        return faker.get().name().fullName();
    }

    public static String generateTitle() {
        String title = faker.get().lorem().sentence(3);
        // Remove trailing period if you want clean note/card titles
        return title.endsWith(".") ? title.substring(0, title.length() - 1) : title;
    }

    public static String generateDescription() {
        return faker.get().lorem().sentence(8);
    }

    public static String generateCategory() {
        return faker.get().options().option("Work", "Home", "Personal");
    }

    public static String generatePhoneNumber() {
        String raw = faker.get().phoneNumber().cellPhone();
        String digits = raw == null ? "" : raw.replaceAll("\\D+", "");

        while (digits.length() < 8) {
            digits += faker.get().number().digit();
        }

        if (digits.length() > 20) {
            digits = digits.substring(0, 20);
        }

        return digits;
    }

    public static String generateCompany() {
        return faker.get().company().name();
    }
}
