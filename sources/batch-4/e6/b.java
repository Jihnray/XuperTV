package e6;

import com.google.firebase.messaging.g0;
import t5.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    private static final b b = new a().a();
    private final e6.a a;

    public static final class a {
        private e6.a a = null;

        public b a() {
            return new b(this.a);
        }

        public a b(e6.a aVar) {
            this.a = aVar;
            return this;
        }

        a() {
        }
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public e6.a a() {
        return this.a;
    }

    b(e6.a aVar) {
        this.a = aVar;
    }

    public byte[] c() {
        return g0.a(this);
    }
}
