package m1;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class w implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final f.a a;
    private final g<?> b;
    private int c;
    private int d = -1;
    private k1.f e;
    private List<q1.p<File, ?>> f;
    private int g;
    private volatile q1.p.a<?> h;
    private File i;
    private x j;

    private boolean b() {
        return this.g < this.f.size();
    }

    @Override // m1.f
    public boolean a() {
        g2.b.a("ResourceCacheGenerator.startNext");
        try {
            List<k1.f> listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                g2.b.e();
                return false;
            }
            List<Class<?>> listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    g2.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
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
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        g2.b.e();
                        return false;
                    }
                    this.d = 0;
                }
                k1.f fVar = listC.get(this.c);
                Class<?> cls = listM.get(this.d);
                this.j = new x(this.b.b(), fVar, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File fileB = this.b.d().b(this.j);
                this.i = fileB;
                if (fileB != null) {
                    this.e = fVar;
                    this.f = this.b.j(fileB);
                    this.g = 0;
                }
            }
        } catch (Throwable th) {
            g2.b.e();
            throw th;
        }
    }

    public void c(Exception exc) {
        this.a.f(this.j, exc, this.h.c, k1.a.d);
    }

    @Override // m1.f
    public void cancel() {
        q1.p.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    public void e(Object obj) {
        this.a.h(this.e, obj, this.h.c, k1.a.d, this.j);
    }

    w(g<?> gVar, f.a aVar) {
        this.b = gVar;
        this.a = aVar;
    }
}
