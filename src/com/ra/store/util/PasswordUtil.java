package com.ra.store.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    // dung khi dang ki tk
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(10));
    }
    // dung khi dang nhap
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
