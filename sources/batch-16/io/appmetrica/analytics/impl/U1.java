package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class U1 {
    public final List a;
    public final C0243y2 b;
    public final List c;

    public final String toString() {
        return "AppPermissionsState{mPermissionStateList=" + this.a + ", mBackgroundRestrictionsState=" + this.b + ", mAvailableProviders=" + this.c + '}';
    }

    public U1(List list, C0243y2 c0243y2, List list2) {
        this.a = list;
        this.b = c0243y2;
        this.c = list2;
    }
}
