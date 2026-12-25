package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Pe implements IPluginReporter {
    public final Se a = new Se();
    public final Te b = new Te();
    public final IHandlerExecutor c = c4.l().g().a();
    public final Provider d;

    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        Se se = this.a;
        se.a.a(pluginErrorDetails);
        if (se.c.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).a) {
            this.b.getClass();
            this.c.execute(new Ne(this, pluginErrorDetails, str));
        }
    }

    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        this.a.a.a(pluginErrorDetails);
        this.b.getClass();
        this.c.execute(new Me(this, pluginErrorDetails));
    }

    public Pe(Provider<Sa> provider) {
        this.d = provider;
    }

    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.a.b.a(str);
        this.b.getClass();
        this.c.execute(new Oe(this, str, str2, pluginErrorDetails));
    }
}
