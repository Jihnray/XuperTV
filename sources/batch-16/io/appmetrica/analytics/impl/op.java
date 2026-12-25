package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class op implements Runnable {
    public final /* synthetic */ L0 a;
    public final /* synthetic */ PluginErrorDetails b;
    public final /* synthetic */ String c;

    public /* synthetic */ op(L0 l0, PluginErrorDetails pluginErrorDetails, String str) {
        this.a = l0;
        this.b = pluginErrorDetails;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L0.a(this.a, this.b, this.c);
    }
}
