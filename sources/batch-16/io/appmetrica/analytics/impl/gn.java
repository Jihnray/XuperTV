package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gn implements t {
    public final C0169v b;
    public final C0145u a = new C0145u();
    public final td.f c = td.g.a(new fn(this));

    public final Map<String, String> a(Map<String, String> map) {
        map.putAll((Map) this.c.getValue());
        return map;
    }

    public gn(Context context) {
        this.b = new C0169v(context);
    }
}
