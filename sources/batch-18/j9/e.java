package j9;

import ca.l1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final a a = new a(null);
    private static final String b = "child_password_new";
    private static final String c = "child_switch";
    private static long d;
    private static long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a() {
            l1.b.a().h("lock_error_time", 0L);
        }

        public final String b() {
            return (String) l1.b.a().f(e.b, "");
        }

        public final long d() {
            return ((Number) l1.b.a().f("lock_error_time", 0L)).longValue();
        }

        public final void e(String str) {
            k.f(str, "password");
            l1.b.a().h(e.b, str);
            g(System.currentTimeMillis());
        }

        public final void h() {
            l1.b.a().h("lock_error_time", Long.valueOf(System.currentTimeMillis()));
        }

        public final long c() {
            return e.d;
        }

        public final void f(long j) {
            e.d = j;
        }

        public final void g(long j) {
            e.e = j;
        }
    }
}
