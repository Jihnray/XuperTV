package com.vod.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import ca.i;
import ca.s1;
import ca.y;
import com.common.utils.mark.vod.detail.VodDetailRootView;
import com.fort.andjni.JniLib;
import com.module.bean.Album;
import com.module.childlock.view.MarqueTextView;
import com.module.event.AutoPlayNextEpisodeEvent;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.FinishVodDetailEvent;
import com.module.event.StopWhenPlayVoiceLiveEvent;
import com.module.event.SubtitleSelectEvent;
import com.module.event.UpdateSubscribeEvent;
import com.module.event.UpdateVodFavEvent;
import com.module.view.LoadingView;
import com.vod.R;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodDetailMenuPanel;
import com.vod.view.VodPlayerWindow;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.AddSubscribeData;
import core.request.result.AssetData;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.SearchByContentResultData;
import ea.h;
import ee.l;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k9.d;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import n2.g;
import org.greenrobot.eventbus.ThreadMode;
import pc.n;
import pc.o;
import rc.v;
import re.m;
import uc.l1;
import uc.m1;
import uc.n1;
import uc.o1;
import uc.p1;
import v2.c;
import v2.e;
import wa.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class VodDetailsActivity extends com.module.basemvp.a<n> implements o {
    public static final a p0 = new a(null);
    private static boolean q0;
    public int I;
    private AssetData K;
    public boolean L;
    public boolean V;
    private Disposable Z;
    private int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f446e0;
    public boolean g0;
    private int l0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f448n0;
    public Map<Integer, View> o0 = new LinkedHashMap();
    private final String F = "VodDetailsActivity";
    public String G = "";
    public String H = "";
    public String J = "";
    public String W = "";
    public String X = "";
    public String Y = "";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f447f0 = 1;
    public long h0 = -1L;
    public int i0 = -1;
    public String j0 = "";
    public String k0 = "";
    private String m0 = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final void x6() {
    }

    public View Z5(int i) {
        Map<Integer, View> map = this.o0;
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

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        JniLib.cV(new Object[]{VodDetailsActivity.class, this, bundle, 0});
    }

    @m
    public final void onEventSubtitleSelect(SubtitleSelectEvent subtitleSelectEvent) {
        k.f(subtitleSelectEvent, "event");
    }

    private final void A6() {
        Disposable disposable;
        Disposable disposable2 = this.Z;
        if ((disposable2 != null ? disposable2.isDisposed() : true) || (disposable = this.Z) == null) {
            return;
        }
        disposable.dispose();
    }

    private final void C6(Intent intent) {
        if (!this.B) {
            String stringExtra = intent.getStringExtra("extra_content_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.G = stringExtra;
            String stringExtra2 = intent.getStringExtra("extra_type");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.H = stringExtra2;
            this.I = intent.getIntExtra("extra_column_id", 0);
            String stringExtra3 = intent.getStringExtra("extra_play_type");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.J = stringExtra3;
            this.L = intent.getBooleanExtra("extra_restrict", false);
            this.V = intent.getBooleanExtra("extra_free", false);
            String stringExtra4 = intent.getStringExtra("extra_umeng_event_key");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.W = stringExtra4;
            String stringExtra5 = intent.getStringExtra("extra_umeng_event_category");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            this.X = stringExtra5;
            String stringExtra6 = intent.getStringExtra("extra_play_entrance");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            this.Y = stringExtra6;
            boolean booleanExtra = intent.getBooleanExtra("extra_voice", false);
            this.g0 = booleanExtra;
            if (booleanExtra) {
                this.h0 = intent.getLongExtra("extra_startTime", -1L);
                this.i0 = intent.getIntExtra("extra_itemPosition", -1);
                String stringExtra7 = intent.getStringExtra("extra_searchWord");
                if (stringExtra7 == null) {
                    stringExtra7 = "";
                }
                this.j0 = stringExtra7;
                String stringExtra8 = intent.getStringExtra("extra_title");
                this.k0 = stringExtra8 != null ? stringExtra8 : "";
            }
        }
        ((VodDetailLeftPanel) Z5(R.id.llMeun)).setContentId(this.G);
        if (this.g0) {
            i.a.d(this.j0, this.k0, this.i0, this.Y, this.h0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0029 */
    private final void E6() {
        String lowerCase;
        ((VodDetailRootView) Z5(R.id.mRlRoot)).setBackgroundDrawable(c.a(this, R.color.color_0b0b0b));
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) Z5(R.id.mPlayerWindow);
        String str = this.Y;
        if (str != null) {
            lowerCase = str.toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        vodPlayerWindow.setPlayEntrance(lowerCase);
    }

    private final void F6() {
        if (((VodDetailLeftPanel) Z5(R.id.llMeun)).p()) {
            return;
        }
        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).requestFocus(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G6(VodDetailsActivity vodDetailsActivity, ObservableEmitter observableEmitter) {
        g gVar;
        k.f(vodDetailsActivity, "this$0");
        k.f(observableEmitter, "it");
        g gVar2 = (g) ob.i.e(g.class, new Object[0]);
        if ((gVar2 != null ? gVar2.g(vodDetailsActivity.G, d.a.y0()) : null) == null || (gVar = (g) ob.i.e(g.class, new Object[0])) == null) {
            return;
        }
        gVar.b(d.a.y0(), vodDetailsActivity.G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H6() {
        this.Z = Observable.create(new m1(this)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new n1(new c(this)));
    }

    private final void I6(AssetData assetData) {
        if (b.g(assetData != null ? assetData.getSimpleProgramList() : null)) {
            ((VodDetailBottomScrollView) Z5(R.id.mScrollView)).u0(this.d0, true);
        } else {
            ((VodDetailBottomScrollView) Z5(R.id.mScrollView)).u0(0, true);
        }
        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).p(assetData, this.f448n0);
        Q6(assetData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(VodDetailsActivity vodDetailsActivity, ObservableEmitter observableEmitter) {
        int i;
        k.f(vodDetailsActivity, "this$0");
        k.f(observableEmitter, "it");
        g gVar = (g) ob.i.e(g.class, new Object[0]);
        Album albumG = gVar != null ? gVar.g(vodDetailsActivity.G, d.a.y0()) : null;
        if (albumG != null) {
            ((VodPlayerWindow) vodDetailsActivity.Z5(R.id.mPlayerWindow)).setHistoryAlbum(albumG);
            vodDetailsActivity.d0 = albumG.getPostiveplayIndex();
            vodDetailsActivity.f446e0 = albumG.getTotalNum();
            if (TextUtils.isEmpty(albumG.getPlayIndexTitle()) || !TextUtils.isDigitsOnly(albumG.getPlayIndexTitle())) {
                i = vodDetailsActivity.d0 + 1;
            } else {
                String playIndexTitle = albumG.getPlayIndexTitle();
                k.e(playIndexTitle, "album.playIndexTitle");
                i = Integer.parseInt(playIndexTitle);
            }
            vodDetailsActivity.f447f0 = i;
        } else {
            vodDetailsActivity.d0 = 0;
            vodDetailsActivity.f446e0 = 0;
            vodDetailsActivity.f447f0 = 1;
        }
        observableEmitter.onNext("");
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K6(l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void L6(AssetData assetData) {
        this.K = assetData;
        I6(assetData);
        ((VodDetailLeftPanel) Z5(R.id.llMeun)).r(assetData, this.H);
        if (!this.B) {
            this.f448n0 = getIntent().getBooleanExtra("extra_ts", false);
        }
        this.f448n0 = this.f448n0 || k.a(assetData.getContentType(), "1");
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).x(assetData, this.H, this.L, this.f448n0);
        R6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M6(boolean z) {
        ((VodDetailLeftPanel) Z5(R.id.llMeun)).setChildFocusable(z);
        int i = R.id.mScrollView;
        ((VodDetailBottomScrollView) Z5(i)).setChildFocusable(z);
        if (z) {
            int i2 = R.id.mLayoutButtons;
            ((VodDetailMenuPanel) Z5(i2)).setDescendantFocusability(262144);
            ((VodDetailMenuPanel) Z5(i2)).setFocusable(true);
            ((VodDetailBottomScrollView) Z5(i)).setFocusable(true);
            return;
        }
        int i3 = R.id.mLayoutButtons;
        ((VodDetailMenuPanel) Z5(i3)).setDescendantFocusability(393216);
        ((VodDetailMenuPanel) Z5(i3)).setFocusable(false);
        ((VodDetailBottomScrollView) Z5(i)).setFocusable(false);
    }

    private final void N6() {
        int i = R.id.mPlayerWindow;
        ((VodPlayerWindow) Z5(i)).setOnFocusChangeListener(new l1(this));
        int i2 = R.id.llMeun;
        ((VodDetailLeftPanel) Z5(i2)).setChildClickListener(new d(this));
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).setChildClickListener(new e(this));
        ((VodPlayerWindow) Z5(i)).setFullScreenListener(new f(this));
        int i3 = R.id.mScrollView;
        ((VodDetailBottomScrollView) Z5(i3)).setStartNewVodAtyListener(new g(this));
        ((VodDetailBottomScrollView) Z5(i3)).setSelectSeaonListener(new h(this));
        ((VodDetailLeftPanel) Z5(i2)).setGenreOnItemClickListener(new i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O6(VodDetailsActivity vodDetailsActivity, View view, boolean z) {
        k.f(vodDetailsActivity, "this$0");
        int i = R.id.mPlayerWindow;
        if (((VodPlayerWindow) vodDetailsActivity.Z5(i)).j()) {
            return;
        }
        ((VodPlayerWindow) vodDetailsActivity.Z5(i)).setBackgroundResource(R.drawable.sel_player_window);
    }

    private final void Q6(AssetData assetData) {
        ((VodDetailBottomScrollView) Z5(R.id.mScrollView)).w0(assetData, this.H, this.G, new j(this));
    }

    private final void R6() {
        if (k.a(this.H, "1") && this.f448n0) {
            ((MarqueTextView) Z5(R.id.mTvTs)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S6(String str) {
        if (this.K != null) {
            y.d(y.a, H4(), ActorDetailsActivity.class, null, new k(str, this), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U6() {
        int playIndex = ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).getPlayIndex();
        int i = R.id.mScrollView;
        if (playIndex != ((VodDetailBottomScrollView) Z5(i)).getPlayIndex()) {
            VodDetailBottomScrollView vodDetailBottomScrollView = (VodDetailBottomScrollView) Z5(i);
            k.e(vodDetailBottomScrollView, "mScrollView");
            VodDetailBottomScrollView.v0(vodDetailBottomScrollView, playIndex, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(VodDetailsActivity vodDetailsActivity) {
        k.f(vodDetailsActivity, "this$0");
        int i = R.id.mLayoutNotice;
        if (((AutoFrameLayout) vodDetailsActivity.Z5(i)) != null) {
            ((AutoFrameLayout) vodDetailsActivity.Z5(i)).setVisibility(8);
        }
    }

    private final void w6() {
        if (eb.a.a.c().size() == 1) {
            sb.c.q(ob.i.d("http://module_main/HomeActivity").u("formPageKey", 2).t(67108864), this, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y6() {
        AssetData assetData = this.K;
        if (assetData != null) {
            if (k.a(assetData != null ? assetData.getHasFavorite() : null, "1")) {
                n nVarH5 = h5();
                AssetData assetData2 = this.K;
                k.c(assetData2);
                nVarH5.G2(assetData2.getContentId());
                return;
            }
            n nVarH6 = h5();
            String str = this.H;
            AssetData assetData3 = this.K;
            k.c(assetData3);
            String name = assetData3.getName();
            if (name == null) {
                name = "";
            }
            AssetData assetData4 = this.K;
            k.c(assetData4);
            nVarH6.O(str, name, assetData4.getContentId(), this.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z6() {
        AssetData assetData = this.K;
        if (assetData != null) {
            if (k.a(assetData != null ? assetData.getHasSubscribe() : null, "1")) {
                n nVarH5 = h5();
                AssetData assetData2 = this.K;
                k.c(assetData2);
                nVarH5.r1(assetData2.getContentId());
                return;
            }
            n nVarH6 = h5();
            String str = this.H;
            AssetData assetData3 = this.K;
            k.c(assetData3);
            nVarH6.Z1(str, assetData3.getContentId());
        }
    }

    public final void B6() {
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) Z5(R.id.mPlayerWindow);
        if (vodPlayerWindow != null) {
            vodPlayerWindow.a();
        }
    }

    public void C2(SearchByContentResultData searchByContentResultData) {
        k.f(searchByContentResultData, "result");
        VodDetailBottomScrollView vodDetailBottomScrollView = (VodDetailBottomScrollView) Z5(R.id.mScrollView);
        List assetList = searchByContentResultData.getAssetList();
        if (!a0.j(assetList)) {
            assetList = null;
        }
        vodDetailBottomScrollView.y0(assetList, this.I, this.L);
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: D6, reason: from bridge method before code generation */
    public n i5() {
        return new v(this, this);
    }

    public void E(String str) {
        k.f(str, "errCode");
        s1.h(this, getString(R.string.subscribe_failed), new int[0]);
    }

    public void I2(AssetData assetData) {
        k.f(assetData, "assetData");
        e.d(11, "l");
        L6(assetData);
        ((VodDetailLeftPanel) Z5(R.id.llMeun)).setNewSelect(assetData);
        e.d(12, "m");
    }

    public final void P6(boolean z) {
        VodDetailMenuPanel vodDetailMenuPanel = (VodDetailMenuPanel) Z5(R.id.mLayoutButtons);
        if (vodDetailMenuPanel != null) {
            vodDetailMenuPanel.setShowQuality(Boolean.valueOf(z));
        }
    }

    public final void T6() {
        VodPlayerWindow vodPlayerWindow = (VodPlayerWindow) Z5(R.id.mPlayerWindow);
        if (vodPlayerWindow != null) {
            vodPlayerWindow.s();
        }
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        e.d(9, "j");
        Intent intent = getIntent();
        k.e(intent, "intent");
        C6(intent);
        E6();
        N6();
        P6(true);
        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).requestFocus();
        e.d(10, "k");
    }

    public void a0(String str) {
        k.f(str, "errCode");
        s1.h(this, getString(R.string.rm_subscribe_failed), new int[0]);
    }

    public void b1(String str) {
        k.f(str, "errCode");
        if (!k.a("portal100006", str) && !k.a("portal100008", str)) {
            D5(str, true, "/getItemData", "vod", this.G, "", "");
        } else {
            s1.h(H4(), getString(R.string.no_item_data), new int[0]);
            Observable.create(new p1(this)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public void c() {
        ((LoadingView) Z5(R.id.mLoadingView)).setVisibility(0);
    }

    public void d() {
        ((LoadingView) Z5(R.id.mLoadingView)).setVisibility(8);
    }

    @Override // com.module.basemvp.a, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.isLongPress()) {
            this.l0 = keyEvent.getKeyCode();
        }
        if (keyEvent.getKeyCode() != this.l0 && keyEvent.getAction() == 0) {
            this.l0 = keyEvent.getKeyCode();
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "start");
        } else if (keyEvent.getAction() == 1) {
            this.l0 = 0;
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "stop");
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.module.basemvp.a
    public void j5(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        k.f(awakenVoiceAssistEvent, "event");
        if (awakenVoiceAssistEvent.getCommad() == 1) {
            ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).c(awakenVoiceAssistEvent);
        }
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R.layout.activity_voddetails;
    }

    @m
    public final void onEventAutoPlayNextEpisodeEvent(AutoPlayNextEpisodeEvent autoPlayNextEpisodeEvent) {
        k.f(autoPlayNextEpisodeEvent, "event");
        U6();
    }

    @m
    public final void onEventFinish(FinishVodDetailEvent finishVodDetailEvent) {
        k.f(finishVodDetailEvent, "event");
        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).s();
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b1 */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append('e');
        sb.append(i);
        e.d(4, sb.toString());
        boolean z = true;
        if (!(keyEvent != null && keyEvent.getAction() == 0)) {
            return false;
        }
        if (i != 4) {
            if (i == 19) {
                Boolean boolO0 = ((VodDetailBottomScrollView) Z5(R.id.mScrollView)).o0();
                if (boolO0 == null) {
                    int i2 = R.id.mLayoutButtons;
                    if (((VodDetailMenuPanel) Z5(i2)).getFocusedChild() == null) {
                        z = false;
                    } else if (((VodDetailMenuPanel) Z5(i2)).u()) {
                        F6();
                    } else {
                        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).requestFocus(33);
                        z = false;
                    }
                } else if (!boolO0.booleanValue()) {
                    ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).w(33);
                }
            } else if (i != 20 || ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).getFocusedChild() == null || !((VodDetailBottomScrollView) Z5(R.id.mScrollView)).p0()) {
                z = false;
            }
        } else if (((VodPlayerWindow) Z5(R.id.mPlayerWindow)).j()) {
            z = false;
        } else {
            T6();
            w6();
            finish();
        }
        return (z || this.K == null) ? z : ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).k(i, keyEvent);
    }

    public void p(List<FavIdDataItem> list) {
        AssetData assetData;
        k.f(list, "favId");
        re.c.d().m(new UpdateVodFavEvent());
        AssetData assetData2 = this.K;
        if (assetData2 != null) {
            assetData2.setHasFavorite("1");
        }
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).setFavoriteState(true);
        if (list.size() > 0 && (assetData = this.K) != null) {
            assetData.setFavoriteId(list.get(0).getFavoriteId());
        }
        ca.p1 p1Var = ca.p1.a;
        String strA = ca.p1.c.a.a();
        AssetData assetData3 = this.K;
        k.c(assetData3);
        p1Var.c(strA, assetData3);
    }

    public void r1(String str) {
        k.f(str, "errCode");
        ((VodDetailBottomScrollView) Z5(R.id.mScrollView)).y0(null, this.I, this.L);
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        e.d(8, "i");
        super.setContentView(i);
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void stopWhenPlayVoiceLive(StopWhenPlayVoiceLiveEvent stopWhenPlayVoiceLiveEvent) {
        k.f(stopWhenPlayVoiceLiveEvent, "event");
        ((VodPlayerWindow) Z5(R.id.mPlayerWindow)).s();
    }

    public void u(String str) {
        k.f(str, "errCode");
        if (!k.a(str, "portal100061")) {
            s1.h(this, getString(R.string.favorite_failed), new int[0]);
            return;
        }
        s1.i(this, getString(com.module.R.string.error_code_user_type) + "11" + getString(com.module.R.string.user_ef11), new int[0]);
    }

    public void v(String str) {
        k.f(str, "errCode");
        s1.h(this, getString(R.string.rm_favorite_failed), new int[0]);
    }

    public void O0(AddSubscribeData addSubscribeData) {
        int subscribeId;
        re.c.d().m(new UpdateSubscribeEvent());
        AssetData assetData = this.K;
        if (assetData != null) {
            if (addSubscribeData != null) {
                subscribeId = addSubscribeData.getSubscribeId();
            } else {
                subscribeId = 0;
            }
            assetData.setSubscribeId(subscribeId);
        }
        AssetData assetData2 = this.K;
        if (assetData2 != null) {
            assetData2.setHasSubscribe("1");
        }
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).setSubscribeState(true);
        int i = R.id.mLayoutNotice;
        ((AutoFrameLayout) Z5(i)).setVisibility(0);
        ((AutoFrameLayout) Z5(i)).postDelayed(new o1(this), 5000L);
        ca.p1 p1Var = ca.p1.a;
        String strG = ca.p1.c.a.g();
        AssetData assetData3 = this.K;
        k.c(assetData3);
        p1Var.g(strG, assetData3);
    }

    public void g() {
        c();
        h.a.I(new b(this));
    }

    public void i3() {
        re.c.d().m(new UpdateSubscribeEvent());
        AssetData assetData = this.K;
        if (assetData != null) {
            assetData.setHasSubscribe("0");
        }
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).setSubscribeState(false);
    }

    public void o(FavoriteList favoriteList) {
        re.c.d().m(new UpdateVodFavEvent());
        AssetData assetData = this.K;
        if (assetData != null) {
            assetData.setHasFavorite("0");
        }
        ((VodDetailMenuPanel) Z5(R.id.mLayoutButtons)).setFavoriteState(false);
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        A6();
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
