package io.appmetrica.analytics.impl;

import java.util.Collection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zd implements to {
    public final String a;

    public final ro a(Collection<Object> collection) {
        if (!mo.a((Collection) collection)) {
            return new ro(this, true, "");
        }
        return new ro(this, false, this.a + " is null or empty.");
    }

    public Zd(String str) {
        this.a = str;
    }
}
