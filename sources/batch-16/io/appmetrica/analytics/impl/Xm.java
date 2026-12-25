package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xm implements fo {
    public final ArrayList a;

    public final void a(eo eoVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Zm) it.next()).a(eoVar);
        }
    }

    public Xm(String str, List<String> list, int i, Mn mn, to toVar, K2 k2) {
        List listP = ud.j.P(ud.j.S(ud.j.W(list)), i);
        ArrayList arrayList = new ArrayList(ud.j.m(listP, 10));
        int i2 = 0;
        for (Object obj : listP) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            arrayList.add(new Zm(str + '_' + i2, (String) obj, mn, toVar, k2));
            i2 = i3;
        }
        this.a = arrayList;
    }

    public final void a(PublicLogger publicLogger) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Bd) ((Zm) it.next())).e = publicLogger;
        }
    }
}
