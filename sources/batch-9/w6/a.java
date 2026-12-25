package w6;

import android.content.Context;
import com.ixuea.android.downloader.db.DefaultDownloadDBController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import x6.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements c, z6.c.a {
    private static a g;
    private final ExecutorService a;
    private final ConcurrentHashMap<String, Object> b;
    private final List<d7.a> c;
    private final z6.a d;
    private final c7.b e;
    private final y6.a f;

    @Override // x6.c
    public void c(d7.a aVar) {
        aVar.D(7);
        this.b.remove(aVar.h());
        this.c.remove(aVar);
        this.e.a(aVar);
        this.d.b(aVar);
    }

    public static c f(Context context, y6.a aVar) {
        synchronized (a.class) {
            if (g == null) {
                g = new a(context, aVar);
            }
        }
        return g;
    }

    private void g(d7.a aVar) {
        if (this.b.size() >= this.f.e()) {
            aVar.D(3);
            this.d.b(aVar);
            return;
        }
        z6.c cVar = new z6.c(this.a, this.d, aVar, this.f, this);
        this.b.put(aVar.h(), cVar);
        aVar.t(aVar.b() + 1);
        aVar.D(1);
        this.d.b(aVar);
        cVar.g();
    }

    private void h() {
        for (d7.a aVar : this.c) {
            if (aVar.l() == 3) {
                g(aVar);
                return;
            }
        }
    }

    @Override // z6.c.a
    public void a(d7.a aVar) {
        this.b.remove(aVar.h());
        this.c.remove(aVar);
        List listE = aVar.e();
        if (listE != null && listE.size() > 0) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                this.e.g((d7.b) it.next());
            }
        }
        h();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 */
    /* JADX WARN: Code duplicated, block: B:15:? */
    @Override // x6.c
    public d7.a d(String str) {
        for (d7.a aVar : this.c) {
            if (aVar.h().equals(str)) {
                if (aVar == null) {
                    return this.e.e(str);
                }
                return aVar;
            }
        }
        aVar = null;
        if (aVar == null) {
            return this.e.e(str);
        }
        return aVar;
    }

    private a(Context context, y6.a aVar) {
        if (aVar == null) {
            this.f = new y6.a();
        } else {
            this.f = aVar;
        }
        if (this.f.d() == null) {
            this.e = new DefaultDownloadDBController(context, this.f);
        } else {
            this.e = this.f.d();
        }
        if (this.e.b() == null) {
            this.c = new ArrayList();
        } else {
            this.c = this.e.b();
        }
        this.b = new ConcurrentHashMap<>();
        this.e.d();
        this.a = Executors.newFixedThreadPool(this.f.e());
        this.d = new z6.b(this.e);
    }

    private boolean e(d7.a aVar) {
        if (!aVar.o() && this.b.containsKey(aVar.h())) {
            return true;
        }
        return false;
    }

    @Override // x6.c
    public void b(d7.a aVar) {
        if (e(aVar)) {
            if (aVar.l() == 6) {
                this.c.add(aVar);
                g(aVar);
                return;
            }
            return;
        }
        this.c.add(aVar);
        g(aVar);
    }
}
