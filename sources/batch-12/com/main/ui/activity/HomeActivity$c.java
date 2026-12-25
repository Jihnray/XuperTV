package com.main.ui.activity;

import android.content.Intent;
import ca.p1;
import ca.y;
import com.mine.ui.activity.UserCenterActivity;
import com.vod.ui.activity.FilterActivity;
import com.vod.ui.activity.VodSearchActivity;
import eb.e0;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$c extends l implements ee.l<Integer, t> {
    final /* synthetic */ HomeActivity e;

    static final class a extends l implements ee.l<Intent, Intent> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("vod_type", "");
            k.e(intentPutExtra, "intent.putExtra(VodSearc…ctivity.KEY_VOD_TYPE, \"\")");
            return intentPutExtra;
        }
    }

    static final class b extends l implements ee.l<Intent, Intent> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 1);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 3)");
            return intentPutExtra;
        }
    }

    static final class c extends l implements ee.l<Intent, Intent> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 1);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 2)");
            return intentPutExtra;
        }
    }

    static final class d extends l implements ee.l<Intent, Intent> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 1);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 3)");
            return intentPutExtra;
        }
    }

    static final class e extends l implements ee.l<Intent, Intent> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 1);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 1)");
            return intentPutExtra;
        }
    }

    static final class f extends l implements ee.l<Intent, Intent> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("SELECTED_POSITION", 0);
            k.e(intentPutExtra, "intent.putExtra(com.mine…erCenterActivity.TYPE, 1)");
            return intentPutExtra;
        }
    }

    static final class g extends l implements ee.l<Boolean, t> {
        public static final g e = new g();

        g() {
            super(1);
        }

        public final void b(Boolean bool) {
            k.e(bool, "it");
            if (bool.booleanValue()) {
                p1.a.n(3);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$c(HomeActivity homeActivity) {
        super(1);
        this.e = homeActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        d(((Number) obj).intValue());
        return t.a;
    }

    public final void d(int i) {
        switch (i) {
            case 0:
                p1 p1Var = p1.a;
                p1Var.n(6);
                p1Var.o();
                p1Var.B();
                y.d(y.a, this.e.H4(), VodSearchActivity.class, null, a.e, 2, null);
                break;
            case 1:
                p1.a.n(1);
                y.a.b(this.e.H4(), UserCenterActivity.class);
                break;
            case 2:
                p1.a.n(4);
                e0 e0Var = e0.a;
                if (e0Var.N()) {
                    if (e0Var.M()) {
                        y.d(y.a, this.e.H4(), UserCenterActivity.class, null, b.e, 2, null);
                    } else {
                        y.d(y.a, this.e.H4(), UserCenterActivity.class, null, c.e, 2, null);
                    }
                } else if (e0Var.M()) {
                    y.d(y.a, this.e.H4(), UserCenterActivity.class, null, d.e, 2, null);
                } else {
                    y.d(y.a, this.e.H4(), UserCenterActivity.class, null, e.e, 2, null);
                }
                break;
            case 3:
                p1.a.n(5);
                HomeActivity.z6(this.e);
                break;
            case 4:
                p1.a.n(0);
                y.d(y.a, this.e.H4(), UserCenterActivity.class, null, f.e, 2, null);
                break;
            case 5:
                Observable observableN = new nb.b(this.e).n(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                final g gVar = g.e;
                observableN.subscribe(new Consumer() { // from class: com.main.ui.activity.a
                    public final void accept(Object obj) {
                        HomeActivity$c.e(gVar, obj);
                    }
                });
                break;
            case 6:
                p1 p1Var2 = p1.a;
                p1Var2.n(8);
                p1Var2.i();
                p1Var2.A();
                y.a.b(this.e.H4(), FilterActivity.class);
                break;
        }
    }
}
