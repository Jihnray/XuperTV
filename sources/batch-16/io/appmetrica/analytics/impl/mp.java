package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class mp implements Consumer {
    public final /* synthetic */ Kd a;
    public final /* synthetic */ NativeCrash b;

    public /* synthetic */ mp(Kd kd, NativeCrash nativeCrash) {
        this.a = kd;
        this.b = nativeCrash;
    }

    public final void consume(Object obj) {
        Kd.a(this.a, this.b, (File) obj);
    }
}
