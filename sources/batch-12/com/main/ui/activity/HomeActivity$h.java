package com.main.ui.activity;

import android.view.KeyEvent;
import ca.z0;
import kotlin.jvm.internal.k;
import z0.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$h implements z0.a {
    final /* synthetic */ HomeActivity a;

    @Override // ca.z0.a
    public void a(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
    }

    HomeActivity$h(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // ca.z0.a
    public void b(boolean z, boolean z2, String str) {
        k.f(str, "errCode");
        h.q.a().s();
    }
}
