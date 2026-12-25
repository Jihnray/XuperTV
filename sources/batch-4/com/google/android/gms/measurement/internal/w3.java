package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w3 {
    private final String a;
    private final long b;
    private boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ a4 f199e;

    public w3(a4 a4Var, String str, long j) {
        this.f199e = a4Var;
        a4.n.e(str);
        this.a = str;
        this.b = j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.f198d = this.f199e.o().getLong(this.a, this.b);
        }
        return this.f198d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.f199e.o().edit();
        editorEdit.putLong(this.a, j);
        editorEdit.apply();
        this.f198d = j;
    }
}
