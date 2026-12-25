package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Oh implements Runnable {
    public final /* synthetic */ UserProfile a;
    public final /* synthetic */ hi b;

    public Oh(hi hiVar, UserProfile userProfile) {
        this.b = hiVar;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportUserProfile(this.a);
    }
}
