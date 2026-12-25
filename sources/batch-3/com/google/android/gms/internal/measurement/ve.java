package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ve extends j {
    private final te c;

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        return q.N;
    }

    public ve(te teVar) {
        super("internal.logger");
        this.c = teVar;
        this.b.put("log", new ue(this, false, true));
        this.b.put("silent", new de(this, "silent"));
        ((j) this.b.get("silent")).l("log", new ue(this, true, true));
        this.b.put("unmonitored", new se(this, "unmonitored"));
        ((j) this.b.get("unmonitored")).l("log", new ue(this, false, false));
    }
}
