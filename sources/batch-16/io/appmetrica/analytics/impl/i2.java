package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i2 extends Sg {
    public final yo b;
    public final Yj c;

    public i2(Y4 y4) {
        this(y4, y4.u(), Yj.c());
    }

    public final boolean a(Q5 q5) {
        Y4 y4 = ((Sg) this).a;
        if (!this.b.c() && !this.b.d()) {
            if (((lh) y4.k.a()).e) {
                this.c.b();
            }
            N8 n8 = ((Sg) this).a.l;
            if (n8.c == null) {
                n8.a();
            }
            P8 p8 = n8.c;
            p8.getClass();
            p8.b = new HashSet();
            p8.d = 0;
            P8 p9 = n8.c;
            p9.a = true;
            S8 s8 = n8.b;
            IBinaryDataHelper iBinaryDataHelper = s8.c;
            R8 r8 = s8.b;
            s8.a.getClass();
            iBinaryDataHelper.insert("event_hashes", r8.toByteArray(Q8.a(p9)));
        }
        return false;
    }

    public i2(Y4 y4, yo yoVar, Yj yj) {
        super(y4);
        this.b = yoVar;
        this.c = yj;
    }
}
