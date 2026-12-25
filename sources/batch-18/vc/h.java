package vc;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.o1;
import com.module.bean.AudioInfoBean;
import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;
import com.open.leanback.widget.HorizontalGridView;
import com.vod.R;
import com.widget.recyclerView.LinearLayoutManagerTV;
import com.widget.utils.SimpleItemDecoration;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.bean.SubTitleItemData;
import ee.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import mc.d1;
import mc.g1;
import mc.l1;
import mc.n1;
import me.jessyan.autosize.utils.AutoSizeUtils;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends androidx.fragment.app.d {
    private DefinitionBean C0;
    private List<SubTitleItemData> D0;
    private int F0;
    private d1 M0;
    public Map<Integer, View> P0 = new LinkedHashMap();
    private boolean E0 = true;
    private int G0 = 1;
    private int H0 = 1;
    private final td.f I0 = td.h.a(a.e);
    private final td.f J0 = td.h.a(b.e);
    private final td.f K0 = td.h.a(d.e);
    private final td.f L0 = td.h.a(c.e);
    private String N0 = "";
    private String O0 = "";

    static final class a extends l implements ee.a<g1> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final g1 invoke() {
            return new g1();
        }
    }

    static final class b extends l implements ee.a<n1> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final n1 invoke() {
            return new n1();
        }
    }

    static final class c extends l implements ee.a<l1> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1();
        }
    }

    static final class d extends l implements ee.a<l1.a> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1.a invoke() {
            return new l1.a();
        }
    }

    static final class e extends l implements p<Integer, AudioInfoBean, t> {
        e() {
            super(2);
        }

        public final void b(int i, AudioInfoBean audioInfoBean) {
            h.this.K9().s(i);
            d1 d1VarL9 = h.this.L9();
            if (d1VarL9 != null) {
                d1VarL9.c(i, audioInfoBean);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), (AudioInfoBean) obj2);
            return t.a;
        }
    }

    static final class f extends l implements p<Integer, String, t> {
        f() {
            super(2);
        }

        public final void b(int i, String str) {
            k.f(str, "language");
            d1 d1VarL9 = h.this.L9();
            if (d1VarL9 != null) {
                d1VarL9.a(i, str);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), (String) obj2);
            return t.a;
        }
    }

    static final class g extends l implements ee.l<Integer, t> {
        g() {
            super(1);
        }

        public final void b(int i) {
            d1 d1VarL9 = h.this.L9();
            if (d1VarL9 != null) {
                d1VarL9.e(i);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    /* JADX INFO: renamed from: vc.h$h, reason: collision with other inner class name */
    static final class C0033h extends l implements ee.l<Integer, t> {
        C0033h() {
            super(1);
        }

        public final void b(int i) {
            d1 d1VarL9 = h.this.L9();
            if (d1VarL9 != null) {
                d1VarL9.d(i);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    public void F9() {
        this.P0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.P0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        F9();
    }

    private final void I9(boolean z) {
        if (z) {
            ((TextView) G9(R.id.mTvLanguageTitle)).setVisibility(0);
            ((HorizontalGridView) G9(R.id.mRvLanguage)).setVisibility(0);
            ((TextView) G9(R.id.mTvSizeTitle)).setVisibility(0);
            ((HorizontalGridView) G9(R.id.mRvSize)).setVisibility(0);
            ((TextView) G9(R.id.mTvStyleTitle)).setVisibility(0);
            ((RecyclerView) G9(R.id.mRvColor)).setVisibility(0);
            return;
        }
        ((TextView) G9(R.id.mTvLanguageTitle)).setVisibility(8);
        ((HorizontalGridView) G9(R.id.mRvLanguage)).setVisibility(8);
        ((TextView) G9(R.id.mTvSizeTitle)).setVisibility(8);
        ((HorizontalGridView) G9(R.id.mRvSize)).setVisibility(8);
        ((TextView) G9(R.id.mTvStyleTitle)).setVisibility(8);
        ((RecyclerView) G9(R.id.mRvColor)).setVisibility(8);
    }

    private final List<nc.a> J9() {
        ArrayList arrayList = new ArrayList();
        DefinitionBean definitionBean = this.C0;
        if (definitionBean != null) {
            boolean z = definitionBean.getSourceList().size() > 1;
            int size = definitionBean.getSourceList().size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new nc.a((SourceBean) definitionBean.getSourceList().get(i), i, z));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g1 K9() {
        return (g1) this.I0.getValue();
    }

    private final n1 M9() {
        return (n1) this.J0.getValue();
    }

    private final l1 N9() {
        return (l1) this.L0.getValue();
    }

    private final l1.a O9() {
        return (l1.a) this.K0.getValue();
    }

    private final List<nc.f> P9() {
        ArrayList arrayList = new ArrayList();
        Context contextG6 = G6();
        k.c(contextG6);
        int i = R.string.vod_subtitle_color_Aa;
        String string = contextG6.getString(i);
        k.e(string, "context!!.getString(R.st…ng.vod_subtitle_color_Aa)");
        arrayList.add(new nc.f(string, 2));
        Context contextG7 = G6();
        k.c(contextG7);
        String string2 = contextG7.getString(i);
        k.e(string2, "context!!.getString(R.st…ng.vod_subtitle_color_Aa)");
        arrayList.add(new nc.f(string2, 1));
        Context contextG8 = G6();
        k.c(contextG8);
        String string3 = contextG8.getString(i);
        k.e(string3, "context!!.getString(R.st…ng.vod_subtitle_color_Aa)");
        arrayList.add(new nc.f(string3, 3));
        return arrayList;
    }

    private final List<SubTitleItemData> Q9() {
        ArrayList arrayList = new ArrayList();
        List<SubTitleItemData> list = this.D0;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private final List<nc.f> R9() {
        ArrayList arrayList = new ArrayList();
        Context contextG6 = G6();
        k.c(contextG6);
        String string = contextG6.getString(R.string.vod_subtitle_size_normal);
        k.e(string, "context!!.getString(R.st…vod_subtitle_size_normal)");
        arrayList.add(new nc.f(string, 1));
        Context contextG7 = G6();
        k.c(contextG7);
        String string2 = contextG7.getString(R.string.vod_subtitle_size_big);
        k.e(string2, "context!!.getString(R.st…ng.vod_subtitle_size_big)");
        arrayList.add(new nc.f(string2, 2));
        Context contextG8 = G6();
        k.c(contextG8);
        String string3 = contextG8.getString(R.string.vod_subtitle_size_small);
        k.e(string3, "context!!.getString(R.st….vod_subtitle_size_small)");
        arrayList.add(new nc.f(string3, 3));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S9(h hVar) {
        k.f(hVar, "this$0");
        RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = ((RecyclerView) hVar.G9(R.id.mRvAudio)).findViewHolderForAdapterPosition(0);
        View view = f0VarFindViewHolderForAdapterPosition != null ? f0VarFindViewHolderForAdapterPosition.itemView : null;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T9(h hVar, View view) {
        k.f(hVar, "this$0");
        List<SubTitleItemData> list = hVar.D0;
        if (list != null) {
            boolean z = false;
            if (list != null && list.size() == 0) {
                z = true;
            }
            if (!z) {
                int i = R.id.mIvSwitch;
                boolean zIsSelected = true ^ ((ImageView) hVar.G9(i)).isSelected();
                ((ImageView) hVar.G9(i)).setSelected(zIsSelected);
                hVar.I9(zIsSelected);
                d1 d1Var = hVar.M0;
                if (d1Var != null) {
                    d1Var.b(zIsSelected);
                    return;
                }
                return;
            }
        }
        o1 o1Var = o1.a;
        Context contextG6 = hVar.G6();
        k.c(contextG6);
        String strG7 = hVar.g7(com.module.R.string.dialog_no_subtitles);
        k.e(strG7, "getString(com.module.R.string.dialog_no_subtitles)");
        o1.d(o1Var, contextG6, strG7, 0, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U9(h hVar, View view) {
        k.f(hVar, "this$0");
        hVar.m9();
    }

    public final d1 L9() {
        return this.M0;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_select_subtitle_audio, viewGroup, false);
    }

    public final void V9(String str) {
        k.f(str, "contentId");
        this.N0 = str;
    }

    public final void W9(DefinitionBean definitionBean) {
        this.C0 = definitionBean;
    }

    public final void X9(String str) {
        k.f(str, "detailContentId");
        this.O0 = str;
    }

    public final void Y9(d1 d1Var) {
        this.M0 = d1Var;
    }

    public final void Z9(List<SubTitleItemData> list) {
        this.D0 = list;
    }

    public final void aa(boolean z, int i, int i2, int i3) {
        this.E0 = z;
        this.F0 = i;
        this.G0 = i3;
        this.H0 = i2;
    }

    public void D7(Bundle bundle) {
        int selectSourceIndex;
        boolean z;
        List sourceList;
        super.D7(bundle);
        int i = R.id.mRvAudio;
        ((RecyclerView) G9(i)).post(new Runnable() { // from class: vc.e
            @Override // java.lang.Runnable
            public final void run() {
                h.S9(this.a);
            }
        });
        LinearLayoutManagerTV linearLayoutManagerTV = new LinearLayoutManagerTV(z6());
        linearLayoutManagerTV.setOrientation(1);
        ((RecyclerView) G9(i)).addItemDecoration(new SimpleItemDecoration(AutoSizeUtils.dp2px(G6(), 32.0f), false, false, 4, null));
        ((RecyclerView) G9(i)).setLayoutManager(linearLayoutManagerTV);
        K9().setHasStableIds(true);
        ((RecyclerView) G9(i)).setAdapter(K9());
        g1 g1VarK9 = K9();
        DefinitionBean definitionBean = this.C0;
        if (definitionBean != null) {
            selectSourceIndex = definitionBean.getSelectSourceIndex();
        } else {
            selectSourceIndex = 0;
        }
        g1VarK9.s(selectSourceIndex);
        K9().l(J9());
        K9().r(new e());
        DefinitionBean definitionBean2 = this.C0;
        if (definitionBean2 != null && (sourceList = definitionBean2.getSourceList()) != null) {
            int size = sourceList.size();
            int i2 = R.id.mLayoutAudio;
            ViewGroup.LayoutParams layoutParams = ((AutoFrameLayout) G9(i2)).getLayoutParams();
            k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoLinearLayout.LayoutParams");
            AutoLinearLayout.a aVar = (AutoLinearLayout.a) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = ((RecyclerView) G9(i)).getLayoutParams();
            k.d(layoutParams2, "null cannot be cast to non-null type com.zhy.autolayout.AutoFrameLayout.LayoutParams");
            AutoFrameLayout.a aVar2 = (AutoFrameLayout.a) layoutParams2;
            if (size > 1) {
                ((LinearLayout.LayoutParams) aVar).topMargin = bd.b.g(11);
                ((LinearLayout.LayoutParams) aVar).leftMargin = bd.b.g(74);
                ((FrameLayout.LayoutParams) aVar2).leftMargin = bd.b.g(30);
                ((FrameLayout.LayoutParams) aVar2).topMargin = bd.b.g(59);
            } else {
                ((LinearLayout.LayoutParams) aVar).topMargin = bd.b.g(72);
                ((LinearLayout.LayoutParams) aVar).leftMargin = bd.b.g(74);
                ((FrameLayout.LayoutParams) aVar2).leftMargin = bd.b.g(176);
            }
            ((AutoFrameLayout) G9(i2)).setLayoutParams(aVar);
            ((RecyclerView) G9(i)).setLayoutParams(aVar2);
        }
        ((AutoLinearLayout) G9(R.id.mLayoutSwitch)).setVisibility(0);
        ((AutoLinearLayout) G9(R.id.mLayoutLanguage)).setVisibility(0);
        ((AutoLinearLayout) G9(R.id.mLayoutSize)).setVisibility(0);
        ((AutoLinearLayout) G9(R.id.mLayoutColor)).setVisibility(0);
        boolean z2 = this.E0;
        int i3 = R.id.mIvSwitch;
        ((ImageView) G9(i3)).setSelected(z2);
        if (z2) {
            z = true;
        } else {
            z = false;
        }
        I9(z);
        LinearLayoutManagerTV linearLayoutManagerTV2 = new LinearLayoutManagerTV(z6());
        linearLayoutManagerTV2.setOrientation(0);
        int i4 = R.id.mRvLanguage;
        ((HorizontalGridView) G9(i4)).setLayoutManager(linearLayoutManagerTV2);
        M9().setHasStableIds(true);
        ((HorizontalGridView) G9(i4)).setAdapter(M9());
        M9().t(this.N0);
        M9().u(this.O0);
        M9().w(this.F0);
        M9().l(Q9());
        M9().v(new f());
        LinearLayoutManagerTV linearLayoutManagerTV3 = new LinearLayoutManagerTV(z6());
        linearLayoutManagerTV3.setOrientation(0);
        int i5 = R.id.mRvSize;
        ((HorizontalGridView) G9(i5)).setLayoutManager(linearLayoutManagerTV3);
        O9().setHasStableIds(true);
        ((HorizontalGridView) G9(i5)).setAdapter(O9());
        O9().s(this.N0);
        O9().t(this.O0);
        if (this.F0 != -1) {
            O9().v(this.H0);
        }
        O9().l(R9());
        O9().u(new g());
        LinearLayoutManagerTV linearLayoutManagerTV4 = new LinearLayoutManagerTV(z6());
        linearLayoutManagerTV4.setOrientation(0);
        int i6 = R.id.mRvColor;
        ((RecyclerView) G9(i6)).setLayoutManager(linearLayoutManagerTV4);
        N9().setHasStableIds(true);
        ((RecyclerView) G9(i6)).setAdapter(N9());
        N9().s(this.N0);
        N9().u(this.O0);
        if (this.F0 != -1) {
            N9().t(this.G0);
        }
        N9().l(P9());
        N9().v(new C0033h());
        ((ImageView) G9(i3)).setOnClickListener(new View.OnClickListener() { // from class: vc.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.T9(this.a, view);
            }
        });
        ((Button) G9(R.id.mBtnExit)).setOnClickListener(new View.OnClickListener() { // from class: vc.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.U9(this.a, view);
            }
        });
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(1145), bd.b.g(881));
        }
    }
}
