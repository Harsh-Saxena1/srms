package com.harsh.srms.util;

import java.util.regex.Pattern;

public final class Validator {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\d{10}$");
    private static final Pattern ROLL_NO_PATTERN =
            Pattern.compile("^[A-Za-z0-9]{1,20}$");

    private Validator() {
        // utility class, object nahi banega
    }

    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    public static boolean isValidRollNo(String rollNo) {
        return rollNo != null && ROLL_NO_PATTERN.matcher(rollNo.trim()).matches();
    }

    public static boolean isBlank(String text) {
        return text == null || text.isBlank();
    }

    public static void requireMarks(int marks) {
        if (!isValidMarks(marks)) {
            throw new IllegalArgumentException("Marks must be between 0 and 100, got: " + marks);
        }
    }

    public static void requireNotBlank(String text, String fieldName) {
        if (isBlank(text)) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }
}