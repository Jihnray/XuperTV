package me;

import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b {
    public static final int a(int i) {
        if (new je.c(2, 36).l(i)) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new je.c(2, 36));
    }

    public static String d(char c, Locale locale) {
        kotlin.jvm.internal.k.f(locale, "locale");
        String strE = e(c, locale);
        if (strE.length() <= 1) {
            String strValueOf = String.valueOf(c);
            kotlin.jvm.internal.k.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return !kotlin.jvm.internal.k.a(strE, upperCase) ? strE : String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return strE;
        }
        char cCharAt = strE.charAt(0);
        kotlin.jvm.internal.k.d(strE, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = strE.substring(1);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        kotlin.jvm.internal.k.d(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return cCharAt + lowerCase;
    }

    public static final String e(char c, Locale locale) {
        kotlin.jvm.internal.k.f(locale, "locale");
        String strValueOf = String.valueOf(c);
        kotlin.jvm.internal.k.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    public static final int b(char c, int i) {
        return Character.digit((int) c, i);
    }

    public static boolean c(char c) {
        if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
            return false;
        }
        return true;
    }
}
