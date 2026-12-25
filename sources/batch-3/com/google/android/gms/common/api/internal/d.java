package com.google.android.gms.common.api.internal;

import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d implements v4.d {
    final /* synthetic */ v4.i a;
    final /* synthetic */ e b;

    d(e eVar, v4.i iVar) {
        this.b = eVar;
        this.a = iVar;
    }

    @Override // v4.d
    public final void onComplete(Task task) {
        this.b.b.remove(this.a);
    }
}
