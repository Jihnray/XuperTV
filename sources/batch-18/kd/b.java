package kd;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    public static String c(String str) {
        return new SimpleDateFormat(str).format(new Date());
    }

    public static String e(String str, Long l) {
        return new SimpleDateFormat(str).format(new Date(System.currentTimeMillis() + l.longValue()));
    }

    public static Date f(String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3, Locale.US);
        try {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str2));
            return simpleDateFormat.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void a(StringBuilder sb2, int i, int i2) {
        String string = Integer.toString(i2);
        for (int i3 = 0; i3 < i - string.length(); i3++) {
            sb2.append('0');
        }
        sb2.append(string);
    }

    public static String b(boolean z, boolean z2, int i) {
        char c;
        int i2 = i / 60000;
        if (i2 < 0) {
            i2 = -i2;
            c = '-';
        } else {
            c = '+';
        }
        StringBuilder sb2 = new StringBuilder(9);
        if (z) {
            sb2.append("GMT");
        }
        sb2.append(c);
        a(sb2, 2, i2 / 60);
        if (z2) {
            sb2.append(':');
        }
        a(sb2, 2, i2 % 60);
        return sb2.toString();
    }

    public static String d() {
        return b(true, true, TimeZone.getDefault().getRawOffset());
    }
}
