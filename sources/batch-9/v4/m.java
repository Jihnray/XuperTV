package v4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m<T> implements n<T> {
    private final CountDownLatch a = new CountDownLatch(1);

    @Override // v4.c
    public final void a() {
        this.a.countDown();
    }

    public final void b() throws InterruptedException {
        this.a.await();
    }

    public final boolean c(long j, TimeUnit timeUnit) {
        return this.a.await(j, timeUnit);
    }

    public final void onSuccess(T t) {
        this.a.countDown();
    }

    @Override // v4.e
    public final void r0(Exception exc) {
        this.a.countDown();
    }

    /* synthetic */ m(l lVar) {
    }
}
