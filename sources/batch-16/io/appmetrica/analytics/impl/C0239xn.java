package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0239xn {
    public final String a;
    public final int b;
    public final long c;
    public final String d;
    public final Integer e;
    public final List f;

    public C0239xn(String str, int i, long j, String str2, Integer num, List list) {
        List listUnmodifiableListCopy;
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = str2;
        this.e = num;
        if (list == null) {
            listUnmodifiableListCopy = Collections.emptyList();
        } else {
            listUnmodifiableListCopy = CollectionUtils.unmodifiableListCopy(list);
        }
        this.f = listUnmodifiableListCopy;
    }
}
