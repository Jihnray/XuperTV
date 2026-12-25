package m2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    public static final e a = new e();
    private static SimpleDateFormat b = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss", Locale.ENGLISH);

    private e() {
    }

    private final Date a(Calendar calendar, int i) throws ParseException {
        Date date;
        int i2 = Calendar.getInstance().get(1);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new Date();
                }
                Date date2 = b.parse(i2 + ".01.05 00:00:00");
                Date date3 = b.parse(i2 + ".12.29 00:00:00");
                Date date4 = b.parse(i2 + ".01.01 00:00:00");
                if (calendar.getTime().before(date2)) {
                    date = date4;
                } else {
                    date = date3;
                }
                kotlin.jvm.internal.k.e(date, "{\n                val da…          }\n            }");
                return date;
            }
            Date date5 = b.parse(i2 + ".12.22 00:00:00");
            kotlin.jvm.internal.k.e(date5, "{\n                sdf.pa… 00:00:00\")\n            }");
            return date5;
        }
        Date date6 = b.parse(i2 + ".10.28 00:00:00");
        kotlin.jvm.internal.k.e(date6, "{\n                sdf.pa… 00:00:00\")\n            }");
        return date6;
    }

    private final Date b(Calendar calendar, int i) throws ParseException {
        Date date;
        int i2 = Calendar.getInstance().get(1);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new Date();
                }
                Date date2 = b.parse(i2 + ".01.05 00:00:00");
                Date date3 = b.parse(i2 + ".12.31 23:59:59");
                if (calendar.getTime().before(date2)) {
                    date = date2;
                } else {
                    date = date3;
                }
                kotlin.jvm.internal.k.e(date, "{\n                val da…          }\n            }");
                return date;
            }
            Date date4 = b.parse(i2 + ".12.29 00:00:00");
            kotlin.jvm.internal.k.e(date4, "{\n                sdf.pa… 00:00:00\")\n            }");
            return date4;
        }
        Date date5 = b.parse(i2 + ".11.04 00:00:00");
        kotlin.jvm.internal.k.e(date5, "{\n                sdf.pa… 00:00:00\")\n            }");
        return date5;
    }

    public final boolean c(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        kotlin.jvm.internal.k.e(calendar2, "getInstance()");
        kotlin.jvm.internal.k.e(calendar, "date");
        calendar2.setTime(a(calendar, i));
        Calendar calendar3 = Calendar.getInstance();
        kotlin.jvm.internal.k.e(calendar3, "getInstance()");
        calendar3.setTime(b(calendar, i));
        if (calendar.after(calendar2) && calendar.before(calendar3)) {
            return true;
        }
        return false;
    }
}
