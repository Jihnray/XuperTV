package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ri implements InterfaceC0155u9 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0155u9
    public final Integer a(O8 o8) {
        cb cbVar = o8.h;
        if (cbVar != null) {
            return (Integer) Qf.c.get(cbVar);
        }
        Map map = Qf.a;
        return null;
    }
}
