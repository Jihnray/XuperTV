package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zg implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        TimePassedChecker timePassedChecker = new TimePassedChecker();
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        af afVarY = C0026oa.I.y();
        if (timePassedChecker.didTimePassMillis(afVarY.f(), TimeUnit.DAYS.toMillis(1L), "[ReportKotlinVersionTask]")) {
            KotlinVersion kotlinVersion = KotlinVersion.CURRENT;
            StringBuilder sb = new StringBuilder();
            sb.append(kotlinVersion.getMajor());
            sb.append('.');
            sb.append(kotlinVersion.getMinor());
            sb.append('.');
            sb.append(kotlinVersion.getPatch());
            Map mapF = ud.z.f(new td.l[]{td.q.a("major", Integer.valueOf(kotlinVersion.getMajor())), td.q.a("minor", Integer.valueOf(kotlinVersion.getMinor())), td.q.a("patch", Integer.valueOf(kotlinVersion.getPatch())), td.q.a("version", sb.toString())});
            Rj rj = AbstractC0056pj.a;
            rj.getClass();
            rj.a(new Qj("kotlin_version", mapF));
            afVarY.c(systemTimeProvider.currentTimeMillis()).b();
        }
    }
}
