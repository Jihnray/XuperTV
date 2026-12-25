package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j3 implements c8 {
    public final k3 a;

    public j3() {
        this(new k3());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final List<Ei> fromModel(i3 i3Var) {
        C0178v8 c0178v8 = new C0178v8();
        c0178v8.e = new e8();
        Ei eiFromModel = this.a.fromModel(i3Var.b);
        c0178v8.e.a = (f8) eiFromModel.a;
        c0178v8.a = i3Var.a;
        return Collections.singletonList(new Ei(c0178v8, new b3(b3.b(eiFromModel))));
    }

    public j3(k3 k3Var) {
        this.a = k3Var;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final i3 a(List<Ei> list) {
        throw new UnsupportedOperationException();
    }
}
