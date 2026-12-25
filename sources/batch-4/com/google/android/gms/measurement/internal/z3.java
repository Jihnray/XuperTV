package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z3 {
    private final String a;
    private boolean b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ a4 f212d;

    public z3(a4 a4Var, String str, String str2) {
        this.f212d = a4Var;
        a4.n.e(str);
        this.a = str;
    }

    public final String a() {
        if (!this.b) {
            this.b = true;
            this.c = this.f212d.o().getString(this.a, null);
        }
        return this.c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f212d.o().edit();
        editorEdit.putString(this.a, str);
        editorEdit.apply();
        this.c = str;
    }
}
