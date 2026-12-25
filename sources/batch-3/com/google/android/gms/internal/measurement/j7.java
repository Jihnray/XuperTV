package com.google.android.gms.internal.measurement;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j7 implements h7 {

    @CheckForNull
    volatile h7 a;
    volatile boolean b;

    @CheckForNull
    Object c;

    @Override // com.google.android.gms.internal.measurement.h7
    public final Object b() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    h7 h7Var = this.a;
                    h7Var.getClass();
                    Object objB = h7Var.b();
                    this.c = objB;
                    this.b = true;
                    this.a = null;
                    return objB;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    j7(h7 h7Var) {
        h7Var.getClass();
        this.a = h7Var;
    }
}
