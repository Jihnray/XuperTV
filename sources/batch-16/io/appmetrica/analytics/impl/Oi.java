package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Oi implements to {
    public final so a = new so();

    public final ro a(Revenue revenue) {
        ro roVar;
        so soVar = this.a;
        ro[] roVarArr = new ro[1];
        Tf tf = new Tf();
        Integer num = revenue.quantity;
        if (num == null || num.intValue() > 0) {
            roVar = new ro(tf, true, "");
        } else {
            roVar = new ro(tf, false, "Invalid quantity value " + num);
        }
        roVarArr[0] = roVar;
        List<ro> listAsList = Arrays.asList(roVarArr);
        soVar.getClass();
        return soVar.a(listAsList);
    }
}
