package com.stock.constants;
import java.util.Locale;

public class Constants {
    public static final Locale TURKISH = new Locale("tr", "TR");
    public static final String FORBIDDEN = "Bu kaynağa erişim izniniz yok";
    public static final String USER_NOT_FOUND = "Kullanıcı bulunamadı";
    public static final String EMAIL_ALREADY_EXISTS = "Email %s zaten kullanılıyor ";
    public static final String CATEGORY_USED_EXCEPTION = "Category %s zaten kullanılıyor ";
    public static final String ROLE_ADMIN = "admin";
    public static final String PASSWORD_NOT_MISMATCH = "Eski şifre bilgileri uyuşmuyor";
    public static final String USER_SUCCESSFULLY_SAVED = "Kullanıcı başarıyla kaydedildi";
    public static final String PRODUCT_SUCCESSFULLY_SAVED = "Urun başarıyla kaydedildi";
    public static final String PASSWORD_SUCCESSFULLY_UPDATED = "Şifre başarıyle değiştirildi";
    public static final String EMAIL_NOT_FOUND = "Email %s bulunamadı";
    public static final String PRODUCT_SUCCESSFULLY_UPDATED = "Urun başarıyla guncellendi";
    public static final String PRODUCT_SUCCESSFULLY_DELETED = "Urun başarıyla silindi";
    public static final String CATEGORY_SUCCESSFULLY_UPDATED = "Kategori başarıyla guncellendi";
    public static final String CATEGORY_SUCCESSFULLY_DELETED = "Kategori başarıyla silindi";
    public static final String CATEGORY_SUCCESSFULLY_SAVED = "Kategori başarıyla kaydedildi";
    public static final String PRODUCTS_NOT_FOUND = "Aradiginiz %s numarali urun bulunamadi";
    public static final String ROLE_NOT_FOUND = "Rol %s bulunamadi";
    public static final String CATEGORY_NOT_FOUND = "Rol %s bulunamadi";
    public static final String NOT_PERMITTED_METHOD_MESSAGE = "Bu datayi degistirmeniz imkansiz";

    private Constants() {
    }
}
