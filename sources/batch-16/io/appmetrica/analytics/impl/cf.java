package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cf implements co {
    public final boolean a;

    @Override // io.appmetrica.analytics.impl.co
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<df> invoke(List<? extends df> list, C0097rf c0097rf) {
        df dfVar = new df(c0097rf.a, c0097rf.b, c0097rf.e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((df) it.next()).c == c0097rf.e) {
                    if (dfVar.c == T7.c && this.a) {
                        return ud.j.K(list, dfVar);
                    }
                    return null;
                }
            }
        }
        return ud.j.K(list, dfVar);
    }

    public cf(ef efVar) {
        boolean z;
        List<df> list = efVar.b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((df) it.next()).c == T7.c) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = true;
        }
        this.a = z;
    }
}
