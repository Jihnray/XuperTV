package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gf implements ProtobufConverter {
    public final C0116sf a;
    public final bf b;

    public gf() {
        this(new C0116sf(), new bf());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0030of fromModel(ef efVar) {
        C0030of c0030of = new C0030of();
        c0030of.a = this.a.fromModel(efVar.a);
        c0030of.b = new C0006nf[efVar.b.size()];
        Iterator<df> it = efVar.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0030of.b[i] = this.b.fromModel(it.next());
            i++;
        }
        return c0030of;
    }

    public gf(C0116sf c0116sf, bf bfVar) {
        this.a = c0116sf;
        this.b = bfVar;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final ef toModel(C0030of c0030of) {
        C0097rf model;
        ArrayList arrayList = new ArrayList(c0030of.b.length);
        for (C0006nf c0006nf : c0030of.b) {
            arrayList.add(this.b.toModel(c0006nf));
        }
        mf mfVar = c0030of.a;
        if (mfVar == null) {
            model = this.a.toModel(new mf());
        } else {
            model = this.a.toModel(mfVar);
        }
        return new ef(model, arrayList);
    }
}
