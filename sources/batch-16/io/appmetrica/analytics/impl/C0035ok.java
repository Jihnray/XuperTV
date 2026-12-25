package io.appmetrica.analytics.impl;

import android.util.SparseArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0035ok extends Kc {
    public final xo a;

    public C0035ok() {
        this(C0026oa.k().D().b());
    }

    public final void a(int i) {
        xo xoVar = this.a;
        synchronized (xoVar) {
            zo zoVar = xoVar.a;
            zoVar.a(zoVar.a().put("last_migration_api_level", i));
        }
    }

    public final int b() {
        int iOptInt;
        xo xoVar = this.a;
        synchronized (xoVar) {
            iOptInt = xoVar.a.a().optInt("last_migration_api_level", -1);
        }
        return iOptInt;
    }

    public final SparseArray<Jc> c() {
        SparseArray<Jc> sparseArray = new SparseArray<>(1);
        sparseArray.put(112, new C0057pk(this.a));
        sparseArray.put(115, new C0079qk());
        sparseArray.put(116, new C0141tk());
        return sparseArray;
    }

    public C0035ok(xo xoVar) {
        this.a = xoVar;
    }
}
