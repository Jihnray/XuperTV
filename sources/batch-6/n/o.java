package n;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o {
    HashSet<o> a = new HashSet<>(2);
    int b = 0;

    public void b() {
        this.b = 1;
        Iterator<o> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    public void c() {
        this.b = 0;
        Iterator<o> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    public void e() {
        this.b = 0;
        this.a.clear();
    }

    public void f() {
    }

    public void a(o oVar) {
        this.a.add(oVar);
    }

    public boolean d() {
        return this.b == 1;
    }
}
