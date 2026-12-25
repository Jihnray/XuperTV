package ne;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m0<T> extends kotlinx.coroutines.scheduling.h {
    public int c;

    public void a(Object obj, Throwable th) {
    }

    public abstract wd.d<T> b();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T d(Object obj) {
        return obj;
    }

    public abstract Object h();

    public Throwable c(Object obj) {
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            return rVar.a;
        }
        return null;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            td.a.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.k.c(th);
        b0.a(b().getContext(), new f0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        kotlinx.coroutines.scheduling.i iVar = this.b;
        try {
            kotlinx.coroutines.internal.d dVar = (kotlinx.coroutines.internal.d) b();
            wd.d<T> dVar2 = dVar.e;
            Object obj = dVar.f214g;
            wd.g context = dVar2.getContext();
            Object objC = kotlinx.coroutines.internal.a0.c(context, obj);
            v1 v1VarF = objC != kotlinx.coroutines.internal.a0.a ? x.f(dVar2, context, objC) : null;
            try {
                wd.g context2 = dVar2.getContext();
                Object objH = h();
                Throwable thC = c(objH);
                d1 d1Var = (thC == null && n0.b(this.c)) ? (d1) context2.a(d1.b0) : null;
                if (d1Var != null && !d1Var.b()) {
                    CancellationException cancellationExceptionC = d1Var.C();
                    a(objH, cancellationExceptionC);
                    td.m.a aVar = td.m.a;
                    dVar2.f(td.m.a(td.n.a(cancellationExceptionC)));
                } else if (thC != null) {
                    td.m.a aVar2 = td.m.a;
                    dVar2.f(td.m.a(td.n.a(thC)));
                } else {
                    td.m.a aVar3 = td.m.a;
                    dVar2.f(td.m.a(d(objH)));
                }
                td.t tVar = td.t.a;
                if (v1VarF == null || v1VarF.A0()) {
                    kotlinx.coroutines.internal.a0.a(context, objC);
                }
                try {
                    iVar.a();
                    objA2 = td.m.a(td.t.a);
                } catch (Throwable th) {
                    td.m.a aVar4 = td.m.a;
                    objA2 = td.m.a(td.n.a(th));
                }
                g(null, td.m.b(objA2));
            } catch (Throwable th2) {
                if (v1VarF == null || v1VarF.A0()) {
                    kotlinx.coroutines.internal.a0.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                td.m.a aVar5 = td.m.a;
                iVar.a();
                objA = td.m.a(td.t.a);
            } catch (Throwable th4) {
                td.m.a aVar6 = td.m.a;
                objA = td.m.a(td.n.a(th4));
            }
            g(th3, td.m.b(objA));
        }
    }

    public m0(int i8) {
        this.c = i8;
    }
}
