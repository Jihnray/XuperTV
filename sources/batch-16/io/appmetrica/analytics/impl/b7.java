package io.appmetrica.analytics.impl;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b7 {
    public final J6 a;
    public final ArrayList b;

    public b7(File file) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        if (file != null) {
            this.a = new C0096re(file, new O6());
            arrayList.add(new C0096re(file, new ke()));
        } else {
            this.a = new K6(new O6());
        }
        arrayList.add(new K6(new ke()));
    }
}
