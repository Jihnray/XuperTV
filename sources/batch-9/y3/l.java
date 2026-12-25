package y3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l extends UnsupportedOperationException {
    private final x3.d a;

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }

    public l(x3.d dVar) {
        this.a = dVar;
    }
}
