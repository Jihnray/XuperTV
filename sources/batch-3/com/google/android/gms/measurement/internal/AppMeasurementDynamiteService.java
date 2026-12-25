package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.g1 {
    q4 a = null;
    private final Map b = new l.a();

    @EnsuresNonNull({"scion"})
    private final void g() {
        if (this.a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void initialize(h4.a aVar, com.google.android.gms.internal.measurement.q1 q1Var, long j) {
        q4 q4Var = this.a;
        if (q4Var == null) {
            this.a = q4.H((Context) a4.n.i((Context) h4.b.i(aVar)), q1Var, Long.valueOf(j));
        } else {
            q4Var.b().w().a("Attempting to initialize multiple times");
        }
    }

    private final void i(com.google.android.gms.internal.measurement.k1 k1Var, String str) {
        g();
        this.a.N().J(k1Var, str);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void beginAdUnitExposure(String str, long j) {
        g();
        this.a.y().l(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        g();
        this.a.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void clearMeasurementEnabled(long j) {
        g();
        this.a.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void endAdUnitExposure(String str, long j) {
        g();
        this.a.y().m(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void generateEventId(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        long jR0 = this.a.N().r0();
        g();
        this.a.N().I(k1Var, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getAppInstanceId(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        this.a.a().z(new m6(this, k1Var));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        i(k1Var, this.a.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        this.a.a().z(new p9(this, k1Var, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        i(k1Var, this.a.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        i(k1Var, this.a.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getGmpAppId(com.google.android.gms.internal.measurement.k1 k1Var) {
        String strB;
        g();
        p6 p6VarI = this.a.I();
        if (p6VarI.a.O() != null) {
            strB = p6VarI.a.O();
        } else {
            try {
                strB = r4.x.b(p6VarI.a.f(), "google_app_id", p6VarI.a.R());
            } catch (IllegalStateException e) {
                p6VarI.a.b().r().b("getGoogleAppId failed with exception", e);
                strB = null;
            }
        }
        i(k1Var, strB);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        this.a.I().Q(str);
        g();
        this.a.N().H(k1Var, 25);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getTestFlag(com.google.android.gms.internal.measurement.k1 k1Var, int i) {
        g();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        this.a.N().D(k1Var, this.a.I().R().booleanValue());
                        return;
                    }
                    this.a.N().H(k1Var, this.a.I().T().intValue());
                    return;
                }
                o9 o9VarN = this.a.N();
                double dDoubleValue = this.a.I().S().doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", dDoubleValue);
                try {
                    k1Var.a(bundle);
                    return;
                } catch (RemoteException e) {
                    o9VarN.a.b().w().b("Error returning double value to wrapper", e);
                    return;
                }
            }
            this.a.N().I(k1Var, this.a.I().U().longValue());
            return;
        }
        this.a.N().J(k1Var, this.a.I().Y());
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void getUserProperties(String str, String str2, boolean z, com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        this.a.a().z(new i8(this, k1Var, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void initForTests(Map map) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.k1 k1Var) {
        g();
        this.a.a().z(new q9(this, k1Var));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        g();
        this.a.I().s(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.k1 k1Var, long j) {
        Bundle bundle2;
        g();
        a4.n.e(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        this.a.a().z(new i7(this, k1Var, new v(str2, new t(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void logHealthData(int i, String str, h4.a aVar, h4.a aVar2, h4.a aVar3) {
        Object objI;
        Object objI2;
        g();
        Object objI3 = null;
        if (aVar == null) {
            objI = null;
        } else {
            objI = h4.b.i(aVar);
        }
        if (aVar2 == null) {
            objI2 = null;
        } else {
            objI2 = h4.b.i(aVar2);
        }
        if (aVar3 != null) {
            objI3 = h4.b.i(aVar3);
        }
        this.a.b().F(i, true, false, str, objI, objI2, objI3);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityCreated(h4.a aVar, Bundle bundle, long j) {
        g();
        o6 o6Var = this.a.I().c;
        if (o6Var != null) {
            this.a.I().p();
            o6Var.onActivityCreated((Activity) h4.b.i(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityDestroyed(h4.a aVar, long j) {
        g();
        o6 o6Var = this.a.I().c;
        if (o6Var != null) {
            this.a.I().p();
            o6Var.onActivityDestroyed((Activity) h4.b.i(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityPaused(h4.a aVar, long j) {
        g();
        o6 o6Var = this.a.I().c;
        if (o6Var != null) {
            this.a.I().p();
            o6Var.onActivityPaused((Activity) h4.b.i(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityResumed(h4.a aVar, long j) {
        g();
        o6 o6Var = this.a.I().c;
        if (o6Var != null) {
            this.a.I().p();
            o6Var.onActivityResumed((Activity) h4.b.i(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivitySaveInstanceState(h4.a aVar, com.google.android.gms.internal.measurement.k1 k1Var, long j) {
        g();
        o6 o6Var = this.a.I().c;
        Bundle bundle = new Bundle();
        if (o6Var != null) {
            this.a.I().p();
            o6Var.onActivitySaveInstanceState((Activity) h4.b.i(aVar), bundle);
        }
        try {
            k1Var.a(bundle);
        } catch (RemoteException e) {
            this.a.b().w().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityStarted(h4.a aVar, long j) {
        g();
        if (this.a.I().c != null) {
            this.a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void onActivityStopped(h4.a aVar, long j) {
        g();
        if (this.a.I().c != null) {
            this.a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.k1 k1Var, long j) {
        g();
        k1Var.a(null);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.n1 n1Var) {
        r4.u s9Var;
        g();
        synchronized (this.b) {
            s9Var = (r4.u) this.b.get(Integer.valueOf(n1Var.e()));
            if (s9Var == null) {
                s9Var = new s9(this, n1Var);
                this.b.put(Integer.valueOf(n1Var.e()), s9Var);
            }
        }
        this.a.I().x(s9Var);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void resetAnalyticsData(long j) {
        g();
        this.a.I().y(j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setConditionalUserProperty(Bundle bundle, long j) {
        g();
        if (bundle == null) {
            this.a.b().r().a("Conditional user property must not be null");
        } else {
            this.a.I().E(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setConsent(Bundle bundle, long j) {
        g();
        p6 p6VarI = this.a.I();
        p6VarI.a.a().A(new p5(p6VarI, bundle, j));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setConsentThirdParty(Bundle bundle, long j) {
        g();
        this.a.I().F(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setCurrentScreen(h4.a aVar, String str, String str2, long j) {
        g();
        this.a.K().D((Activity) h4.b.i(aVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setDataCollectionEnabled(boolean z) {
        g();
        p6 p6VarI = this.a.I();
        p6VarI.i();
        p6VarI.a.a().z(new l6(p6VarI, z));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setDefaultEventParameters(Bundle bundle) {
        Bundle bundle2;
        g();
        p6 p6VarI = this.a.I();
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle(bundle);
        }
        p6VarI.a.a().z(new q5(p6VarI, bundle2));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setEventInterceptor(com.google.android.gms.internal.measurement.n1 n1Var) {
        g();
        r9 r9Var = new r9(this, n1Var);
        if (this.a.a().C()) {
            this.a.I().H(r9Var);
        } else {
            this.a.a().z(new h9(this, r9Var));
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.p1 p1Var) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setMeasurementEnabled(boolean z, long j) {
        g();
        this.a.I().I(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setMinimumSessionDuration(long j) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setSessionTimeoutDuration(long j) {
        g();
        p6 p6VarI = this.a.I();
        p6VarI.a.a().z(new u5(p6VarI, j));
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setUserId(String str, long j) {
        g();
        p6 p6VarI = this.a.I();
        if (str != null && TextUtils.isEmpty(str)) {
            p6VarI.a.b().w().a("User ID must be non-empty or null");
        } else {
            p6VarI.a.a().z(new r5(p6VarI, str));
            p6VarI.L(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void setUserProperty(String str, String str2, h4.a aVar, boolean z, long j) {
        g();
        this.a.I().L(str, str2, h4.b.i(aVar), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.n1 n1Var) {
        r4.u s9Var;
        g();
        synchronized (this.b) {
            s9Var = (r4.u) this.b.remove(Integer.valueOf(n1Var.e()));
        }
        if (s9Var == null) {
            s9Var = new s9(this, n1Var);
        }
        this.a.I().N(s9Var);
    }
}
