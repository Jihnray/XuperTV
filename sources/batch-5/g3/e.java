package g3;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import o3.l0;
import o3.p0;
import o3.q0;
import o3.r0;
import o3.z;
import p3.m0;
import p3.n0;
import p3.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e extends u {
    private Provider<Executor> a;
    private Provider<Context> b;
    private Provider c;
    private Provider d;
    private Provider e;
    private Provider<String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Provider<m0> f74g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Provider<z> f75h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Provider<r0> f76i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Provider<n3.c> f77j;
    private Provider<l0> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Provider<p0> f78l;
    private Provider<t> m;

    private static final class b implements u.a {
        private Context a;

        private b() {
        }

        @Override // g3.u.a
        public u a() {
            j3.d.a(this.a, Context.class);
            return new e(this.a);
        }

        @Override // g3.u.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public b b(Context context) {
            this.a = (Context) j3.d.b(context);
            return this;
        }
    }

    private e(Context context) {
        d(context);
    }

    public static u.a c() {
        return new b();
    }

    @Override // g3.u
    p3.d a() {
        return (p3.d) this.f74g.get();
    }

    @Override // g3.u
    t b() {
        return (t) this.m.get();
    }

    private void d(Context context) {
        this.a = j3.a.b(k.a());
        j3.b bVarA = j3.c.a(context);
        this.b = bVarA;
        h3.j jVarA = h3.j.a(bVarA, r3.c.a(), r3.d.a());
        this.c = jVarA;
        this.d = j3.a.b(h3.l.a(this.b, jVarA));
        this.e = u0.a(this.b, p3.g.a(), p3.i.a());
        this.f = p3.h.a(this.b);
        this.f74g = j3.a.b(n0.a(r3.c.a(), r3.d.a(), p3.j.a(), this.e, this.f));
        n3.g gVarB = n3.g.b(r3.c.a());
        this.f75h = gVarB;
        n3.i iVarA = n3.i.a(this.b, this.f74g, gVarB, r3.d.a());
        this.f76i = iVarA;
        Provider<Executor> provider = this.a;
        Provider provider2 = this.d;
        Provider<m0> provider3 = this.f74g;
        this.f77j = n3.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider<Context> provider4 = this.b;
        Provider provider5 = this.d;
        Provider<m0> provider6 = this.f74g;
        this.k = o3.m0.a(provider4, provider5, provider6, this.f76i, this.a, provider6, r3.c.a(), r3.d.a(), this.f74g);
        Provider<Executor> provider7 = this.a;
        Provider<m0> provider8 = this.f74g;
        this.f78l = q0.a(provider7, provider8, this.f76i, provider8);
        this.m = j3.a.b(v.a(r3.c.a(), r3.d.a(), this.f77j, this.k, this.f78l));
    }
}
