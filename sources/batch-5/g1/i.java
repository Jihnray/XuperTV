package g1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {
    public static final i a = new i();

    private i() {
    }

    private final long b(String str, String str2) {
        try {
            Date date = new SimpleDateFormat(str2, Locale.getDefault()).parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public final long a() {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss.SSS", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            String dateStr = simpleDateFormat.format(new Date());
            k.e(dateStr, "dateStr");
            long jB = b(dateStr, "yyyy-MM-dd HH-mm-ss.SSS");
            b.a("DateUtil", "getUTCTimeMills:" + jB);
            return jB;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}
