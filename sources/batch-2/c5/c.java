package c5;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements b, a {
    private final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f376c;
    private CountDownLatch e;
    private final Object d = new Object();
    private boolean f = false;

    public void a(String str, Bundle bundle) {
        synchronized (this.d) {
            b5.f.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
            this.e = new CountDownLatch(1);
            this.f = false;
            this.a.a(str, bundle);
            b5.f.f().i("Awaiting app exception callback from Analytics...");
            try {
                if (this.e.await(this.f375b, this.f376c)) {
                    this.f = true;
                    b5.f.f().i("App exception callback received from Analytics listener.");
                } else {
                    b5.f.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            } catch (InterruptedException unused) {
                b5.f.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
            }
            this.e = null;
        }
    }

    @Override // c5.b
    public void h(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public c(e eVar, int i, TimeUnit timeUnit) {
        this.a = eVar;
        this.f375b = i;
        this.f376c = timeUnit;
    }
}
