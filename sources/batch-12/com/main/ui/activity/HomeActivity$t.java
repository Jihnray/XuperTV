package com.main.ui.activity;

import android.content.Intent;
import ca.y;
import com.mine.ui.activity.UserCenterActivity;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$t extends l implements ee.a<t> {
    final /* synthetic */ HomeActivity e;

    static final class a extends l implements ee.l<Intent, Intent> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 0);
            k.e(intentPutExtra, "it.putExtra(UserCenterActivity.TYPE,0)");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$t(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    public final void b() {
        y.d(y.a, this.e.H4(), UserCenterActivity.class, null, a.e, 2, null);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
