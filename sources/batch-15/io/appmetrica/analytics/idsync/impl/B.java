package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class B {
    public final ModulePreferences a;
    public final A b = new A();
    public final String c = "request_state";
    public final Map d = ud.z.p(a());

    public final LinkedHashMap a() {
        List<z> model = this.b.toModel(this.a.getString(this.c, null));
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(ud.j.m(model, 10)), 16));
        for (Object obj : model) {
            linkedHashMap.put(((z) obj).a, obj);
        }
        return linkedHashMap;
    }

    public B(ModulePreferences modulePreferences) {
        this.a = modulePreferences;
    }
}
