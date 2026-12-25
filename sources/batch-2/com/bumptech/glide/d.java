package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.n;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m1.k f406c;
    private n1.d d;
    private n1.b e;
    private o1.i f;
    private p1.a g;
    private p1.a h;
    private o1.a.a i;
    private o1.j j;
    private com.bumptech.glide.manager.c k;
    private n.b n;
    private p1.a o;
    private boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<b2.h<Object>> f407q;
    private final Map<Class<?>, m<?, ?>> a = new l.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f405b = new f.a();
    private int l = 4;
    private com.bumptech.glide.c.a m = new a();

    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public b2.i a() {
            return new b2.i();
        }
    }

    class b implements com.bumptech.glide.c.a {
        final /* synthetic */ b2.i a;

        b(b2.i iVar) {
            this.a = iVar;
        }

        @Override // com.bumptech.glide.c.a
        public b2.i a() {
            b2.i iVar = this.a;
            return iVar != null ? iVar : new b2.i();
        }
    }

    static final class c {
        c() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.d$d, reason: collision with other inner class name */
    public static final class C0021d {
    }

    public d f(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.l = i;
        return this;
    }

    com.bumptech.glide.c a(Context context, List<z1.b> list, z1.a aVar) {
        if (this.g == null) {
            this.g = p1.a.h();
        }
        if (this.h == null) {
            this.h = p1.a.f();
        }
        if (this.o == null) {
            this.o = p1.a.d();
        }
        if (this.j == null) {
            this.j = new o1.j.a(context).a();
        }
        if (this.k == null) {
            this.k = new com.bumptech.glide.manager.e();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new n1.k(iB);
            } else {
                this.d = new n1.e();
            }
        }
        if (this.e == null) {
            this.e = new n1.i(this.j.a());
        }
        if (this.f == null) {
            this.f = new o1.h(this.j.d());
        }
        if (this.i == null) {
            this.i = new o1.g(context);
        }
        if (this.f406c == null) {
            this.f406c = new m1.k(this.f, this.i, this.h, this.g, p1.a.i(), this.o, this.p);
        }
        List<b2.h<Object>> list2 = this.f407q;
        if (list2 == null) {
            this.f407q = Collections.emptyList();
        } else {
            this.f407q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.c(context, this.f406c, this.f, this.d, this.e, new n(this.n), this.k, this.l, this.m, this.a, this.f407q, list, aVar, this.f405b.b());
    }

    public d b(n1.d dVar) {
        this.d = dVar;
        return this;
    }

    public d c(b2.i iVar) {
        return d(new b(iVar));
    }

    public d e(o1.a.a aVar) {
        this.i = aVar;
        return this;
    }

    public d g(o1.i iVar) {
        this.f = iVar;
        return this;
    }

    void h(n.b bVar) {
        this.n = bVar;
    }

    public d d(com.bumptech.glide.c.a aVar) {
        this.m = (com.bumptech.glide.c.a) f2.k.d(aVar);
        return this;
    }
}
