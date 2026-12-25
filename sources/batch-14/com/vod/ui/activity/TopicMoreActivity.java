package com.vod.ui.activity;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import ca.c0;
import ca.q0;
import ca.y;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResultData;
import ee.p;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import mc.s1;
import pc.k;
import pc.l;
import rc.q;
import td.f;
import td.g;
import td.t;
import uc.t0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TopicMoreActivity extends com.module.basemvp.a<k> implements l {
    public static final a V = new a(null);
    private int H;
    private int I;
    public Map<Integer, View> L = new LinkedHashMap();
    private final f F = g.a(d.e);
    private final int G = 6;
    private String J = "";
    private final Runnable K = new t0(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ChildColumn, t> {

        static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
            final /* synthetic */ ChildColumn e;
            final /* synthetic */ TopicMoreActivity f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ChildColumn childColumn, TopicMoreActivity topicMoreActivity) {
                super(1);
                this.e = childColumn;
                this.f = topicMoreActivity;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final Intent invoke(Intent intent) {
                kotlin.jvm.internal.k.f(intent, "intent");
                q0 q0Var = q0.a;
                intent.putExtra("extra_topic_poster", q0Var.i(this.e.getPosterList(), q0.a.f));
                intent.putExtra("extra_topic_background", q0Var.i(this.e.getPosterList(), q0.a.h));
                intent.putExtra("extra_topic_column_id", String.valueOf(this.e.getId()));
                intent.putExtra("extra_topic_name", this.e.getName());
                intent.putExtra("extra_topic_alias", this.e.getAlias());
                Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.f.J);
                kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(TopicAct…_ENTRANCE, mPlayEntrance)");
                return intentPutExtra;
            }
        }

        b() {
            super(1);
        }

        public final void b(ChildColumn childColumn) {
            kotlin.jvm.internal.k.f(childColumn, "it");
            y.d(y.a, TopicMoreActivity.this.H4(), TopicActivity.class, null, new a(childColumn, TopicMoreActivity.this), 2, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ChildColumn) obj);
            return t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements p<Integer, Boolean, t> {
        c() {
            super(2);
        }

        public final void b(int i, boolean z) {
            TopicMoreActivity topicMoreActivity = TopicMoreActivity.this;
            int i2 = R$id.topicMoreGridview;
            int selectedPosition = (((VerticalGridView) topicMoreActivity.U5(i2)).getSelectedPosition() + 1) % TopicMoreActivity.this.G == 0 ? (((VerticalGridView) TopicMoreActivity.this.U5(i2)).getSelectedPosition() + 1) / TopicMoreActivity.this.G : ((((VerticalGridView) TopicMoreActivity.this.U5(i2)).getSelectedPosition() + 1) / TopicMoreActivity.this.G) + 1;
            int itemCount = TopicMoreActivity.this.Z5().getItemCount() % TopicMoreActivity.this.G == 0 ? TopicMoreActivity.this.Z5().getItemCount() / TopicMoreActivity.this.G : (TopicMoreActivity.this.Z5().getItemCount() / TopicMoreActivity.this.G) + 1;
            TextView textView = (TextView) TopicMoreActivity.this.U5(R$id.tvPageNum);
            StringBuilder sb = new StringBuilder();
            sb.append(selectedPosition);
            sb.append('/');
            sb.append(itemCount);
            textView.setText(sb.toString());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
            return t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<s1> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s1 invoke() {
            return new s1();
        }
    }

    public View U5(int i) {
        Map<Integer, View> map = this.L;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s1 Z5() {
        return (s1) this.F.getValue();
    }

    private final void c6(int i) {
        int i2 = R$id.topicMoreGridview;
        int i3 = i - 1;
        ((VerticalGridView) U5(i2)).scrollToPosition(this.G * i3);
        ((VerticalGridView) U5(i2)).setSelectedPositionSmooth(i3 * this.G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(TopicMoreActivity topicMoreActivity) {
        kotlin.jvm.internal.k.f(topicMoreActivity, "this$0");
        int i = topicMoreActivity.H;
        if (i == 0 || i > topicMoreActivity.I) {
            ca.s1.h(topicMoreActivity.H4(), topicMoreActivity.getString(R$string.tip_invalid_pro_number), new int[0]);
        } else {
            topicMoreActivity.c6(i);
        }
        topicMoreActivity.H = 0;
        int i2 = R$id.mTextInputNumber;
        ((TextView) topicMoreActivity.U5(i2)).setText("");
        ((TextView) topicMoreActivity.U5(i2)).setVisibility(8);
    }

    protected void U4() {
        ((AutoFrameLayout) U5(R$id.mian_layout)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        String stringExtra = getIntent().getStringExtra("extra_play_entrance");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.J = stringExtra;
        Z5().v(new b());
        Z5().u(new c());
    }

    @Override // pc.l
    public void a() {
        ((LoadingView) U5(R$id.loading)).setVisibility(0);
    }

    @Override // pc.l
    public void b() {
        ((LoadingView) U5(R$id.loading)).setVisibility(8);
    }

    /* JADX INFO: renamed from: b6, reason: from bridge method before code generation */
    public k i5() {
        return new q(this, this);
    }

    @Override // pc.l
    public void j0(GetColumnContentsResultData getColumnContentsResultData) {
        kotlin.jvm.internal.k.f(getColumnContentsResultData, "data");
        ((AutoLinearLayout) U5(R$id.llContainer)).setVisibility(0);
        List<ChildColumn> childColumnList = getColumnContentsResultData.getChildColumnList();
        if (childColumnList != null) {
            e6(childColumnList);
        }
    }

    protected int l5() {
        return R$layout.activity_topicmore;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                this.H = (this.H * 10) + (i - 7);
                int i2 = R$id.mTextInputNumber;
                ((TextView) U5(i2)).setVisibility(0);
                ((TextView) U5(i2)).setText(String.valueOf(this.H));
                ((TextView) U5(i2)).removeCallbacks(this.K);
                ((TextView) U5(i2)).postDelayed(this.K, 3000L);
                break;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private final void e6(List<ChildColumn> list) {
        int itemCount;
        if (!a0.j(list)) {
            list = null;
        }
        Z5().l(list);
        ((TextView) U5(R$id.tvTotalNum)).setText(getString(R$string.total_movelist_number, Integer.valueOf(Z5().getItemCount())));
        if (Z5().getItemCount() % this.G == 0) {
            itemCount = Z5().getItemCount() / this.G;
        } else {
            itemCount = (Z5().getItemCount() / this.G) + 1;
        }
        this.I = itemCount;
        ((TextView) U5(R$id.tvPageNum)).setText("1/" + this.I);
        int i = R$id.topicMoreGridview;
        ((VerticalGridView) U5(i)).setAdapter(Z5());
        VerticalGridView verticalGridView = (VerticalGridView) U5(i);
        kotlin.jvm.internal.k.e(verticalGridView, "topicMoreGridview");
        c0.p(verticalGridView, true, false, null, 6, null);
    }

    @Override // pc.l
    public void j2() {
        ca.s1.h(H4(), getResources().getString(R$string.search_result_hint), new int[]{R$mipmap.toast_err});
    }
}
