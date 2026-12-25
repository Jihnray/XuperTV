package re;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a implements Runnable, l {
    private final k a = new k();
    private final c b;

    @Override // java.lang.Runnable
    public void run() {
        j jVarB = this.a.b();
        if (jVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.b.h(jVarB);
    }

    a(c cVar) {
        this.b = cVar;
    }

    @Override // re.l
    public void a(q qVar, Object obj) {
        this.a.a(j.a(qVar, obj));
        this.b.e().execute(this);
    }
}
