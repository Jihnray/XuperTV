package m1;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class z implements f, f.a {
    private final g<?> a;
    private final f.a b;
    private volatile int c;
    private volatile c d;
    private volatile Object e;
    private volatile q1.p.a<?> f;
    private volatile d g;

    class a implements com.bumptech.glide.load.data.d.a<Object> {
        final /* synthetic */ q1.p.a a;

        a(q1.p.a aVar) {
            this.a = aVar;
        }

        public void c(Exception exc) {
            if (z.this.d(this.a)) {
                z.this.i(this.a, exc);
            }
        }

        public void e(Object obj) {
            if (z.this.d(this.a)) {
                z.this.g(this.a, obj);
            }
        }
    }

    private boolean b(Object obj) throws Throwable {
        Throwable th;
        long jB = f2.g.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.e<T> eVarO = this.a.o(obj);
            Object objA = eVarO.a();
            k1.d<X> dVarQ = this.a.q(objA);
            e eVar = new e(dVarQ, objA, this.a.k());
            d dVar = new d(this.f.a, this.a.p());
            o1.a aVarD = this.a.d();
            aVarD.a(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + f2.g.a(jB));
            }
            if (aVarD.b(dVar) != null) {
                this.g = dVar;
                this.d = new c(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.h(this.f.a, eVarO.a(), this.f.c, this.f.c.getDataSource(), this.f.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (!z) {
                    this.f.c.b();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean c() {
        return this.c < this.a.g().size();
    }

    private void j(q1.p.a<?> aVar) {
        this.f.c.d(this.a.l(), new a(aVar));
    }

    @Override // m1.f
    public boolean a() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!b(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.d != null && this.d.a()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && c()) {
            List<q1.p.a<?>> listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = listG.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.getDataSource()) || this.a.u(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // m1.f
    public void cancel() {
        q1.p.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    boolean d(q1.p.a<?> aVar) {
        q1.p.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    @Override // m1.f.a
    public void e() {
        throw new UnsupportedOperationException();
    }

    @Override // m1.f.a
    public void f(k1.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, k1.a aVar) {
        this.b.f(fVar, exc, dVar, this.f.c.getDataSource());
    }

    void g(q1.p.a<?> aVar, Object obj) {
        j jVarE = this.a.e();
        if (obj != null && jVarE.c(aVar.c.getDataSource())) {
            this.e = obj;
            this.b.e();
        } else {
            f.a aVar2 = this.b;
            k1.f fVar = aVar.a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.c;
            aVar2.h(fVar, obj, dVar, dVar.getDataSource(), this.g);
        }
    }

    @Override // m1.f.a
    public void h(k1.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, k1.a aVar, k1.f fVar2) {
        this.b.h(fVar, obj, dVar, this.f.c.getDataSource(), fVar);
    }

    void i(q1.p.a<?> aVar, Exception exc) {
        f.a aVar2 = this.b;
        d dVar = this.g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.c;
        aVar2.f(dVar, exc, dVar2, dVar2.getDataSource());
    }

    z(g<?> gVar, f.a aVar) {
        this.a = gVar;
        this.b = aVar;
    }
}
