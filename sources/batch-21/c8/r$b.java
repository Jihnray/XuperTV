package c8;

import android.provider.Settings;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class r$b extends kotlin.jvm.internal.l implements ee.l<Integer, Boolean> {
    final /* synthetic */ r e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r$b(r rVar) {
        super(1);
        this.e = rVar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Boolean invoke(Integer num) {
        kotlin.jvm.internal.k.f(num, "it");
        return Boolean.valueOf(num.intValue() == Settings.Global.getInt(this.e.Q4().getContentResolver(), "always_finish_activities", 0));
    }
}
