package uc;

import android.content.Intent;
import com.vod.ui.activity.FilterActivity;
import com.vod.ui.activity.VodSearchActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
    final /* synthetic */ v1 e;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "intent");
            Intent intentPutExtra = intent.putExtra("vod_type", "");
            kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(VodSearc…ctivity.KEY_VOD_TYPE, \"\")");
            return intentPutExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1$b(v1 v1Var) {
        super(1);
        this.e = v1Var;
    }

    public final void b(int i) {
        if (i == 0) {
            ca.y.d(ca.y.a, this.e.H4(), VodSearchActivity.class, null, a.e, 2, null);
        } else {
            if (i != 6) {
                return;
            }
            ca.y.a.b(this.e.H4(), FilterActivity.class);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Number) obj).intValue());
        return td.t.a;
    }
}
