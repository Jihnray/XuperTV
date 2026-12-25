package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bm extends N5 {
    public final A3 b;

    public bm(Context context, String str) {
        this(context, str, new SafePackageManager(), C0026oa.k().f());
    }

    public bm(Context context, String str, SafePackageManager safePackageManager, A3 a3) {
        super(context, str, safePackageManager);
        this.b = a3;
    }

    public final cm a() {
        return new cm();
    }

    public final BaseRequestConfig createBlankConfig() {
        return new cm();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final cm load(M5 m5) {
        cm cmVar = (cm) super.a(m5);
        gm gmVar = m5.a;
        cmVar.d = gmVar.f;
        cmVar.e = gmVar.g;
        am amVar = (am) ((BaseRequestConfig.DataSource) m5).componentArguments;
        String str = amVar.a;
        if (str != null) {
            cmVar.f = str;
            cmVar.g = amVar.b;
        }
        Map<String, String> map = amVar.c;
        cmVar.h = map;
        cmVar.i = (C0106s3) this.b.a(new C0106s3(map, T7.c));
        am amVar2 = (am) ((BaseRequestConfig.DataSource) m5).componentArguments;
        cmVar.k = amVar2.d;
        cmVar.j = amVar2.e;
        gm gmVar2 = m5.a;
        cmVar.l = gmVar2.p;
        cmVar.m = gmVar2.r;
        long j = gmVar2.v;
        if (cmVar.n == 0) {
            cmVar.n = j;
        }
        return cmVar;
    }
}
