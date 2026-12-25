package com.google.firebase.installations;

import x4.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends j {
    private final a a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.a = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.a = aVar;
    }
}
