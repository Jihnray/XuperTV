package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 implements ProtobufConverter {
    public final W a;
    public final i6 b;

    public d0() {
        this(new W(new C0261yn()), new i6());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final T5 fromModel(c0 c0Var) {
        T5 t5 = new T5();
        t5.a = this.a.fromModel(c0Var.a);
        String str = c0Var.b;
        if (str != null) {
            t5.b = str;
        }
        t5.c = this.b.a(c0Var.c);
        return t5;
    }

    public d0(W w, i6 i6Var) {
        this.a = w;
        this.b = i6Var;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final c0 a(T5 t5) {
        throw new UnsupportedOperationException();
    }
}
