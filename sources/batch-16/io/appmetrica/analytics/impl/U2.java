package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class U2 implements IBinaryDataHelper {
    public final IBinaryDataHelper a;

    public final byte[] get(String str) {
        return this.a.get(str);
    }

    public final void insert(String str, byte[] bArr) {
        this.a.insert(str, bArr);
    }

    public final void remove(String str) {
        this.a.remove(str);
    }

    public U2(IBinaryDataHelper iBinaryDataHelper) {
        this.a = iBinaryDataHelper;
    }
}
