package m1;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final List<k1.f> a;
    private final g<?> b;
    private final f.a c;
    private int d;
    private k1.f e;
    private List<q1.p<File, ?>> f;
    private int g;
    private volatile q1.p.a<?> h;
    private File i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    c(List<k1.f> list, g<?> gVar, f.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = gVar;
        this.c = aVar;
    }

    private boolean b() {
        return this.g < this.f.size();
    }

    @Override // m1.f
    public boolean a() {
        g2.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && b()) {
                    this.h = null;
                    while (!z && b()) {
                        List<q1.p<File, ?>> list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = list.get(i).b(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    g2.b.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= this.a.size()) {
                    g2.b.e();
                    return false;
                }
                k1.f fVar = this.a.get(this.d);
                File fileB = this.b.d().b(new d(fVar, this.b.p()));
                this.i = fileB;
                if (fileB != null) {
                    this.e = fVar;
                    this.f = this.b.j(fileB);
                    this.g = 0;
                }
            } catch (Throwable th) {
                g2.b.e();
                throw th;
            }
        }
    }

    public void c(Exception exc) {
        this.c.f(this.e, exc, this.h.c, k1.a.c);
    }

    @Override // m1.f
    public void cancel() {
        q1.p.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    public void e(Object obj) {
        this.c.h(this.e, obj, this.h.c, k1.a.c, this.e);
    }
}
