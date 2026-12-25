package z3;

import a4.j0;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z extends t4.d implements y3.f.a, y3.f.b {
    private static final y3.a.a h = s4.e.c;
    private final Context a;
    private final Handler b;
    private final y3.a.a c;
    private final Set d;
    private final a4.d e;
    private s4.f f;
    private y g;

    public z(Context context, Handler handler, a4.d dVar) {
        y3.a.a aVar = h;
        this.a = context;
        this.b = handler;
        this.e = (a4.d) a4.n.j(dVar, "ClientSettings must not be null");
        this.d = dVar.e();
        this.c = aVar;
    }

    public final void G(t4.l lVar) {
        this.b.post(new x(this, lVar));
    }

    public final void b(int i) {
        this.f.h();
    }

    public final void g(x3.b bVar) {
        this.g.a(bVar);
    }

    public final void i(Bundle bundle) {
        this.f.o(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [s4.f, y3.a$f] */
    public final void j0(y yVar) {
        s4.f fVar = this.f;
        if (fVar != null) {
            fVar.h();
        }
        this.e.i(Integer.valueOf(System.identityHashCode(this)));
        y3.a.a aVar = this.c;
        Context context = this.a;
        Looper looper = this.b.getLooper();
        a4.d dVar = this.e;
        this.f = aVar.a(context, looper, dVar, dVar.f(), this, this);
        this.g = yVar;
        Set set = this.d;
        if (set == null || set.isEmpty()) {
            this.b.post(new w(this));
        } else {
            this.f.p();
        }
    }

    public final void k0() {
        s4.f fVar = this.f;
        if (fVar != null) {
            fVar.h();
        }
    }

    static /* bridge */ /* synthetic */ void i0(z zVar, t4.l lVar) {
        x3.b bVarF = lVar.f();
        if (bVarF.l()) {
            j0 j0Var = (j0) a4.n.i(lVar.h());
            x3.b bVarF2 = j0Var.f();
            if (!bVarF2.l()) {
                String strValueOf = String.valueOf(bVarF2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zVar.g.a(bVarF2);
                zVar.f.h();
                return;
            }
            zVar.g.b(j0Var.h(), zVar.d);
        } else {
            zVar.g.a(bVarF);
        }
        zVar.f.h();
    }
}
