package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0169v implements InterfaceC0192w {
    public final Context a;

    public C0169v(Context context) {
        this.a = context;
    }

    public final String a() {
        c4 c4VarL = c4.l();
        Context context = this.a;
        N9 n9 = c4VarL.t;
        if (n9 == null) {
            synchronized (c4VarL) {
                n9 = c4VarL.t;
                if (n9 == null) {
                    n9 = new N9(context);
                    c4VarL.t = n9;
                }
            }
        }
        Bundle applicationMetaData = n9.d.getApplicationMetaData(n9.a);
        if (applicationMetaData != null) {
            return applicationMetaData.getString("io.appmetrica.analytics.plugin_supported_ad_revenue_sources");
        }
        return null;
    }
}
