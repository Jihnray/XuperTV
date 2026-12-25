package k1;

import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h implements f {
    private final l.a<g<?>, Object> b = new f2.b();

    public void a(MessageDigest messageDigest) {
        for (int i8 = 0; i8 < this.b.size(); i8++) {
            f((g) this.b.i(i8), this.b.m(i8), messageDigest);
        }
    }

    public <T> T c(g<T> gVar) {
        return this.b.containsKey(gVar) ? (T) this.b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.b.j(hVar.b);
    }

    public <T> h e(g<T> gVar, T t) {
        this.b.put(gVar, t);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.b.equals(((h) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(g<T> gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }
}
