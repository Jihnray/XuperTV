package re;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    private static final ExecutorService m = Executors.newCachedThreadPool();
    boolean e;
    boolean g;
    boolean h;
    List<te.d> j;
    g k;
    h l;
    boolean a = true;
    boolean b = true;
    boolean c = true;
    boolean d = true;
    boolean f = true;
    ExecutorService i = m;

    public d a(te.d dVar) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        this.j.add(dVar);
        return this;
    }

    public c b() {
        return new c(this);
    }

    g d() {
        g gVar = this.k;
        return gVar != null ? gVar : g.a.a();
    }

    h e() {
        Object objC;
        h hVar = this.l;
        if (hVar != null) {
            return hVar;
        }
        if (!se.a.c() || (objC = c()) == null) {
            return null;
        }
        return new h.a((Looper) objC);
    }

    public c f() {
        c cVar;
        synchronized (c.class) {
            if (c.f3s != null) {
                throw new e("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
            c.f3s = b();
            cVar = c.f3s;
        }
        return cVar;
    }

    d() {
    }

    static Object c() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
