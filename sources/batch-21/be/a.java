package be;

import he.c;
import ie.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends ae.a {

    /* JADX INFO: renamed from: be.a$a, reason: collision with other inner class name */
    private static final class C0004a {
        public static final C0004a a = new C0004a();
        public static final Integer b;

        private C0004a() {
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
        Integer num = C0004a.b;
        return num == null || num.intValue() >= i;
    }

    @Override // zd.a
    public c b() {
        return c(34) ? new b() : super.b();
    }
}
