package io.appmetrica.analytics.logger.common;

import android.util.Log;
import io.appmetrica.analytics.logger.common.impl.a;
import io.appmetrica.analytics.logger.common.impl.b;
import io.appmetrica.analytics.logger.common.impl.c;
import io.appmetrica.analytics.logger.common.impl.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class BaseImportantLogger {
    private final c a;

    public void info(String str, String str2, Object... objArr) {
        c cVar = this.a;
        cVar.b.getClass();
        for (String str3 : cVar.c.a(a.a(str, str2, objArr))) {
            String str4 = cVar.a.a;
            if (str3 == null) {
                str3 = "";
            }
            Log.println(4, str4, str3);
        }
    }

    public BaseImportantLogger(String str) {
        this.a = new c(new d(str), new a(), new b());
    }
}
