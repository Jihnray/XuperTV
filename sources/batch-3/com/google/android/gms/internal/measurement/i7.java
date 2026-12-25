package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i7 implements Serializable, h7 {
    final h7 a;
    volatile transient boolean b;

    @CheckForNull
    transient Object c;

    @Override // com.google.android.gms.internal.measurement.h7
    public final Object b() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    Object objB = this.a.b();
                    this.c = objB;
                    this.b = true;
                    return objB;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.b) {
            obj = "<supplier that returned " + this.c + ">";
        } else {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    i7(h7 h7Var) {
        h7Var.getClass();
        this.a = h7Var;
    }
}
