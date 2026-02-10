package framework.utils;

import java.util.UUID;

public class RandomDataUtil {
    public static String randomEmail() {
        return "test_" + UUID.randomUUID().toString().substring(0, 8) + "@mailinator.com";
    }

    public static String randomName() {
        return "User" + UUID.randomUUID().toString().substring(0, 5);
    }

    public static String password() {
        return "Test@12345";
    }
}
