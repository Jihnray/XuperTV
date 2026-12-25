package com.main.ui.activity;

import android.view.View;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$j extends l implements ee.l<View, t> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$j(HomeActivity homeActivity) {
        super(1);
        this.e = homeActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(HomeActivity homeActivity, View view) {
        k.f(homeActivity, "this$0");
        k.f(view, "$targetView");
        HomeActivity.l6(homeActivity, view);
    }

    public final void d(final View view) {
        k.f(view, "targetView");
        final HomeActivity homeActivity = this.e;
        view.post(new Runnable() { // from class: com.main.ui.activity.b
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity$j.e(homeActivity, view);
            }
        });
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d((View) obj);
        return t.a;
    }
}
