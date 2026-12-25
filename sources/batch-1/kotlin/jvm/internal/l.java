package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l<R> implements h<R>, Serializable {
    private final int arity;

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public l(int i) {
        this.arity = i;
    }

    public String toString() {
        String strG = x.g(this);
        k.e(strG, "renderLambdaToString(this)");
        return strG;
    }
}
