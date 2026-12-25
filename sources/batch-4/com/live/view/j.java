package com.live.view;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R$id;
import f7.j0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j extends PopupWindow implements j0.a {
    private final Context a;
    private ArrayList<String> b;
    private j0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f400f;

    public interface a {
        void f(int i, String str);
    }

    private final void b() {
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        View viewFindViewById = getContentView().findViewById(R$id.mSubtitleRec);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f398d = recyclerView;
        j0 j0Var = null;
        if (recyclerView == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.f398d;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(null);
        RecyclerView recyclerView3 = this.f398d;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
        j0 j0Var2 = new j0(this.a);
        this.c = j0Var2;
        j0Var2.setHasStableIds(true);
        RecyclerView recyclerView4 = this.f398d;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.k.u("mRecycler");
            recyclerView4 = null;
        }
        j0 j0Var3 = this.c;
        if (j0Var3 == null) {
            kotlin.jvm.internal.k.u("mApter");
            j0Var3 = null;
        }
        recyclerView4.setAdapter(j0Var3);
        j0 j0Var4 = this.c;
        if (j0Var4 == null) {
            kotlin.jvm.internal.k.u("mApter");
        } else {
            j0Var = j0Var4;
        }
        j0Var.g(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, View view) {
        super(view, bd.b.j(180), bd.b.j(168));
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(view, "contentView");
        this.a = context;
        this.b = new ArrayList<>();
        b();
    }

    @Override // f7.j0.a
    public void a(int i) {
        this.f399e = i;
        a aVar = this.f400f;
        if (aVar != null) {
            String str = this.b.get(i);
            kotlin.jvm.internal.k.e(str, "mList[position]");
            aVar.f(i, str);
        }
        dismiss();
    }

    public final void c(ArrayList<String> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "data");
        this.b = arrayList;
        Log.d("VideoSizePopWindow", "setVideoSizeData size = " + arrayList.size());
        j0 j0Var = this.c;
        if (j0Var == null) {
            kotlin.jvm.internal.k.u("mApter");
            j0Var = null;
        }
        j0Var.i(this.b);
    }

    public final void d(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.f400f = aVar;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.b.size()) {
            return;
        }
        this.f399e = i;
        j0 j0Var = this.c;
        if (j0Var == null) {
            kotlin.jvm.internal.k.u("mApter");
            j0Var = null;
        }
        j0Var.h(i);
    }
}
