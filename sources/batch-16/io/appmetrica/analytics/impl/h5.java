package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h5 implements Co {
    public final List a;

    public final String a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            String strA = ((Co) ((td.l) it.next()).d()).a();
            if (strA != null && strA.length() > 0) {
                return strA;
            }
        }
        return null;
    }

    public h5(List<? extends td.l<String, ? extends Co>> list) {
        this.a = list;
    }

    public final void a(String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Co) ((td.l) it.next()).d()).a(str);
        }
    }
}
