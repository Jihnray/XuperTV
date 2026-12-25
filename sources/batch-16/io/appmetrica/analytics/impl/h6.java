package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h6 implements Consumer {
    public final Executor a;
    public final Vg b;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final void consume(File file) {
        if (file == null) {
            return;
        }
        Executor executor = this.a;
        Vg vg = this.b;
        ob obVar = vg.c;
        Consumer consumer = vg.e;
        Context context = vg.a;
        if (aa.c == null) {
            synchronized (kotlin.jvm.internal.x.b(aa.class)) {
                if (aa.c == null) {
                    aa.c = new aa(context);
                }
                td.t tVar = td.t.a;
            }
        }
        aa aaVar = aa.c;
        if (aaVar == null) {
            kotlin.jvm.internal.k.u("INSTANCE");
            aaVar = null;
        }
        executor.execute(new Uf(file, obVar, obVar, consumer, aaVar, vg.b));
    }

    public h6(Context context, e6 e6Var, cb cbVar, bl blVar, Executor executor, String str) {
        this.a = executor;
        this.b = new Vg(context, e6Var, cbVar, blVar);
    }
}
