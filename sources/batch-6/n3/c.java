package n3;

import g3.o;
import g3.t;
import h3.m;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import o3.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements e {
    private static final Logger f = Logger.getLogger(t.class.getName());
    private final r0 a;
    private final Executor b;
    private final h3.e c;
    private final p3.d d;
    private final q3.b e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(o oVar, g3.i iVar) {
        this.d.v(oVar, iVar);
        this.a.a(oVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final o oVar, e3.h hVar, g3.i iVar) {
        try {
            m mVar = this.c.get(oVar.b());
            if (mVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f.warning(str);
                hVar.a(new IllegalArgumentException(str));
            } else {
                final g3.i iVarB = mVar.b(iVar);
                this.e.d(new q3.b.a() { // from class: n3.b
                    @Override // q3.b.a
                    public final Object execute() {
                        return this.a.d(oVar, iVarB);
                    }
                });
                hVar.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            hVar.a(e);
        }
    }

    @Override // n3.e
    public void a(final o oVar, final g3.i iVar, final e3.h hVar) {
        this.b.execute(new Runnable() { // from class: n3.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(oVar, hVar, iVar);
            }
        });
    }

    @Inject
    public c(Executor executor, h3.e eVar, r0 r0Var, p3.d dVar, q3.b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = r0Var;
        this.d = dVar;
        this.e = bVar;
    }
}
