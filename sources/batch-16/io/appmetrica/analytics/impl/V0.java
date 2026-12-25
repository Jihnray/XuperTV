package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class V0 implements Runnable {
    public final /* synthetic */ UserProfile a;
    public final /* synthetic */ C0147u1 b;

    public V0(C0147u1 c0147u1, UserProfile userProfile) {
        this.b = c0147u1;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportUserProfile(this.a);
    }
}
