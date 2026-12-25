package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k7 implements Serializable, h7 {
    final Object a;

    k7(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.h7
    public final Object b() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof k7)) {
            return false;
        }
        Object obj2 = this.a;
        Object obj3 = ((k7) obj).a;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.a + ")";
    }
}
