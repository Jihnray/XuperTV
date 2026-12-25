package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bg implements Xf {
    public final /* synthetic */ fg a;

    public bg(fg fgVar) {
        this.a = fgVar;
    }

    @Override // io.appmetrica.analytics.impl.Xf
    public final void a() {
        fg fgVar = this.a;
        ArrayList arrayList = fgVar.g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C0031og c0031og = (C0031og) obj;
            fgVar.c.getClass();
            String str = c0031og != null ? c0031og.a : null;
            if (!(str == null || str.length() == 0)) {
                arrayList2.add(obj);
            }
        }
        fgVar.a(fgVar.c.a(ud.j.x(arrayList2)));
    }
}
