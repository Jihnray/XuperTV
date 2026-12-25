package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bc extends j {
    private final cd c;

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        return q.N;
    }

    public bc(String str, cd cdVar) {
        super("internal.remoteConfig");
        this.c = cdVar;
        this.b.put("getValue", new ab(this, "getValue", cdVar));
    }
}
