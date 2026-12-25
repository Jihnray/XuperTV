package com.google.firebase.analytics;

import a4.n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.z2;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import r4.w;
import v4.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FirebaseAnalytics {
    private static volatile FirebaseAnalytics b;
    private final z2 a;

    @Keep
    public static w getScionFrontendApiImplementation(Context context, Bundle bundle) {
        z2 z2VarT = z2.t(context, null, null, null, bundle);
        if (z2VarT == null) {
            return null;
        }
        return new a(z2VarT);
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (b == null) {
                    b = new FirebaseAnalytics(z2.t(context, null, null, null, null));
                }
            }
        }
        return b;
    }

    public void a(String str, Bundle bundle) {
        this.a.H(str, bundle);
    }

    public void b(String str) {
        this.a.f(str);
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.a.d(activity, str, str2);
    }

    public FirebaseAnalytics(z2 z2Var) {
        n.i(z2Var);
        this.a = z2Var;
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) k.b(c.n().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e8) {
            throw new IllegalStateException(e8);
        } catch (ExecutionException e9) {
            throw new IllegalStateException(e9.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }
}
