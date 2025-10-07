package ru.netogogy.data;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Value;
import org.junit.jupiter.params.provider.ValueSource;

@NoArgsConstructor(access = AccessLevel.PRIVATE)

public class DataHelper {

    public static VerificationCode getVerificationCode() {
        return new VerificationCode("12345");
    }

    public static AuthInfo getAuthInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }

    @Value
    public static class VerificationCode {
        String code;
    }

    @Value
    public static class AuthInfo {
        String login;
        String password;
    }

}
