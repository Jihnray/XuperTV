package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0093rb implements to {
    public final ro a(String str) {
        if (str == null) {
            return new ro(this, false, "key is null");
        }
        if (str.startsWith("appmetrica")) {
            return new ro(this, false, "key starts with appmetrica");
        }
        return str.length() > 200 ? new ro(this, false, "key length more then 200 characters") : new ro(this, true, "");
    }
}
