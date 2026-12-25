package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a1 extends h {
    private final ee.l<Throwable, td.t> a;

    @Override // ne.i
    public void b(Throwable th) {
        this.a.invoke(th);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Throwable) obj);
        return td.t.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + g0.a(this.a) + '@' + g0.b(this) + ']';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a1(ee.l<? super Throwable, td.t> lVar) {
        this.a = lVar;
    }
}
