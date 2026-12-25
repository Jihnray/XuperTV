package z3;

import y3.a.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b<O extends y3.a.d> {
    private final int a;
    private final y3.a b;
    private final y3.a.d c;
    private final String d;

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return a4.m.a(this.b, bVar.b) && a4.m.a(this.c, bVar.c) && a4.m.a(this.d, bVar.d);
    }

    public final int hashCode() {
        return this.a;
    }

    public static <O extends y3.a.d> b<O> a(y3.a<O> aVar, O o, String str) {
        return new b<>(aVar, o, str);
    }

    public final String b() {
        return this.b.b();
    }

    private b(y3.a aVar, y3.a.d dVar, String str) {
        this.b = aVar;
        this.c = dVar;
        this.d = str;
        this.a = a4.m.b(new Object[]{aVar, dVar, str});
    }
}
