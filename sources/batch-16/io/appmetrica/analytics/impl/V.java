package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class V {
    public final C0239xn a;
    public final List b;
    public final String c;

    public V(C0239xn c0239xn, ArrayList arrayList, String str) {
        List listUnmodifiableListCopy;
        this.a = c0239xn;
        if (arrayList == null) {
            listUnmodifiableListCopy = Collections.emptyList();
        } else {
            listUnmodifiableListCopy = CollectionUtils.unmodifiableListCopy(arrayList);
        }
        this.b = listUnmodifiableListCopy;
        this.c = str;
    }
}
