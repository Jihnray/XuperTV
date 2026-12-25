package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0261yn implements ProtobufConverter {
    public final Cl a;

    public C0261yn() {
        this(new Cl());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final b6 fromModel(C0239xn c0239xn) {
        b6 b6Var = new b6();
        Integer num = c0239xn.e;
        b6Var.e = num == null ? -1 : num.intValue();
        b6Var.d = c0239xn.d;
        b6Var.b = c0239xn.b;
        b6Var.a = c0239xn.a;
        b6Var.c = c0239xn.c;
        Cl cl = this.a;
        List list = c0239xn.f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new El((StackTraceElement) it.next()));
        }
        b6Var.f = cl.a(arrayList);
        return b6Var;
    }

    public C0261yn(Cl cl) {
        this.a = cl;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final C0239xn a(b6 b6Var) {
        throw new UnsupportedOperationException();
    }
}
