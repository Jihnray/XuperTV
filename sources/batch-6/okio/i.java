package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends t {
    private t a;

    @Override // okio.t
    public long deadlineNanoTime() {
        return this.a.deadlineNanoTime();
    }

    public final t a() {
        return this.a;
    }

    public final i b(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = tVar;
        return this;
    }

    @Override // okio.t
    public t clearDeadline() {
        return this.a.clearDeadline();
    }

    @Override // okio.t
    public t clearTimeout() {
        return this.a.clearTimeout();
    }

    @Override // okio.t
    public t deadlineNanoTime(long j) {
        return this.a.deadlineNanoTime(j);
    }

    @Override // okio.t
    public boolean hasDeadline() {
        return this.a.hasDeadline();
    }

    @Override // okio.t
    public void throwIfReached() throws InterruptedIOException {
        this.a.throwIfReached();
    }

    @Override // okio.t
    public t timeout(long j, TimeUnit timeUnit) {
        return this.a.timeout(j, timeUnit);
    }

    @Override // okio.t
    public long timeoutNanos() {
        return this.a.timeoutNanos();
    }

    public i(t tVar) {
        if (tVar != null) {
            this.a = tVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
