package com.vod.ui.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import ca.q0;
import ca.s1;
import ca.y;
import com.module.R;
import com.module.view.LoadingView;
import com.swlauthnew.view.ScrollTextView;
import com.titans.entity.CdnType;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.AssetList;
import core.request.result.FavIdDataItem;
import core.request.result.GetShelveData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import mc.p1;
import pc.i;
import pc.j;
import rc.r;
import td.f;
import td.g;
import td.t;
import uc.r0;
import uc.s0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TopicActivity extends com.module.basemvp.a<i> implements j {
    public static final a X = new a(null);
    private GetShelveData K;
    public Map<Integer, View> W = new LinkedHashMap();
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";
    public String J = "";
    public String L = "";
    private final f V = g.a(b.e);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends l implements ee.a<p1> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p1 invoke() {
            return new p1();
        }
    }

    static final class c extends l implements ee.l<AssetList, t> {
        c() {
            super(1);
        }

        public final void b(AssetList assetList) {
            k.f(assetList, "it");
            if (assetList.getName().equals(TopicActivity.this.getString(R$string.more_info))) {
                ((TextView) TopicActivity.this.W5(R$id.tvTopicName)).setText("");
                ((ScrollTextView) TopicActivity.this.W5(R$id.tvTopicDes)).setText("");
            } else {
                ((TextView) TopicActivity.this.W5(R$id.tvTopicName)).setText(m2.i.c(assetList.getName(), assetList.getAlias()));
                ScrollTextView scrollTextView = (ScrollTextView) TopicActivity.this.W5(R$id.tvTopicDes);
                String description = assetList.getDescription();
                scrollTextView.setText(description != null ? description : "");
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((AssetList) obj);
            return t.a;
        }
    }

    static final class d extends l implements ee.l<Intent, Intent> {
        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", TopicActivity.this.L);
            k.e(intentPutExtra, "it.putExtra(TopicMoreAct…_ENTRANCE, mPlayEntrance)");
            return intentPutExtra;
        }
    }

    static final class e extends l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ TopicActivity f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AssetList assetList, TopicActivity topicActivity) {
            super(1);
            this.e = assetList;
            this.f = topicActivity;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_column_id", 0);
            intent.putExtra("extra_play_type", CdnType.DIGITAL_TYPE_ICDN);
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_type", this.e.getType());
            intent.putExtra("extra_umeng_event_key", ca.p1.c.a.e());
            intent.putExtra("extra_ts", k.a(this.e.getContentType(), CdnType.DIGITAL_TYPE_ICDN));
            Intent intentPutExtra = intent.putExtra("extra_play_entrance", this.f.L);
            k.e(intentPutExtra, "intent.putExtra(VodDetai…_ENTRANCE, mPlayEntrance)");
            return intentPutExtra;
        }
    }

    public View W5(int i) {
        Map<Integer, View> map = this.W;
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

    private final p1 X5() {
        return (p1) this.V.getValue();
    }

    private final void Z5(GetShelveData getShelveData) {
        if (k.a(CdnType.DIGITAL_TYPE_ICDN, getShelveData.getHasFavorite())) {
            int i = R$id.mCollectText;
            ((TextView) W5(i)).setText(R$string.remove_from_favorite);
            ((TextView) W5(i)).setSelected(true);
        } else {
            int i2 = R$id.mCollectText;
            ((TextView) W5(i2)).setText(R$string.detail_collect);
            ((TextView) W5(i2)).setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c6(TopicActivity topicActivity, AdapterView adapterView, View view, int i, long j) {
        k.f(topicActivity, "this$0");
        if (i != topicActivity.X5().getCount() - 1) {
            AssetList assetList = (AssetList) topicActivity.X5().getItem(i);
            ca.p1.a.K(topicActivity.G);
            y.d(y.a, topicActivity, VodDetailsActivity.class, null, new e(assetList, topicActivity), 2, null);
        } else {
            if (o9.a.a.a("Special_root") == null) {
                return;
            }
            y.d(y.a, topicActivity, TopicMoreActivity.class, null, topicActivity.new d(), 2, null);
            topicActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(TopicActivity topicActivity, View view) {
        k.f(topicActivity, "this$0");
        if (ca.j.a.a() || topicActivity.K == null) {
            return;
        }
        if (((TextView) topicActivity.W5(R$id.mCollectText)).getText() == topicActivity.getString(R$string.detail_collect)) {
            ((i) topicActivity.h5()).a0(topicActivity.F);
            return;
        }
        i iVar = (i) topicActivity.h5();
        GetShelveData getShelveData = topicActivity.K;
        k.c(getShelveData);
        iVar.z0(getShelveData.getFavoriteId());
    }

    @Override // pc.j
    public void C3(GetShelveData getShelveData) {
        k.f(getShelveData, "bean");
        this.K = getShelveData;
        Z5(getShelveData);
        List listB = a0.b(getShelveData.getAssetList());
        if (listB != null) {
            String string = getResources().getString(R$string.more_info);
            k.e(string, "getResources().getString(R.string.more_info)");
            listB.add(new AssetList(string));
        }
        X5().f(listB);
        ((Gallery) W5(R$id.glTopicDetail)).requestFocus();
        ((TextView) W5(R$id.mCollectText)).setFocusable(true);
    }

    @Override // pc.j
    public void I3(String str) {
        k.f(str, "errCode");
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    protected void U4() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) W5(R$id.mRootView);
        int i = R$color.color_0b0b0b;
        autoRelativeLayout.setBackgroundDrawable(v2.c.a(this, i));
        if (!((com.module.basemvp.a) this).B) {
            String stringExtra = getIntent().getStringExtra("extra_topic_column_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.F = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("extra_topic_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.G = stringExtra2;
            this.H = getIntent().getStringExtra("extra_topic_alias");
            this.I = getIntent().getStringExtra("extra_topic_poster");
            this.J = getIntent().getStringExtra("extra_topic_background");
            String stringExtra3 = getIntent().getStringExtra("extra_play_entrance");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.L = stringExtra3;
        }
        int i2 = R$id.glTopicDetail;
        ((Gallery) W5(i2)).bringToFront();
        ((Gallery) W5(i2)).setAdapter((SpinnerAdapter) X5());
        q0 q0Var = q0.a;
        String str = this.J;
        String str2 = str == null ? "" : str;
        ImageView imageView = (ImageView) W5(R$id.ivTopicBg);
        k.e(imageView, "ivTopicBg");
        Drawable drawableA = v2.c.a(this, i);
        k.e(drawableA, "acquire(this, R.color.color_0b0b0b)");
        q0.m(q0Var, str2, imageView, this, drawableA, 0, null, 48, null);
        b6();
        ((i) h5()).E2(this.F);
    }

    /* JADX INFO: renamed from: Y5, reason: from bridge method before code generation */
    public i i5() {
        return new r(this, this);
    }

    @Override // pc.j
    public void Z0() {
        ((TextView) W5(R$id.mCollectText)).setText(R$string.detail_collect);
        s1.i(this, getString(R$string.detail_no_collect_success_hint), new int[0]);
    }

    @Override // pc.j
    public void c() {
        ((LoadingView) W5(R$id.loadingView)).setVisibility(0);
    }

    @Override // pc.j
    public void d() {
        ((LoadingView) W5(R$id.loadingView)).setVisibility(8);
    }

    protected int l5() {
        return R$layout.activity_topic;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 22) {
            int i2 = R$id.glTopicDetail;
            if (((Gallery) W5(i2)).hasFocus() && ((Gallery) W5(i2)).getSelectedItemPosition() == X5().getCount() - 1) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // pc.j
    public void p(List<FavIdDataItem> list) {
        GetShelveData getShelveData;
        k.f(list, "favId");
        if (list.size() > 0 && (getShelveData = this.K) != null) {
            getShelveData.setFavoriteId(list.get(0).getFavoriteId());
        }
        ((TextView) W5(R$id.mCollectText)).setText(R$string.remove_from_favorite);
        s1.i(this, getString(R$string.detail_collect_success_hint), new int[0]);
    }

    @Override // pc.j
    public void u(String str) {
        k.f(str, "errCode");
        if (!k.a(str, "portal100061")) {
            s1.i(this, getString(R$string.favorite_failed), new int[0]);
            return;
        }
        s1.i(this, getString(R.string.error_code_user_type) + "11" + getString(R.string.user_ef11), new int[0]);
    }

    @Override // pc.j
    public void v(String str) {
        k.f(str, "errCode");
        s1.i(this, getString(R$string.rm_favorite_failed), new int[0]);
    }

    private final void b6() {
        X5().j(new c());
        ((Gallery) W5(R$id.glTopicDetail)).setOnItemClickListener(new r0(this));
        ((TextView) W5(R$id.mCollectText)).setOnClickListener(new s0(this));
    }
}
