package com.google.android.gms.internal.measurement;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z5 extends x6 {
    private final Context a;
    private final h7 b;

    @Override // com.google.android.gms.internal.measurement.x6
    final Context a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.x6
    @Nullable
    final h7 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        h7 h7Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x6) {
            x6 x6Var = (x6) obj;
            if (this.a.equals(x6Var.a()) && ((h7Var = this.b) != null ? h7Var.equals(x6Var.b()) : x6Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        h7 h7Var = this.b;
        return iHashCode ^ (h7Var == null ? 0 : h7Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }

    z5(Context context, @Nullable h7 h7Var) {
        if (context != null) {
            this.a = context;
            this.b = h7Var;
            return;
        }
        throw new NullPointerException("Null context");
    }
}
