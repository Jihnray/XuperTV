package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class Od extends kotlin.jvm.internal.j implements ee.l {
    public Od(Object obj) {
        super(1, obj, Pd.class, "markCrashCompletedAndDeleteCompletedCrashes", "markCrashCompletedAndDeleteCompletedCrashes(Ljava/lang/String;)V", 0);
    }

    public final Object invoke(Object obj) {
        Pd pd = (Pd) ((kotlin.jvm.internal.c) this).receiver;
        pd.a.markCrashCompleted((String) obj);
        pd.a.deleteCompletedCrashes();
        return td.t.a;
    }
}
