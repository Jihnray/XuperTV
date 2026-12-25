package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class np implements Runnable {
    public final /* synthetic */ L0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PluginErrorDetails d;

    public /* synthetic */ np(L0 l0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.a = l0;
        this.b = str;
        this.c = str2;
        this.d = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L0.a(this.a, this.b, this.c, this.d);
    }
}
