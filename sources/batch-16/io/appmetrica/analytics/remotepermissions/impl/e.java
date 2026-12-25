package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Set;
import ud.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements PermissionStrategy {
    public Set a = f0.b();

    public final synchronized void a(Set<String> set) {
        this.a = set;
    }

    public final synchronized boolean forbidUsePermission(String str) {
        return !this.a.contains(str);
    }
}
