package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Bo {
    public final Context a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final xo c;
    public final xo d;

    public final xo a() {
        return this.c;
    }

    public final xo b() {
        return this.d;
    }

    public Bo(Context context) {
        this.a = context;
        ca caVar = new ca(context, "appmetrica_vital.dat");
        this.c = new xo(oa.k().y(), caVar);
        this.d = new xo(new af(oa.k().B().e(context)), caVar);
    }
}
