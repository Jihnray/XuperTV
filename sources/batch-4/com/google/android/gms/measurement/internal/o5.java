package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o5 {
    final Context a;
    String b;
    String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f125f;
    com.google.android.gms.internal.measurement.q1 g;
    boolean h;
    final Long i;
    String j;

    public o5(Context context, com.google.android.gms.internal.measurement.q1 q1Var, Long l2) {
        this.h = true;
        a4.n.i(context);
        Context applicationContext = context.getApplicationContext();
        a4.n.i(applicationContext);
        this.a = applicationContext;
        this.i = l2;
        if (q1Var != null) {
            this.g = q1Var;
            this.b = q1Var.f;
            this.c = q1Var.e;
            this.f123d = q1Var.d;
            this.h = q1Var.c;
            this.f125f = q1Var.b;
            this.j = q1Var.h;
            Bundle bundle = q1Var.g;
            if (bundle != null) {
                this.f124e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
