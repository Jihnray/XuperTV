package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Hh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ List b;
    public final /* synthetic */ hi c;

    public Hh(hi hiVar, String str, List list) {
        this.c = hiVar;
        this.a = str;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.c;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportEvent(this.a, CollectionUtils.getMapFromList(this.b));
    }
}
