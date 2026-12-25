package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m1 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ C0147u1 b;

    public m1(C0147u1 c0147u1, List list) {
        this.b = c0147u1;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}
