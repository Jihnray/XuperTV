package re;

import android.os.Looper;
import java.util.logging.Level;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface g {

    public static class b implements g {
        @Override // re.g
        public void a(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // re.g
        public void b(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    void a(Level level, String str);

    void b(Level level, String str, Throwable th);

    public static class a {
        public static g a() {
            if (se.a.c() && b() != null) {
                return new se.a("EventBus");
            }
            return new b();
        }

        static Object b() {
            try {
                return Looper.getMainLooper();
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }
}
