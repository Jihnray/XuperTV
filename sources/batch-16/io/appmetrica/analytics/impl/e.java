package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final long g = TimeUnit.SECONDS.toMillis(1L);
    public static final String h = "WatchDog-" + Ad.a.incrementAndGet();
    public final CopyOnWriteArrayList a;
    public final AtomicInteger b;
    public final Handler c;
    public d d;
    public final AtomicBoolean e;
    public final Runnable f;

    public final /* synthetic */ void a() {
        this.e.set(true);
    }

    public final synchronized void b() {
        d dVar = this.d;
        if (dVar != null) {
            dVar.a.set(false);
            this.d = null;
            PublicLogger.getAnonymousInstance().info("Stop ANR monitoring", new Object[0]);
        }
    }

    public final synchronized void a(int i) {
        AtomicInteger atomicInteger = this.b;
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = 5;
        if (numValueOf != null && numValueOf.intValue() >= 5) {
            iIntValue = numValueOf.intValue();
        }
        atomicInteger.set(iIntValue);
        if (this.d == null) {
            d dVar = new d(this);
            this.d = dVar;
            try {
                dVar.setName(h);
            } catch (SecurityException unused) {
            }
            this.d.start();
            PublicLogger.getAnonymousInstance().info("Start ANR monitoring with timeout: %s seconds", Integer.valueOf(i));
        }
    }

    public e(Eb eb) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        this.b = new AtomicInteger();
        this.c = new Handler(Looper.getMainLooper());
        this.e = new AtomicBoolean();
        this.f = new Runnable() { // from class: io.appmetrica.analytics.impl.iq
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        };
        copyOnWriteArrayList.add(eb);
    }
}
