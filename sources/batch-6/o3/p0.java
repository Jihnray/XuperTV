package o3;

import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p0 {
    private final Executor a;
    private final p3.d b;
    private final r0 c;
    private final q3.b d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        Iterator<g3.o> it = this.b.y().iterator();
        while (it.hasNext()) {
            this.c.a(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.d.d(new q3.b.a() { // from class: o3.o0
            @Override // q3.b.a
            public final Object execute() {
                return this.a.d();
            }
        });
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: o3.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    @Inject
    p0(Executor executor, p3.d dVar, r0 r0Var, q3.b bVar) {
        this.a = executor;
        this.b = dVar;
        this.c = r0Var;
        this.d = bVar;
    }
}
