package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0211wj implements Ra {
    public final /* synthetic */ UserProfile a;

    public C0211wj(UserProfile userProfile) {
        this.a = userProfile;
    }

    public final void a(Sa sa) {
        sa.reportUserProfile(this.a);
    }
}
