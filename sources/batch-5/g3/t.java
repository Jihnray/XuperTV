package g3;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import o3.l0;
import o3.p0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Singleton
public class t implements s {
    private static volatile u e;
    private final r3.a a;
    private final r3.a b;
    private final n3.e c;
    private final l0 d;

    public static t c() {
        u uVar = e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<e3.b> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(e3.b.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (t.class) {
                if (e == null) {
                    e = e.c().b(context).a();
                }
            }
        }
    }

    @Override // g3.s
    public void a(n nVar, e3.h hVar) {
        this.c.a(nVar.f().f(nVar.c().c()), b(nVar), hVar);
    }

    public l0 e() {
        return this.d;
    }

    public e3.g g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }

    @Inject
    t(r3.a aVar, r3.a aVar2, n3.e eVar, l0 l0Var, p0 p0Var) {
        this.a = aVar;
        this.b = aVar2;
        this.c = eVar;
        this.d = l0Var;
        p0Var.c();
    }

    private i b(n nVar) {
        return i.a().i(this.a.a()).k(this.b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }
}
