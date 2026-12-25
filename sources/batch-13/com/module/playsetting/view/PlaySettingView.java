package com.module.playsetting.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import ca.c0;
import com.module.R;
import com.open.leanback.widget.VerticalGridView;
import com.open.leanback.widget.j;
import com.zhy.autolayout.AutoLinearLayout;
import ee.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import t9.i;
import t9.n;
import td.f;
import td.t;
import u9.e;
import u9.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PlaySettingView extends AutoLinearLayout {
    public static final a l = new a(null);
    private int a;
    private ArrayList<u9.b> b;
    private b c;
    private boolean d;
    private final f e;
    private final f f;
    private final u9.f g;
    private final u9.d h;
    private final u9.a i;
    private int j;
    public Map<Integer, View> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public interface b {
        void F3(int i);

        void W(int i);

        void d6(int i);

        void j0(int i);

        void l5(int i);

        void q4(int i);

        void t0(int i);
    }

    public static final class c extends j {
        c() {
        }

        @Override // com.open.leanback.widget.j
        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            int i3;
            RecyclerView.f0 f0VarFindViewHolderForAdapterPosition;
            int i4;
            RecyclerView.f0 f0VarFindViewHolderForAdapterPosition2;
            if (f0Var instanceof v9.b) {
                ((v9.b) f0Var).d(true);
                if (i > PlaySettingView.this.j && (i4 = i - 1) >= 0 && (f0VarFindViewHolderForAdapterPosition2 = PlaySettingView.this.getMGridView().findViewHolderForAdapterPosition(i4)) != null && (f0VarFindViewHolderForAdapterPosition2 instanceof v9.b)) {
                    ((v9.b) f0VarFindViewHolderForAdapterPosition2).d(false);
                }
                if (i < PlaySettingView.this.j && (i3 = i + 1) < PlaySettingView.this.getMAdapter().getItemCount() && (f0VarFindViewHolderForAdapterPosition = PlaySettingView.this.getMGridView().findViewHolderForAdapterPosition(i3)) != null && (f0VarFindViewHolderForAdapterPosition instanceof v9.b)) {
                    ((v9.b) f0VarFindViewHolderForAdapterPosition).a(false);
                }
                PlaySettingView.this.j = i;
            }
        }
    }

    static final class d extends l implements p<Integer, Integer, t> {
        d() {
            super(2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), ((Number) obj2).intValue());
            return t.a;
        }

        public final void b(int i, int i2) {
            switch (i2) {
                case 0:
                    b bVar = PlaySettingView.this.c;
                    if (bVar != null) {
                        bVar.l5(i);
                    }
                    break;
                case 1:
                    b bVar2 = PlaySettingView.this.c;
                    if (bVar2 != null) {
                        bVar2.d6(i);
                    }
                    break;
                case 2:
                    b bVar3 = PlaySettingView.this.c;
                    if (bVar3 != null) {
                        bVar3.F3(i);
                    }
                    break;
                case 3:
                    b bVar4 = PlaySettingView.this.c;
                    if (bVar4 != null) {
                        bVar4.q4(i);
                    }
                    break;
                case 4:
                    b bVar5 = PlaySettingView.this.c;
                    if (bVar5 != null) {
                        bVar5.W(i);
                    }
                    break;
                case 5:
                    b bVar6 = PlaySettingView.this.c;
                    if (bVar6 != null) {
                        bVar6.j0(i);
                    }
                    break;
                case 6:
                    b bVar7 = PlaySettingView.this.c;
                    if (bVar7 != null) {
                        bVar7.t0(i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaySettingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.k = new LinkedHashMap();
        this.a = 1;
        this.b = new ArrayList<>();
        this.d = true;
        this.e = td.g.a(new com.module.playsetting.view.b(this));
        this.f = td.g.a(new com.module.playsetting.view.a(this));
        this.g = new u9.f();
        this.h = new u9.d();
        this.i = new u9.a();
        k(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t9.d getMAdapter() {
        return (t9.d) this.f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VerticalGridView getMGridView() {
        return (VerticalGridView) this.e.getValue();
    }

    private final void k(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.e0, i, 0);
        k.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…SettingView, defStyle, 0)");
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaySettingView_isVod, true);
        typedArrayObtainStyledAttributes.recycle();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        m();
        l();
    }

    public final void i() {
        if (ia.l.P0.b(ia.l.c.n)) {
            return;
        }
        int size = this.b.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.b.get(i2).getType() == 2) {
                i = i2;
            }
        }
        if (i != -1) {
            getMGridView().setSelectedPosition(i);
        }
    }

    public final void n(int i) {
        int size = this.b.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (i == this.b.get(i2).getType()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            this.b.remove(i2);
            getMAdapter().notifyItemRemoved(i2);
        }
    }

    public final void o(u9.b bVar, int i) {
        k.f(bVar, "item");
        int size = this.b.size();
        int size2 = this.b.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (bVar.getType() <= this.b.get(i2).getType()) {
                size = i2;
                break;
            }
        }
        if (this.b.get(size).getType() != i) {
            this.b.add(size, bVar);
            getMAdapter().notifyItemInserted(size);
        } else {
            this.b.remove(size);
            this.b.add(size, bVar);
            getMAdapter().notifyItemChanged(size);
        }
    }

    public final void setPageType(int i) {
        this.a = i;
        getMAdapter().e(i);
    }

    public final void setQualitySelection(int i) {
        ArrayList<u9.b> arrayList = this.b;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            u9.b bVar = arrayList.get(i2);
            RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = getMGridView().findViewHolderForAdapterPosition(i2);
            if ((bVar instanceof e) && f0VarFindViewHolderForAdapterPosition == null) {
                i.f.a(i);
            } else if (f0VarFindViewHolderForAdapterPosition instanceof v9.g) {
                ((v9.g) f0VarFindViewHolderForAdapterPosition).h(i);
            }
            if (i2 == size) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void setSettingFunctionListener(b bVar) {
        k.f(bVar, "listener");
        this.c = bVar;
    }

    public final void setSubtitleSelection(int i) {
        ArrayList<u9.b> arrayList = this.b;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            u9.b bVar = arrayList.get(i2);
            RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = getMGridView().findViewHolderForAdapterPosition(i2);
            if ((bVar instanceof h) && f0VarFindViewHolderForAdapterPosition == null) {
                n.f.a(i);
            } else if (f0VarFindViewHolderForAdapterPosition instanceof v9.k) {
                ((v9.k) f0VarFindViewHolderForAdapterPosition).g(i);
            }
            if (i2 == size) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final void l() {
        String[] stringArray = getContext().getResources().getStringArray(R.array.play_setting_play_ratio);
        k.e(stringArray, "context.resources.getStr….play_setting_play_ratio)");
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(str);
        }
        this.g.b(arrayList);
        u9.a aVar = this.i;
        String string = getContext().getString(R.string.vod_menu_feedback);
        k.e(string, "context.getString(R.string.vod_menu_feedback)");
        aVar.b(ud.j.c(new String[]{string}));
        this.b.add(this.g);
        this.b.add(this.i);
        getMAdapter().notifyDataSetChanged();
    }

    private final void m() {
        if (getMGridView().getParent() != null) {
            ViewParent parent = getMGridView().getParent();
            k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(getMGridView());
        }
        getMGridView().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        getMGridView().setClipChildren(false);
        getMGridView().setClipToPadding(false);
        getMGridView().setVerticalSpacing(bd.b.j(25));
        getMGridView().setPadding(bd.b.j(80), 0, 0, bd.b.j(60));
        getMAdapter().setHasStableIds(true);
        getMGridView().setAdapter(getMAdapter());
        addView(getMGridView());
        c0.p(getMGridView(), true, false, null, 6, null);
        getMGridView().setOnChildViewHolderSelectedListener(new c());
        getMAdapter().d(new d());
    }

    public final void j() {
        RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = getMGridView().findViewHolderForAdapterPosition(0);
        if (f0VarFindViewHolderForAdapterPosition instanceof v9.j) {
            ((v9.j) f0VarFindViewHolderForAdapterPosition).h();
        }
    }

    public final void setPlaySelection(int i) {
        RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = getMGridView().findViewHolderForAdapterPosition(0);
        if (f0VarFindViewHolderForAdapterPosition instanceof v9.j) {
            ((v9.j) f0VarFindViewHolderForAdapterPosition).i(i);
        }
    }
}
