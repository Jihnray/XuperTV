package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0208wg {
    public static Pa a(Context context, IHandlerExecutor iHandlerExecutor) {
        jg jgVar;
        if (ReflectionUtils.detectClassExists("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                jgVar = new jg(context, iHandlerExecutor);
            } catch (Throwable unused) {
                jgVar = null;
            }
        } else {
            jgVar = null;
        }
        return jgVar == null ? new C0184vg() : jgVar;
    }

    public C0208wg(Pa pa) {
    }
}
