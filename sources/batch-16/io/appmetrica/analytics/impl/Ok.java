package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ok {
    public final String a;
    public final Jk b;
    public final Nk c;
    public final IBinaryDataHelper d;

    public final Map a() {
        try {
            byte[] bArr = this.d.get(this.a);
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    return this.b.a(this.c.toState(bArr));
                }
            }
        } catch (Throwable unused) {
        }
        Jk jk = this.b;
        this.c.getClass();
        return jk.a(new Lk());
    }

    public Ok(Context context, R4 r4) {
        r4.a();
        this.a = "session_extras";
        this.b = new Jk();
        this.c = new Nk();
        this.d = C0026oa.k().B().a(context, r4);
    }
}
