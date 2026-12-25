package c8;

import android.os.Build;
import ca.p1;
import eb.e0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class r$c extends kotlin.jvm.internal.l implements ee.l<Boolean, Boolean> {
    final /* synthetic */ r e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r$c(r rVar) {
        super(1);
        this.e = rVar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Boolean invoke(Boolean bool) {
        kotlin.jvm.internal.k.f(bool, "isAlwaysFinish");
        if (bool.booleanValue()) {
            e0 e0Var = e0.a;
            String strO = wa.b.f(e0Var.o()) ? e0Var.o() : e0Var.j();
            String strValueOf = String.valueOf(m2.c.l(this.e.Q4()));
            p1 p1Var = p1.a;
            String str = Build.MODEL;
            kotlin.jvm.internal.k.e(str, "MODEL");
            String str2 = Build.VERSION.RELEASE;
            kotlin.jvm.internal.k.e(str2, "RELEASE");
            p1Var.b(strO, strValueOf, str, str2, "EVENT_NOT_KEEP_ACTIVITIES");
        }
        return bool;
    }
}
