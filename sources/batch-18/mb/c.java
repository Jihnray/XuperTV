package mb;

import android.text.TextUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    public static boolean f(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-M-d HH:mm:ss");
                double time = simpleDateFormat.parse(str2).getTime() - simpleDateFormat.parse(str).getTime();
                Double.isNaN(time);
                return (time * 1.0d) / 3600000.0d > 2.0d;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static String d(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.connect();
            long date = httpURLConnection.getDate();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            return simpleDateFormat.format(new Date(date));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static Date g(String str, String str2, String str3) {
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

    public static Date b(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return g(str, "UTC+0", str2);
        }
        return null;
    }

    public static String c(boolean z, boolean z2, int i) {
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

    public static String e() {
        return c(true, true, TimeZone.getDefault().getRawOffset());
    }
}
