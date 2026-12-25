package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Wh implements Runnable {
    public final /* synthetic */ ModuleEvent a;
    public final /* synthetic */ hi b;

    public Wh(hi hiVar, ModuleEvent moduleEvent) {
        this.b = hiVar;
        this.a = moduleEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportEvent(this.a);
    }
}
