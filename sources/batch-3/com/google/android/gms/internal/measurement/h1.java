package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface h1 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(k1 k1Var);

    void getAppInstanceId(k1 k1Var);

    void getCachedAppInstanceId(k1 k1Var);

    void getConditionalUserProperties(String str, String str2, k1 k1Var);

    void getCurrentScreenClass(k1 k1Var);

    void getCurrentScreenName(k1 k1Var);

    void getGmpAppId(k1 k1Var);

    void getMaxUserProperties(String str, k1 k1Var);

    void getTestFlag(k1 k1Var, int i);

    void getUserProperties(String str, String str2, boolean z, k1 k1Var);

    void initForTests(Map map);

    void initialize(h4.a aVar, q1 q1Var, long j);

    void isDataCollectionEnabled(k1 k1Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, k1 k1Var, long j);

    void logHealthData(int i, String str, h4.a aVar, h4.a aVar2, h4.a aVar3);

    void onActivityCreated(h4.a aVar, Bundle bundle, long j);

    void onActivityDestroyed(h4.a aVar, long j);

    void onActivityPaused(h4.a aVar, long j);

    void onActivityResumed(h4.a aVar, long j);

    void onActivitySaveInstanceState(h4.a aVar, k1 k1Var, long j);

    void onActivityStarted(h4.a aVar, long j);

    void onActivityStopped(h4.a aVar, long j);

    void performAction(Bundle bundle, k1 k1Var, long j);

    void registerOnMeasurementEventListener(n1 n1Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(h4.a aVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(n1 n1Var);

    void setInstanceIdProvider(p1 p1Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, h4.a aVar, boolean z, long j);

    void unregisterOnMeasurementEventListener(n1 n1Var);
}
