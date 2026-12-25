package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0248y9 {
    public final ReentrantLock a;
    public final Z9 b;

    public C0248y9(Context context, String str) {
        this(new ReentrantLock(), new Z9(context, str));
    }

    public C0248y9(ReentrantLock reentrantLock, Z9 z9) {
        this.a = reentrantLock;
        this.b = z9;
    }

    public final void a() {
        this.a.lock();
        this.b.a();
    }

    public final void b() {
        this.b.b();
        this.a.unlock();
    }

    public final void c() {
        Z9 z9 = this.b;
        synchronized (z9) {
            z9.b();
            z9.a.delete();
        }
        this.a.unlock();
    }
}
