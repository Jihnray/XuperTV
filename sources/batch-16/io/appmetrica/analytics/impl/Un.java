package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Un {
    public static final Rn a(Throwable th, V v, List list, String str, Boolean bool) {
        ArrayList arrayList = null;
        Hn hnA = th != null ? In.a(th, 1, 0) : null;
        if (list != null) {
            arrayList = new ArrayList(ud.j.m(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new El((StackTraceElement) it.next()));
            }
        }
        return new Rn(hnA, v, arrayList, null, null, null, str, bool);
    }
}
