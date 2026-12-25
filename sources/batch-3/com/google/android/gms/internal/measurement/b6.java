package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b6 extends ContentObserver {
    final /* synthetic */ c6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b6(c6 c6Var, Handler handler) {
        super(null);
        this.a = c6Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
