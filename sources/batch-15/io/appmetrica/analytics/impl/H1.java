package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.internal.AppMetricaService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class H1 {
    public final SafePackageManager a = new SafePackageManager();

    public final Intent a(Context context) {
        Bundle bundle;
        cj cjVar;
        String strA;
        c4.l().u.getClass();
        Intent data = new Intent(context, (Class<?>) AppMetricaService.class).setAction("io.appmetrica.analytics.IAppMetricaService").setData(new Uri.Builder().scheme(H7.b).authority(context.getPackageName()).path("client").appendQueryParameter("pid", String.valueOf(Process.myPid())).appendQueryParameter("psid", Cf.c).build());
        ApplicationInfo applicationInfo = this.a.getApplicationInfo(context, context.getPackageName(), 128);
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = data.putExtras(bundle);
        c4 c4VarL = c4.l();
        synchronized (c4VarL) {
            if (c4VarL.o == null) {
                cj cjVar2 = new cj();
                c4VarL.o = cjVar2;
                c4VarL.h.a(cjVar2);
            }
            cjVar = c4VarL.o;
        }
        ScreenInfo screenInfoB = cjVar.b(context);
        if (screenInfoB != null) {
            strA = hb.a(screenInfoB);
        } else {
            strA = null;
        }
        return intentPutExtras.putExtra("screen_size", strA);
    }
}
