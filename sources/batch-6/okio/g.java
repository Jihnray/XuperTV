package okio;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g implements r {
    private final r delegate;

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final r delegate() {
        return this.delegate;
    }

    @Override // okio.r, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // okio.r
    public t timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }

    @Override // okio.r
    public void write(c cVar, long j) {
        this.delegate.write(cVar, j);
    }

    public g(r rVar) {
        if (rVar != null) {
            this.delegate = rVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
