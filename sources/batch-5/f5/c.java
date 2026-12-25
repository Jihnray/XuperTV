package f5;

import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private static final b c = new b();
    private final j5.f a;
    private f5.a b;

    private static final class b implements f5.a {
        private b() {
        }

        @Override // f5.a
        public void a() {
        }

        @Override // f5.a
        public String b() {
            return null;
        }

        @Override // f5.a
        public byte[] c() {
            return null;
        }

        @Override // f5.a
        public void d() {
        }

        @Override // f5.a
        public void e(long j2, String str) {
        }
    }

    public c(j5.f fVar) {
        this.a = fVar;
        this.b = c;
    }

    private File d(String str) {
        return this.a.o(str, "userlog");
    }

    public void a() {
        this.b.d();
    }

    public byte[] b() {
        return this.b.c();
    }

    public String c() {
        return this.b.b();
    }

    public final void e(String str) {
        this.b.a();
        this.b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i8) {
        this.b = new f(file, i8);
    }

    public void g(long j2, String str) {
        this.b.e(j2, str);
    }

    public c(j5.f fVar, String str) {
        this(fVar);
        e(str);
    }
}
