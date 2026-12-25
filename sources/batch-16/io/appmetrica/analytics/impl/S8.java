package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class S8 {
    public final Q8 a;
    public final R8 b;
    public final IBinaryDataHelper c;

    public S8(Context context, R4 r4) {
        this(new R8(), new Q8(), C0026oa.k().B().a(context, r4));
    }

    public S8(R8 r8, Q8 q8, IBinaryDataHelper iBinaryDataHelper) {
        this.b = r8;
        this.a = q8;
        this.c = iBinaryDataHelper;
    }
}
