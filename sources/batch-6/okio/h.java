package okio;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h implements s {
    private final s delegate;

    @Override // okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final s delegate() {
        return this.delegate;
    }

    @Override // okio.s
    public long read(c cVar, long j) {
        return this.delegate.read(cVar, j);
    }

    @Override // okio.s
    public t timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }

    public h(s sVar) {
        if (sVar != null) {
            this.delegate = sVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
