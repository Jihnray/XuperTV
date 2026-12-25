package ec;

import android.graphics.Bitmap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l$a implements zb.b {
    l$a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(int i, String str) {
        kotlin.jvm.internal.k.f(str, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).c(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(int i, String str, String str2, int i2, String str3) {
        kotlin.jvm.internal.k.f(str, "$obj");
        kotlin.jvm.internal.k.f(str2, "$action");
        kotlin.jvm.internal.k.f(str3, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).f(i, str, str2, i2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(boolean z, Bitmap bitmap, String str) {
        kotlin.jvm.internal.k.f(str, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).i(z, bitmap, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(int i, long j, String str) {
        kotlin.jvm.internal.k.f(str, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).h(i, j, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(int i, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "$type");
        kotlin.jvm.internal.k.f(str2, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).d(i, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).l(z, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(int i, int i2, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "$player");
        kotlin.jvm.internal.k.f(str2, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).j(i, i2, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int i, int i2, int i3, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "$type");
        kotlin.jvm.internal.k.f(str2, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).m(i, i2, i3, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(int i, long j, String str) {
        kotlin.jvm.internal.k.f(str, "$name");
        Iterator it = l.b().iterator();
        while (it.hasNext()) {
            ((zb.b) it.next()).e(i, j, str);
        }
    }

    public void c(final int i, final String str) {
        kotlin.jvm.internal.k.f(str, "name");
        l.a().post(new Runnable() { // from class: ec.i
            @Override // java.lang.Runnable
            public final void run() {
                l$a.A(i, str);
            }
        });
    }

    public void d(final int i, final String str, final String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "name");
        l.a().post(new Runnable() { // from class: ec.k
            @Override // java.lang.Runnable
            public final void run() {
                l$a.v(i, str, str2);
            }
        });
    }

    public void e(final int i, final long j, final String str) {
        kotlin.jvm.internal.k.f(str, "name");
        l.a().post(new Runnable() { // from class: ec.f
            @Override // java.lang.Runnable
            public final void run() {
                l$a.z(i, j, str);
            }
        });
    }

    public void f(final int i, final String str, final String str2, final int i2, final String str3) {
        kotlin.jvm.internal.k.f(str, "obj");
        kotlin.jvm.internal.k.f(str2, "action");
        kotlin.jvm.internal.k.f(str3, "name");
        l.a().post(new Runnable() { // from class: ec.c
            @Override // java.lang.Runnable
            public final void run() {
                l$a.B(i, str, str2, i2, str3);
            }
        });
    }

    public xb.d g(xb.c cVar, String str) {
        kotlin.jvm.internal.k.f(cVar, "playStatus");
        kotlin.jvm.internal.k.f(str, "name");
        Iterator it = l.b().iterator();
        xb.d dVar = null;
        while (it.hasNext()) {
            xb.d dVarG = ((zb.b) it.next()).g(cVar, str);
            if (dVarG != null) {
                dVar = dVarG;
            }
        }
        return dVar;
    }

    public void h(final int i, final long j, final String str) {
        kotlin.jvm.internal.k.f(str, "name");
        l.a().post(new Runnable() { // from class: ec.g
            @Override // java.lang.Runnable
            public final void run() {
                l$a.u(i, j, str);
            }
        });
    }

    public void i(final boolean z, final Bitmap bitmap, final String str) {
        kotlin.jvm.internal.k.f(str, "name");
        l.a().post(new Runnable() { // from class: ec.e
            @Override // java.lang.Runnable
            public final void run() {
                l$a.t(z, bitmap, str);
            }
        });
    }

    public void j(final int i, final int i2, final String str, final String str2) {
        kotlin.jvm.internal.k.f(str, "player");
        kotlin.jvm.internal.k.f(str2, "name");
        l.a().post(new Runnable() { // from class: ec.j
            @Override // java.lang.Runnable
            public final void run() {
                l$a.x(i, i2, str, str2);
            }
        });
    }

    public void l(final boolean z, final String str) {
        kotlin.jvm.internal.k.f(str, "name");
        l.a().post(new Runnable() { // from class: ec.d
            @Override // java.lang.Runnable
            public final void run() {
                l$a.w(z, str);
            }
        });
    }

    public void m(final int i, final int i2, final int i3, final String str, final String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "name");
        l.a().post(new Runnable() { // from class: ec.h
            @Override // java.lang.Runnable
            public final void run() {
                l$a.y(i, i2, i3, str, str2);
            }
        });
    }
}
