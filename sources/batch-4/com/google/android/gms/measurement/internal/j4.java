package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.cd;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j4 implements cd {
    final /* synthetic */ String a;
    final /* synthetic */ k4 b;

    j4(k4 k4Var, String str) {
        this.b = k4Var;
        this.a = str;
    }

    public final String b(String str) {
        Map map = (Map) this.b.f81d.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
