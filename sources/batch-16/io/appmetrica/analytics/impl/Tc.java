package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Tc {
    public final ArrayList a = new ArrayList();

    public final synchronized List a() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.a;
        ArrayList arrayList3 = new ArrayList(ud.j.m(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Sc) it.next()).a());
        }
        arrayList = new ArrayList();
        for (Object obj : arrayList3) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return ud.j.t(arrayList);
    }

    public final synchronized void a(Sc... scArr) {
        ud.j.p(this.a, scArr);
    }
}
