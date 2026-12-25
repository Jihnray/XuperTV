package io.appmetrica.analytics.coreutils.internal.cache;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements Runnable {
    public final /* synthetic */ LocationDataCacheUpdateScheduler a;

    public b(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.a = locationDataCacheUpdateScheduler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.c.shouldUpdate()) {
            this.a.d.a.b.updateLastKnown();
        }
    }
}
