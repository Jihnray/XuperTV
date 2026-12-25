package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q8 implements ProtobufConverter {
    public static C0179v9 a(P8 p8) {
        C0179v9 c0179v9 = new C0179v9();
        c0179v9.d = new int[p8.b.size()];
        Iterator it = p8.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0179v9.d[i] = ((Integer) it.next()).intValue();
            i++;
        }
        c0179v9.c = p8.d;
        c0179v9.b = p8.c;
        c0179v9.a = p8.a;
        return c0179v9;
    }

    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return a((P8) obj);
    }

    public final Object toModel(Object obj) {
        C0179v9 c0179v9 = (C0179v9) obj;
        return new P8(c0179v9.a, c0179v9.b, c0179v9.c, CollectionUtils.hashSetFromIntArray(c0179v9.d));
    }
}
