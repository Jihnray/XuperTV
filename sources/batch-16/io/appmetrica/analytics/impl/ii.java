package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ii implements Sa {
    public final Qe a = new Qe();

    public final void a(Rn rn) {
    }

    public final void clearAppEnvironment() {
    }

    public final void pauseSession() {
    }

    public final void putAppEnvironmentValue(String str, String str2) {
    }

    public final void reportAdRevenue(AdRevenue adRevenue) {
    }

    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
    }

    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
    }

    public final void reportError(String str, String str2) {
    }

    public void reportEvent(ModuleEvent moduleEvent) {
    }

    public final void reportRevenue(Revenue revenue) {
    }

    public final void reportUnhandledException(Throwable th) {
    }

    public final void reportUserProfile(UserProfile userProfile) {
    }

    public final void resumeSession() {
    }

    public final void sendEventsBuffer() {
    }

    public final void setDataSendingEnabled(boolean z) {
    }

    public final void setSessionExtra(String str, byte[] bArr) {
    }

    public final void setUserProfileID(String str) {
    }

    public final void a(V v) {
    }

    public final IPluginReporter getPluginExtension() {
        return this.a;
    }

    public void reportAdRevenue(AdRevenue adRevenue, boolean z) {
    }

    public final void reportError(String str, String str2, Throwable th) {
    }

    public final void reportEvent(String str) {
    }

    public final void reportError(String str, Throwable th) {
    }

    public final void reportEvent(String str, String str2) {
    }

    public final void reportEvent(String str, Map<String, Object> map) {
    }
}
