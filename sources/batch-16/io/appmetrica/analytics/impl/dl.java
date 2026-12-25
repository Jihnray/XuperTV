package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dl implements c8 {
    public final Zi a;
    public final Hf b;

    public dl() {
        this(new Zi(), new Hf());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<Ei> fromModel(cl clVar) {
        C0178v8 c0178v8 = new C0178v8();
        c0178v8.a = 2;
        c0178v8.c = new C0110s8();
        Ei eiFromModel = this.a.fromModel(clVar.b);
        c0178v8.c.b = (C0091r8) eiFromModel.a;
        Ei eiA = this.b.a(clVar.a);
        c0178v8.c.a = (C0024o8) eiA.a;
        return Collections.singletonList(new Ei(c0178v8, new b3(b3.b(eiFromModel, eiA))));
    }

    public dl(Zi zi, Hf hf) {
        this.a = zi;
        this.b = hf;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final cl a(List<Ei> list) {
        throw new UnsupportedOperationException();
    }
}
