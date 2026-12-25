package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lj {
    public final String a;
    public final Context b;
    public final CounterConfigurationReporterType c;
    public final C0034oj d;

    public lj(String str, Context context, CounterConfigurationReporterType counterConfigurationReporterType, C0034oj c0034oj) {
        this.a = str;
        this.b = context;
        int i = kj.a[counterConfigurationReporterType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.c = null;
            } else {
                this.c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MANUAL;
            }
        } else {
            this.c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MAIN;
        }
        this.d = c0034oj;
    }
}
