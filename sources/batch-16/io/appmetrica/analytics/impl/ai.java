package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ai implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ hi b;

    public ai(hi hiVar, List list) {
        this.b = hiVar;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}
