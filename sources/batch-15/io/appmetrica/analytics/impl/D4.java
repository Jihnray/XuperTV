package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class D4 extends Gf {
    public final C4 a;

    @Override // io.appmetrica.analytics.impl.Gf
    public final X8 a(int i) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = cb.a(i).ordinal();
        if (iOrdinal == 12) {
            arrayList.add(this.a.a);
        } else if (iOrdinal == 14) {
            arrayList.add(this.a.b);
        } else if (iOrdinal == 34) {
            arrayList.add(this.a.c);
        }
        return new W8(arrayList);
    }

    public D4(y4 y4Var) {
        this.a = new C4(y4Var);
    }
}
