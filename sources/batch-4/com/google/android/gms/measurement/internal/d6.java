package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d6 implements n9 {
    final /* synthetic */ p6 a;

    d6(p6 p6Var) {
        this.a = p6Var;
    }

    @Override // com.google.android.gms.measurement.internal.n9
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.a.t("auto", "_err", bundle, str);
        } else {
            this.a.r("auto", "_err", bundle);
        }
    }
}
