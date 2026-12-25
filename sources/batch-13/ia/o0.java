package ia;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o0 extends PopupWindow {
    private Context a;
    public RecyclerView b;
    private c9.l c;
    private a d;

    public interface a {
        void a(int i, String str, String str2);
    }

    public static final class b implements c9.l.b {
        b() {
        }

        public void a(View view, boolean z) {
            kotlin.jvm.internal.k.f(view, "view");
        }
    }

    public static final class c implements c9.l.a {
        c() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            a aVarC = o0.this.c();
            if (aVarC != null) {
                aVarC.a(i, str, str2);
            }
        }
    }

    public static final class d implements c9.l.c {
        d() {
        }

        public boolean a(View view, int i, KeyEvent keyEvent, int i2) {
            kotlin.jvm.internal.k.f(view, "view");
            kotlin.jvm.internal.k.f(keyEvent, "event");
            if (keyEvent.getAction() == 0) {
                if (i == 4) {
                    o0.this.dismiss();
                    return true;
                }
                if (i == 19 && i2 == 1) {
                    o0.this.d().scrollToPosition(0);
                    return true;
                }
            }
            return false;
        }
    }

    public o0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        this.c = new c9.l(context);
        h();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(o0 o0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(o0Var, "this$0");
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        o0Var.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(o0 o0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(o0Var, "this$0");
        if (z && o0Var.d().getChildAt(1) != null && o0Var.c.d() == -1) {
            o0Var.d().getChildAt(1).requestFocus();
        }
    }

    public final a c() {
        return this.d;
    }

    public final RecyclerView d() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.k.u("mRecyclerNation");
        return null;
    }

    public final void e() {
        this.c.i(new b());
        this.c.h(new c());
        this.c.j(new d());
        d().setOnKeyListener(new m0(this));
        d().setOnFocusChangeListener(new n0(this));
    }

    public final void h() {
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.layout_nation_popupwindow, (ViewGroup) null);
        setWidth(bd.b.j(360));
        setHeight(bd.b.j(640));
        setContentView(viewInflate);
        setFocusable(true);
        View viewFindViewById = viewInflate.findViewById(R.id.mRecyclerNation);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        i((RecyclerView) viewFindViewById);
        d().setAdapter(this.c);
        d().setLayoutManager(new LinearLayoutManager(this.a, 1, false));
    }

    public final void i(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "<set-?>");
        this.b = recyclerView;
    }

    public final void j(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.d = aVar;
    }
}
