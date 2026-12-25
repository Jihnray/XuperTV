package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import java.util.Collection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0168un implements TempCacheStorage {
    public final TempCacheStorage a;

    public final TempCacheStorage.Entry get(String str) {
        return this.a.get(str);
    }

    public final Collection<TempCacheStorage.Entry> get(String str, int i) {
        return this.a.get(str, i);
    }

    public final long put(String str, long j, byte[] bArr) {
        return this.a.put(str, j, bArr);
    }

    public final void remove(long j) {
        this.a.remove(j);
    }

    public final void removeOlderThan(String str, long j) {
        this.a.removeOlderThan(str, j);
    }

    public C0168un(Context context, Tm tm, TempCacheStorage tempCacheStorage) {
        this.a = tempCacheStorage;
    }
}
