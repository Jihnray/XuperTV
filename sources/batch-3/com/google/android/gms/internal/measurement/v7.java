package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class v7 implements Comparator {
    v7() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        e8 e8Var = (e8) obj;
        e8 e8Var2 = (e8) obj2;
        u7 u7Var = new u7(e8Var);
        u7 u7Var2 = new u7(e8Var2);
        while (u7Var.hasNext() && u7Var2.hasNext()) {
            int iCompareTo = Integer.valueOf(u7Var.b() & 255).compareTo(Integer.valueOf(u7Var2.b() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(e8Var.h()).compareTo(Integer.valueOf(e8Var2.h()));
    }
}
