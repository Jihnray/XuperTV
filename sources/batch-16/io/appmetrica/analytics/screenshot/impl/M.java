package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M implements Converter {
    public final Y a;

    public M() {
        this(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final S fromModel(J j) {
        S s = new S();
        s.a = j.a;
        W w = j.b;
        s.b = w != null ? this.a.fromModel(w) : null;
        return s;
    }

    public M(Y y) {
        this.a = y;
    }

    public /* synthetic */ M(Y y, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new Y(null, null, null, 7, null) : y);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final J toModel(S s) {
        return new J(s.a, this.a.toModel(s.b));
    }
}
