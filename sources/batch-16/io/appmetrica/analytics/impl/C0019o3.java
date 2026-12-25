package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0019o3 implements co {
    @Override // io.appmetrica.analytics.impl.co
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<C0106s3> invoke(List<C0106s3> list, C0106s3 c0106s3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                T7 t7 = ((C0106s3) it.next()).b;
                T7 t8 = c0106s3.b;
                if (t7 == t8) {
                    if (t8 != T7.c) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C0106s3) obj).b != T7.c) {
                            arrayList.add(obj);
                        }
                    }
                    return ud.j.K(arrayList, c0106s3);
                }
            }
        }
        return ud.j.K(list, c0106s3);
    }
}
