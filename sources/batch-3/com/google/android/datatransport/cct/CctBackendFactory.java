package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import h3.h;
import h3.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class CctBackendFactory implements h3.d {
    @Override // h3.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
