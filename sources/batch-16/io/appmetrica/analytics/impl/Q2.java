package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q2 extends SafeRunnable {
    public final /* synthetic */ BatteryInfo a;
    public final /* synthetic */ R2 b;

    public Q2(R2 r2, BatteryInfo batteryInfo) {
        this.b = r2;
        this.a = batteryInfo;
    }

    public final void runSafety() {
        S2 s2 = this.b.a;
        ChargeType chargeType = this.a.chargeType;
        ChargeType chargeType2 = S2.d;
        synchronized (s2) {
            Iterator it = s2.c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}
