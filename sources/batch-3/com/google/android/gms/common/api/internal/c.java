package com.google.android.gms.common.api.internal;

import y3.a.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c<A extends y3.a.b, ResultT> {
    private final x3.d[] a;
    private final boolean b;
    private final int c;

    public static class a<A extends y3.a.b, ResultT> {
        private z3.i a;
        private x3.d[] c;
        private boolean b = true;
        private int d = 0;

        /* synthetic */ a(z3.a0 a0Var) {
        }

        public a<A, ResultT> b(z3.i<A, v4.i<ResultT>> iVar) {
            this.a = iVar;
            return this;
        }

        public a<A, ResultT> c(boolean z) {
            this.b = z;
            return this;
        }

        public a<A, ResultT> d(x3.d... dVarArr) {
            this.c = dVarArr;
            return this;
        }

        public a<A, ResultT> e(int i) {
            this.d = i;
            return this;
        }

        public c<A, ResultT> a() {
            a4.n.b(this.a != null, "execute parameter required");
            return new s(this, this.c, this.b, this.d);
        }
    }

    protected c(x3.d[] dVarArr, boolean z, int i) {
        this.a = dVarArr;
        boolean z2 = false;
        if (dVarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static <A extends y3.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a2, v4.i<ResultT> iVar);

    public boolean c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final x3.d[] e() {
        return this.a;
    }
}
