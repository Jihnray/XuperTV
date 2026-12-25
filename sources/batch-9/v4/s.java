package v4;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s<TResult, TContinuationResult> implements f<TContinuationResult>, e, c, d0 {
    private final Executor a;
    private final a b;
    private final h0 c;

    public s(Executor executor, a aVar, h0 h0Var) {
        this.a = executor;
        this.b = aVar;
        this.c = h0Var;
    }

    @Override // v4.c
    public final void a() {
        this.c.t();
    }

    @Override // v4.d0
    public final void b(Task task) {
        this.a.execute(new r(this, task));
    }

    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.s(tcontinuationresult);
    }

    @Override // v4.e
    public final void r0(Exception exc) {
        this.c.r(exc);
    }
}
