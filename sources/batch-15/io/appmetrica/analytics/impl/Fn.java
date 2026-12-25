package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ValidationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Fn implements to {
    public final to a;

    @Override // io.appmetrica.analytics.impl.to
    public final ro a(Object obj) {
        ro roVarA = this.a.a(obj);
        if (roVarA.a) {
            return roVarA;
        }
        throw new ValidationException(roVarA.b);
    }

    public Fn(to toVar) {
        this.a = toVar;
    }

    public final to a() {
        return this.a;
    }
}
