package io.appmetrica.analytics.impl;

import android.os.Process;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0002nb implements bl {
    public final boolean a(kb kbVar) {
        Integer num = kbVar.f;
        return num == null || num.intValue() != Process.myPid();
    }
}
