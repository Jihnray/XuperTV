package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i implements DynamiteModule.b {
    i() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c */
    /* JADX WARN: Code duplicated, block: B:8:0x001e */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 */
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0005b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0005b c0005b = new DynamiteModule.b.C0005b();
        c0005b.a = aVar.b(context, str);
        int iA = aVar.a(context, str, true);
        c0005b.b = iA;
        int i = c0005b.a;
        if (i == 0) {
            i = 0;
            if (iA == 0) {
                c0005b.c = 0;
            } else if (iA >= i) {
                c0005b.c = 1;
            } else {
                c0005b.c = -1;
            }
        } else if (iA >= i) {
            c0005b.c = 1;
        } else {
            c0005b.c = -1;
        }
        return c0005b;
    }
}
