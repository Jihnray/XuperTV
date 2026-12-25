package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c implements q4.a.InterfaceC0018a {
    final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // r4.u
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.a.a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", b.a(str2));
            this.a.b.a(2, bundle2);
        }
    }
}
