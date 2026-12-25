package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.bytedance.boost_multidex.BuildConfig;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w6 {
    final String a;
    final Uri b;
    final String c;
    final String d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;

    private w6(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5, @Nullable e7 e7Var) {
        this.a = null;
        this.b = uri;
        this.c = BuildConfig.FLAVOR;
        this.d = BuildConfig.FLAVOR;
        this.e = z;
        this.f = false;
        this.g = z4;
        this.h = false;
    }

    public final w6 a() {
        return new w6(null, this.b, this.c, this.d, this.e, false, true, false, null);
    }

    public w6(Uri uri) {
        this(null, uri, BuildConfig.FLAVOR, BuildConfig.FLAVOR, false, false, false, false, null);
    }

    public final w6 b() {
        if (this.c.isEmpty()) {
            return new w6(null, this.b, this.c, this.d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final a7 c(String str, double d) {
        return new u6(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final a7 e(String str, String str2) {
        return new v6(this, str, str2, true);
    }

    public final a7 d(String str, long j) {
        return new s6(this, str, Long.valueOf(j), true);
    }

    public final a7 f(String str, boolean z) {
        return new t6(this, str, Boolean.valueOf(z), true);
    }
}
