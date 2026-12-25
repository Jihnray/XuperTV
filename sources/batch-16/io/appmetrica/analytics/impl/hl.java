package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hl implements c8 {
    public final Zi a;

    public hl() {
        this(new Zi());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<Ei> fromModel(gl glVar) {
        C0178v8 c0178v8 = new C0178v8();
        c0178v8.a = 1;
        c0178v8.b = new C0154u8();
        Ei eiFromModel = this.a.fromModel(glVar.a);
        c0178v8.b.a = (C0091r8) eiFromModel.a;
        b3 b3Var = new b3(b3.b(eiFromModel));
        eiFromModel.b.getBytesTruncated();
        return Collections.singletonList(new Ei(c0178v8, b3Var));
    }

    public hl(Zi zi) {
        this.a = zi;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final gl a(List<Ei> list) {
        throw new UnsupportedOperationException();
    }
}
