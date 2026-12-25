package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@DoNotInline
public final class K6 implements J6 {
    private final Kg a;

    @Override // io.appmetrica.analytics.impl.J6
    public File a(Context context, String str) {
        return new File(od.b.a(context), this.a.a(str));
    }

    public K6(Kg kg) {
        this.a = kg;
    }
}
