package ca;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$string;
import com.module.view.MyWebView;
import com.open.leanback.widget.GridLayoutManager;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 {
    public static final void d(View view, final ee.l<? super View, td.t> lVar, long j) {
        kotlin.jvm.internal.k.f(view, "<this>");
        kotlin.jvm.internal.k.f(lVar, "listener");
        final d0 d0Var = new d0(j);
        view.setOnClickListener(new View.OnClickListener() { // from class: ca.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c0.f(d0Var, lVar, view2);
            }
        });
    }

    public static /* synthetic */ void e(View view, ee.l lVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 1000;
        }
        d(view, lVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(d0 d0Var, ee.l lVar, View view) {
        kotlin.jvm.internal.k.f(d0Var, "$bean");
        kotlin.jvm.internal.k.f(lVar, "$listener");
        if (System.currentTimeMillis() - d0Var.b() > d0Var.a()) {
            kotlin.jvm.internal.k.e(view, "it");
            lVar.invoke(view);
        }
        d0Var.c(System.currentTimeMillis());
    }

    public static final boolean g(Context context) {
        kotlin.jvm.internal.k.f(context, "<this>");
        if (MyWebView.b.c()) {
            return false;
        }
        try {
            new MyWebView(context, null, 0, 6, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return !MyWebView.b.c();
    }

    public static final boolean h(String str, Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (wa.b.c(str)) {
            return false;
        }
        kotlin.jvm.internal.k.c(str);
        if (!me.l.t(str, "urlOpen=out", false, 2, null)) {
            if (!g(context)) {
                return false;
            }
            m9.h0 h0Var = new m9.h0();
            Bundle bundle = new Bundle();
            bundle.putString("extra_visit_link", str);
            h0Var.T8(bundle);
            androidx.fragment.app.o oVarA4 = ((androidx.appcompat.app.c) context).a4();
            kotlin.jvm.internal.k.e(oVarA4, "context as AppCompatActi…y).supportFragmentManager");
            h0Var.B9(oVarA4, "float_web_dialog");
            return true;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(Uri.parse(str));
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            o1 o1Var = o1.a;
            String string = context.getResources().getString(R$string.error_hint_no_browser);
            kotlin.jvm.internal.k.e(string, "context.resources.getStr…ng.error_hint_no_browser)");
            o1.d(o1Var, context, string, 0, 0, 12, null);
            return true;
        }
    }

    public static final String i(String str) {
        List listE;
        String str2 = "";
        if (str != null && !kotlin.jvm.internal.k.a(str, "")) {
            List listF = new me.j(";").f(str, 0);
            if (listF.isEmpty()) {
                listE = ud.j.e();
                break;
            }
            ListIterator listIterator = listF.listIterator(listF.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listE = ud.j.e();
                    break;
                }
                if (!(((String) listIterator.previous()).length() == 0)) {
                    listE = ud.j.P(listF, listIterator.nextIndex() + 1);
                    break;
                }
            }
            for (String str3 : (String[]) listE.toArray(new String[0])) {
                str2 = str2 + '*' + str3 + '\n';
            }
        }
        return str2;
    }

    public static final <TranscodeType> com.bumptech.glide.k<TranscodeType> j(com.bumptech.glide.k<TranscodeType> kVar, String str) {
        kotlin.jvm.internal.k.f(kVar, "<this>");
        String strA = c3.e.a(str, "key_poster");
        com.bumptech.glide.k<TranscodeType> kVarH0 = kVar.H0(strA != null ? r(strA) : null);
        kotlin.jvm.internal.k.e(kVarH0, "this.load(url)");
        return kVarH0;
    }

    public static final com.bumptech.glide.k<Drawable> k(com.bumptech.glide.l lVar, String str, boolean z) {
        kotlin.jvm.internal.k.f(lVar, "<this>");
        q1.i iVarR = str != null ? r(str) : null;
        if (z) {
            String strA = c3.e.a(str, "key_poster");
            iVarR = strA != null ? r(strA) : null;
        }
        com.bumptech.glide.k<Drawable> kVarM = lVar.m(iVarR);
        kotlin.jvm.internal.k.e(kVarM, "this.load(url)");
        return kVarM;
    }

    public static /* synthetic */ com.bumptech.glide.k l(com.bumptech.glide.l lVar, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return k(lVar, str, z);
    }

    public static final void m(View view, final View.OnClickListener onClickListener) {
        kotlin.jvm.internal.k.f(view, "<this>");
        kotlin.jvm.internal.k.f(onClickListener, "listener");
        final kotlin.jvm.internal.v vVar = new kotlin.jvm.internal.v();
        view.setOnClickListener(new View.OnClickListener() { // from class: ca.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c0.n(vVar, onClickListener, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(kotlin.jvm.internal.v vVar, View.OnClickListener onClickListener, View view) {
        kotlin.jvm.internal.k.f(vVar, "$lastTime");
        kotlin.jvm.internal.k.f(onClickListener, "$listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - vVar.a > 500) {
            vVar.a = jCurrentTimeMillis;
            onClickListener.onClick(view);
        }
    }

    public static final void o(final com.open.leanback.widget.a aVar, final boolean z, final boolean z2, final ee.l<? super MotionEvent, td.t> lVar) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        final kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        aVar.setOnTouchInterceptListener(new com.open.leanback.widget.a.g() { // from class: ca.z
            @Override // com.open.leanback.widget.a.g
            public final boolean a(MotionEvent motionEvent) {
                return c0.q(lVar, sVar, aVar, z, z2, motionEvent);
            }
        });
    }

    public static /* synthetic */ void p(com.open.leanback.widget.a aVar, boolean z, boolean z2, ee.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            lVar = null;
        }
        o(aVar, z, z2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(ee.l lVar, kotlin.jvm.internal.s sVar, com.open.leanback.widget.a aVar, boolean z, boolean z2, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(sVar, "$setupTouchListConfig");
        kotlin.jvm.internal.k.f(aVar, "$this_setupTouchListConfig");
        if (lVar != null) {
            kotlin.jvm.internal.k.e(motionEvent, "it");
            lVar.invoke(motionEvent);
        }
        if (sVar.a) {
            return false;
        }
        RecyclerView.p layoutManager = aVar.getLayoutManager();
        kotlin.jvm.internal.k.d(layoutManager, "null cannot be cast to non-null type com.open.leanback.widget.GridLayoutManager");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        if (z) {
            gridLayoutManager.T0(true);
        }
        if (z2) {
            gridLayoutManager.U0(true);
        }
        gridLayoutManager.R0(1);
        sVar.a = true;
        return false;
    }

    public static final q1.i r(String str) {
        kotlin.jvm.internal.k.f(str, "<this>");
        try {
            return new q1.i(str, new q1.l.a().a("ReqSource", "own").c());
        } catch (Exception unused) {
            return null;
        }
    }
}
