package ae;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends zd.a {

    /* JADX INFO: renamed from: ae.a$a, reason: collision with other inner class name */
    private static final class C0002a {
        public static final C0002a a = new C0002a();
        public static final Integer b;

        private C0002a() {
        }

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
            } catch (Throwable unused) {
            }
            if (num != null) {
                if (num.intValue() > 0) {
                    num2 = num;
                }
            }
            b = num2;
        }
    }

    private final boolean c(int i) {
        Integer num = C0002a.b;
        return num == null || num.intValue() >= i;
    }

    @Override // zd.a
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        k.f(th, "cause");
        k.f(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
