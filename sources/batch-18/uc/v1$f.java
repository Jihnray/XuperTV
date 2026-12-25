package uc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$f extends kotlin.jvm.internal.l implements ee.l<View, td.t> {
    public static final v1$f e = new v1$f();

    v1$f() {
        super(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
    }

    public final void d(View view) {
        kotlin.jvm.internal.k.f(view, "targetView");
        view.post(new Runnable() { // from class: uc.w1
            @Override // java.lang.Runnable
            public final void run() {
                v1$f.e();
            }
        });
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d((View) obj);
        return td.t.a;
    }
}
