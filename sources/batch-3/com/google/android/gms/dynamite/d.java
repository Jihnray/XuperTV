package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d implements DynamiteModule.b {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0005b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0005b c0005b = new DynamiteModule.b.C0005b();
        int iA = aVar.a(context, str, true);
        c0005b.b = iA;
        if (iA != 0) {
            c0005b.c = 1;
        } else {
            int iB = aVar.b(context, str);
            c0005b.a = iB;
            if (iB != 0) {
                c0005b.c = -1;
            }
        }
        return c0005b;
    }
}
