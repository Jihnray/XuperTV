package com.vod.ui.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.c0;
import ca.p1;
import ca.y;
import com.module.view.LeftkeybordView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.open.leanback.widget.j;
import com.titans.entity.CdnType;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import core.request.result.AssetList;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import eb.e0;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m2.i;
import mc.c1;
import mc.q2;
import rc.p;
import td.t;
import uc.p0;
import uc.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RestrictLevelSearchActivity extends com.module.basemvp.a<pc.g> implements pc.h {
    private int G;
    private boolean H;
    private View I;
    public Map<Integer, View> K = new LinkedHashMap();
    private final String F = "RestrictLevelSearchActivity";
    private final td.f J = td.g.a(b.e);

    static final class a extends l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AssetList assetList) {
            super(1);
            this.e = assetList;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_play_type", CdnType.DIGITAL_TYPE_ICDN);
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_umeng_event_key", p1.c.a.f());
            intent.putExtra("extra_ts", k.a(this.e.getContentType(), CdnType.DIGITAL_TYPE_ICDN));
            intent.putExtra("extra_play_entrance", "restrict_search");
            Intent intentPutExtra = intent.putExtra("extra_restrict", true);
            k.e(intentPutExtra, "intent.putExtra(VodDetai…ity.EXTRA_RESTRICT, true)");
            return intentPutExtra;
        }
    }

    static final class b extends l implements ee.a<q2> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final q2 invoke() {
            return new q2(R$layout.item_vod_program_new_search_list);
        }
    }

    static final class c extends l implements ee.l<String, t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }

        public final void invoke(String str) {
            k.f(str, "it");
            RestrictLevelSearchActivity.this.h6().d();
            ((RelativeLayout) RestrictLevelSearchActivity.this.W5(R$id.mArlTotal)).setVisibility(8);
            ((LinearLayout) RestrictLevelSearchActivity.this.W5(R$id.mNoResultView)).setVisibility(8);
            if (wa.b.c(str)) {
                ((TextView) RestrictLevelSearchActivity.this.W5(R$id.mTvSearchHint)).setVisibility(0);
            } else {
                ((TextView) RestrictLevelSearchActivity.this.W5(R$id.mTvSearchHint)).setVisibility(8);
                ((pc.g) RestrictLevelSearchActivity.this.h5()).c(str);
            }
        }
    }

    static final class d extends l implements ee.a<t> {
        d() {
            super(0);
        }

        public final void b() {
            RestrictLevelSearchActivity.this.t6();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class e extends l implements ee.a<Boolean> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            if (RestrictLevelSearchActivity.this.h6().getItemCount() > 0) {
                ((VerticalGridView) RestrictLevelSearchActivity.this.W5(R$id.mVgvResult)).requestFocus();
            }
            return Boolean.TRUE;
        }
    }

    public static final class f extends RecyclerView.u {
        f() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            k.f(recyclerView, "recyclerView");
            if (m0.e.a(RestrictLevelSearchActivity.this.H4())) {
                return;
            }
            if (i == 0) {
                com.bumptech.glide.c.u(RestrictLevelSearchActivity.this.H4().getApplicationContext()).q();
            } else if (i == 1 || i == 2) {
                com.bumptech.glide.c.u(RestrictLevelSearchActivity.this.H4().getApplicationContext()).p();
            }
        }
    }

    public static final class g extends j {
        g() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            int itemCount;
            super.a(recyclerView, f0Var, i, i2);
            RecyclerView.h adapter = ((VerticalGridView) RestrictLevelSearchActivity.this.W5(R$id.mVgvResult)).getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (itemCount < RestrictLevelSearchActivity.this.G && !RestrictLevelSearchActivity.this.H && i >= itemCount - 10) {
                RestrictLevelSearchActivity.this.H = true;
                ((pc.g) RestrictLevelSearchActivity.this.h5()).a2();
            }
        }
    }

    public static final class h implements c1 {
        h() {
        }

        @Override // mc.c1
        public boolean a(View view, int i, KeyEvent keyEvent, c9.g gVar) {
            k.f(view, "v");
            k.f(keyEvent, "event");
            k.f(gVar, "holder");
            if (keyEvent.getAction() == 0 && i == 22) {
                RestrictLevelSearchActivity restrictLevelSearchActivity = RestrictLevelSearchActivity.this;
                int i2 = R$id.mVgvResult;
                if (((VerticalGridView) restrictLevelSearchActivity.W5(i2)).getSelectedPosition() + 1 == RestrictLevelSearchActivity.this.h6().getItemCount()) {
                    new ca.b().a(view).start();
                    return true;
                }
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                ((VerticalGridView) RestrictLevelSearchActivity.this.W5(i2)).setSelectedPosition(gVar.getAdapterPosition() + 1);
                return true;
            }
            if (keyEvent.getAction() == 0 && i == 19) {
                return gVar.getAdapterPosition() < 5;
            }
            if (keyEvent.getAction() == 0 && i == 21) {
                if (gVar.getAdapterPosition() % 5 != 0) {
                    return false;
                }
                ((LeftkeybordView) RestrictLevelSearchActivity.this.W5(R$id.leftKeybord)).i();
                return true;
            }
            if (keyEvent.getAction() != 0 || i != 20) {
                return false;
            }
            RestrictLevelSearchActivity restrictLevelSearchActivity2 = RestrictLevelSearchActivity.this;
            int i3 = R$id.mVgvResult;
            if (((VerticalGridView) restrictLevelSearchActivity2.W5(i3)).getSelectedPosition() + 1 == RestrictLevelSearchActivity.this.h6().getItemCount()) {
                new ca.b().b(view).start();
                return true;
            }
            if (RestrictLevelSearchActivity.this.G <= 0) {
                return false;
            }
            int i4 = RestrictLevelSearchActivity.this.G % 5;
            if (((VerticalGridView) RestrictLevelSearchActivity.this.W5(i3)).getSelectedPosition() < RestrictLevelSearchActivity.this.G - (i4 != 0 ? i4 : 5)) {
                return false;
            }
            new ca.b().b(view).start();
            return true;
        }

        @Override // mc.c1
        public void b(AssetList assetList, int i) {
            k.f(assetList, "data");
            RestrictLevelSearchActivity.this.g6(assetList);
        }
    }

    public View W5(int i) {
        Map<Integer, View> map = this.K;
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

    @Override // pc.h
    public void m() {
        this.H = false;
        h6().d();
        LinearLayout linearLayout = (LinearLayout) W5(R$id.mNoResultView);
        k.c(linearLayout);
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(RestrictLevelSearchActivity restrictLevelSearchActivity) {
        k.f(restrictLevelSearchActivity, "this$0");
        ((LeftkeybordView) restrictLevelSearchActivity.W5(R$id.leftKeybord)).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g6(AssetList assetList) {
        y.d(y.a, H4(), VodDetailsActivity.class, null, new a(assetList), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q2 h6() {
        return (q2) this.J.getValue();
    }

    private final void m6() {
        String email;
        GetAuthInfoResultData data;
        String userType;
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        String str = "";
        if (userInfoX == null || (email = userInfoX.getEmail()) == null) {
            email = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("http://");
        sb.append(k9.d.a.o());
        sb.append("/#/feedback?appId=");
        sb.append(k2.a.a.a().j(H4()));
        sb.append("&userId=");
        sb.append(e0Var.o());
        sb.append("&lang=");
        sb.append(i.b());
        sb.append("&appVersion=");
        sb.append(m2.c.l(H4()));
        sb.append("&email=");
        sb.append(email);
        sb.append("&tvType=1&userType=");
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG != null && (data = getAuthInfoResultG.getData()) != null && (userType = data.getUserType()) != null) {
            str = userType;
        }
        sb.append(str);
        sb.append("&timeStamp=");
        sb.append(new Date().getTime());
        ((pc.g) h5()).m(sb.toString());
    }

    private final void n6() {
        if (this.I != null) {
            return;
        }
        View viewInflate = ((ViewStub) W5(R$id.flSearchFeedback)).inflate();
        this.I = viewInflate;
        if (viewInflate != null) {
            viewInflate.setOnKeyListener(new q0(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o6(RestrictLevelSearchActivity restrictLevelSearchActivity, View view, int i, KeyEvent keyEvent) {
        k.f(restrictLevelSearchActivity, "this$0");
        if (i != 4) {
            return true;
        }
        View view2 = restrictLevelSearchActivity.I;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ((LeftkeybordView) restrictLevelSearchActivity.W5(R$id.leftKeybord)).getFeedbackView().requestFocus();
        return true;
    }

    private final void q6() {
        int i = R$id.leftKeybord;
        ((LeftkeybordView) W5(i)).setTextChangeListener(new c());
        ((LeftkeybordView) W5(i)).setFeedbackClickListener(new d());
        ((LeftkeybordView) W5(i)).setSearchRightKeyListener(new e());
        ((LeftkeybordView) W5(i)).setInputRightKeyListener(((LeftkeybordView) W5(i)).getSearchRightKeyListener());
        int i2 = R$id.mVgvResult;
        ((VerticalGridView) W5(i2)).addOnScrollListener(new f());
        ((VerticalGridView) W5(i2)).setOnChildViewHolderSelectedListener(new g());
        h6().w(new h());
    }

    protected void U4() {
        ((FrameLayout) W5(R$id.mRootView)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        int i = R$id.mVgvResult;
        VerticalGridView verticalGridView = (VerticalGridView) W5(i);
        k.e(verticalGridView, "mVgvResult");
        c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) W5(i)).setAdapter(h6());
        ((VerticalGridView) W5(i)).setItemAnimator(null);
        q6();
        int i2 = R$id.leftKeybord;
        ((LeftkeybordView) W5(i2)).setHintSize(R$string.bl_search_input_hint);
        ((LeftkeybordView) W5(i2)).post(new p0(this));
    }

    @Override // pc.h
    public void a() {
        ((LoadingView) W5(R$id.loadingView)).setVisibility(0);
    }

    @Override // pc.h
    public void b() {
        ((LoadingView) W5(R$id.loadingView)).setVisibility(8);
    }

    @Override // pc.h
    public void i(String str) {
        k.f(str, "errCode");
        this.H = false;
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    @Override // pc.h
    public void k(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((ImageView) W5(R$id.ivFeedbackQr)).setImageBitmap(bitmap);
    }

    protected int l5() {
        return R$layout.activity_restrict_level_search;
    }

    /* JADX INFO: renamed from: l6, reason: from bridge method before code generation */
    public pc.g i5() {
        return new p(this, this);
    }

    @Override // pc.h
    public void q(List<AssetList> list) {
        k.f(list, "assetLists");
        this.H = false;
        h6().b(list);
    }

    @Override // pc.h
    public void t(List<AssetList> list, int i) {
        k.f(list, "assetLists");
        this.H = false;
        h6().l(list);
        this.G = i;
        ((RelativeLayout) W5(R$id.mArlTotal)).setVisibility(0);
        ((TextView) W5(R$id.mTvTotal)).setText(String.valueOf(this.G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t6() {
        n6();
        m6();
        View view = this.I;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.I;
        if (view2 != null) {
            view2.requestFocus();
        }
    }
}
