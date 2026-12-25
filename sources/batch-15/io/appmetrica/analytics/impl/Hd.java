package io.appmetrica.analytics.impl;

import android.os.Process;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Hd implements InterfaceC0019bl {
    public final int a;

    @Override // io.appmetrica.analytics.impl.InterfaceC0019bl
    public final boolean a(String str) {
        return this.a != Process.myPid();
    }

    public Hd(int i) {
        this.a = i;
    }
}
