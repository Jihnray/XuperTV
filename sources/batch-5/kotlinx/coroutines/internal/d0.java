package kotlinx.coroutines.internal;

import ne.s1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d0 {
    public final wd.g a;
    private final Object[] b;
    private final s1<Object>[] c;
    private int d;

    public final void a(s1<?> s1Var, Object obj) {
        Object[] objArr = this.b;
        int i8 = this.d;
        objArr[i8] = obj;
        s1<Object>[] s1VarArr = this.c;
        this.d = i8 + 1;
        s1VarArr[i8] = s1Var;
    }

    public final void b(wd.g gVar) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i8 = length - 1;
            s1<Object> s1Var = this.c[length];
            kotlin.jvm.internal.k.c(s1Var);
            s1Var.j(gVar, this.b[length]);
            if (i8 < 0) {
                return;
            } else {
                length = i8;
            }
        }
    }

    public d0(wd.g gVar, int i8) {
        this.a = gVar;
        this.b = new Object[i8];
        this.c = new s1[i8];
    }
}
