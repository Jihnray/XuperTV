package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ra extends D2 {
    public final ua b;

    public ra(int i) {
        this(i, null);
    }

    public int b(Object obj) {
        return 0;
    }

    public ra(int i, ua uaVar) {
        super(i);
        this.b = uaVar;
    }

    public final Nn a(List<Object> list) {
        int iB;
        int i = 0;
        if (list == null || (list.size() <= ((D2) this).a && this.b == null)) {
            iB = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iB = 0;
            int i2 = 0;
            for (Object obj : list) {
                if (i2 < ((D2) this).a) {
                    ua uaVar = this.b;
                    if (uaVar != null) {
                        Nn nnA = uaVar.a(obj);
                        Object obj2 = nnA.a;
                        iB += nnA.b.getBytesTruncated();
                        mo.a(obj, nnA.a);
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i++;
                    iB += b(obj);
                }
                i2++;
            }
            list = arrayList;
        }
        return new Nn(list, new C0020o4(i, iB));
    }

    public final ua b() {
        return this.b;
    }
}
