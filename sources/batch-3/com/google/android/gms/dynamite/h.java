package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0005b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iA;
        DynamiteModule.b.C0005b c0005b = new DynamiteModule.b.C0005b();
        int iB = aVar.b(context, str);
        c0005b.a = iB;
        int i = 0;
        if (iB != 0) {
            iA = aVar.a(context, str, false);
            c0005b.b = iA;
        } else {
            iA = aVar.a(context, str, true);
            c0005b.b = iA;
        }
        int i2 = c0005b.a;
        if (i2 == 0) {
            if (iA == 0) {
                c0005b.c = 0;
            }
            return c0005b;
        }
        i = i2;
        if (i >= iA) {
            c0005b.c = -1;
        } else {
            c0005b.c = 1;
        }
        return c0005b;
    }
}
