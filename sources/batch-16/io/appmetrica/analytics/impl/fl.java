package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fl implements c8 {
    public final Hf a;
    public final hg b;

    public fl() {
        this(new Hf(), new hg());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<Ei> fromModel(el elVar) {
        Ei eiFromModel;
        C0178v8 c0178v8 = new C0178v8();
        c0178v8.a = 3;
        c0178v8.d = new C0130t8();
        Ei eiA = this.a.a(elVar.a);
        c0178v8.d.a = (C0024o8) eiA.a;
        C0255yg c0255yg = elVar.b;
        if (c0255yg != null) {
            eiFromModel = this.b.fromModel(c0255yg);
            c0178v8.d.b = (C0068q8) eiFromModel.a;
        } else {
            eiFromModel = null;
        }
        return Collections.singletonList(new Ei(c0178v8, new b3(b3.b(eiA, eiFromModel))));
    }

    public fl(Hf hf, hg hgVar) {
        this.a = hf;
        this.b = hgVar;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final el a(List<Ei> list) {
        throw new UnsupportedOperationException();
    }
}
