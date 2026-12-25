package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class N8 {
    public final int a;
    public final S8 b;
    public P8 c;

    public final void a() {
        P8 p8;
        S8 s8 = this.b;
        s8.getClass();
        try {
            byte[] bArr = s8.c.get("event_hashes");
            if (bArr == null || bArr.length == 0) {
                Q8 q8 = s8.a;
                s8.b.getClass();
                v9 v9Var = new v9();
                q8.getClass();
                p8 = new P8(v9Var.a, v9Var.b, v9Var.c, CollectionUtils.hashSetFromIntArray(v9Var.d));
            } else {
                Q8 q9 = s8.a;
                v9 v9VarA = s8.b.a(bArr);
                q9.getClass();
                p8 = new P8(v9VarA.a, v9VarA.b, v9VarA.c, CollectionUtils.hashSetFromIntArray(v9VarA.d));
            }
        } catch (Throwable unused) {
            Q8 q10 = s8.a;
            s8.b.getClass();
            v9 v9Var2 = new v9();
            q10.getClass();
            p8 = new P8(v9Var2.a, v9Var2.b, v9Var2.c, CollectionUtils.hashSetFromIntArray(v9Var2.d));
        }
        this.c = p8;
        int i = p8.c;
        int i2 = this.a;
        if (i != i2) {
            p8.c = i2;
            p8.d = 0;
            S8 s9 = this.b;
            IBinaryDataHelper iBinaryDataHelper = s9.c;
            R8 r8 = s9.b;
            s9.a.getClass();
            iBinaryDataHelper.insert("event_hashes", r8.toByteArray(Q8.a(p8)));
        }
    }

    public N8(S8 s8, int i) {
        this.a = i;
        this.b = s8;
    }
}
