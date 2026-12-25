package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class H2 implements to {
    @Override // io.appmetrica.analytics.impl.to
    public final ro a(Object obj) {
        go[] goVarArr = ((jo) obj).a;
        return (goVarArr == null || goVarArr.length == 0) ? new ro(this, false, "attributes list is empty") : new ro(this, true, "");
    }
}
