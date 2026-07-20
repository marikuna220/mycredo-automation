package utils;

import org.apache.commons.lang3.RandomStringUtils;

/**
 * დამხმარე კლასი შემთხვევითი (random) ტესტ-მონაცემების გენერირებისთვის.
 */
public final class RandomDataUtils {

    private RandomDataUtils() {
        // Utility კლასს არ სჭირდება ინსტანცირება
    }

    /**
     * გენერირებს შემთხვევით ალფანუმერულ სტრიქონს (ასოები + ციფრები).
     */
    public static String randomAlphanumeric(int length) {
        // RandomStringUtils.randomAlphanumeric(int) მოძველებულია
        // commons-lang3 3.16+ ვერსიებში secure()-ის სასარგებლოდ.
        return RandomStringUtils.secure().nextAlphanumeric(length);
    }

    /**
     * გენერირებს არარსებულ username-ს ფორმატით "user_" + 8 შემთხვევითი სიმბოლო.
     * პრეფიქსი ("user_") ტესტის დებაგისას ადვილად ამოსაცნობია.
     */
    public static String randomInvalidUsername() {
        return "user_" + randomAlphanumeric(8);
    }

    /**
     * გენერირებს შემთხვევით 10-სიმბოლოიან პაროლს, რომელიც რეალურ
     * ანგარიშს არ ემთხვევა.
     */
    public static String randomInvalidPassword() {
        return randomAlphanumeric(10);
    }
}