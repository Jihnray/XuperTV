package wc;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ca.p1;
import ca.s1;
import com.advertlib.bean.AdInfoWrapper;
import com.module.bean.Album;
import com.module.bean.AudioInfoBean;
import com.module.bean.AudioInfoUtil;
import com.module.bean.DefinitionBean;
import com.module.bean.Link;
import com.module.bean.QualityBean;
import com.module.bean.QualityBeanKt;
import com.module.bean.RecordAudioInfoBean;
import com.module.bean.RecordSubtitleInfoBean;
import com.module.bean.SourceBean;
import com.module.bean.VodQualityBean;
import com.module.event.AutoPlayNextEpisodeEvent;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.StopVodPlayEvent;
import com.module.event.VodFullScreenEvent;
import com.module.playsetting.view.PlaySettingView;
import com.module.view.MFInfoBar;
import com.module.view.SelectionView;
import com.request.bean.SubtitleDownloadErrorEvent;
import com.request.bean.SubtitleDownloadFinishEvent;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.bean.AudioTrack;
import com.titans.entity.RangerPlayTag;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.bean.SubTitleFileList;
import core.request.bean.SubTitleItemData;
import core.request.result.AssetData;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.LicenseData;
import core.request.result.MovieList;
import core.request.result.SimpleProgramList;
import core.request.result.StartPlayVODResultData;
import core.request.result.StartPlayVODResultDataItem;
import core.request.result.TotalMovieListItem;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n1 extends g9.d<sc.e0> implements qc.g, PlaySettingView.b, MFInfoBar.b, ec.a {
    private AssetData A0;
    private SimpleProgramList B0;
    private Disposable B1;
    private int C0;
    private List<SubTitleItemData> F1;
    private int G0;
    private Album G1;
    private boolean H0;
    private String H1;
    private boolean I0;
    private boolean J1;
    private Disposable L1;
    private boolean M0;
    private boolean M1;
    private ImageView N0;
    private boolean O0;
    private ia.w0 O1;
    private boolean R0;
    private boolean S0;
    private boolean T0;
    private int U0;
    private Disposable V0;
    private int W0;
    private boolean X0;
    private int Y0;
    private boolean b1;
    private int d1;
    private boolean f1;
    private boolean g1;
    private boolean i1;
    private Program j1;
    private Disposable k1;
    private Program l1;
    private List<SubTitleItemData> m1;
    private int n1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private vc.d f11u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ja.g f12v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private vc.h f13w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f14x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private hc.e f16y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private StartPlayVODResultData f18z1;
    public Map<Integer, View> Q1 = new LinkedHashMap();

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final String f15y0 = "VodPlayerFragment";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f17z0 = true;
    private String D0 = "";
    private String E0 = "";
    private String F0 = "";
    private String J0 = "";
    private String K0 = "";
    private String L0 = "";
    private String P0 = "";
    private List<DefinitionBean> Q0 = new ArrayList();
    private String Z0 = "";
    private String a1 = "";
    private int c1 = 1;
    private String e1 = "user";
    private boolean h1 = true;
    private boolean o1 = true;
    private int p1 = -1;
    private int q1 = -1;
    private String r1 = "";
    private String s1 = "";
    private final td.f t1 = td.g.a(g.e);
    private String A1 = "";
    private HashMap<String, TotalMovieListItem> C1 = new HashMap<>();
    private List<VodQualityBean> D1 = new ArrayList();
    private QualityBean E1 = QualityBeanKt.getQUALITY_FHD();
    private boolean I1 = true;
    private final td.f K1 = td.g.a(f.e);
    private final e N1 = new e(this);
    private d P1 = new d(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gc() {
    }

    private final void Hc() {
        this.b1 = false;
        ((TextView) sa(R.id.mTvPlayTip)).setVisibility(8);
        Nb();
    }

    private final boolean Ib(Program program, int i) {
        return false;
    }

    private final void Nb() {
        int[] iArr;
        int[] iArr2;
        this.T0 = false;
        String str = "";
        String str2 = kotlin.jvm.internal.k.a(this.E0, "0") ? this.D0 : "";
        if (kotlin.jvm.internal.k.a(this.E0, "0")) {
            int i = this.c1;
            if (i > 1 || this.G0 != 0) {
                int i2 = this.Y0;
                iArr2 = (i2 == 0 || i + 1 <= i2) ? new int[]{i, i + 1} : new int[]{i};
            } else {
                iArr2 = new int[]{0, 1};
            }
            str = "1";
            iArr = iArr2;
        } else {
            iArr = null;
        }
        this.f18z1 = null;
        this.l1 = null;
        ((sc.e0) u9()).I0(this.C0, this.D0, str2, this.F0, 0, str, iArr);
    }

    private final void Uc(int i) {
        if (i == -1) {
            return;
        }
        p1.a.E("fullScreen", this.D1.get(i).getQualityValue());
        if (kotlin.jvm.internal.k.a(this.E1.getQualityValue(), this.D1.get(i).getQualityValue())) {
            return;
        }
        if (this.D1.get(i).isAuth()) {
            ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(11);
        } else if (eb.e0.a.P()) {
            s1.h(G6(), g7(R.string.vod_detail_un_support_quality), new int[0]);
        } else {
            s1.g(G6(), g7(R.string.play_not_vip), new int[0]);
        }
        if (Hd(this.D1, i)) {
            return;
        }
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(9);
    }

    static /* synthetic */ void kc(n1 n1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        n1Var.jc(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pc() {
    }

    public void F5() {
    }

    public void G5(long j) {
    }

    public final void Gd() {
        hc.e eVar = null;
        Nc(this, false, 1, null);
        hc.e eVar2 = this.f16y1;
        if (eVar2 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar2 = null;
        }
        eVar2.B();
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar = eVar3;
        }
        eVar.setVisibility(8);
    }

    public final void Jc() {
        this.A0 = null;
    }

    public void Q1() {
    }

    public void W1() {
    }

    public void Z2(Status status) {
        kotlin.jvm.internal.k.f(status, "status");
    }

    public void a2() {
    }

    public void b2(Bitmap bitmap) {
        kotlin.jvm.internal.k.f(bitmap, "bitmap");
    }

    public void i3() {
    }

    public void k(String str, String str2, long j) {
        kotlin.jvm.internal.k.f(str, "adName");
        kotlin.jvm.internal.k.f(str2, "path");
    }

    public boolean k1() {
        return false;
    }

    public void k9() {
        this.Q1.clear();
    }

    protected void o9() {
    }

    public void r2() {
    }

    public void s3(long j) {
    }

    public View sa(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.Q1;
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

    public void u4() {
    }

    public void z1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Ad(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final void Bc(HashMap<String, TotalMovieListItem> map, String str, boolean z) {
        String name;
        String contentId;
        if (map.isEmpty()) {
            return;
        }
        eb.z zVar = eb.z.a;
        eb.z.a aVar = eb.z.a.c;
        List listI = zVar.i(aVar);
        List listJ = zVar.j(aVar);
        if (!(listI == null || listI.isEmpty())) {
            kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar2 = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar3 = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar4 = new kotlin.jvm.internal.w();
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.w wVar5 = new kotlin.jvm.internal.w();
            wVar5.a = new ArrayList();
            this.Q0.clear();
            Disposable disposable = this.B1;
            if (disposable != null) {
                disposable.dispose();
            }
            this.B1 = Observable.create(new h1(map, wVar3, wVar4, this, arrayList, wVar2, wVar, listJ)).compose(v2.f.a()).subscribe(new i1(new q(wVar5, wVar4, this, arrayList, str)), new j1(r.e), new k1());
            return;
        }
        int iA = eb.p.a.a();
        int i = iA == 0 ? 20900 : iA;
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a aVar2 = (com.module.basemvp.a) eVarZ6;
        ca.x xVar = ca.x.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String strC = ca.x.c(xVar, contextK8, String.valueOf(i), false, 4, null);
        AssetData assetData = this.A0;
        String str2 = (assetData == null || (contentId = assetData.getContentId()) == null) ? "" : contentId;
        AssetData assetData2 = this.A0;
        com.module.basemvp.a.J5(aVar2, i, false, null, strC, "apk", "vod", str2, (assetData2 == null || (name = assetData2.getName()) == null) ? "" : name, "", "", null, 1024, null);
        this.T0 = false;
        this.R0 = true;
        this.S0 = true;
    }

    private final void Bd(Program program, boolean z, boolean z7) {
        if (kotlin.jvm.internal.k.a(program.getName(), this.Z0)) {
            this.M1 = false;
            Observable.fromCallable(new m1(this, program)).compose(v2.f.b()).subscribe(new a0(new c0(this, z, z7, program)), new b0(d0.e));
        }
    }

    static /* synthetic */ void Cc(n1 n1Var, HashMap map, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        n1Var.Bc(map, str, z);
    }

    static /* synthetic */ void Cd(n1 n1Var, Program program, boolean z, boolean z7, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z7 = false;
        }
        n1Var.Bd(program, z, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dc(HashMap map, kotlin.jvm.internal.w wVar, kotlin.jvm.internal.w wVar2, n1 n1Var, ArrayList arrayList, kotlin.jvm.internal.w wVar3, kotlin.jvm.internal.w wVar4, List list, ObservableEmitter observableEmitter) {
        List<DefinitionBean> list2;
        Iterator it;
        String str;
        int i;
        kotlin.jvm.internal.w wVar5 = wVar2;
        kotlin.jvm.internal.k.f(map, "$map");
        kotlin.jvm.internal.k.f(wVar, "$sourceBeanList");
        kotlin.jvm.internal.k.f(wVar5, "$playVODResultDataItem");
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(arrayList, "$mediaList");
        kotlin.jvm.internal.k.f(wVar3, "$audioInfoBeanList");
        kotlin.jvm.internal.k.f(wVar4, "$audioTag");
        kotlin.jvm.internal.k.f(list, "$cdnTagList");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str2 = (String) entry.getKey();
            TotalMovieListItem totalMovieListItem = (TotalMovieListItem) entry.getValue();
            wVar.a = new ArrayList();
            wVar5.a = totalMovieListItem;
            String quality = totalMovieListItem.getQuality();
            String str3 = "";
            if (quality == null) {
                quality = "";
            }
            List<MovieList> movieList = totalMovieListItem.getMovieList();
            kotlin.jvm.internal.k.c(movieList);
            for (MovieList movieList2 : movieList) {
                List licenseList = movieList2.getLicenseList();
                boolean z = !(licenseList == null || licenseList.isEmpty());
                if (kotlin.jvm.internal.k.a(n1Var.E1.getQualityValue(), str2)) {
                    String audioInfo = movieList2.getAudioInfo();
                    List<String> listT = audioInfo != null ? me.l.T(audioInfo, new String[]{","}, false, 0, 6, null) : null;
                    wVar3.a = new ArrayList();
                    if ((listT == null || listT.isEmpty()) || TextUtils.isEmpty(movieList2.getAudioInfo())) {
                        it = it2;
                        str = str3;
                        i = 0;
                        wVar4.a = "unkown";
                        List list3 = (List) wVar3.a;
                        String contentId = movieList2.getContentId();
                        list3.add(new AudioInfoBean(contentId == null ? str : contentId, quality, "unkown", null, 8, null));
                    } else {
                        String audioInfo2 = movieList2.getAudioInfo();
                        wVar4.a = audioInfo2 != null ? audioInfo2 : "unkown";
                        for (String str4 : listT) {
                            List list4 = (List) wVar3.a;
                            String contentId2 = movieList2.getContentId();
                            list4.add(new AudioInfoBean(contentId2 == null ? str3 : contentId2, quality, str4, null, 8, null));
                            str3 = str3;
                            it2 = it2;
                        }
                        it = it2;
                        str = str3;
                        i = 0;
                    }
                    List list5 = (List) wVar.a;
                    String contentId3 = movieList2.getContentId();
                    list5.add(new SourceBean(contentId3 == null ? str : contentId3, (String) wVar4.a, (List) wVar3.a, z, 0, 16, null));
                } else {
                    it = it2;
                    str = str3;
                    i = 0;
                }
                if (z) {
                    List licenseList2 = movieList2.getLicenseList();
                    LicenseData licenseData = licenseList2 != null ? (LicenseData) ud.j.C(licenseList2, i) : null;
                    kotlin.jvm.internal.k.c(licenseData);
                    if (list.contains(licenseData.getTag())) {
                        String contentId4 = movieList2.getContentId();
                        String str5 = contentId4 == null ? str : contentId4;
                        String license = licenseData.getLicense();
                        String audioInfo3 = movieList2.getAudioInfo();
                        String str6 = audioInfo3 == null ? str : audioInfo3;
                        String quality2 = totalMovieListItem.getQuality();
                        String str7 = quality2 == null ? str : quality2;
                        String encodeFormat = movieList2.getEncodeFormat();
                        String str8 = encodeFormat == null ? str : encodeFormat;
                        String videoFormat = movieList2.getVideoFormat();
                        String str9 = videoFormat == null ? str : videoFormat;
                        String volume = movieList2.getVolume();
                        arrayList.add(new Media(str5, license, str6, str7, str8, str9, volume == null ? str : volume));
                    }
                }
                str3 = str;
                it2 = it;
            }
            Iterator it3 = it2;
            if (wa.b.g((List) wVar.a) && (list2 = n1Var.Q0) != null) {
                list2.add(new DefinitionBean(str2, (List) wVar.a, 0, 4, null));
            }
            wVar5 = wVar2;
            it2 = it3;
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Dd(n1 n1Var, Program program) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(program, "$result");
        return Boolean.valueOf(Jb(n1Var, program, 0, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ec(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fb(HashMap<String, TotalMovieListItem> map) {
        if (map.containsKey(this.E1.getQualityValue())) {
            return;
        }
        if (kotlin.jvm.internal.k.a(this.E1.getQualityValue(), "480p")) {
            if (map.containsKey("720p")) {
                this.E1 = QualityBeanKt.getQUALITY_HD();
            } else if (map.containsKey("1080p")) {
                this.E1 = QualityBeanKt.getQUALITY_FHD();
            }
        } else if (kotlin.jvm.internal.k.a(this.E1.getQualityValue(), "720p")) {
            if (map.containsKey("1080p")) {
                this.E1 = QualityBeanKt.getQUALITY_FHD();
            } else if (map.containsKey("480p")) {
                this.E1 = QualityBeanKt.getQUALITY_SD();
            }
        } else if (kotlin.jvm.internal.k.a(this.E1.getQualityValue(), "1080p")) {
            if (map.containsKey("720p")) {
                this.E1 = QualityBeanKt.getQUALITY_HD();
            } else if (map.containsKey("480p")) {
                this.E1 = QualityBeanKt.getQUALITY_SD();
            }
        }
        xc.b.a.b(this.E1.getQualityInt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fd(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Gb() {
        Disposable disposable;
        Disposable disposable2 = this.V0;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (!z || (disposable = this.V0) == null) {
            return;
        }
        disposable.dispose();
    }

    private final void Ic() {
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(0);
        this.R0 = false;
        this.S0 = false;
        Tc();
        if (this.M0) {
            md();
        }
    }

    static /* synthetic */ boolean Jb(n1 n1Var, Program program, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        return n1Var.Ib(program, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kb(Program program) {
        this.k1 = Observable.create(new d1(this)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new e1(new a(this, program)));
    }

    private final void Kc() {
        int i = R.id.mInfoBar;
        ((MFInfoBar) sa(i)).setStatus(1);
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.w(0L);
        vd(0);
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar3 = null;
        }
        if (eVar3.s()) {
            hc.e eVar4 = this.f16y1;
            if (eVar4 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
            } else {
                eVar2 = eVar4;
            }
            if (eVar2.getDuration() > 0) {
                ((MFInfoBar) sa(i)).setStatus(3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x002f */
    public static final void Kd(n1 n1Var, String str, List list, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$programId");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        String str2 = n1Var.a1;
        if (kotlin.jvm.internal.k.a(n1Var.E0, "1")) {
            if (!(str2 == null || str2.length() == 0)) {
                str = str2;
            }
        } else {
            str = str2;
        }
        n2.g gVar = (n2.g) ob.i.e(n2.g.class, new Object[0]);
        Album albumG = gVar != null ? gVar.g(str, k9.d.a.y0()) : null;
        if (albumG != null) {
            n1Var.G1 = albumG;
        }
        n1Var.Zb(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lb(n1 n1Var, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        n2.g gVar = (n2.g) ob.i.e(n2.g.class, new Object[0]);
        Link linkC = gVar != null ? gVar.c(n1Var.Z0) : null;
        if (linkC == null) {
            linkC = new Link();
        }
        observableEmitter.onNext(linkC);
        observableEmitter.onComplete();
    }

    private final void Lc() {
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.v();
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(3);
        wd(this, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mb(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Md(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void Nc(n1 n1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        n1Var.Mc(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nd(HashMap<String, TotalMovieListItem> map) {
        this.C1.clear();
        this.C1.putAll(map);
    }

    private final void Ob() {
        String contentId;
        if (this.H0) {
            return;
        }
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        AssetData assetData = this.A0;
        if (assetData != null) {
            contentId = assetData != null ? assetData.getContentId() : null;
        } else {
            contentId = this.D0;
        }
        wVar.a = contentId;
        if (contentId == null) {
            return;
        }
        v2.g.c("delete album", new x0(wVar), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oc(AssetData assetData, int i, n1 n1Var, SimpleProgramList simpleProgramList, int i2, kotlin.jvm.internal.u uVar) {
        String contentId;
        String contentId2;
        String contentId3;
        String contentId4;
        String contentId5;
        String contentId6;
        Link link;
        String strA;
        n2.g gVar;
        n2.g gVar2;
        String contentId7;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(uVar, "$recordTime");
        if (assetData == null || i <= 5000) {
            return;
        }
        synchronized (n1.class) {
            n2.g gVar3 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            Album albumG = gVar3 != null ? gVar3.g(assetData.getContentId(), k9.d.a.y0()) : null;
            if (albumG == null) {
                albumG = new Album();
                albumG.setTypeId(k9.d.a.y0());
                albumG.setContentId(assetData.getContentId());
            }
            albumG.setAlbumType(assetData.getProgramType());
            albumG.setShelveType(n1Var.E0);
            albumG.setAlbumTitle(assetData.getName());
            albumG.setAlbumPic(ca.q0.a.i(assetData.getPosterList(), ca.q0.a.d));
            albumG.setMovieRate(assetData.getScore());
            albumG.setPlayIndexTitle(String.valueOf(simpleProgramList != null ? Integer.valueOf(simpleProgramList.getSeriesNumber()) : null));
            albumG.setPostiveplayIndex(i2);
            List simpleProgramList2 = assetData.getSimpleProgramList();
            albumG.setStreamNumber(simpleProgramList2 != null ? simpleProgramList2.size() : 0);
            albumG.setAlbumState(assetData.getUpdateCount());
            albumG.setTotalNum(assetData.getVolumnCount());
            albumG.setTime(s1.d());
            albumG.setAlias(assetData.getAlias());
            String contentType = assetData.getContentType();
            if (contentType == null) {
                contentType = "";
            }
            albumG.setContentType(contentType);
            AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
            AssetData assetData2 = n1Var.A0;
            if (assetData2 == null || (contentId = assetData2.getContentId()) == null) {
                contentId = "";
            }
            Object selectSwitch = audioInfoUtil.getSelectSwitch(contentId);
            if (selectSwitch == null) {
                selectSwitch = "";
            }
            albumG.setSubLanguageSwitch(selectSwitch.toString());
            AssetData assetData3 = n1Var.A0;
            if (assetData3 == null || (contentId2 = assetData3.getContentId()) == null) {
                contentId2 = "";
            }
            RecordSubtitleInfoBean selectSubtitle = audioInfoUtil.getSelectSubtitle(contentId2);
            albumG.setSubLanguage(selectSubtitle != null ? selectSubtitle.getSubTitleLanguage() : null);
            AssetData assetData4 = n1Var.A0;
            if (assetData4 == null || (contentId3 = assetData4.getContentId()) == null) {
                contentId3 = "";
            }
            RecordSubtitleInfoBean selectSubtitle2 = audioInfoUtil.getSelectSubtitle(contentId3);
            albumG.setSubIndex(selectSubtitle2 != null ? selectSubtitle2.getSubtitleIndex() : -1);
            AssetData assetData5 = n1Var.A0;
            if (assetData5 == null || (contentId4 = assetData5.getContentId()) == null) {
                contentId4 = "";
            }
            Integer subtitleSize = audioInfoUtil.getSubtitleSize(contentId4);
            albumG.setSubSize(subtitleSize != null ? subtitleSize.intValue() : -1);
            AssetData assetData6 = n1Var.A0;
            if (assetData6 == null || (contentId5 = assetData6.getContentId()) == null) {
                contentId5 = "";
            }
            Integer subtitleColor = audioInfoUtil.getSubtitleColor(contentId5);
            albumG.setSubStyle(subtitleColor != null ? subtitleColor.intValue() : -1);
            AssetData assetData7 = n1Var.A0;
            if (assetData7 == null || (contentId6 = assetData7.getContentId()) == null) {
                contentId6 = "";
            }
            String realAudioMap = audioInfoUtil.getRealAudioMap(contentId6);
            if (realAudioMap == null) {
                realAudioMap = "";
            }
            albumG.setRealAudio(realAudioMap);
            n2.g gVar4 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            if (gVar4 != null) {
                gVar4.e(albumG);
            }
            n2.g gVar5 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            if (gVar5 != null) {
                if (simpleProgramList == null || (contentId7 = simpleProgramList.getContentId()) == null) {
                    contentId7 = "";
                }
                link = gVar5.c(contentId7);
            } else {
                link = null;
            }
            if (link == null) {
                link = new Link();
                link.setProgramId(assetData.getContentId());
                link.setContentId(simpleProgramList != null ? simpleProgramList.getContentId() : null);
            }
            link.setRecordTime(uVar.a);
            n2.g gVar6 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            if (gVar6 != null) {
                gVar6.f(link);
            }
            if (k2.a.a.a().x()) {
                String strE = m2.c.e();
                kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
                String strM = me.l.m(strE, " ", "", false, 4, null);
                Locale locale = Locale.US;
                kotlin.jvm.internal.k.e(locale, "US");
                String lowerCase = strM.toLowerCase(locale);
                kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
                d9.b.a aVar = d9.b.d;
                Context contextA = aVar.a();
                n2.g gVar7 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
                if (gVar7 == null || (strA = gVar7.a()) == null) {
                    strA = "";
                }
                String path = contextA.getDatabasePath(strA).getPath();
                String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
                String path2 = aVar.a().getDatabasePath("user_vod.db-shm").getPath();
                String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
                String path3 = aVar.a().getDatabasePath("user_vod.db-wal").getPath();
                n2.g gVar8 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
                if (gVar8 != null) {
                    kotlin.jvm.internal.k.e(path, "oldPath");
                    gVar8.d(path, str);
                }
                if (new File(path2).exists() && (gVar2 = (n2.g) ob.i.e(n2.g.class, new Object[0])) != null) {
                    kotlin.jvm.internal.k.e(path2, "oldPath1");
                    gVar2.d(path2, str2);
                }
                if (new File(path3).exists() && (gVar = (n2.g) ob.i.e(n2.g.class, new Object[0])) != null) {
                    kotlin.jvm.internal.k.e(path3, "oldPath2");
                    gVar.d(path3, str3);
                }
            }
            td.t tVar = td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pb(kotlin.jvm.internal.w wVar) {
        String strA;
        n2.g gVar;
        n2.g gVar2;
        kotlin.jvm.internal.k.f(wVar, "$targetContentId");
        synchronized (n1.class) {
            n2.g gVar3 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            if (gVar3 != null) {
                gVar3.b(k9.d.a.y0(), (String) wVar.a);
            }
            if (k2.a.a.a().x()) {
                String strE = m2.c.e();
                kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
                String strM = me.l.m(strE, " ", "", false, 4, null);
                Locale locale = Locale.US;
                kotlin.jvm.internal.k.e(locale, "US");
                String lowerCase = strM.toLowerCase(locale);
                kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
                d9.b.a aVar = d9.b.d;
                Context contextA = aVar.a();
                n2.g gVar4 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
                if (gVar4 == null || (strA = gVar4.a()) == null) {
                    strA = "";
                }
                String path = contextA.getDatabasePath(strA).getPath();
                String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
                String path2 = aVar.a().getDatabasePath("user_vod.db-shm").getPath();
                String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
                String path3 = aVar.a().getDatabasePath("user_vod.db-wal").getPath();
                n2.g gVar5 = (n2.g) ob.i.e(n2.g.class, new Object[0]);
                if (gVar5 != null) {
                    kotlin.jvm.internal.k.e(path, "oldPath");
                    gVar5.d(path, str);
                }
                if (new File(path2).exists() && (gVar2 = (n2.g) ob.i.e(n2.g.class, new Object[0])) != null) {
                    kotlin.jvm.internal.k.e(path2, "oldPath1");
                    gVar2.d(path2, str2);
                }
                if (new File(path3).exists() && (gVar = (n2.g) ob.i.e(n2.g.class, new Object[0])) != null) {
                    kotlin.jvm.internal.k.e(path3, "oldPath2");
                    gVar.d(path3, str3);
                }
            }
            td.t tVar = td.t.a;
        }
    }

    private final void Pc(boolean z) {
        long currentProgress;
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        if (!eVar.s()) {
            hc.e eVar3 = this.f16y1;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar3 = null;
            }
            eVar3.v();
            ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(3);
        }
        if (z) {
            hc.e eVar4 = this.f16y1;
            if (eVar4 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar4 = null;
            }
            currentProgress = eVar4.getCurrentProgress() + ((long) 10000);
        } else {
            hc.e eVar5 = this.f16y1;
            if (eVar5 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar5 = null;
            }
            currentProgress = eVar5.getCurrentProgress() - ((long) 10000);
        }
        hc.e eVar6 = this.f16y1;
        if (eVar6 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar6 = null;
        }
        hc.e eVar7 = this.f16y1;
        if (eVar7 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar7 = null;
        }
        eVar6.w(currentProgress >= eVar7.getDuration() ? currentProgress - ((long) 1000) : currentProgress);
        hc.e eVar8 = this.f16y1;
        if (eVar8 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar2 = eVar8;
        }
        vd(currentProgress >= eVar2.getDuration() ? ((int) currentProgress) - 1000 : (int) currentProgress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Qb(int i) {
        List<SubTitleFileList> file;
        if (wa.b.d(this.m1)) {
            return false;
        }
        List<SubTitleItemData> list = this.m1;
        SubTitleItemData subTitleItemData = list != null ? (SubTitleItemData) ud.j.C(list, i) : null;
        if (subTitleItemData == null || (file = subTitleItemData.getFile()) == null) {
            return false;
        }
        for (SubTitleFileList subTitleFileList : file) {
            if (kotlin.jvm.internal.k.a(subTitleFileList.getFileType(), "srt")) {
                return subTitleFileList.getDownloadFinished() && subTitleFileList.getDownloadError();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Rc() {
        int size = this.D1.size();
        for (int i = 0; i < size; i++) {
            i2.b.b(this.f15y0, "setDefaultLandQuality:" + this.E1.getQualityValue(), new Object[0]);
            if (kotlin.jvm.internal.k.a(this.D1.get(i).getQualityValue(), this.E1.getQualityValue())) {
                i2.b.b(this.f15y0, "setDefaultLandQuality:position" + i, new Object[0]);
                ((MFInfoBar) sa(R.id.mInfoBar)).setQualitySelection(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sc() {
        QualityBean quality_sd;
        int iA = xc.b.a.a();
        if (iA == 1) {
            quality_sd = QualityBeanKt.getQUALITY_SD();
        } else if (iA != 2) {
            quality_sd = iA != 3 ? QualityBeanKt.getQUALITY_FHD() : QualityBeanKt.getQUALITY_FHD();
        } else {
            quality_sd = QualityBeanKt.getQUALITY_HD();
        }
        this.E1 = quality_sd;
    }

    private final db.o Tb() {
        return (db.o) this.K1.getValue();
    }

    private final void Tc() {
        if (this.A0 != null) {
            MFInfoBar mFInfoBar = (MFInfoBar) sa(R.id.mInfoBar);
            kotlin.jvm.internal.k.e(mFInfoBar, "mInfoBar");
            AssetData assetData = this.A0;
            kotlin.jvm.internal.k.c(assetData);
            MFInfoBar.v0(mFInfoBar, assetData, this.G0, this.E0, false, 8, null);
            dd();
            hd();
        }
        int i = R.id.mInfoBar;
        ((MFInfoBar) sa(i)).setSettingFunctionListener(this);
        ((MFInfoBar) sa(i)).setOnPlayMenuCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ga.g Ub() {
        return (ga.g) this.t1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ac(List<SubTitleItemData> list, String str) {
        ((TextView) sa(R.id.mTvSubtitle)).setText("");
        yd(list, str);
        Jd(list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ad(HashMap<String, TotalMovieListItem> map) {
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("480p")) {
            TotalMovieListItem totalMovieListItem = map.get("480p");
            kotlin.jvm.internal.k.c(totalMovieListItem);
            List movieList = totalMovieListItem.getMovieList();
            if (movieList == null || movieList.isEmpty()) {
                arrayList.add(new VodQualityBean("480P", "480p", false, false));
            } else {
                arrayList.add(new VodQualityBean("480P", "480p", false, true));
            }
        }
        if (map.containsKey("720p")) {
            TotalMovieListItem totalMovieListItem2 = map.get("720p");
            kotlin.jvm.internal.k.c(totalMovieListItem2);
            List movieList2 = totalMovieListItem2.getMovieList();
            if (movieList2 == null || movieList2.isEmpty()) {
                arrayList.add(new VodQualityBean("720P", "720p", true, false));
            } else {
                arrayList.add(new VodQualityBean("720P", "720p", true, true));
            }
        }
        if (map.containsKey("1080p")) {
            TotalMovieListItem totalMovieListItem3 = map.get("1080p");
            kotlin.jvm.internal.k.c(totalMovieListItem3);
            List movieList3 = totalMovieListItem3.getMovieList();
            if (movieList3 == null || movieList3.isEmpty()) {
                arrayList.add(new VodQualityBean("1080P", "1080p", true, false));
            } else {
                arrayList.add(new VodQualityBean("1080P", "1080p", true, true));
            }
        }
        this.D1.clear();
        this.D1.addAll(arrayList);
        if (k2.a.a.a().F() && (!this.D1.isEmpty())) {
            ((MFInfoBar) sa(R.id.mInfoBar)).setQualityData(this.D1);
            Rc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bc(DefinitionBean definitionBean) {
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        RecordAudioInfoBean aduioRecord = audioInfoUtil.getAduioRecord(this.a1);
        SourceBean selectSource = definitionBean.getSelectSource();
        if (aduioRecord != null && aduioRecord.getSourceIndex() < definitionBean.getSourceList().size() && aduioRecord.getAudioIndex() < ((SourceBean) definitionBean.getSourceList().get(aduioRecord.getSourceIndex())).getAudioInfoList().size() && kotlin.jvm.internal.k.a(aduioRecord.getAudio(), ((AudioInfoBean) ((SourceBean) definitionBean.getSourceList().get(aduioRecord.getSourceIndex())).getAudioInfoList().get(aduioRecord.getAudioIndex())).getLanguage())) {
            definitionBean.setSelectSourceIndex(aduioRecord.getSourceIndex());
            definitionBean.getSelectSource().setSelectAudio(aduioRecord.getAudioIndex());
            audioInfoUtil.putRealAudioMap(this.a1, aduioRecord.getAudio());
            return;
        }
        i2.b.b("selectAudio", "mSubAndAudioAlbum:" + this.G1, new Object[0]);
        if (this.G1 == null) {
            Observable.create(new q0(this)).compose(v2.f.b()).subscribe(new r0(new b(this, selectSource, definitionBean)), new s0(c.e));
        } else {
            Yb(selectSource.getAudioTag(), definitionBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cc(n1 n1Var, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        n2.g gVar = (n2.g) ob.i.e(n2.g.class, new Object[0]);
        Album albumG = gVar != null ? gVar.g(n1Var.a1, k9.d.a.y0()) : null;
        if (albumG != null) {
            n1Var.G1 = albumG;
            i2.b.b("selectAudio", "mSubAndAudioAlbum:" + n1Var.G1, new Object[0]);
        }
        Album album = n1Var.G1;
        String realAudio = album != null ? album.getRealAudio() : null;
        if (realAudio == null) {
            realAudio = "";
        }
        observableEmitter.onNext(realAudio);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(n1 n1Var, SubTitleItemData subTitleItemData) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(subTitleItemData, "$it");
        ga.g gVarUb = n1Var.Ub();
        Context contextK8 = n1Var.K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        ga.g.n(gVarUb, contextK8, n1Var.Z0, subTitleItemData, null, 8, null);
        wd(n1Var, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ec(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ed(n1 n1Var, ObservableEmitter observableEmitter) {
        String contentId;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        AssetData assetData = n1Var.A0;
        if (assetData == null || (contentId = assetData.getContentId()) == null) {
            contentId = "";
        }
        Integer subtitleColor = audioInfoUtil.getSubtitleColor(contentId);
        int iIntValue = subtitleColor != null ? subtitleColor.intValue() : -1;
        n1Var.q1 = iIntValue;
        if (iIntValue == -1) {
            n2.g gVar = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            Album albumG = gVar != null ? gVar.g(n1Var.a1, k9.d.a.y0()) : null;
            if (albumG != null) {
                i2.b.b("selectAudio", "mSubAndAudioAlbum:" + n1Var.G1, new Object[0]);
                n1Var.G1 = albumG;
            }
            int subStyle = albumG != null ? albumG.getSubStyle() : -1;
            n1Var.q1 = subStyle;
            if (subStyle == -1 || subStyle == 0) {
                n1Var.q1 = ((Number) ca.l1.b.d().f("key_setting_subtitle_color", 2)).intValue();
            } else {
                audioInfoUtil.putSubtitleColor(n1Var.a1, subStyle);
            }
        }
        observableEmitter.onNext(Integer.valueOf(n1Var.q1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fd(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gc() {
        int iC = ca.g1.a.c(((Number) ca.l1.b.d().f("play_ratio", 0)).intValue());
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setAspectRatio(iC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void hc() {
        this.f16y1 = new hc.e(K8());
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-1, -1);
        ((FrameLayout.LayoutParams) aVar).gravity = 17;
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setLayoutParams(aVar);
        int i = R.id.mFlRoot;
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) sa(i);
        Resources resourcesA7 = a7();
        int i2 = R.color.color_000000;
        autoFrameLayout.setBackgroundColor(resourcesA7.getColor(i2));
        hc.e eVar2 = this.f16y1;
        if (eVar2 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar2 = null;
        }
        eVar2.setBackgroundColor(a7().getColor(i2));
        AutoFrameLayout autoFrameLayout2 = (AutoFrameLayout) sa(i);
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar3 = null;
        }
        autoFrameLayout2.addView(eVar3, 0);
        ((AutoFrameLayout) sa(i)).setOnClickListener(new l1(this));
        Ic();
        kc(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ic(n1 n1Var, View view) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        int i = R.id.mInfoBar;
        if (((MFInfoBar) n1Var.sa(i)).m0()) {
            ((MFInfoBar) n1Var.sa(i)).setSettingVisibility(false);
        } else if (((MFInfoBar) n1Var.sa(i)).l0()) {
            ((MFInfoBar) n1Var.sa(i)).U();
        } else {
            ((MFInfoBar) n1Var.sa(i)).A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void id(n1 n1Var, ObservableEmitter observableEmitter) {
        String contentId;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        AssetData assetData = n1Var.A0;
        if (assetData == null || (contentId = assetData.getContentId()) == null) {
            contentId = "";
        }
        Integer subtitleSize = audioInfoUtil.getSubtitleSize(contentId);
        int iIntValue = subtitleSize != null ? subtitleSize.intValue() : -1;
        n1Var.p1 = iIntValue;
        if (iIntValue == -1) {
            n2.g gVar = (n2.g) ob.i.e(n2.g.class, new Object[0]);
            Album albumG = gVar != null ? gVar.g(n1Var.a1, k9.d.a.y0()) : null;
            if (albumG != null) {
                n1Var.G1 = albumG;
            }
            int subSize = albumG != null ? albumG.getSubSize() : -1;
            n1Var.p1 = subSize;
            if (subSize == -1 || subSize == 0) {
                n1Var.p1 = ((Number) ca.l1.b.d().f("key_setting_subtitle_size", 1)).intValue();
            } else {
                audioInfoUtil.putSubtitleSize(n1Var.a1, subSize);
            }
        }
        observableEmitter.onNext(Integer.valueOf(n1Var.p1));
    }

    private final void jc(boolean z) {
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setPlayerListener(this);
        ((MFInfoBar) sa(R.id.mInfoBar)).setOnSeekBarSeekListener(this.N1);
        if (z) {
            hc.e eVar3 = this.f16y1;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
            } else {
                eVar2 = eVar3;
            }
            eVar2.setAspectRatio(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mc(HashMap map, kotlin.jvm.internal.w wVar, kotlin.jvm.internal.w wVar2, n1 n1Var, ArrayList arrayList, kotlin.jvm.internal.w wVar3, kotlin.jvm.internal.w wVar4, List list, ObservableEmitter observableEmitter) {
        List<DefinitionBean> list2;
        Iterator it;
        String str;
        int i;
        kotlin.jvm.internal.w wVar5 = wVar2;
        kotlin.jvm.internal.k.f(map, "$map");
        kotlin.jvm.internal.k.f(wVar, "$sourceBeanList");
        kotlin.jvm.internal.k.f(wVar5, "$playVODResultDataItem");
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(arrayList, "$mediaList");
        kotlin.jvm.internal.k.f(wVar3, "$audioInfoBeanList");
        kotlin.jvm.internal.k.f(wVar4, "$audioTag");
        kotlin.jvm.internal.k.f(list, "$cdnTagList");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str2 = (String) entry.getKey();
            TotalMovieListItem totalMovieListItem = (TotalMovieListItem) entry.getValue();
            wVar.a = new ArrayList();
            wVar5.a = totalMovieListItem;
            String quality = totalMovieListItem.getQuality();
            String str3 = "";
            if (quality == null) {
                quality = "";
            }
            List<MovieList> movieList = totalMovieListItem.getMovieList();
            kotlin.jvm.internal.k.c(movieList);
            for (MovieList movieList2 : movieList) {
                List licenseList = movieList2.getLicenseList();
                boolean z = !(licenseList == null || licenseList.isEmpty());
                if (kotlin.jvm.internal.k.a(n1Var.E1.getQualityValue(), str2)) {
                    String audioInfo = movieList2.getAudioInfo();
                    List<String> listT = audioInfo != null ? me.l.T(audioInfo, new String[]{","}, false, 0, 6, null) : null;
                    wVar3.a = new ArrayList();
                    if ((listT == null || listT.isEmpty()) || TextUtils.isEmpty(movieList2.getAudioInfo())) {
                        it = it2;
                        str = str3;
                        i = 0;
                        wVar4.a = "unkown";
                        List list3 = (List) wVar3.a;
                        String contentId = movieList2.getContentId();
                        list3.add(new AudioInfoBean(contentId == null ? str : contentId, quality, "unkown", null, 8, null));
                    } else {
                        String audioInfo2 = movieList2.getAudioInfo();
                        wVar4.a = audioInfo2 != null ? audioInfo2 : "unkown";
                        for (String str4 : listT) {
                            List list4 = (List) wVar3.a;
                            String contentId2 = movieList2.getContentId();
                            list4.add(new AudioInfoBean(contentId2 == null ? str3 : contentId2, quality, str4, null, 8, null));
                            str3 = str3;
                            it2 = it2;
                        }
                        it = it2;
                        str = str3;
                        i = 0;
                    }
                    List list5 = (List) wVar.a;
                    String contentId3 = movieList2.getContentId();
                    list5.add(new SourceBean(contentId3 == null ? str : contentId3, (String) wVar4.a, (List) wVar3.a, z, 0, 16, null));
                } else {
                    it = it2;
                    str = str3;
                    i = 0;
                }
                if (z) {
                    List licenseList2 = movieList2.getLicenseList();
                    LicenseData licenseData = licenseList2 != null ? (LicenseData) ud.j.C(licenseList2, i) : null;
                    kotlin.jvm.internal.k.c(licenseData);
                    if (list.contains(licenseData.getTag())) {
                        String contentId4 = movieList2.getContentId();
                        String str5 = contentId4 == null ? str : contentId4;
                        String license = licenseData.getLicense();
                        String audioInfo3 = movieList2.getAudioInfo();
                        String str6 = audioInfo3 == null ? str : audioInfo3;
                        String quality2 = totalMovieListItem.getQuality();
                        String str7 = quality2 == null ? str : quality2;
                        String encodeFormat = movieList2.getEncodeFormat();
                        String str8 = encodeFormat == null ? str : encodeFormat;
                        String videoFormat = movieList2.getVideoFormat();
                        String str9 = videoFormat == null ? str : videoFormat;
                        String volume = movieList2.getVolume();
                        arrayList.add(new Media(str5, license, str6, str7, str8, str9, volume == null ? str : volume));
                    }
                }
                str3 = str;
                it2 = it;
            }
            Iterator it3 = it2;
            if (wa.b.g((List) wVar.a) && (list2 = n1Var.Q0) != null) {
                list2.add(new DefinitionBean(str2, (List) wVar.a, 0, 4, null));
            }
            wVar5 = wVar2;
            it2 = it3;
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }

    private final void md() {
        ImageView imageView = new ImageView(G6());
        this.N0 = imageView;
        kotlin.jvm.internal.k.c(imageView);
        imageView.setImageResource(R.mipmap.vod_icon_tag_ts);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bd.b.j(51), bd.b.g(52));
        layoutParams.gravity = 5;
        ((AutoFrameLayout) sa(R.id.mFlRoot)).addView(this.N0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void nd() {
        int i = R.id.tvAv1Hint;
        ((TextView) sa(i)).setVisibility(0);
        VodDetailsActivity.p0.b(true);
        ((TextView) sa(i)).postDelayed(new l0(this), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void od(n1 n1Var) {
        TextView textView;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        if (n1Var.G6() == null || (textView = (TextView) n1Var.sa(R.id.tvAv1Hint)) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    private final void pd() {
        int i = R.id.mTvPlayTip;
        ((TextView) sa(i)).setVisibility(0);
        ((TextView) sa(i)).setText(a7().getText(R.string.vod_play_av1_playing));
        ((TextView) sa(i)).postDelayed(new f1(this), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(n1 n1Var) {
        TextView textView;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        if (n1Var.G6() == null || (textView = (TextView) n1Var.sa(R.id.mTvPlayTip)) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rd(Program program, AdInfoWrapper adInfoWrapper) {
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setVisibility(8);
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        ja.g gVar = new ja.g(contextK8, adInfoWrapper, null, 0, 12, null);
        this.f12v1 = gVar;
        gVar.setFullScreen(this.O0);
        ((AutoFrameLayout) sa(R.id.mFlRoot)).addView(this.f12v1);
        ja.g gVar2 = this.f12v1;
        if (gVar2 != null) {
            gVar2.q(new w(this, program));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sc(n1 n1Var, StartPlayVODResultData startPlayVODResultData, kotlin.jvm.internal.w wVar, kotlin.jvm.internal.w wVar2) {
        String programContentId;
        String programContentId2;
        String contentId;
        List totalMovieList;
        List totalMovieList2;
        List totalMovieList3;
        StartPlayVODResultDataItem startPlayVODResultDataItem;
        List totalMovieList4;
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        kotlin.jvm.internal.k.f(startPlayVODResultData, "$result1");
        kotlin.jvm.internal.k.f(wVar, "$result");
        kotlin.jvm.internal.k.f(wVar2, "$playVODResultDataItem");
        if (kotlin.jvm.internal.k.a(n1Var.E0, "1")) {
            List episodeList = startPlayVODResultData.getEpisodeList();
            if (((episodeList == null || (startPlayVODResultDataItem = (StartPlayVODResultDataItem) episodeList.get(0)) == null || (totalMovieList4 = startPlayVODResultDataItem.getTotalMovieList()) == null) ? 0 : totalMovieList4.size()) > 0) {
                List episodeList2 = startPlayVODResultData.getEpisodeList();
                wVar.a = episodeList2 != null ? (StartPlayVODResultDataItem) episodeList2.get(0) : null;
            }
        } else {
            List episodeList3 = startPlayVODResultData.getEpisodeList();
            int size = episodeList3 != null ? episodeList3.size() : 0;
            if (size > 1) {
                List<StartPlayVODResultDataItem> episodeList4 = startPlayVODResultData.getEpisodeList();
                kotlin.jvm.internal.k.c(episodeList4);
                for (StartPlayVODResultDataItem startPlayVODResultDataItem2 : episodeList4) {
                    if (!wa.b.d(startPlayVODResultDataItem2.getTotalMovieList())) {
                        if (!(startPlayVODResultDataItem2.getEpisodeNumber() == 0) || n1Var.c1 > 1 || n1Var.G0 != 0) {
                            if (wVar.a == null) {
                                if (startPlayVODResultDataItem2.getEpisodeNumber() == n1Var.c1) {
                                    wVar.a = startPlayVODResultDataItem2;
                                }
                            }
                            int episodeNumber = startPlayVODResultDataItem2.getEpisodeNumber();
                            int i = n1Var.c1;
                            if (episodeNumber == i + 1) {
                                n1Var.d1 = i + 1;
                                n1Var.f18z1 = startPlayVODResultData;
                                if (wVar.a != null) {
                                    break;
                                }
                            } else {
                                if (n1Var.f18z1 != null && wVar.a != null) {
                                    break;
                                }
                            }
                        } else {
                            wVar.a = startPlayVODResultDataItem2;
                        }
                    }
                }
            } else if (size > 0) {
                List episodeList5 = startPlayVODResultData.getEpisodeList();
                wVar.a = episodeList5 != null ? (StartPlayVODResultDataItem) episodeList5.get(0) : null;
            }
        }
        StartPlayVODResultDataItem startPlayVODResultDataItem3 = (StartPlayVODResultDataItem) wVar.a;
        if (((startPlayVODResultDataItem3 == null || (totalMovieList3 = startPlayVODResultDataItem3.getTotalMovieList()) == null) ? 0 : totalMovieList3.size()) > 0) {
            StartPlayVODResultDataItem startPlayVODResultDataItem4 = (StartPlayVODResultDataItem) wVar.a;
            if (startPlayVODResultDataItem4 != null && (totalMovieList2 = startPlayVODResultDataItem4.getTotalMovieList()) != null) {
                ud.j.n(totalMovieList2, new c1());
            }
            StartPlayVODResultDataItem startPlayVODResultDataItem5 = (StartPlayVODResultDataItem) wVar.a;
            wVar2.a = (startPlayVODResultDataItem5 == null || (totalMovieList = startPlayVODResultDataItem5.getTotalMovieList()) == null) ? null : (TotalMovieListItem) totalMovieList.get(0);
        }
        Object obj = wVar2.a;
        String str = "";
        if (obj != null) {
            StartPlayVODResultDataItem startPlayVODResultDataItem6 = (StartPlayVODResultDataItem) wVar.a;
            if (startPlayVODResultDataItem6 == null || (programContentId2 = startPlayVODResultDataItem6.getProgramContentId()) == null) {
                programContentId2 = "";
            }
            n1Var.Z0 = programContentId2;
            AssetData assetData = n1Var.A0;
            if (assetData == null || (contentId = assetData.getContentId()) == null) {
                contentId = "";
            }
            n1Var.a1 = contentId;
        }
        StartPlayVODResultDataItem startPlayVODResultDataItem7 = (StartPlayVODResultDataItem) wVar.a;
        n1Var.F1 = startPlayVODResultDataItem7 != null ? startPlayVODResultDataItem7.getSubtitleList() : null;
        StartPlayVODResultDataItem startPlayVODResultDataItem8 = (StartPlayVODResultDataItem) wVar.a;
        if (startPlayVODResultDataItem8 != null && (programContentId = startPlayVODResultDataItem8.getProgramContentId()) != null) {
            str = programContentId;
        }
        n1Var.Z0 = str;
        ((MFInfoBar) n1Var.sa(R.id.mInfoBar)).setPlayerData(!n1Var.f1);
        StartPlayVODResultDataItem startPlayVODResultDataItem9 = (StartPlayVODResultDataItem) wVar.a;
        if (wa.b.d(startPlayVODResultDataItem9 != null ? startPlayVODResultDataItem9.getTotalMovieList() : null)) {
            n1Var.T0 = false;
            n1Var.R0 = true;
            n1Var.S0 = true;
            Context contextG6 = n1Var.G6();
            if (contextG6 != null) {
                ue.a.a(contextG6, new j(n1Var));
            }
        }
        StartPlayVODResultDataItem startPlayVODResultDataItem10 = (StartPlayVODResultDataItem) wVar.a;
        if (startPlayVODResultDataItem10 != null) {
            return startPlayVODResultDataItem10.getTotalMovieList();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd() {
        GetAuthInfoResultData data;
        GetAuthInfoResultData data2;
        GetAuthInfoResultData data3;
        ab.a aVar = ab.a.a;
        GetAuthInfoResult getAuthInfoResultG = aVar.g();
        String showType = null;
        if (!kotlin.jvm.internal.k.a((getAuthInfoResultG == null || (data3 = getAuthInfoResultG.getData()) == null) ? null : data3.getChargeFlag(), "1")) {
            this.h1 = true;
            s1.h(G6(), h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
            ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(-2);
            return;
        }
        GetAuthInfoResult getAuthInfoResultG2 = aVar.g();
        if (kotlin.jvm.internal.k.a((getAuthInfoResultG2 == null || (data2 = getAuthInfoResultG2.getData()) == null) ? null : data2.getRenewFlag(), "2")) {
            this.h1 = false;
            int i = R.id.mInfoBar;
            MFInfoBar mFInfoBar = (MFInfoBar) sa(i);
            String string = a7().getString(R.string.play_not_vip);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.string.play_not_vip)");
            mFInfoBar.setPlayNotice(string);
            ((MFInfoBar) sa(i)).setStatus(9);
            return;
        }
        GetAuthInfoResult getAuthInfoResultG3 = aVar.g();
        if (getAuthInfoResultG3 != null && (data = getAuthInfoResultG3.getData()) != null) {
            showType = data.getShowType();
        }
        if (!kotlin.jvm.internal.k.a(showType, "1")) {
            this.h1 = false;
            s1.h(G6(), h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
            ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(-2);
            return;
        }
        this.h1 = false;
        int i2 = R.id.mInfoBar;
        MFInfoBar mFInfoBar2 = (MFInfoBar) sa(i2);
        String string2 = a7().getString(R.string.play_not_vip_noflag);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.play_not_vip_noflag)");
        mFInfoBar2.setPlayNotice(string2);
        ((MFInfoBar) sa(i2)).setStatus(9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int tc(TotalMovieListItem totalMovieListItem, TotalMovieListItem totalMovieListItem2) {
        k2.b bVarA = k2.a.a.a();
        ca.g1 g1Var = ca.g1.a;
        return bVarA.Z(g1Var.a(totalMovieListItem.getQuality()), g1Var.a(totalMovieListItem2.getQuality()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean uc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(n1 n1Var, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(n1Var, "this$0");
        n1Var.f13w1 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap vc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (HashMap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vd(int i) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i;
        Ub().g();
        List<SubTitleItemData> list = this.m1;
        if ((list != null ? list.size() : 0) <= 0) {
            return;
        }
        Ub().o(0L, new y(this, uVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wc(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    static /* synthetic */ void wd(n1 n1Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        n1Var.vd(i);
    }

    private final void xc() {
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.u();
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(2);
        Ub().g();
    }

    private final void yd(List<SubTitleItemData> list, String str) {
        SubTitleItemData subTitleItemData;
        if (list == null || list.size() <= 0) {
            return;
        }
        t9.n.f.a(0);
        String str2 = (String) ca.l1.b.d().f("key_setting_subtitle", k2.a.a.a().m());
        Iterator<SubTitleItemData> it = list.iterator();
        while (true) {
            subTitleItemData = null;
            if (!it.hasNext()) {
                break;
            }
            SubTitleItemData next = it.next();
            String language = next.getLanguage();
            if (language == null) {
                language = "";
            }
            if (me.l.t(str2, language, false, 2, null)) {
                subTitleItemData = next;
                break;
            }
        }
        if (subTitleItemData != null) {
            list.remove(subTitleItemData);
            list.add(0, subTitleItemData);
        }
        db.o oVarTb = Tb();
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        db.o.j(oVarTb, contextK8, str, list, null, 8, null);
    }

    public static /* synthetic */ void zc(n1 n1Var, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        n1Var.yc(i, z);
    }

    private final void zd(StartPlayVODResultData startPlayVODResultData, int i) {
        Disposable disposable;
        Disposable disposable2 = this.L1;
        if (disposable2 != null) {
            kotlin.jvm.internal.k.c(disposable2);
            if (!disposable2.isDisposed() && (disposable = this.L1) != null) {
                disposable.dispose();
            }
        }
        Observable observableFilter = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS).filter(new y0(a0.e));
        kotlin.jvm.internal.k.e(observableFilter, "intervalRange(0, 45, 0, …bFinish\n                }");
        wa.b.a(observableFilter, N3()).compose(v2.f.a()).subscribe(new b0(this, startPlayVODResultData, i));
    }

    public void B2() {
        ia.w0 w0Var;
        ia.w0 w0Var2 = this.O1;
        boolean z = false;
        if (w0Var2 != null && w0Var2.isShowing()) {
            z = true;
        }
        if (z && (w0Var = this.O1) != null) {
            w0Var.dismiss();
        }
        ca.z0.a.x(true);
    }

    public final boolean Hb() {
        return this.f12v1 != null;
    }

    public final boolean Id() {
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.M() && e0Var.F()) {
            MFInfoBar mFInfoBar = (MFInfoBar) sa(R.id.mInfoBar);
            if (mFInfoBar != null && mFInfoBar.p0()) {
                sb.c.q(ob.i.d("http://module_mine/UserCenterActivity").w("SELECTED_POSITION", "1").t(262144), G6(), null, 2, null);
                return true;
            }
        }
        return false;
    }

    public void J3() {
        int i = R.id.mInfoBar;
        if (((MFInfoBar) sa(i)).getState() == 7 || ((MFInfoBar) sa(i)).getState() == 6 || ((MFInfoBar) sa(i)).getState() == 4 || ((MFInfoBar) sa(i)).getState() == 0 || ((MFInfoBar) sa(i)).getState() == 1 || ((MFInfoBar) sa(i)).getState() == 9 || ((MFInfoBar) sa(i)).getState() == -1 || ((MFInfoBar) sa(i)).getState() == -3 || ((MFInfoBar) sa(i)).getState() == -2 || ((MFInfoBar) sa(i)).getState() == 10) {
            return;
        }
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        if (eVar.s()) {
            xc();
            return;
        }
        Lc();
        if (this.M1) {
            ((MFInfoBar) sa(i)).X();
            hc.e eVar3 = this.f16y1;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
            } else {
                eVar2 = eVar3;
            }
            eVar2.w(0L);
            this.M1 = false;
        }
    }

    @SuppressLint({"CheckResult"})
    public final void Jd(List<SubTitleItemData> list, String str) {
        kotlin.jvm.internal.k.f(str, "programId");
        this.R0 = true;
        this.m1 = list;
        if (list == null || !(!list.isEmpty())) {
            this.n1 = -1;
            this.o1 = false;
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("mSubAndAudioAlbum:");
        sb.append(this.G1);
        sb.append((char) 65307);
        sb.append(this.G1 == null);
        i2.b.b("selectSubtitle", sb.toString(), new Object[0]);
        if (this.G1 != null) {
            Zb(list);
        } else {
            i2.b.b("selectSubtitle", "mSubAndAudioAlbum ==null", new Object[0]);
            Observable.create(new t0(this, str, list)).compose(v2.f.b()).subscribe(new u0(e0.e), new w0(f0.e));
        }
    }

    public final void Mc(boolean z) {
        if (this.H0) {
            return;
        }
        if (this.f16y1 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        }
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        int currentProgress = (int) eVar.getCurrentProgress();
        if (currentProgress == -1) {
            return;
        }
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar2 = eVar3;
        }
        uVar.a = currentProgress >= ((int) eVar2.getDuration()) + (-10000) ? 0 : currentProgress;
        if (z) {
            uVar.a = 0;
        }
        int i = uVar.a;
        if (i > 0) {
            this.W0 = i;
        }
        SimpleProgramList simpleProgramList = this.B0;
        int i2 = this.G0;
        AssetData assetData = this.A0;
        v2.g.c("save album", new i0(assetData, currentProgress, this, simpleProgramList, i2, uVar), false);
        av.x0.o(G6(), assetData, simpleProgramList, currentProgress, (int) eVar2.getDuration());
    }

    public void P3(long j) {
        int i;
        List simpleProgramList;
        SimpleProgramList simpleProgramList2;
        List simpleProgramList3;
        List simpleProgramList4;
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        long duration = eVar.getDuration();
        ((MFInfoBar) sa(R.id.mInfoBar)).O0(j, duration);
        this.W0 = (int) j;
        long j2 = 600000;
        if (j < duration - j2 || duration <= j2 || !kotlin.jvm.internal.k.a(this.E0, "0") || this.b1 || (i = this.c1) < this.d1) {
            return;
        }
        AssetData assetData = this.A0;
        int size = 0;
        if (i < ((assetData == null || (simpleProgramList4 = assetData.getSimpleProgramList()) == null) ? 0 : simpleProgramList4.size())) {
            int seriesNumber = 1;
            this.b1 = true;
            this.f18z1 = null;
            int i2 = this.G0 + 1;
            AssetData assetData2 = this.A0;
            if (assetData2 != null && (simpleProgramList3 = assetData2.getSimpleProgramList()) != null) {
                size = simpleProgramList3.size();
            }
            if (i2 < size) {
                AssetData assetData3 = this.A0;
                if (assetData3 != null && (simpleProgramList = assetData3.getSimpleProgramList()) != null && (simpleProgramList2 = (SimpleProgramList) simpleProgramList.get(this.G0 + 1)) != null) {
                    seriesNumber = simpleProgramList2.getSeriesNumber();
                }
                sc.e0 e0Var = (sc.e0) u9();
                int i3 = this.C0;
                String str = this.D0;
                e0Var.I0(i3, str, str, this.F0, 0, "1", new int[]{seriesNumber});
            }
        }
    }

    public xb.d P5(List<AudioTrack> list) {
        kotlin.jvm.internal.k.f(list, "audioTrackList");
        DefinitionBean definitionBeanSb = Sb();
        hc.e eVar = null;
        if (definitionBeanSb != null && (!list.isEmpty())) {
            AudioInfoBean selectAduio = definitionBeanSb.getSelectSource().getSelectAduio();
            String language = selectAduio != null ? selectAduio.getLanguage() : null;
            if (wa.b.f(language)) {
                int selectAudio = definitionBeanSb.getSelectSource().getSelectAudio();
                hc.e eVar2 = this.f16y1;
                if (eVar2 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                } else {
                    eVar = eVar2;
                }
                kotlin.jvm.internal.k.c(language);
                return eVar.q(language, selectAudio);
            }
        }
        return null;
    }

    public void Q7() {
        Disposable disposable;
        Disposable disposable2 = this.k1;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.k1) != null) {
            disposable.dispose();
        }
        Gb();
        ca.z0.a.x(true);
        y9.a.a.c();
        super.Q7();
        k9();
    }

    public void S() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) sa(R.id.mFlRoot);
        Resources resourcesA7 = a7();
        int i = R.color.transparent;
        autoFrameLayout.setBackgroundColor(resourcesA7.getColor(i));
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setBackgroundColor(a7().getColor(i));
        int i2 = R.id.mInfoBar;
        ((MFInfoBar) sa(i2)).setStatus(4);
        MFInfoBar mFInfoBar = (MFInfoBar) sa(i2);
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar3 = null;
        }
        mFInfoBar.setTotalTime((int) eVar3.getDuration());
        int i3 = this.W0;
        if (i3 != 0) {
            vd(i3);
        } else {
            wd(this, 0, 1, null);
        }
        if (this.X0) {
            hc.e eVar4 = this.f16y1;
            if (eVar4 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar4 = null;
            }
            eVar4.w(this.W0);
            this.X0 = false;
        }
        ca.k1.a.a();
        ca.z0.y(ca.z0.a, false, 1, null);
        if (!VodDetailsActivity.p0.a() && this.O0 && this.f1) {
            nd();
        }
        if (this.f1) {
            pd();
        }
        ((MFInfoBar) sa(i2)).setHasPreview(Boolean.FALSE);
        i2.b.b(this.f15y0, "switchQuality;isNeedPausePlay:" + this.I1, new Object[0]);
        if (!this.I1) {
            ((MFInfoBar) sa(i2)).X();
            ((MFInfoBar) sa(i2)).setStatus(3);
            hc.e eVar5 = this.f16y1;
            if (eVar5 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar5 = null;
            }
            if (eVar5.s()) {
                return;
            }
            hc.e eVar6 = this.f16y1;
            if (eVar6 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
            } else {
                eVar2 = eVar6;
            }
            eVar2.v();
            return;
        }
        if (this.O0) {
            ((MFInfoBar) sa(i2)).X();
            ((MFInfoBar) sa(i2)).setStatus(3);
            hc.e eVar7 = this.f16y1;
            if (eVar7 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar7 = null;
            }
            if (!eVar7.s()) {
                hc.e eVar8 = this.f16y1;
                if (eVar8 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                } else {
                    eVar2 = eVar8;
                }
                eVar2.v();
            }
        } else {
            ((MFInfoBar) sa(i2)).setAdVisible(false);
            xc();
            this.J1 = true;
        }
        this.I1 = false;
    }

    public final DefinitionBean Sb() {
        if (this.Q0.size() == 0) {
            return null;
        }
        return this.Q0.get(this.U0);
    }

    public void U(String str, int i) {
        String name;
        kotlin.jvm.internal.k.f(str, "errCode");
        if (this.b1) {
            return;
        }
        U3();
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(-1);
        if (kotlin.jvm.internal.k.a("portal100006", str) || kotlin.jvm.internal.k.a("portal100008", str)) {
            return;
        }
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a aVar = (com.module.basemvp.a) eVarZ6;
        String str2 = this.D0;
        AssetData assetData = this.A0;
        if (assetData == null || (name = assetData.getName()) == null) {
            name = "";
        }
        aVar.D5(str, false, "/startPlayVOD", "vod", str2, name, "");
    }

    public void U3() {
        ja.g gVar = this.f12v1;
        if (gVar != null) {
            ((AutoFrameLayout) sa(R.id.mFlRoot)).removeView(gVar);
        }
        this.f12v1 = null;
    }

    public void V1(int i) {
        int i2 = R.id.mInfoBar;
        ((MFInfoBar) sa(i2)).X();
        ((MFInfoBar) sa(i2)).setStatus(-1);
        androidx.fragment.app.e eVarZ6 = z6();
        boolean z = false;
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z = true;
        }
        if (z) {
            hc.e eVar = this.f16y1;
            if (eVar == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVar = null;
            }
            xb.c playStatus = eVar.getPlayStatus();
            boolean zA = kotlin.jvm.internal.k.a(playStatus != null ? playStatus.e() : null, "ijk");
            androidx.fragment.app.e eVarZ7 = z6();
            kotlin.jvm.internal.k.d(eVarZ7, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
            com.module.basemvp.a.J5((com.module.basemvp.a) eVarZ7, i, zA, null, null, "ranger", null, null, null, null, null, null, 2028, null);
        }
    }

    public final int Vb() {
        return this.G0;
    }

    public final void Vc(Album album) {
        this.G1 = album;
    }

    public void W(int i) {
        int iC = ca.g1.a.c(i);
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.setAspectRatio(iC);
        ca.l1.b.d().h("play_ratio", Integer.valueOf(i));
    }

    public void W0(long j) {
        ((MFInfoBar) sa(R.id.mInfoBar)).setSecondaryProgress((int) j);
    }

    /* JADX INFO: renamed from: Wb, reason: from bridge method before code generation */
    public sc.e0 w9() {
        return new sc.e0(this, this);
    }

    public final void Wc(String str, int i, String str2, String str3, int i2, boolean z, boolean z7, String str4, String str5, boolean z8, int i3, int i4) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "playType");
        kotlin.jvm.internal.k.f(str4, "umengEventKey");
        kotlin.jvm.internal.k.f(str5, "umengEventCategory");
        this.D0 = str;
        this.Z0 = str;
        this.a1 = str;
        this.C0 = i;
        this.E0 = str2;
        this.F0 = str3;
        this.G0 = i2;
        this.H0 = z;
        this.I0 = z7;
        this.M0 = z8;
        this.Y0 = i3;
        this.K0 = str4;
        this.L0 = str5;
        this.c1 = i4;
        if (n9()) {
            Hc();
        }
    }

    public final boolean Xb() {
        return this.D1.isEmpty();
    }

    public final void Xc(AssetData assetData, boolean z) {
        String contentId;
        kotlin.jvm.internal.k.f(assetData, "detailData");
        this.A0 = assetData;
        this.M0 = z;
        Sc();
        int i = this.G0;
        List simpleProgramList = assetData.getSimpleProgramList();
        if (i < (simpleProgramList != null ? simpleProgramList.size() : 0)) {
            List simpleProgramList2 = assetData.getSimpleProgramList();
            SimpleProgramList simpleProgramList3 = simpleProgramList2 != null ? (SimpleProgramList) simpleProgramList2.get(this.G0) : null;
            this.B0 = simpleProgramList3;
            if (simpleProgramList3 == null || (contentId = simpleProgramList3.getContentId()) == null) {
                contentId = "";
            }
            this.Z0 = contentId;
            this.a1 = assetData.getContentId();
            SimpleProgramList simpleProgramList4 = this.B0;
            this.c1 = simpleProgramList4 != null ? simpleProgramList4.getSeriesNumber() : 1;
        }
        AssetData assetData2 = this.A0;
        this.Y0 = assetData2 != null ? assetData2.getVolumnCount() : 0;
        if (n9()) {
            Tc();
            if (this.M0) {
                md();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:45:0x0115 */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf */
    /* JADX WARN: Code duplicated, block: B:61:0x010d */
    public final void Yb(String str, DefinitionBean definitionBean) {
        ArrayList<String> arrayList;
        String str2;
        int size;
        String language;
        kotlin.jvm.internal.k.f(str, "audioTag");
        kotlin.jvm.internal.k.f(definitionBean, "definitionBean");
        SourceBean selectSource = definitionBean.getSelectSource();
        Album album = this.G1;
        String realAudio = album != null ? album.getRealAudio() : null;
        this.H1 = realAudio;
        if (realAudio != null && wa.b.f(realAudio)) {
            AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
            String str3 = this.a1;
            String str4 = this.H1;
            kotlin.jvm.internal.k.c(str4);
            audioInfoUtil.putRealAudioMap(str3, str4);
        }
        String str5 = this.H1;
        int i = 0;
        if (str5 == null || !wa.b.f(str5)) {
            arrayList = new ArrayList();
            str2 = (String) ca.l1.b.d().f("key_setting_play_audio", k2.a.a.a().m());
            arrayList.add(0, str2);
            if (str2.equals("pt")) {
                arrayList.add("por");
            } else if (str2.equals("es")) {
                arrayList.add("spa");
            } else if (str2.equals("en")) {
                arrayList.add("eng");
            }
            for (String str6 : arrayList) {
                kotlin.jvm.internal.k.e(str6, "item");
                if (me.l.t(str, str6, false, 2, null)) {
                    str2 = str6;
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                size = selectSource.getAudioInfoList().size();
                while (i < size) {
                    if (kotlin.jvm.internal.k.a(((AudioInfoBean) selectSource.getAudioInfoList().get(i)).getLanguage(), str2)) {
                        definitionBean.getSelectSource().setSelectAudio(i);
                        break;
                    }
                    i++;
                }
            }
        } else {
            String str7 = this.H1;
            kotlin.jvm.internal.k.c(str7);
            if (me.l.t(str, str7, false, 2, null)) {
                int size2 = selectSource.getAudioInfoList().size();
                while (i < size2) {
                    if (kotlin.jvm.internal.k.a(((AudioInfoBean) selectSource.getAudioInfoList().get(i)).getLanguage(), this.H1)) {
                        definitionBean.getSelectSource().setSelectAudio(i);
                        AudioInfoUtil.INSTANCE.putAduioRecord(this.a1, definitionBean);
                        break;
                    }
                    i++;
                }
            } else {
                arrayList = new ArrayList();
                str2 = (String) ca.l1.b.d().f("key_setting_play_audio", k2.a.a.a().m());
                arrayList.add(0, str2);
                if (str2.equals("pt")) {
                    arrayList.add("por");
                } else if (str2.equals("es")) {
                    arrayList.add("spa");
                } else if (str2.equals("en")) {
                    arrayList.add("eng");
                }
                while (r1.hasNext()) {
                    kotlin.jvm.internal.k.e(str6, "item");
                    if (me.l.t(str, str6, false, 2, null)) {
                        str2 = str6;
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    size = selectSource.getAudioInfoList().size();
                    while (i < size) {
                        if (kotlin.jvm.internal.k.a(((AudioInfoBean) selectSource.getAudioInfoList().get(i)).getLanguage(), str2)) {
                            definitionBean.getSelectSource().setSelectAudio(i);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        AudioInfoBean selectAduio = definitionBean.getSelectSource().getSelectAduio();
        if (selectAduio == null || (language = selectAduio.getLanguage()) == null) {
            language = "";
        }
        this.s1 = language;
    }

    public final void Yc(String str) {
        kotlin.jvm.internal.k.f(str, "playEntrance");
        this.P0 = str;
    }

    public final void Zb(List<SubTitleItemData> list) {
        String contentId;
        kotlin.jvm.internal.k.f(list, "list");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        Boolean selectSwitch = audioInfoUtil.getSelectSwitch(this.a1);
        if (selectSwitch == null) {
            Album album = this.G1;
            String subLanguageSwitch = album != null ? album.getSubLanguageSwitch() : null;
            if (subLanguageSwitch == null || kotlin.jvm.internal.k.a(subLanguageSwitch, "null") || !wa.b.f(subLanguageSwitch)) {
                selectSwitch = (Boolean) ca.l1.b.d().f("key_setting_subtitle_switch", Boolean.valueOf(audioInfoUtil.getSUBTITLE_SWITCH()));
            } else {
                selectSwitch = Boolean.valueOf(subLanguageSwitch.equals("true"));
                audioInfoUtil.putSubtitleSwitch(this.a1, selectSwitch.booleanValue());
            }
        }
        this.o1 = selectSwitch.booleanValue();
        AssetData assetData = this.A0;
        if (assetData == null || (contentId = assetData.getContentId()) == null) {
            contentId = "";
        }
        RecordSubtitleInfoBean selectSubtitle = audioInfoUtil.getSelectSubtitle(contentId);
        if (selectSubtitle != null && !TextUtils.isEmpty(selectSubtitle.getSubTitleLanguage())) {
            this.n1 = selectSubtitle.getSubtitleIndex();
            this.r1 = selectSubtitle.getSubTitleLanguage();
            if (selectSubtitle.getSubtitleIndex() != -1) {
                SubTitleItemData subTitleItemData = (SubTitleItemData) ud.j.C(list, selectSubtitle.getSubtitleIndex());
                if (kotlin.jvm.internal.k.a(subTitleItemData != null ? subTitleItemData.getLanguage() : null, selectSubtitle.getSubTitleLanguage())) {
                    return;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (selectSubtitle.getSubTitleLanguage().equals(list.get(i).getLanguage())) {
                        if (selectSubtitle.getSubtitleIndex() == i) {
                            arrayList.add(Integer.valueOf(i));
                            this.n1 = i;
                        }
                        arrayList2.add(Integer.valueOf(i));
                    }
                }
                if (arrayList.isEmpty()) {
                    if (!wa.b.g(arrayList2)) {
                        this.n1 = 0;
                        return;
                    }
                    Object obj = arrayList2.get(0);
                    kotlin.jvm.internal.k.e(obj, "sameLanguage[0]");
                    this.n1 = ((Number) obj).intValue();
                    return;
                }
                return;
            }
            return;
        }
        Album album2 = this.G1;
        String subLanguage = album2 != null ? album2.getSubLanguage() : null;
        Album album3 = this.G1;
        int subIndex = album3 != null ? album3.getSubIndex() : 0;
        if (subLanguage == null || TextUtils.isEmpty(subLanguage)) {
            this.n1 = 0;
            return;
        }
        this.n1 = subIndex;
        this.r1 = subLanguage;
        audioInfoUtil.putSelectSubtitle(this.a1, subIndex, subLanguage);
        SubTitleItemData subTitleItemData2 = (SubTitleItemData) ud.j.C(list, subIndex);
        if (kotlin.jvm.internal.k.a(subTitleItemData2 != null ? subTitleItemData2.getLanguage() : null, subLanguage)) {
            return;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (subLanguage.equals(list.get(i2).getLanguage())) {
                if (subIndex == i2) {
                    arrayList.add(Integer.valueOf(i2));
                    this.n1 = i2;
                }
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        if (arrayList.isEmpty()) {
            if (!wa.b.g(arrayList2)) {
                this.n1 = 0;
                return;
            }
            Object obj2 = arrayList2.get(0);
            kotlin.jvm.internal.k.e(obj2, "sameLanguage[0]");
            this.n1 = ((Number) obj2).intValue();
        }
    }

    @SuppressLint({"CheckResult"})
    public final void dd() {
        Observable.create(new z0(this)).compose(v2.f.b()).observeOn(AndroidSchedulers.mainThread()).subscribe(new a1(new s(this)), new b1(t.e));
    }

    public final void e6(boolean z) {
        this.O0 = z;
        int i = R.id.mInfoBar;
        ((MFInfoBar) sa(i)).P(z);
        hd();
        ImageView imageView = this.N0;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
        ja.g gVar = this.f12v1;
        if (gVar != null) {
            gVar.setFullScreen(z);
        }
        hc.e eVar = null;
        if (z) {
            if (this.J1) {
                ((MFInfoBar) sa(i)).W();
                ((MFInfoBar) sa(i)).X();
                if (!this.I1) {
                    this.J1 = false;
                }
                Rb();
                U3();
            }
            gc();
            if (this.f12v1 == null) {
                ((MFInfoBar) sa(i)).A0();
                td.t tVar = td.t.a;
            }
            if (!VodDetailsActivity.p0.a() && this.f1) {
                hc.e eVar2 = this.f16y1;
                if (eVar2 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                } else {
                    eVar = eVar2;
                }
                if (eVar.t()) {
                    nd();
                }
            }
        } else {
            hc.e eVar3 = this.f16y1;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
            } else {
                eVar = eVar3;
            }
            eVar.setAspectRatio(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = bd.b.g(z ? 45 : 25);
        ((TextView) sa(R.id.mTvSubtitle)).setLayoutParams(layoutParams);
    }

    @SuppressLint({"CheckResult"})
    public void f3(StartPlayVODResultData startPlayVODResultData, int i) {
        String name;
        kotlin.jvm.internal.k.f(startPlayVODResultData, "result1");
        if (this.b1) {
            this.d1 = i;
            this.f18z1 = startPlayVODResultData;
            return;
        }
        hc.e eVar = this.f16y1;
        hc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.B();
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) sa(R.id.mFlRoot);
        hc.e eVar3 = this.f16y1;
        if (eVar3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar2 = eVar3;
        }
        autoFrameLayout.removeView(eVar2);
        hc();
        if (wa.b.d(startPlayVODResultData.getEpisodeList())) {
            s1.h(G6(), g7(R.string.source_hint), new int[0]);
            ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(-2);
            this.T0 = false;
            this.R0 = true;
            this.S0 = true;
            Ob();
            return;
        }
        eb.z zVar = eb.z.a;
        if (!zVar.n()) {
            zd(startPlayVODResultData, i);
            return;
        }
        eb.z.a aVar = eb.z.a.c;
        List listI = zVar.i(aVar);
        zVar.j(aVar);
        if (!(listI == null || listI.isEmpty())) {
            kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar2 = new kotlin.jvm.internal.w();
            Observable.fromCallable(new c0(this, startPlayVODResultData, wVar, wVar2)).filter(new d0(new k(this, wVar2))).map(new e0(new l(this))).filter(new f0(new m(this, wVar2))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new g0(new n(this, startPlayVODResultData)), new h0(o.e));
            return;
        }
        int iA = eb.p.a.a();
        int i2 = iA == 0 ? 20900 : iA;
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a aVar2 = (com.module.basemvp.a) eVarZ6;
        ca.x xVar = ca.x.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String strC = ca.x.c(xVar, contextK8, String.valueOf(i2), false, 4, null);
        String str = this.D0;
        AssetData assetData = this.A0;
        if (assetData == null || (name = assetData.getName()) == null) {
            name = "";
        }
        com.module.basemvp.a.J5(aVar2, i2, false, null, strC, "apk", "vod", str, name, "", "", null, 1024, null);
        this.T0 = false;
        this.R0 = true;
        this.S0 = true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void fc(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        List simpleProgramList;
        List simpleProgramList2;
        kotlin.jvm.internal.k.f(awakenVoiceAssistEvent, "event");
        hc.e eVar = null;
        if (kotlin.jvm.internal.k.a(awakenVoiceAssistEvent.getVoiceMsg(), "Previous")) {
            AssetData assetData = this.A0;
            if (((assetData == null || (simpleProgramList2 = assetData.getSimpleProgramList()) == null) ? 0 : simpleProgramList2.size()) <= 1 || this.G0 <= 0) {
                return;
            }
            Ub().g();
            vc.h hVar = this.f13w1;
            if (hVar != null) {
                hVar.n9();
            }
            Nc(this, false, 1, null);
            ((MFInfoBar) sa(R.id.mInfoBar)).setLoadingNext(true);
            yc(this.G0 - 1, true);
            return;
        }
        if (kotlin.jvm.internal.k.a(awakenVoiceAssistEvent.getVoiceMsg(), "Next")) {
            AssetData assetData2 = this.A0;
            int size = (assetData2 == null || (simpleProgramList = assetData2.getSimpleProgramList()) == null) ? 0 : simpleProgramList.size();
            if (size <= 1 || this.G0 >= size - 1) {
                return;
            }
            Ub().g();
            vc.h hVar2 = this.f13w1;
            if (hVar2 != null) {
                hVar2.n9();
            }
            Nc(this, false, 1, null);
            ((MFInfoBar) sa(R.id.mInfoBar)).setLoadingNext(true);
            yc(this.G0 + 1, true);
            return;
        }
        int i = R.id.mInfoBar;
        if (((MFInfoBar) sa(i)).getState() == 7 || ((MFInfoBar) sa(i)).getState() == 6 || ((MFInfoBar) sa(i)).getState() == 4 || ((MFInfoBar) sa(i)).getState() == 0 || ((MFInfoBar) sa(i)).getState() == 9 || ((MFInfoBar) sa(i)).getState() == -1 || ((MFInfoBar) sa(i)).getState() == -3 || ((MFInfoBar) sa(i)).getState() == -2 || ((MFInfoBar) sa(i)).getState() == 10) {
            return;
        }
        String voiceMsg = awakenVoiceAssistEvent.getVoiceMsg();
        switch (voiceMsg.hashCode()) {
            case -1850657785:
                if (voiceMsg.equals("Replay")) {
                    Kc();
                    return;
                }
                return;
            case -1850451749:
                if (voiceMsg.equals("Rewind")) {
                    Pc(false);
                    return;
                }
                return;
            case 2490196:
                if (voiceMsg.equals("Play")) {
                    Lc();
                    return;
                }
                return;
            case 2587682:
                if (!voiceMsg.equals("Stop")) {
                    return;
                }
                break;
            case 76887510:
                if (!voiceMsg.equals("Pause")) {
                    return;
                }
                break;
            case 771693225:
                if (voiceMsg.equals("FastForward")) {
                    Pc(true);
                    return;
                }
                return;
            case 1187398651:
                if (voiceMsg.equals("FullScreen") && !this.O0) {
                    re.c.d().m(new VodFullScreenEvent());
                    return;
                }
                return;
            default:
                return;
        }
        hc.e eVar2 = this.f16y1;
        if (eVar2 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar = eVar2;
        }
        if (eVar.s()) {
            xc();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void handleSubtitleDownloadFailReport(SubtitleDownloadErrorEvent subtitleDownloadErrorEvent) {
        kotlin.jvm.internal.k.f(subtitleDownloadErrorEvent, "event");
        i2.b.b(this.f15y0, "Download subtitle error message:" + subtitleDownloadErrorEvent.getErrorMessage(), new Object[0]);
        p1.a.H(subtitleDownloadErrorEvent.getProgramId(), subtitleDownloadErrorEvent.getErrorMessage());
    }

    @SuppressLint({"CheckResult"})
    public final void hd() {
        Observable.create(new z(this)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new k0(new u(this)), new v0(v.e));
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        if (TextUtils.isEmpty(this.D0)) {
            return;
        }
        Hc();
    }

    public void j0(int i) {
        yb.b bVar = i == 0 ? yb.b.d : yb.b.c;
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        hc.f.z(eVar, bVar, null, true, 2, null);
        gc.b.a.o(RangerPlayTag.VOD.getValue(), "", bVar);
        ((MFInfoBar) sa(R.id.mInfoBar)).setStatus(10);
        this.X0 = false;
    }

    public void j4() {
        int i = R.id.mInfoBar;
        if (((MFInfoBar) sa(i)).getState() == 1) {
            ((MFInfoBar) sa(i)).setStatus(3);
        }
    }

    public void k4() {
        int i = R.id.mInfoBar;
        if (((MFInfoBar) sa(i)).getState() == 0 || ((MFInfoBar) sa(i)).getState() == 2) {
            return;
        }
        ((MFInfoBar) sa(i)).setStatus(1);
    }

    public void l5(int i) {
        if (this.G0 != i) {
            zc(this, i, false, 2, null);
        }
    }

    public final void lc(HashMap<String, TotalMovieListItem> map, String str) {
        String name;
        String contentId;
        kotlin.jvm.internal.k.f(map, "map");
        if (map.isEmpty()) {
            return;
        }
        eb.z zVar = eb.z.a;
        eb.z.a aVar = eb.z.a.c;
        List listI = zVar.i(aVar);
        List listJ = zVar.j(aVar);
        if (!(listI == null || listI.isEmpty())) {
            kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar2 = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar3 = new kotlin.jvm.internal.w();
            kotlin.jvm.internal.w wVar4 = new kotlin.jvm.internal.w();
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.w wVar5 = new kotlin.jvm.internal.w();
            wVar5.a = new ArrayList();
            this.Q0.clear();
            Disposable disposable = this.B1;
            if (disposable != null) {
                disposable.dispose();
            }
            this.B1 = Observable.create(new m0(map, wVar3, wVar4, this, arrayList, wVar2, wVar, listJ)).compose(v2.f.a()).subscribe(new n0(new h(wVar5, wVar4, this, arrayList, str)), new o0(i.e), new p0());
            return;
        }
        int iA = eb.p.a.a();
        int i = iA == 0 ? 20900 : iA;
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a aVar2 = (com.module.basemvp.a) eVarZ6;
        ca.x xVar = ca.x.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        String strC = ca.x.c(xVar, contextK8, String.valueOf(i), false, 4, null);
        AssetData assetData = this.A0;
        String str2 = (assetData == null || (contentId = assetData.getContentId()) == null) ? "" : contentId;
        AssetData assetData2 = this.A0;
        com.module.basemvp.a.J5(aVar2, i, false, null, strC, "apk", "vod", str2, (assetData2 == null || (name = assetData2.getName()) == null) ? "" : name, "", "", null, 1024, null);
        this.T0 = false;
        this.R0 = true;
        this.S0 = true;
    }

    public final void ld() {
        String contentId;
        SourceBean selectSource;
        AudioInfoBean selectAduio;
        String transLanguage;
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        AssetData assetData = this.A0;
        String str = "";
        if (assetData == null || (contentId = assetData.getContentId()) == null) {
            contentId = "";
        }
        if (kotlin.jvm.internal.k.a(audioInfoUtil.getSelectSwitch(contentId), Boolean.TRUE)) {
            ((TextView) sa(R.id.mTvSubtitle)).setVisibility(0);
            bd();
            return;
        }
        p1 p1Var = p1.a;
        DefinitionBean definitionBeanSb = Sb();
        if (definitionBeanSb != null && (selectSource = definitionBeanSb.getSelectSource()) != null && (selectAduio = selectSource.getSelectAduio()) != null && (transLanguage = selectAduio.getTransLanguage()) != null) {
            str = transLanguage;
        }
        p1Var.t(false, str);
        ((TextView) sa(R.id.mTvSubtitle)).setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0102 */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        int i2 = R.id.mInfoBar;
        if (((MFInfoBar) sa(i2)).m0() || ((MFInfoBar) sa(i2)).l0()) {
            ((MFInfoBar) sa(i2)).s0();
        }
        if (this.f12v1 != null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4) {
            hc.e eVar = null;
            if (keyCode == 7) {
                hc.e eVar2 = this.f16y1;
                if (eVar2 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                } else {
                    eVar = eVar2;
                }
                if (eVar.s() || !((MFInfoBar) sa(i2)).k0()) {
                    return false;
                }
                ((MFInfoBar) sa(i2)).N();
            } else {
                if (keyCode == 85) {
                    return keyEvent.getRepeatCount() != 0 ? false : false;
                }
                switch (keyCode) {
                    case 19:
                        if (((MFInfoBar) sa(i2)).m0()) {
                            ((MFInfoBar) sa(i2)).w0();
                            return false;
                        }
                        if (!((MFInfoBar) sa(i2)).l0()) {
                            ((MFInfoBar) sa(i2)).A0();
                        } else {
                            ((MFInfoBar) sa(i2)).U();
                        }
                        break;
                    case 20:
                        hc.e eVar3 = this.f16y1;
                        if (eVar3 == null) {
                            kotlin.jvm.internal.k.u("mVideoView");
                        } else {
                            eVar = eVar3;
                        }
                        if (!eVar.s() && ((MFInfoBar) sa(i2)).k0()) {
                            ((MFInfoBar) sa(i2)).setAdVisible(false);
                        } else {
                            if (((MFInfoBar) sa(i2)).m0()) {
                                ((MFInfoBar) sa(i2)).w0();
                                return false;
                            }
                            if (((MFInfoBar) sa(i2)).m0()) {
                                return false;
                            }
                            ((MFInfoBar) sa(i2)).setSettingVisibility(true);
                        }
                        break;
                    case 21:
                    case 22:
                        if (((MFInfoBar) sa(i2)).m0() || ((MFInfoBar) sa(i2)).l0()) {
                            return false;
                        }
                        ((MFInfoBar) sa(i2)).A0();
                        ((MFInfoBar) sa(i2)).x0();
                        break;
                    case 23:
                        if (keyEvent.getRepeatCount() != 0 && !((MFInfoBar) sa(i2)).m0()) {
                            if (((MFInfoBar) sa(i2)).getState() != 7 && ((MFInfoBar) sa(i2)).getState() != 6 && ((MFInfoBar) sa(i2)).getState() != 4 && ((MFInfoBar) sa(i2)).getState() != 0 && ((MFInfoBar) sa(i2)).getState() != 1 && ((MFInfoBar) sa(i2)).getState() != 9 && ((MFInfoBar) sa(i2)).getState() != -1 && ((MFInfoBar) sa(i2)).getState() != -3 && ((MFInfoBar) sa(i2)).getState() != -2 && ((MFInfoBar) sa(i2)).getState() != 10) {
                                hc.e eVar4 = this.f16y1;
                                if (eVar4 == null) {
                                    kotlin.jvm.internal.k.u("mVideoView");
                                    eVar4 = null;
                                }
                                if (!eVar4.s()) {
                                    Lc();
                                    this.g1 = false;
                                    if (this.M1) {
                                        ((MFInfoBar) sa(i2)).X();
                                        hc.e eVar5 = this.f16y1;
                                        if (eVar5 == null) {
                                            kotlin.jvm.internal.k.u("mVideoView");
                                        } else {
                                            eVar = eVar5;
                                        }
                                        eVar.w(0L);
                                        this.M1 = false;
                                    }
                                } else {
                                    xc();
                                    this.g1 = true;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        return false;
                }
            }
        } else if (((MFInfoBar) sa(i2)).l0()) {
            ((MFInfoBar) sa(i2)).U();
        } else {
            if (!((MFInfoBar) sa(i2)).m0()) {
                return false;
            }
            ((MFInfoBar) sa(i2)).setSettingVisibility(false);
        }
        return true;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void stopVodPlayMessage(StopVodPlayEvent stopVodPlayEvent) {
        kotlin.jvm.internal.k.f(stopVodPlayEvent, "event");
        Gd();
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void subTitleDowmloadCompleteMessage(SubtitleDownloadFinishEvent subtitleDownloadFinishEvent) {
        kotlin.jvm.internal.k.f(subtitleDownloadFinishEvent, "event");
        if (kotlin.jvm.internal.k.a(this.Z0, subtitleDownloadFinishEvent.getProgramId())) {
            bd();
        }
    }

    public void t0(int i) {
        if (i == 0) {
            String programTitle = ((MFInfoBar) sa(R.id.mInfoBar)).getProgramTitle();
            if (wa.b.f(programTitle)) {
                m9.c0 c0VarB = m9.c0.M0.b("vod", programTitle);
                androidx.fragment.app.o oVarL8 = L8();
                kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
                c0VarB.B9(oVarL8, "FeedbackDialog");
            }
        }
    }

    public void t6() {
        String name;
        ia.w0 w0Var;
        ia.w0 w0Var2 = this.O1;
        boolean z = false;
        if (w0Var2 != null && w0Var2.isShowing()) {
            z = true;
        }
        if (z && (w0Var = this.O1) != null) {
            w0Var.dismiss();
        }
        ca.z0 z0Var = ca.z0.a;
        if (z0Var.z()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strL = eb.z.a.l();
        AssetData assetData = this.A0;
        if (assetData == null || (name = assetData.getName()) == null) {
            name = "";
        }
        z0Var.C(null, arrayList, false, strL, "EC11", "11", name, "", eb.z.a.c.e(), "", "");
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        z0Var.F(contextG6);
        z0Var.E(this.P1);
    }

    public boolean v9() {
        return this.f17z0;
    }

    public int y9() {
        return R.layout.fragment_vod_player;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2 */
    public final void yc(int i, boolean z) {
        SimpleProgramList simpleProgramList;
        String contentId;
        StartPlayVODResultData startPlayVODResultData;
        List episodeList;
        List simpleProgramList2;
        List simpleProgramList3;
        List simpleProgramList4;
        this.e1 = "next episode";
        this.b1 = false;
        Nc(this, false, 1, null);
        ca.z0.y(ca.z0.a, false, 1, null);
        int i2 = this.G0;
        if (i2 >= 0) {
            AssetData assetData = this.A0;
            if (i2 < ((assetData == null || (simpleProgramList4 = assetData.getSimpleProgramList()) == null) ? 0 : simpleProgramList4.size()) && i >= 0) {
                AssetData assetData2 = this.A0;
                if (i >= ((assetData2 == null || (simpleProgramList3 = assetData2.getSimpleProgramList()) == null) ? 0 : simpleProgramList3.size())) {
                    return;
                }
                this.G0 = i;
                AssetData assetData3 = this.A0;
                this.B0 = (assetData3 == null || (simpleProgramList2 = assetData3.getSimpleProgramList()) == null) ? null : (SimpleProgramList) simpleProgramList2.get(this.G0);
                SelectionView.t.b(this.G0);
                int i3 = R.id.mInfoBar;
                ((MFInfoBar) sa(i3)).setStatus(0);
                MFInfoBar mFInfoBar = (MFInfoBar) sa(i3);
                kotlin.jvm.internal.k.e(mFInfoBar, "mInfoBar");
                MFInfoBar.N0(mFInfoBar, this.G0, false, 2, null);
                hc.e eVar = this.f16y1;
                if (eVar == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                    eVar = null;
                }
                eVar.B();
                SimpleProgramList simpleProgramList5 = this.B0;
                this.c1 = simpleProgramList5 != null ? simpleProgramList5.getSeriesNumber() : 1;
                if (!kotlin.jvm.internal.k.a(this.E0, "0") || (startPlayVODResultData = this.f18z1) == null) {
                    this.f18z1 = null;
                    this.d1 = 0;
                    this.l1 = null;
                    sc.e0 e0Var = (sc.e0) u9();
                    int i4 = this.C0;
                    simpleProgramList = this.B0;
                    if (simpleProgramList != null || (contentId = simpleProgramList.getContentId()) == null) {
                        contentId = "";
                    }
                    e0Var.I0(i4, contentId, this.D0, this.F0, 0, "", null);
                } else {
                    if (((startPlayVODResultData == null || (episodeList = startPlayVODResultData.getEpisodeList()) == null) ? 0 : episodeList.size()) <= 0 || this.c1 != this.d1) {
                        this.f18z1 = null;
                        this.d1 = 0;
                        this.l1 = null;
                        sc.e0 e0Var2 = (sc.e0) u9();
                        int i5 = this.C0;
                        simpleProgramList = this.B0;
                        if (simpleProgramList != null) {
                            contentId = "";
                        } else {
                            contentId = "";
                        }
                        e0Var2.I0(i5, contentId, this.D0, this.F0, 0, "", null);
                    } else {
                        this.A1 = "y";
                        StartPlayVODResultData startPlayVODResultData2 = this.f18z1;
                        kotlin.jvm.internal.k.c(startPlayVODResultData2);
                        f3(startPlayVODResultData2, this.d1);
                    }
                }
                this.R0 = false;
                this.S0 = false;
                List<SubTitleItemData> list = this.m1;
                if (list != null) {
                    list.clear();
                }
                Ub().g();
                if (z) {
                    re.c.d().m(new AutoPlayNextEpisodeEvent());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ac(Program program) {
        String userIdentity;
        String str;
        String hasPay;
        if (G6() != null && !r7()) {
            this.l1 = program;
            o0.o oVar = o0.o.a;
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            String strH = m0.a.a.h();
            p pVar = new p(this, program);
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
                userIdentity = "1";
            }
            UserInfo userInfoX2 = e0Var.x();
            if (userInfoX2 == null || (hasPay = userInfoX2.getHasPay()) == null) {
                str = "1";
            } else {
                str = hasPay;
            }
            o0.o.F(oVar, contextK8, strH, pVar, userIdentity, false, str, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Hd(List<VodQualityBean> list, int i) {
        boolean z;
        int size;
        int i2;
        QualityBean quality_fhd;
        String contentId;
        List simpleProgramList;
        VodQualityBean vodQualityBean = list.get(i);
        if (!kotlin.jvm.internal.k.a(vodQualityBean.getQualityValue(), QualityBeanKt.getQUALITY_SD().getQualityValue()) ? !(!kotlin.jvm.internal.k.a(vodQualityBean.getQualityValue(), QualityBeanKt.getQUALITY_HD().getQualityValue()) ? !kotlin.jvm.internal.k.a(vodQualityBean.getQualityValue(), QualityBeanKt.getQUALITY_FHD().getQualityValue()) || !vodQualityBean.isAuth() : !vodQualityBean.isAuth()) : vodQualityBean.isAuth()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (!eb.e0.a.P()) {
                s1.g(G6(), g7(R.string.play_not_vip), new int[0]);
            } else {
                s1.h(G6(), g7(R.string.vod_detail_un_support_quality), new int[0]);
            }
            return z;
        }
        if (!this.O0) {
            s1.h(G6(), g7(R.string.vod_tips_switch_quality), new int[0]);
        }
        AssetData assetData = this.A0;
        if (assetData != null && (simpleProgramList = assetData.getSimpleProgramList()) != null) {
            size = simpleProgramList.size();
        } else {
            size = 0;
        }
        if (size > 0 && (i2 = this.G0) >= 0 && i2 < size) {
            Nc(this, false, 1, null);
            String qualityValue = vodQualityBean.getQualityValue();
            if (kotlin.jvm.internal.k.a(qualityValue, QualityBeanKt.getQUALITY_SD().getQualityValue())) {
                quality_fhd = QualityBeanKt.getQUALITY_SD();
            } else if (kotlin.jvm.internal.k.a(qualityValue, QualityBeanKt.getQUALITY_HD().getQualityValue())) {
                quality_fhd = QualityBeanKt.getQUALITY_HD();
            } else {
                quality_fhd = QualityBeanKt.getQUALITY_FHD();
            }
            this.E1 = quality_fhd;
            xc.b.a.b(quality_fhd.getQualityInt());
            int size2 = this.D1.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (kotlin.jvm.internal.k.a(this.D1.get(i3).getQualityValue(), this.E1.getQualityValue())) {
                    ((MFInfoBar) sa(R.id.mInfoBar)).setQualitySelection(i3);
                }
            }
            int size3 = this.Q0.size();
            for (int i4 = 0; i4 < size3; i4++) {
                if (kotlin.jvm.internal.k.a(this.Q0.get(i4).getQuality(), this.E1.getQualityValue())) {
                    this.U0 = i4;
                    break;
                }
            }
            HashMap<String, TotalMovieListItem> map = this.C1;
            SimpleProgramList simpleProgramList2 = this.B0;
            if (simpleProgramList2 == null || (contentId = simpleProgramList2.getContentId()) == null) {
                contentId = "";
            }
            Cc(this, map, contentId, false, 4, null);
            return true;
        }
        s1.h(G6(), g7(R.string.vod_detail_un_support_quality), new int[0]);
        return false;
    }

    private final void Rb() {
        Lc();
    }

    private final void Zc() {
        int size;
        List simpleProgramList;
        Ub().g();
        vc.h hVar = this.f13w1;
        if (hVar != null) {
            hVar.n9();
        }
        Mc(true);
        AssetData assetData = this.A0;
        if (assetData != null && (simpleProgramList = assetData.getSimpleProgramList()) != null) {
            size = simpleProgramList.size();
        } else {
            size = 0;
        }
        if (size > 1 && this.G0 < size - 1) {
            ((MFInfoBar) sa(R.id.mInfoBar)).setLoadingNext(true);
            yc(this.G0 + 1, true);
            return;
        }
        this.g1 = true;
        this.M1 = true;
        int i = R.id.mInfoBar;
        ((MFInfoBar) sa(i)).setStatus(2);
        hc.e eVar = this.f16y1;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVar = null;
        }
        eVar.u();
        if (this.O0 && (z6() instanceof VodDetailsActivity)) {
            ((MFInfoBar) sa(i)).U();
            ((MFInfoBar) sa(i)).setSettingVisibility(false);
            androidx.fragment.app.e eVarZ6 = z6();
            kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.vod.ui.activity.VodDetailsActivity");
            ((VodDetailsActivity) eVarZ6).B6();
            ((MFInfoBar) sa(i)).J0();
        }
        this.b1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bd() {
        boolean zIsFinishing;
        List<SubTitleItemData> list;
        SubTitleItemData subTitleItemData;
        if (G6() != null) {
            androidx.fragment.app.e eVarZ6 = z6();
            if (eVarZ6 != null) {
                zIsFinishing = eVarZ6.isFinishing();
            } else {
                zIsFinishing = true;
            }
            if (!zIsFinishing) {
                ((TextView) sa(R.id.mTvSubtitle)).setText("");
                Ub().q();
                if (this.o1 && (list = this.m1) != null && (subTitleItemData = (SubTitleItemData) ud.j.C(list, this.n1)) != null) {
                    Ub().o(0L, new g1(this, subTitleItemData));
                }
            }
        }
    }

    public static final /* synthetic */ y7.a ya(n1 n1Var) {
        n1Var.getClass();
        return null;
    }

    public void C2() {
        Zc();
    }

    public void F3(int i) {
        td();
    }

    public void I0() {
        androidx.fragment.app.e eVarZ6 = z6();
        boolean z = false;
        if (eVarZ6 != null && !eVarZ6.isFinishing()) {
            z = true;
        }
        if (z) {
            ca.k1.a.a();
        }
    }

    public final boolean Qc(int i) {
        if (Qb(i)) {
            ca.o1 o1Var = ca.o1.a;
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            String string = K8().getString(R.string.vod_download_subtitle_fail);
            kotlin.jvm.internal.k.e(string, "requireContext().getStri…d_download_subtitle_fail)");
            o1Var.b(contextK8, string, 1, 80);
            return false;
        }
        this.n1 = i;
        bd();
        return true;
    }

    public void R7() {
        Ub().p();
        super.R7();
    }

    public void Z7() {
        super.Z7();
    }

    public void d6(int i) {
        Qc(i);
    }

    public void e8() {
        String contentId;
        long j;
        super.e8();
        ja.g gVar = this.f12v1;
        if (gVar != null) {
            if (gVar != null) {
                gVar.y();
                return;
            }
            return;
        }
        Program program = this.l1;
        if (program != null) {
            kotlin.jvm.internal.k.c(program);
            String name = program.getName();
            SimpleProgramList simpleProgramList = this.B0;
            hc.e eVar = null;
            if (simpleProgramList != null) {
                contentId = simpleProgramList.getContentId();
            } else {
                contentId = null;
            }
            if (kotlin.jvm.internal.k.a(name, contentId)) {
                hc.e eVar2 = this.f16y1;
                if (eVar2 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                    eVar2 = null;
                }
                boolean z = true;
                if (!eVar2.s() && !this.g1) {
                    Program program2 = this.l1;
                    kotlin.jvm.internal.k.c(program2);
                    if (this.M1) {
                        j = 0;
                    } else {
                        j = this.W0;
                    }
                    program2.setStart(j);
                    Program program3 = this.l1;
                    kotlin.jvm.internal.k.c(program3);
                    Cd(this, program3, false, true, 2, null);
                }
                hc.e eVar3 = this.f16y1;
                if (eVar3 == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                    eVar3 = null;
                }
                if (eVar3.getVisibility() != 8) {
                    z = false;
                }
                if (z) {
                    hc.e eVar4 = this.f16y1;
                    if (eVar4 == null) {
                        kotlin.jvm.internal.k.u("mVideoView");
                    } else {
                        eVar = eVar4;
                    }
                    eVar.setVisibility(0);
                }
            }
        }
    }

    public void h8() {
        super.h8();
        Gd();
        this.g1 = false;
        this.b1 = false;
    }

    public void l9() {
        hc();
    }

    public void q4(int i) {
        Uc(i);
    }

    public final boolean td() {
        Dialog dialogP9;
        String contentId;
        if (!n9()) {
            return false;
        }
        if (!this.R0) {
            s1.h(G6(), g7(R.string.load_audio_tip), new int[0]);
            return false;
        }
        if (!this.h1) {
            s1.h(G6(), g7(R.string.play_not_vip), new int[0]);
            return false;
        }
        if (this.D1.isEmpty()) {
            s1.h(G6(), h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
            return false;
        }
        vc.h hVar = new vc.h();
        this.f13w1 = hVar;
        hVar.W9(Sb());
        vc.h hVar2 = this.f13w1;
        if (hVar2 != null) {
            hVar2.Z9(this.m1);
        }
        vc.h hVar3 = this.f13w1;
        if (hVar3 != null) {
            AssetData assetData = this.A0;
            if (assetData == null || (contentId = assetData.getContentId()) == null) {
                contentId = "";
            }
            hVar3.X9(contentId);
        }
        vc.h hVar4 = this.f13w1;
        if (hVar4 != null) {
            hVar4.V9(this.Z0);
        }
        vc.h hVar5 = this.f13w1;
        if (hVar5 != null) {
            hVar5.aa(this.o1, this.n1, this.p1, this.q1);
        }
        vc.h hVar6 = this.f13w1;
        if (hVar6 != null) {
            hVar6.B9(F6(), "SelectSubTitleAndAudioDialog");
        }
        vc.h hVar7 = this.f13w1;
        if (hVar7 != null && (dialogP9 = hVar7.p9()) != null) {
            dialogP9.setOnDismissListener(new j0(this));
        }
        vc.h hVar8 = this.f13w1;
        if (hVar8 != null) {
            hVar8.Y9(new x(this));
        }
        return true;
    }

    public final boolean xd() {
        int i = 0;
        if (!n9()) {
            return false;
        }
        if (!this.S0) {
            s1.h(G6(), g7(R.string.vod_detail_no_quality), new int[0]);
            return false;
        }
        if (this.D1.isEmpty()) {
            s1.h(G6(), h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
            return false;
        }
        int i2 = 0;
        for (Object obj : this.D1) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            if (kotlin.jvm.internal.k.a(((VodQualityBean) obj).getQualityValue(), this.E1.getQualityValue())) {
                i = i2;
            }
            i2 = i3;
        }
        mc.i1 i1Var = new mc.i1();
        this.f11u1 = new vc.d(i1Var);
        i1Var.b(this.D1);
        i1Var.u(i);
        i1Var.t(new z(i1Var, this));
        vc.d dVar = this.f11u1;
        kotlin.jvm.internal.k.c(dVar);
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        dVar.B9(oVarF6, "SelectQualityDialog");
        return true;
    }
}
