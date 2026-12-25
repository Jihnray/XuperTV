package ca;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d1 {
    public static final d1 a = new d1();
    private static m9.a1 b;
    private static m9.c1 c;

    private d1() {
    }

    public final void c(androidx.fragment.app.o oVar, m9.c.a aVar) {
    }

    public final void k(androidx.fragment.app.o oVar) {
    }

    public final void l(androidx.fragment.app.o oVar) {
    }

    public final void a(androidx.fragment.app.o oVar, String str) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(str, "tag");
        Fragment fragmentH0 = oVar.h0(str);
        if (fragmentH0 instanceof e9.e) {
            ((e9.e) fragmentH0).n9();
        }
    }

    public final boolean b() {
        m9.a1 a1Var = b;
        return a1Var != null && a1Var.B7();
    }

    public final m9.i d(androidx.fragment.app.o oVar, String str, String str2, String str3, boolean z, m9.i.a aVar, boolean z2, String str4, boolean z3) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(str, "msg");
        kotlin.jvm.internal.k.f(str2, "firstStr");
        kotlin.jvm.internal.k.f(str3, "secondStr");
        kotlin.jvm.internal.k.f(aVar, "callback");
        kotlin.jvm.internal.k.f(str4, "titleStr");
        m9.i iVar = new m9.i();
        iVar.H9(str, str2, str3, str4);
        iVar.F9(z);
        iVar.G9(aVar);
        iVar.I9(z2);
        if (z3) {
            iVar.B9(oVar, "CommonTipDialog");
        }
        return iVar;
    }

    public final void f(androidx.fragment.app.o oVar, int i, ee.l<? super Boolean, td.t> lVar) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(lVar, "callBack");
        m9.l lVar2 = new m9.l();
        Bundle bundle = new Bundle();
        bundle.putInt("extra_play_time", i);
        lVar2.T8(bundle);
        lVar2.K9(lVar);
        lVar2.B9(oVar, "ContinuePlayDialog");
    }

    public final void g(androidx.fragment.app.o oVar, boolean z, boolean z2, ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(aVar, "callback");
        m9.s sVar = new m9.s(z, z2);
        sVar.K9(aVar);
        sVar.B9(oVar, "CrStatusChangedTipsDialog");
    }

    public final void h(androidx.fragment.app.o oVar, Context context) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(context, "context");
        new m9.s0(context).B9(oVar, "ModifyParentControlPwdDialog");
    }

    public final m9.t0 i(androidx.fragment.app.o oVar, String str, String str2, String str3, boolean z, m9.t0.a aVar, boolean z2, String str4, boolean z3) {
        kotlin.jvm.internal.k.f(oVar, "fragmentManager");
        kotlin.jvm.internal.k.f(str, "msg");
        kotlin.jvm.internal.k.f(str2, "firstStr");
        kotlin.jvm.internal.k.f(str3, "secondStr");
        kotlin.jvm.internal.k.f(aVar, "callback");
        kotlin.jvm.internal.k.f(str4, "titleStr");
        m9.t0 t0Var = new m9.t0();
        t0Var.H9(str, str2, str3, str4);
        t0Var.F9(z);
        t0Var.G9(aVar);
        t0Var.I9(z2);
        if (z3) {
            t0Var.B9(oVar, "NewCommonTipDialog");
        }
        return t0Var;
    }
}
