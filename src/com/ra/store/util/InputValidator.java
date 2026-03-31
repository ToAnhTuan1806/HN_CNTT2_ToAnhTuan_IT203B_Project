package com.ra.store.util;

// validate du lieu dau vao
public class InputValidator {
    // ktra chuoi rong
    public static boolean isEmpty(String value){
        return value == null || value.trim().isEmpty();
    }

    // ktra email hop le: khong rong va chua ky tu '@'
    public static boolean isValidEmail(String email){
        return email!= null && !email.trim().isEmpty() && email.contains("@");
    }

    // ktra sdt: chi chua so va dung 10 ky tu
    public static boolean isValidPhone(String phone){
        return phone!= null && phone.matches("\\d{10}");
    }

    // ktr chuoi co phai so ng duong khog
    public static boolean isPositiveInteger(String value) {
        return value != null && value.matches("\\d+");
    }

    // ktr chuoi co phai so nuyen > 0 k (dung cho so luog tonkho, category id, )
    public static boolean isPosIntThanZero(String value) {
        return value != null && value.matches("\\d+") && Integer.parseInt(value) > 0;
    }

    // ktr chuoi co phai so thuc duong >0 k
    public static boolean isPosDecThanZero(String value) {
        try {
            return value!= null && Double.parseDouble(value) > 0;
        }catch (Exception e){
            return false;
        }
    }
}
