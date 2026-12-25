package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W8 extends X8 {
    public final List a;

    public final List<Object> a() {
        return this.a;
    }

    public W8(List<Object> list) {
        this.a = CollectionUtils.unmodifiableListCopy(list);
    }
}
