package com.live.view;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R$id;
import f7.g0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends PopupWindow implements g0.a {
    private final Context a;
    private String b;
    private ArrayList<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g0 f392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f394f;
    private a g;
    private final Handler h;

    public interface a {
        void a(int i, String str);
    }

    public static final class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            if (message.what == 200) {
                h.this.dismiss();
            }
        }
    }

    private final void b() {
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        View viewFindViewById = getContentView().findViewById(R$id.mSubtitleRec);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f393e = recyclerView;
        g0 g0Var = null;
        if (recyclerView == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.f393e;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(null);
        RecyclerView recyclerView3 = this.f393e;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
        g0 g0Var2 = new g0(this.a);
        this.f392d = g0Var2;
        g0Var2.setHasStableIds(true);
        RecyclerView recyclerView4 = this.f393e;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView4 = null;
        }
        g0 g0Var3 = this.f392d;
        if (g0Var3 == null) {
            kotlin.jvm.internal.k.u("mApter");
            g0Var3 = null;
        }
        recyclerView4.setAdapter(g0Var3);
        g0 g0Var4 = this.f392d;
        if (g0Var4 == null) {
            kotlin.jvm.internal.k.u("mApter");
        } else {
            g0Var = g0Var4;
        }
        g0Var.g(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, View view) {
        super(view, bd.b.j(212), bd.b.j(165));
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(view, "contentView");
        this.a = context;
        this.b = "LivePipPopWindow";
        this.c = new ArrayList<>();
        b();
        this.h = new b();
    }

    @Override // f7.g0.a
    public void a(int i, String str) {
        kotlin.jvm.internal.k.f(str, "operate");
        this.f394f = i;
        a aVar = this.g;
        if (aVar != null) {
            aVar.a(i, str);
        }
        if (i == 0) {
            this.h.removeMessages(200);
            this.h.sendEmptyMessageDelayed(200, 1000L);
        }
    }

    public final void c(ArrayList<String> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "data");
        this.c = arrayList;
        g0 g0Var = this.f392d;
        if (g0Var == null) {
            kotlin.jvm.internal.k.u("mApter");
            g0Var = null;
        }
        g0Var.i(this.c);
    }

    public final void d(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.g = aVar;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.c.size()) {
            return;
        }
        this.f394f = i;
        g0 g0Var = this.f392d;
        if (g0Var == null) {
            kotlin.jvm.internal.k.u("mApter");
            g0Var = null;
        }
        g0Var.h(i);
    }
}
