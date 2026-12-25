package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class U9 {
    public final Ul a = new Ul();
    public W9 b = new W9();

    public final synchronized void a(W9 w9) {
        this.b = w9;
    }

    public final synchronized void a(List list, HashMap map) {
        Boolean bool;
        String str;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.k.a((String) it.next(), "appmetrica_lib_ssl_enabled") && (bool = this.b.a) != null) {
                boolean zBooleanValue = bool.booleanValue();
                W9 w9 = this.b;
                IdentifierStatus identifierStatus = w9.b;
                String str2 = w9.c;
                if (zBooleanValue) {
                    str = "true";
                } else {
                    if (zBooleanValue) {
                        throw new td.k();
                    }
                    str = "false";
                }
                map.put("appmetrica_lib_ssl_enabled", this.a.a(new IdentifiersResult(str, identifierStatus, str2)));
            }
        }
    }
}
