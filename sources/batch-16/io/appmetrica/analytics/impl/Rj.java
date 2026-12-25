package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Rj implements Sa, IPluginReporter {
    public final ArrayList a = new ArrayList();
    public volatile hi b;

    public final void a(Rn rn) {
        a(new Aj(rn));
    }

    public final IPluginReporter getPluginExtension() {
        return this;
    }

    public final void reportAdRevenue(AdRevenue adRevenue) {
        a(new Bj(adRevenue));
    }

    public final void reportError(String str, Throwable th) {
        a(new C0078qj(str, th));
    }

    public final void reportEvent(String str) {
        a(new Oj(str));
    }

    public final void reportUnhandledException(Throwable th) {
        a(new C0119sj(th));
    }

    public final void a(V v) {
        a(new Kj(v));
    }

    public final void clearAppEnvironment() {
        a(new Mj());
    }

    public final void pauseSession() {
        a(new C0164uj());
    }

    public final void putAppEnvironmentValue(String str, String str2) {
        a(new Lj(str, str2));
    }

    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        a(new Ij(adRevenue, z));
    }

    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        a(new Jj(map));
    }

    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        a(new C0257yj(eCommerceEvent));
    }

    public final void reportError(String str, String str2) {
        a(new C0101rj(str, str2, null));
    }

    public final void reportEvent(String str, String str2) {
        a(new Pj(str, str2));
    }

    public final void reportRevenue(Revenue revenue) {
        a(new C0235xj(revenue));
    }

    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        a(new Cj(pluginErrorDetails));
    }

    public final void reportUserProfile(UserProfile userProfile) {
        a(new C0211wj(userProfile));
    }

    public final void resumeSession() {
        a(new C0140tj());
    }

    public final void sendEventsBuffer() {
        a(new Nj());
    }

    public final void setDataSendingEnabled(boolean z) {
        a(new C0280zj(z));
    }

    public final void setSessionExtra(String str, byte[] bArr) {
        a(new Hj(str, bArr));
    }

    public final void setUserProfileID(String str) {
        a(new C0187vj(str));
    }

    public final void a(Uj uj) {
        a(new Fj(uj));
    }

    public final void reportError(String str, String str2, Throwable th) {
        a(new C0101rj(str, str2, th));
    }

    public final void reportEvent(String str, Map<String, Object> map) {
        a(new Qj(str, map));
    }

    public final synchronized void a(Ra ra) {
        if (this.b == null) {
            this.a.add(ra);
        } else {
            ra.a(this.b);
        }
    }

    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        a(new Dj(pluginErrorDetails, str));
    }

    public final void reportEvent(ModuleEvent moduleEvent) {
        a(new Gj(moduleEvent));
    }

    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        a(new Ej(str, str2, pluginErrorDetails));
    }
}
