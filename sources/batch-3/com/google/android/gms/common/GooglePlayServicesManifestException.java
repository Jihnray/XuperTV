package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {
    private final int a;

    public GooglePlayServicesManifestException(int i, String str) {
        super(str);
        this.a = i;
    }
}
