package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ja implements O9 {
    public final K8 a = new K8();

    public final d9[] a(byte[] bArr) {
        int i = 0;
        if (bArr == null) {
            return new d9[0];
        }
        Map mapA = this.a.a(bArr);
        d9[] d9VarArr = new d9[mapA.size()];
        for (Object obj : mapA.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            Map.Entry entry = (Map.Entry) obj;
            d9 d9Var = new d9();
            d9Var.a = ((String) entry.getKey()).getBytes(me.d.b);
            d9Var.b = (byte[]) entry.getValue();
            d9VarArr[i] = d9Var;
            i = i2;
        }
        return d9VarArr;
    }
}
