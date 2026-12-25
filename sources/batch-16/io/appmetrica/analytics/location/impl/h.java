package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements Consumer {
    public final m a;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final void consume(Location location) {
        if (location != null) {
            this.a.updateData(location);
        }
    }

    public h(m mVar) {
        this.a = mVar;
    }
}
