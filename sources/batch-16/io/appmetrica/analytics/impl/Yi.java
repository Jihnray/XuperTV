package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Yi extends Sg {
    /* JADX WARN: Code duplicated, block: B:11:0x0038 */
    public final boolean a(Q5 q5) {
        Object objRemove;
        for (Map.Entry entry : q5.p.entrySet()) {
            Kk kk = ((Sg) this).a.u;
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (bArr != null) {
                kk.getClass();
                if (bArr.length == 0) {
                    objRemove = kk.b.remove(str);
                } else {
                    objRemove = kk.b.put(str, bArr);
                }
            } else {
                objRemove = kk.b.remove(str);
            }
            Ok ok = kk.a;
            ok.d.insert(ok.a, ok.c.toByteArray(ok.b.a(kk.b)));
        }
        return true;
    }

    public Yi(Y4 y4) {
        super(y4);
        y4.b().a();
    }
}
