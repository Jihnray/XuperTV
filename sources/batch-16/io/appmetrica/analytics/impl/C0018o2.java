package io.appmetrica.analytics.impl;

import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0018o2 implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0037om fromModel(n2 n2Var) {
        mm mmVar;
        C0037om c0037om = new C0037om();
        c0037om.a = new C0013nm[n2Var.a.size()];
        for (int i = 0; i < n2Var.a.size(); i++) {
            C0013nm c0013nm = new C0013nm();
            Pair pair = (Pair) n2Var.a.get(i);
            c0013nm.a = (String) pair.first;
            if (pair.second != null) {
                c0013nm.b = new mm();
                m2 m2Var = (m2) pair.second;
                if (m2Var == null) {
                    mmVar = null;
                } else {
                    mm mmVar2 = new mm();
                    mmVar2.a = m2Var.a;
                    mmVar = mmVar2;
                }
                c0013nm.b = mmVar;
            }
            c0037om.a[i] = c0013nm;
        }
        return c0037om;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final n2 toModel(C0037om c0037om) {
        ArrayList arrayList = new ArrayList();
        for (C0013nm c0013nm : c0037om.a) {
            String str = c0013nm.a;
            mm mmVar = c0013nm.b;
            arrayList.add(new Pair(str, mmVar == null ? null : new m2(mmVar.a)));
        }
        return new n2(arrayList);
    }
}
