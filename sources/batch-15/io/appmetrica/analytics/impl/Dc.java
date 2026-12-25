package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Dc {
    public final Ym a;
    public final Ym b;
    public final n4 c;
    public final PublicLogger d;
    public final String e;

    public Dc(String str, PublicLogger publicLogger) {
        this(new n4(30), new Ym(50, str.concat("map key"), publicLogger), new Ym(4000, str.concat("map value"), publicLogger), str, publicLogger);
    }

    public Dc(n4 n4Var, Ym ym, Ym ym2, String str, PublicLogger publicLogger) {
        this.c = n4Var;
        this.a = ym;
        this.b = ym2;
        this.e = str;
        this.d = publicLogger;
    }
}
