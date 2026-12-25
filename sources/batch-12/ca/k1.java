package ca;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k1 {
    public static final k1 a = new k1();
    private static m9.x b;

    private k1() {
    }

    public static /* synthetic */ void c(k1 k1Var, Context context, String str, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        k1Var.b(context, str, bool);
    }

    public final void a() {
        m9.x xVar = b;
        if (xVar != null) {
            if ((xVar != null ? xVar.O6() : null) != null) {
                m9.x xVar2 = b;
                if (xVar2 != null) {
                    xVar2.n9();
                }
                b = null;
            }
        }
    }

    public final void b(Context context, String str, Boolean bool) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "errorMsg");
        if (wa.b.f(str)) {
            a();
            if (b == null) {
                b = new m9.x();
            }
            m9.x xVar = b;
            if (xVar != null) {
                xVar.I9(str);
            }
            m9.x xVar2 = b;
            if (xVar2 != null) {
                xVar2.G9(bool);
            }
            m9.x xVar3 = b;
            if (xVar3 != null) {
                androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
                kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
                xVar3.B9(oVarA4, "ErrorMsgDialog");
            }
        }
    }
}
