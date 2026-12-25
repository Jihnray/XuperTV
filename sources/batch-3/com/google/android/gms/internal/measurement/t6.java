package com.google.android.gms.internal.measurement;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t6 extends a7 {
    t6(w6 w6Var, String str, Boolean bool, boolean z) {
        super(w6Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.a7
    @Nullable
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (w5.c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (w5.d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
