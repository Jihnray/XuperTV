package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u3 {
    private final String a;
    private final boolean b;
    private boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ a4 f179e;

    public u3(a4 a4Var, String str, boolean z) {
        this.f179e = a4Var;
        a4.n.e(str);
        this.a = str;
        this.b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f179e.o().edit();
        editorEdit.putBoolean(this.a, z);
        editorEdit.apply();
        this.f178d = z;
    }

    public final boolean b() {
        if (!this.c) {
            this.c = true;
            this.f178d = this.f179e.o().getBoolean(this.a, this.b);
        }
        return this.f178d;
    }
}
