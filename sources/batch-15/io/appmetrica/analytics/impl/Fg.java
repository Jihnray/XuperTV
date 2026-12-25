package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Fg implements ProtobufConverter {
    public final Gn a;
    public final W b;
    public final i6 c;
    public final Cl d;
    public final Ie e;
    public final Je f;

    public Fg() {
        this(new Gn(), new W(new yn()), new i6(), new Cl(), new Ie(), new Je());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Y5 fromModel(Eg eg) {
        Y5 y5 = new Y5();
        y5.f = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(eg.a, y5.f));
        Rn rn = eg.b;
        if (rn != null) {
            Hn hn = rn.a;
            if (hn != null) {
                y5.a = this.a.fromModel(hn);
            }
            V v = rn.b;
            if (v != null) {
                y5.b = this.b.a(v);
            }
            List<El> list = rn.c;
            if (list != null) {
                y5.e = this.d.fromModel(list);
            }
            y5.c = (String) WrapUtils.getOrDefault(rn.g, y5.c);
            y5.d = this.c.a(rn.h);
            if (!TextUtils.isEmpty(rn.d)) {
                y5.i = this.e.fromModel(rn.d);
            }
            if (!TextUtils.isEmpty(rn.e)) {
                y5.j = rn.e.getBytes();
            }
            if (!mo.a(rn.f)) {
                y5.k = this.f.fromModel(rn.f);
            }
        }
        return y5;
    }

    public Fg(Gn gn, W w, i6 i6Var, Cl cl, Ie ie, Je je) {
        this.a = gn;
        this.b = w;
        this.c = i6Var;
        this.d = cl;
        this.e = ie;
        this.f = je;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Eg a(Y5 y5) {
        throw new UnsupportedOperationException();
    }
}
