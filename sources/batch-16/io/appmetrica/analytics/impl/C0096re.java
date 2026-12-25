package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0096re implements J6 {
    public final File a;
    public final Kg b;

    public final File a(Context context, String str) {
        return new File(this.a, this.b.a(str));
    }

    public C0096re(File file, Kg kg) {
        this.a = file;
        this.b = kg;
    }
}
