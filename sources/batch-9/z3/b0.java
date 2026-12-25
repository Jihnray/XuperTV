package z3;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 {
    private final l.a a;
    private final l.a b;
    private final v4.i c;
    private int d;
    private boolean e;

    public final Set a() {
        return this.a.keySet();
    }

    public final void b(b bVar, x3.b bVar2, String str) {
        this.a.put(bVar, bVar2);
        this.b.put(bVar, str);
        this.d--;
        if (!bVar2.l()) {
            this.e = true;
        }
        if (this.d == 0) {
            if (!this.e) {
                this.c.c(this.b);
            } else {
                this.c.b(new y3.c(this.a));
            }
        }
    }
}
