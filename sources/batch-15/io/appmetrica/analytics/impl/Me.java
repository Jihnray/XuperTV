package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Me implements Runnable {
    public final /* synthetic */ PluginErrorDetails a;
    public final /* synthetic */ Pe b;

    public Me(Pe pe, PluginErrorDetails pluginErrorDetails) {
        this.b = pe;
        this.a = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Sa) this.b.d.get()).getPluginExtension().reportUnhandledException(this.a);
    }
}
