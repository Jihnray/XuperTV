package eb;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 {
    public static final d0 a;
    private static final String b;
    private static final int c;
    private static boolean d;
    private static String e;

    private d0() {
    }

    static {
        d0 d0Var = new d0();
        a = d0Var;
        b = d0Var.getClass().getSimpleName();
        c = 3600000;
        e = "";
    }

    public final Long b(String str) {
        kotlin.jvm.internal.k.f(str, "dateStr");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Long.valueOf(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime());
        } catch (Exception unused) {
            return null;
        }
    }

    public final String c() {
        if (wa.b.c(e)) {
            a();
        }
        return e;
    }

    public final String d(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "localTime");
        kotlin.jvm.internal.k.f(str2, "timePattern");
        if (!wa.b.c(str) && !wa.b.c(str2)) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getDefault());
                Date date = simpleDateFormat.parse(str);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2, Locale.getDefault());
                simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
                String str3 = simpleDateFormat2.format(Long.valueOf(date.getTime()));
                kotlin.jvm.internal.k.e(str3, "utcFormat.format(localDate.time)");
                return str3;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    public final String e(String str, int i, String str2) {
        kotlin.jvm.internal.k.f(str, "localTime");
        kotlin.jvm.internal.k.f(str2, "localPattern");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(simpleDateFormat.parse(str));
        calendar.add(5, i);
        String str3 = simpleDateFormat.format(calendar.getTime());
        kotlin.jvm.internal.k.e(str3, "localFormat.format(calender.time)");
        return str3;
    }

    public final String f(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "utcTime");
        kotlin.jvm.internal.k.f(str2, "localPattern");
        if (!wa.b.c(str) && !wa.b.c(str2)) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = simpleDateFormat.parse(str);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2, Locale.getDefault());
                simpleDateFormat2.setTimeZone(TimeZone.getDefault());
                String str3 = simpleDateFormat2.format(Long.valueOf(date.getTime()));
                kotlin.jvm.internal.k.e(str3, "localFormat.format(utcDate.time)");
                return str3;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    private final void a() {
        e = String.valueOf(TimeZone.getDefault().getOffset(new Date().getTime()) / c);
        d = true;
    }
}
