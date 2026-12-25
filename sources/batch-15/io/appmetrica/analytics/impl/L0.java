package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class L0 {
    public final IHandlerExecutor a = c4.l().g().a();
    public final z0 b;
    public final Re c;
    public final Ue d;

    public final void a(PluginErrorDetails pluginErrorDetails) {
        Re re = this.c;
        re.a.a(null);
        re.b.a(pluginErrorDetails);
        Ue ue = this.d;
        kotlin.jvm.internal.k.c(pluginErrorDetails);
        ue.getClass();
        this.a.execute(new pp(this, pluginErrorDetails));
    }

    public L0() {
        z0 z0Var = new z0();
        this.b = z0Var;
        this.c = new Re(z0Var);
        this.d = new Ue();
    }

    public final void a(PluginErrorDetails pluginErrorDetails, String str) {
        Re re = this.c;
        re.a.a(null);
        re.b.a(pluginErrorDetails);
        if (re.d.a((Collection) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).a) {
            Ue ue = this.d;
            kotlin.jvm.internal.k.c(pluginErrorDetails);
            ue.getClass();
            this.a.execute(new op(this, pluginErrorDetails, str));
        }
    }

    public final void a(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        Re re = this.c;
        re.a.a(null);
        re.c.a(str);
        Ue ue = this.d;
        kotlin.jvm.internal.k.c(str);
        ue.getClass();
        this.a.execute(new np(this, str, str2, pluginErrorDetails));
    }

    public static final void a(L0 l0, PluginErrorDetails pluginErrorDetails, String str) {
        l0.b.getClass();
        y0 y0Var = y0.e;
        kotlin.jvm.internal.k.c(y0Var);
        kc kcVarI = y0Var.f().i();
        kotlin.jvm.internal.k.c(kcVarI);
        kcVarI.a.getPluginExtension().reportError(pluginErrorDetails, str);
    }

    public static final void a(L0 l0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        l0.b.getClass();
        y0 y0Var = y0.e;
        kotlin.jvm.internal.k.c(y0Var);
        kc kcVarI = y0Var.f().i();
        kotlin.jvm.internal.k.c(kcVarI);
        kcVarI.a.getPluginExtension().reportError(str, str2, pluginErrorDetails);
    }

    public static final void a(L0 l0, PluginErrorDetails pluginErrorDetails) {
        l0.b.getClass();
        y0 y0Var = y0.e;
        kotlin.jvm.internal.k.c(y0Var);
        kc kcVarI = y0Var.f().i();
        kotlin.jvm.internal.k.c(kcVarI);
        kcVarI.a.getPluginExtension().reportUnhandledException(pluginErrorDetails);
    }
}
