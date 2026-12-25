package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jc {
    public int a = 5;
    public final e b;

    public final void a(final AnrListener anrListener) {
        e eVar = this.b;
        eVar.a.add(new c() { // from class: io.appmetrica.analytics.impl.nq
            public final void onAppNotResponding() {
                jc.b(anrListener);
            }
        });
    }

    public jc(g0 g0Var) {
        this.b = new e(new Eb(g0Var));
    }

    public static final void b(AnrListener anrListener) {
        anrListener.onAppNotResponding();
    }
}
