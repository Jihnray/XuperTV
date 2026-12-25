package t2;

import android.os.Build;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    private static boolean a;

    public static void a() {
        if (a) {
            return;
        }
        a = true;
        try {
            Class<?> cls = Class.forName("android.app.QueuedWork");
            if (Build.VERSION.SDK_INT >= 26) {
                Field declaredField = cls.getDeclaredField("sFinishers");
                declaredField.setAccessible(true);
                declaredField.set(null, new c());
            } else {
                Field declaredField2 = cls.getDeclaredField("sPendingWorkFinishers");
                declaredField2.setAccessible(true);
                declaredField2.set(null, new b());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            o2.b.a(th, "FIX SP ANR FAIL");
        }
    }
}
