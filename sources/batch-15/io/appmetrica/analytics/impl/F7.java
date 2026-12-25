package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F7 implements ServiceComponentsInitializer {
    public final List a = ud.j.h(new String[]{"io.appmetrica.analytics.remotepermissions.internal.RemotePermissionsModuleEntryPoint", "io.appmetrica.analytics.apphud.internal.ApphudServiceModuleEntryPoint", "io.appmetrica.analytics.screenshot.internal.ScreenshotServiceModuleEntryPoint", "io.appmetrica.analytics.billing.internal.BillingServiceModuleEntryPoint", "io.appmetrica.analytics.idsync.internal.IdSyncModuleEntryPoint"});

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer
    public final void onCreate(Context context) {
        Tc tc = oa.I.s;
        List list = this.a;
        ArrayList arrayList = new ArrayList(ud.j.m(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new r5((String) it.next()));
        }
        Object[] array = arrayList.toArray(new r5[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        r5[] r5VarArr = (r5[]) array;
        Sc[] scArr = (Sc[]) Arrays.copyOf(r5VarArr, r5VarArr.length);
        synchronized (tc) {
            ud.j.p(tc.a, scArr);
        }
        oa.I.s.a(new Sc[]{new Ve(context, "io.appmetrica.analytics.modules.ads", "lsm")});
    }
}
