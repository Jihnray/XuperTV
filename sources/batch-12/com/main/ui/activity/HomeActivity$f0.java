package com.main.ui.activity;

import android.content.Intent;
import ca.y;
import com.mine.ui.activity.UserCenterActivity;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m9.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$f0 implements i.a {
    final /* synthetic */ HomeActivity a;

    static final class a extends l implements ee.l<Intent, Intent> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 0);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 0)");
            return intentPutExtra;
        }
    }

    HomeActivity$f0(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // m9.i.a
    public void a(i iVar) {
        k.f(iVar, "dialog");
        HomeActivity.y6(this.a, true, true);
    }

    @Override // m9.i.a
    public void b(i iVar) {
        k.f(iVar, "dialog");
        y.d(y.a, this.a.H4(), UserCenterActivity.class, null, a.e, 2, null);
    }
}
