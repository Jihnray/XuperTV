package io.appmetrica.analytics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.impl.K0;
import io.appmetrica.analytics.impl.u1;
import io.appmetrica.analytics.impl.v1;
import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AppMetrica {
    public static int getLibraryApiLevel() {
        return 116;
    }

    public static String getLibraryVersion() {
        return "7.14.0";
    }

    public static void reportAppOpen(Activity activity) {
        v1.a.b(activity);
    }

    public static void reportError(String str, String str2) {
        v1.a.a(str, str2, null);
    }

    public static void reportEvent(String str) {
        v1.a.b(str);
    }

    public static void activate(Context context, AppMetricaConfig appMetricaConfig) {
        v1.a.a(context, appMetricaConfig);
    }

    public static void activateReporter(Context context, ReporterConfig reporterConfig) {
        v1.a.a(context, reporterConfig);
    }

    public static void clearAppEnvironment() {
        v1.a.a();
    }

    public static void enableActivityAutoTracking(Application application) {
        v1.a.a(application);
    }

    public static String getDeviceId(Context context) {
        return v1.a.b();
    }

    public static AppMetricaPlugins getPluginExtension() {
        return K0.a;
    }

    public static IReporter getReporter(Context context, String str) {
        return v1.a.a(context, str);
    }

    public static String getUuid(Context context) {
        return v1.a.a(context).id;
    }

    public static void initWebViewReporting(WebView webView) {
        v1.a.a(webView);
    }

    public static void pauseSession(Activity activity) {
        v1.a.a(activity);
    }

    public static void putAppEnvironmentValue(String str, String str2) {
        v1.a.a(str, str2);
    }

    public static void putErrorEnvironmentValue(String str, String str2) {
        v1.a.b(str, str2);
    }

    public static void registerAnrListener(AnrListener anrListener) {
        v1.a.a(anrListener);
    }

    public static void reportAdRevenue(AdRevenue adRevenue) {
        v1.a.a(adRevenue);
    }

    public static void reportAnr(Map<Thread, StackTraceElement[]> map) {
        v1.a.a(map);
    }

    public static void reportECommerce(ECommerceEvent eCommerceEvent) {
        v1.a.a(eCommerceEvent);
    }

    public static void reportExternalAdRevenue(Object... objArr) {
        v1.a.b(objArr);
    }

    public static void reportExternalAttribution(ExternalAttribution externalAttribution) {
        v1.a.a(externalAttribution);
    }

    public static void reportReferralUrl(String str) {
        v1.a.d(str);
    }

    public static void reportRevenue(Revenue revenue) {
        v1.a.a(revenue);
    }

    public static void reportUnhandledException(Throwable th) {
        v1.a.a(th);
    }

    public static void reportUserProfile(UserProfile userProfile) {
        v1.a.a(userProfile);
    }

    public static void requestDeferredDeeplink(DeferredDeeplinkListener deferredDeeplinkListener) {
        v1.a.a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        v1.a.a(deferredDeeplinkParametersListener);
    }

    public static void requestStartupParams(Context context, StartupParamsCallback startupParamsCallback, List<String> list) {
        u1 u1Var = v1.a;
        if (list.isEmpty()) {
            list = Arrays.asList("appmetrica_uuid", "appmetrica_device_id", "appmetrica_device_id_hash");
        }
        u1Var.a(context, startupParamsCallback, list);
    }

    public static void resumeSession(Activity activity) {
        v1.a.c(activity);
    }

    public static void sendEventsBuffer() {
        v1.a.f();
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        v1.a.a(z);
    }

    public static void setDataSendingEnabled(boolean z) {
        v1.a.b(z);
    }

    public static void setLocation(Location location) {
        v1.a.a(location);
    }

    public static void setLocationTracking(boolean z) {
        v1.a.c(z);
    }

    public static void setUserProfileID(String str) {
        v1.a.e(str);
    }

    public static void reportAppOpen(Intent intent) {
        v1.a.a(intent);
    }

    public static void reportError(String str, String str2, Throwable th) {
        v1.a.a(str, str2, th);
    }

    public static void reportEvent(String str, String str2) {
        v1.a.c(str, str2);
    }

    public static void reportAppOpen(String str) {
        v1.a.a(str);
    }

    public static void reportError(String str, Throwable th) {
        v1.a.a(str, th);
    }

    public static void reportEvent(String str, Map<String, Object> map) {
        v1.a.a(str, map);
    }
}
