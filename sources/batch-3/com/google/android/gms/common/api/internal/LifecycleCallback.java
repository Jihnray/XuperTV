package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import z3.f0;
import z3.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LifecycleCallback {
    protected final z3.e a;

    protected LifecycleCallback(z3.e eVar) {
        this.a = eVar;
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void e(int i, int i2, Intent intent) {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Bundle bundle) {
    }

    public void j() {
    }

    public void k() {
    }

    public static z3.e c(Activity activity) {
        return d(new z3.d(activity));
    }

    @Keep
    private static z3.e getChimeraLifecycleFragmentImpl(z3.d dVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity activityM3 = this.a.m3();
        a4.n.i(activityM3);
        return activityM3;
    }

    protected static z3.e d(z3.d dVar) {
        if (dVar.d()) {
            return h0.l9(dVar.b());
        }
        if (dVar.c()) {
            return f0.c(dVar.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }
}
