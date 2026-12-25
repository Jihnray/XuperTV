package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@DoNotInline
@TargetApi(23)
public final class C0058pl {
    public static final C0058pl a = new C0058pl();

    public static final List<jl> a(Context context) {
        List list = (List) SystemServiceUtils.accessSystemServiceByNameSafely(context, "telephony_subscription_service", "getting active subcription info list", "SubscriptionManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.zq
            public final Object apply(Object obj) {
                return C0058pl.a((SubscriptionManager) obj);
            }
        });
        if (list == null) {
            return ud.j.e();
        }
        ArrayList arrayList = new ArrayList(ud.j.m(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscriptionInfo subscriptionInfoA = uq.a(it.next());
            Integer numA = AndroidUtils.isApiAchieved(29) ? C0080ql.a(subscriptionInfoA) : Integer.valueOf(subscriptionInfoA.getMcc());
            Integer numB = AndroidUtils.isApiAchieved(29) ? C0080ql.b(subscriptionInfoA) : Integer.valueOf(subscriptionInfoA.getMnc());
            boolean z = subscriptionInfoA.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfoA.getCarrierName();
            arrayList.add(new jl(numA, numB, z, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }

    private C0058pl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a(SubscriptionManager subscriptionManager) {
        return subscriptionManager.getActiveSubscriptionInfoList();
    }
}
