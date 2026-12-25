package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.bytedance.boost_multidex.BuildConfig;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e6 {
    private final l.i a;

    e6(l.i iVar) {
        this.a = iVar;
    }

    @Nullable
    public final String a(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        if (uri == null) {
            return null;
        }
        l.i iVar = (l.i) this.a.get(uri.toString());
        if (iVar == null) {
            return null;
        }
        return (String) iVar.get(BuildConfig.FLAVOR.concat(String.valueOf(str3)));
    }
}
