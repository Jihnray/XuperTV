package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e5 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Context c;

    public e5(Context context) {
        this.c = context.getApplicationContext();
    }

    public final Ha a(R4 r4, C0066q4 c0066q4, P7 p7, HashMap map) {
        Ha ha = (Ha) map.get(r4.toString());
        if (ha == null) {
            Ha haA = p7.a(this.c, r4, c0066q4);
            map.put(r4.toString(), haA);
            return haA;
        }
        ha.a(c0066q4);
        return ha;
    }
}
