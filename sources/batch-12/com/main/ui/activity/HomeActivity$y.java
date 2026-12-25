package com.main.ui.activity;

import android.view.View;
import android.view.ViewGroup;
import com.advertlib.bean.AdInfo;
import kotlin.jvm.internal.k;
import m9.d0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$y implements k.a.e {
    final /* synthetic */ HomeActivity a;
    final /* synthetic */ AdInfo b;

    HomeActivity$y(HomeActivity homeActivity, AdInfo adInfo) {
        this.a = homeActivity;
        this.b = adInfo;
    }

    public void a(View view, int i, ViewGroup viewGroup) {
        k.f(view, "view");
        if (this.a.isFinishing()) {
            return;
        }
        d0 d0Var = new d0(this.a.H4(), view);
        d0Var.b(this.b);
        d0Var.show();
    }
}
