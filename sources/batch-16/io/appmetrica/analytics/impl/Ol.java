package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ol implements B6 {
    public final /* synthetic */ StartupParamsCallback a;
    public final /* synthetic */ Pl b;

    public Ol(Pl pl, StartupParamsCallback startupParamsCallback) {
        this.b = pl;
        this.a = startupParamsCallback;
    }

    public final void a(int i, Bundle bundle) {
        this.b.b(bundle, this.a);
    }
}
