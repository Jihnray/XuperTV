package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class I3 {
    public final Cf a;
    public final CounterConfiguration b;

    public static I3 a(Context context, Bundle bundle) {
        Cf cf;
        String str = Cf.c;
        if (bundle != null) {
            try {
                cf = (Cf) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
                cf = null;
            }
        } else {
            cf = null;
        }
        CounterConfiguration counterConfigurationFromBundle = CounterConfiguration.fromBundle(bundle);
        if (counterConfigurationFromBundle == null || cf == null || !context.getPackageName().equals(cf.a.getAsString("PROCESS_CFG_PACKAGE_NAME")) || cf.a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue() != AppMetrica.getLibraryApiLevel()) {
            return null;
        }
        return new I3(cf, counterConfigurationFromBundle);
    }

    public final CounterConfiguration b() {
        return this.b;
    }

    public final String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.a + ", mCounterConfiguration=" + this.b + '}';
    }

    public I3(Cf cf, CounterConfiguration counterConfiguration) {
        this.a = cf;
        this.b = counterConfiguration;
    }

    public final Cf a() {
        return this.a;
    }
}
