package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ai extends B4 {
    @Override // io.appmetrica.analytics.impl.B4
    public final boolean a(Q5 q5, v4 v4Var) {
        Bundle bundle = q5.m;
        this.a.k.a(new x4(bundle != null ? (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver") : null));
        return false;
    }

    public Ai(y4 y4Var) {
        super(y4Var);
    }
}
