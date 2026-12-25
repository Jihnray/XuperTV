package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j3 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f74d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f75e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ m3 f76f;

    j3(m3 m3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f76f = m3Var;
        this.a = i;
        this.b = str;
        this.c = obj;
        this.f74d = obj2;
        this.f75e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a4 a4VarF = ((j5) this.f76f).a.F();
        if (!a4VarF.n()) {
            Log.println(6, this.f76f.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        m3 m3Var = this.f76f;
        if (m3Var.c == 0) {
            if (((j5) m3Var).a.z().H()) {
                m3 m3Var2 = this.f76f;
                ((j5) m3Var2).a.d();
                m3Var2.c = 'C';
            } else {
                m3 m3Var3 = this.f76f;
                ((j5) m3Var3).a.d();
                m3Var3.c = 'c';
            }
        }
        m3 m3Var4 = this.f76f;
        if (m3Var4.f98d < 0) {
            ((j5) m3Var4).a.z().q();
            m3Var4.f98d = 73000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.a);
        m3 m3Var5 = this.f76f;
        String strSubstring = "2" + cCharAt + m3Var5.c + m3Var5.f98d + ":" + m3.A(true, this.b, this.c, this.f74d, this.f75e);
        if (strSubstring.length() > 1024) {
            strSubstring = this.b.substring(0, 1024);
        }
        y3 y3Var = a4VarF.d;
        if (y3Var != null) {
            y3Var.b(strSubstring, 1L);
        }
    }
}
