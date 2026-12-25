package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d9 implements n9 {
    final /* synthetic */ g9 a;

    d9(g9 g9Var) {
        this.a = g9Var;
    }

    @Override // com.google.android.gms.measurement.internal.n9
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            g9 g9Var = this.a;
            if (g9.b0(g9Var) != null) {
                g9.b0(g9Var).b().r().b("AppId not known when logging event", "_err");
                return;
            }
            return;
        }
        this.a.a().z(new c9(this, str, "_err", bundle));
    }
}
