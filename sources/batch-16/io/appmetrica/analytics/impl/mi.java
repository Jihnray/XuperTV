package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mi implements to {
    public final Map a;

    public final ro a(String str) {
        return this.a.containsKey(str) ? new ro(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str)) : new ro(this, true, "");
    }

    public mi(Map<String, ?> map) {
        this.a = map;
    }
}
