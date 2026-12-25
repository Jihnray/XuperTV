package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fg {
    public final mg a;
    public final Aa b;
    public final C0232xg c;
    public final td.f d = td.g.a(new cg(this));
    public final td.f e = td.g.a(new ag(this));
    public final td.f f = td.g.a(new eg(this));
    public final ArrayList g = new ArrayList();

    public static final Xf a(fg fgVar) {
        return (Xf) fgVar.d.getValue();
    }

    public fg(mg mgVar, C0208wg c0208wg, Aa aa, C0232xg c0232xg) {
        this.a = mgVar;
        this.b = aa;
        this.c = c0232xg;
    }

    public static final void a(fg fgVar, C0031og c0031og, Xf xf) {
        boolean zA;
        fgVar.g.add(c0031og);
        C0232xg c0232xg = fgVar.c;
        if (c0031og == null) {
            c0232xg.getClass();
        } else {
            SafePackageManager safePackageManager = c0232xg.b;
            Context context = c0232xg.a;
            String installerPackageName = safePackageManager.getInstallerPackageName(context, context.getPackageName());
            int iOrdinal = c0031og.d.ordinal();
            if (iOrdinal == 1) {
                zA = kotlin.jvm.internal.k.a(c0232xg.f, installerPackageName);
            } else if (iOrdinal == 2) {
                zA = kotlin.jvm.internal.k.a(c0232xg.g, installerPackageName);
            }
            if (zA) {
                fgVar.a(c0031og);
                return;
            }
        }
        xf.a();
    }

    public final void a(C0031og c0031og) {
        mg mgVar = this.a;
        synchronized (mgVar) {
            mgVar.b = c0031og;
            mgVar.c = true;
            mgVar.d.a(c0031og);
            mgVar.d.d();
            mgVar.a(mgVar.b);
        }
    }
}
