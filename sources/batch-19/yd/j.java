package yd;

import kotlin.jvm.internal.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j extends i implements kotlin.jvm.internal.h<Object> {
    private final int b;

    public int getArity() {
        return this.b;
    }

    public j(int i, wd.d<Object> dVar) {
        super(dVar);
        this.b = i;
    }

    @Override // yd.a
    public String toString() {
        if (d() == null) {
            String strF = x.f(this);
            kotlin.jvm.internal.k.e(strF, "renderLambdaToString(this)");
            return strF;
        }
        return super.toString();
    }
}
