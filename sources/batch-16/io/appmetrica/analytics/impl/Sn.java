package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sn implements ProtobufConverter {
    public final Gn a;
    public final W b;
    public final i6 c;
    public final Cl d;
    public final Ie e;
    public final Je f;

    public Sn() {
        this(new Gn(), new W(new C0261yn()), new i6(), new Cl(), new Ie(), new Je());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final W5 fromModel(Rn rn) {
        W5 w5 = new W5();
        Hn hn = rn.a;
        if (hn != null) {
            w5.a = this.a.a(hn);
        }
        V v = rn.b;
        if (v != null) {
            w5.b = this.b.fromModel(v);
        }
        List list = rn.c;
        if (list != null) {
            w5.e = this.d.a(list);
        }
        String str = rn.g;
        if (str != null) {
            w5.c = str;
        }
        w5.d = this.c.a(rn.h);
        if (!TextUtils.isEmpty(rn.d)) {
            w5.h = this.e.a(rn.d);
        }
        if (!TextUtils.isEmpty(rn.e)) {
            w5.i = rn.e.getBytes();
        }
        if (!mo.a(rn.f)) {
            w5.j = this.f.a(rn.f);
        }
        return w5;
    }

    public Sn(Gn gn, W w, i6 i6Var, Cl cl, Ie ie, Je je) {
        this.b = w;
        this.a = gn;
        this.c = i6Var;
        this.d = cl;
        this.e = ie;
        this.f = je;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Rn a(W5 w5) {
        throw new UnsupportedOperationException();
    }
}
