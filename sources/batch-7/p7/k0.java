package p7;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.common.utils.mark.live.ChannelPanelRootView;
import com.live.R;
import com.module.event.GetAllLiveDataSuccessEvent;
import com.module.event.GetChildLiveDataSuccessEvent;
import com.module.event.GetLiveFavoriteSucEvent;
import com.module.event.HideContentFragmentEvent;
import com.module.event.HideLockViewEvent;
import com.module.event.LiveGuideShow;
import com.module.event.PlaySelectedChannelListEvent;
import com.module.event.PreAllLiveDataEvent;
import com.module.event.RefreshLockEvent;
import com.module.event.SetVoiceSearchLiveDataEvent;
import com.module.event.ShowGuideEvent;
import com.module.event.UpdatePlayIndexItemEvent;
import com.module.view.AutoFocusedTextView;
import com.request.bean.ChannelEpg;
import com.widget.custom.MemoryListView;
import core.request.result.Channel;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 extends g9.d<j7.a> implements j7.b {
    private f7.b A0;
    private o7.a C0;
    private boolean D0;
    private com.live.view.d E0;
    private ee.a<td.t> F0;
    private View.OnFocusChangeListener z0;
    public Map<Integer, View> H0 = new LinkedHashMap();
    private final String y0 = "LiveChannelFrag";
    private String B0 = "HomeLive";
    private boolean G0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            Fragment fragmentT6 = k0.this.T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            return Boolean.valueOf(((e1) fragmentT6).a4());
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, Boolean> {
        final /* synthetic */ ArrayList<Channel> e;
        final /* synthetic */ k0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ArrayList<Channel> arrayList, k0 k0Var) {
            super(1);
            this.e = arrayList;
            this.f = k0Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Integer num) {
            kotlin.jvm.internal.k.f(num, "it");
            g7.f fVar = g7.f.a;
            String channelCode = this.e.get(num.intValue()).getChannelCode();
            Fragment fragmentT6 = this.f.T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            return Boolean.valueOf(fVar.E(channelCode, ((e1) fragmentT6).a4()));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<Disposable> e;
        final /* synthetic */ kotlin.jvm.internal.u f;
        final /* synthetic */ k0 g;
        final /* synthetic */ ArrayList<Channel> h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.w<Disposable> wVar, kotlin.jvm.internal.u uVar, k0 k0Var, ArrayList<Channel> arrayList, boolean z) {
            super(1);
            this.e = wVar;
            this.f = uVar;
            this.g = k0Var;
            this.h = arrayList;
            this.i = z;
        }

        public final void b(Integer num) {
            Disposable disposable = (Disposable) this.e.a;
            if (disposable != null) {
                disposable.dispose();
            }
            kotlin.jvm.internal.u uVar = this.f;
            kotlin.jvm.internal.k.e(num, "it");
            uVar.a = num.intValue();
            this.g.Ga(this.f.a, this.h);
            if (this.i) {
                return;
            }
            ((j7.a) this.g.u9()).r2();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<Disposable> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(kotlin.jvm.internal.w<Disposable> wVar) {
            super(1);
            this.e = wVar;
        }

        public final void b(Disposable disposable) {
            this.e.a = disposable;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Integer, Boolean> {
        final /* synthetic */ kotlin.jvm.internal.w<ArrayList<Channel>> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(kotlin.jvm.internal.w<ArrayList<Channel>> wVar) {
            super(1);
            this.f = wVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Integer num) {
            kotlin.jvm.internal.k.f(num, "it");
            Fragment fragmentT6 = k0.this.T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            return Boolean.valueOf(((e1) fragmentT6).a4() ? g7.v.a.W(((Channel) ((ArrayList) this.f.a).get(num.intValue())).getChannelCode()) : g7.f.F(g7.f.a, ((Channel) ((ArrayList) this.f.a).get(num.intValue())).getChannelCode(), false, 2, null));
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<Disposable> e;
        final /* synthetic */ kotlin.jvm.internal.u f;
        final /* synthetic */ k0 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(kotlin.jvm.internal.w<Disposable> wVar, kotlin.jvm.internal.u uVar, k0 k0Var) {
            super(1);
            this.e = wVar;
            this.f = uVar;
            this.g = k0Var;
        }

        public final void b(Integer num) {
            Disposable disposable = (Disposable) this.e.a;
            if (disposable != null) {
                disposable.dispose();
            }
            kotlin.jvm.internal.u uVar = this.f;
            kotlin.jvm.internal.k.e(num, "it");
            uVar.a = num.intValue();
            f7.b bVar = this.g.A0;
            f7.b bVar2 = null;
            if (bVar == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
                bVar = null;
            }
            if (bVar.getCount() > 0) {
                f7.b bVar3 = this.g.A0;
                if (bVar3 == null) {
                    kotlin.jvm.internal.k.u("mChannelAdapter");
                    bVar3 = null;
                }
                bVar3.h();
                ((MemoryListView) this.g.U9(R.id.mLvChannelList)).setSelection(this.f.a);
                f7.b bVar4 = this.g.A0;
                if (bVar4 == null) {
                    kotlin.jvm.internal.k.u("mChannelAdapter");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.notifyDataSetChanged();
            }
            ((MemoryListView) this.g.U9(R.id.mLvChannelList)).requestFocus();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<Disposable> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(kotlin.jvm.internal.w<Disposable> wVar) {
            super(1);
            this.e = wVar;
        }

        public final void b(Disposable disposable) {
            this.e.a = disposable;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<td.t> {
        final /* synthetic */ ee.a<td.t> e;
        final /* synthetic */ k0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ee.a<td.t> aVar, k0 k0Var) {
            super(0);
            this.e = aVar;
            this.f = k0Var;
        }

        public final void b() {
            this.e.invoke();
            this.f.Pa();
            ca.p1.a.v("LIVE");
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.a<td.t> {
        k() {
            super(0);
        }

        public final void b() {
            ee.a aVar = k0.this.F0;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<View, td.t> {
        l() {
            super(1);
        }

        public final void b(View view) {
            kotlin.jvm.internal.k.f(view, "it");
            ca.p1.a.q();
            eb.e0 e0Var = eb.e0.a;
            int i = (!e0Var.M() && e0Var.N()) ? 3 : 3;
            sb.c.q(ob.i.d("http://module_mine/UserCenterActivity").s("needPerformCrSwitch", true).s("extra_from_router", true).u("SELECTED_POSITION", i).t(262144), k0.this.G6(), null, 2, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((View) obj);
            return td.t.a;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        m() {
            super(1);
        }

        public final void b(int i) {
            if (i == 1) {
                if (!kotlin.jvm.internal.k.a(k0.this.sa(), "FreeLive")) {
                    k0.this.da();
                    return;
                }
                ca.o1 o1Var = ca.o1.a;
                Context contextG6 = k0.this.G6();
                kotlin.jvm.internal.k.c(contextG6);
                String string = k0.this.a7().getString(R.string.personal_goto_personal_get_vip);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.st…al_goto_personal_get_vip)");
                ca.o1.f(o1Var, contextG6, string, 0, 0, 12, null);
                return;
            }
            if (i == 2) {
                if (!kotlin.jvm.internal.k.a(k0.this.sa(), "FreeLive")) {
                    k0.this.Za();
                    return;
                }
                ca.o1 o1Var2 = ca.o1.a;
                Context contextG7 = k0.this.G6();
                kotlin.jvm.internal.k.c(contextG7);
                String string2 = k0.this.a7().getString(R.string.personal_goto_personal_get_vip);
                kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…al_goto_personal_get_vip)");
                ca.o1.f(o1Var2, contextG7, string2, 0, 0, 12, null);
                return;
            }
            if (i == 3) {
                Fragment fragmentT6 = k0.this.T6();
                kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                ((e1) fragmentT6).bb();
            } else {
                if (i != 4) {
                    return;
                }
                if (!kotlin.jvm.internal.k.a(k0.this.sa(), "FreeLive")) {
                    k0.this.Ia();
                    return;
                }
                ca.o1 o1Var3 = ca.o1.a;
                Context contextG8 = k0.this.G6();
                kotlin.jvm.internal.k.c(contextG8);
                String string3 = k0.this.a7().getString(R.string.personal_goto_personal_get_vip);
                kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…al_goto_personal_get_vip)");
                ca.o1.f(o1Var3, contextG8, string3, 0, 0, 12, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    public View U9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.H0;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i2)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public void Z1(int i2) {
    }

    public void k9() {
        this.H0.clear();
    }

    static final class n extends kotlin.jvm.internal.l implements ee.a<td.t> {
        public static final n e = new n();

        n() {
            super(0);
        }

        public final void b() {
            re.c.d().m(new LiveGuideShow(false));
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Aa(k0 k0Var, AdapterView adapterView, View view, int i2, long j2) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        k0Var.Xa();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ba(k0 k0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        if (z) {
            ((LinearLayout) k0Var.U9(R.id.mLlMenu)).setVisibility(0);
            k0Var.U9(R.id.mViewLine).setVisibility(0);
        } else {
            ((LinearLayout) k0Var.U9(R.id.mLlMenu)).setVisibility(8);
            k0Var.U9(R.id.mViewLine).setVisibility(8);
        }
        View.OnFocusChangeListener onFocusChangeListener = k0Var.z0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Ca(k0 k0Var, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        if (keyEvent.getAction() == 0) {
            f7.b bVar = null;
            switch (i2) {
                case 19:
                    if (!k0Var.Da()) {
                        f7.b bVar2 = k0Var.A0;
                        if (bVar2 == null) {
                            kotlin.jvm.internal.k.u("mChannelAdapter");
                            bVar2 = null;
                        }
                        if (bVar2.getCount() > 0) {
                            int i3 = R.id.mLvChannelList;
                            MemoryListView memoryListView = (MemoryListView) k0Var.U9(i3);
                            f7.b bVar3 = k0Var.A0;
                            if (bVar3 == null) {
                                kotlin.jvm.internal.k.u("mChannelAdapter");
                            } else {
                                bVar = bVar3;
                            }
                            memoryListView.setSelectionTriggerItemSelect(bVar.getCount() - 1);
                            ((MemoryListView) k0Var.U9(i3)).requestFocus();
                        }
                    }
                    return true;
                case 20:
                    if (k0Var.Da()) {
                        com.live.view.d dVar = k0Var.E0;
                        if (dVar != null) {
                            dVar.requestFocus();
                        }
                    } else {
                        f7.b bVar4 = k0Var.A0;
                        if (bVar4 == null) {
                            kotlin.jvm.internal.k.u("mChannelAdapter");
                        } else {
                            bVar = bVar4;
                        }
                        if (bVar.getCount() > 0) {
                            int i4 = R.id.mLvChannelList;
                            ((MemoryListView) k0Var.U9(i4)).setSelectionTriggerItemSelect(0);
                            ((MemoryListView) k0Var.U9(i4)).requestFocus();
                        }
                    }
                    return true;
                case 21:
                    Fragment fragmentT6 = k0Var.T6();
                    kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                    ((e1) fragmentT6).pa();
                    return true;
                case 22:
                    return true;
            }
        }
        return false;
    }

    private final void Ja() {
        int i2 = R.id.mLvChannelList;
        int selectedItemPosition = ((MemoryListView) U9(i2)).getSelectedItemPosition() - 7;
        if (selectedItemPosition < 0) {
            selectedItemPosition = 0;
        }
        ((MemoryListView) U9(i2)).setSelectionTriggerItemSelect(selectedItemPosition);
    }

    private final void Ka() {
        int i2 = R.id.mLvChannelList;
        int selectedItemPosition = ((MemoryListView) U9(i2)).getSelectedItemPosition();
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        int count = bVar.getCount();
        int i3 = selectedItemPosition + 7;
        if (i3 + 1 >= count) {
            i3 = count - 1;
        }
        ((MemoryListView) U9(i2)).setSelectionTriggerItemSelect(i3);
    }

    private final void La(int i2, boolean z) {
        int i3 = R.id.mLvChannelList;
        int firstVisiblePosition = ((MemoryListView) U9(i3)).getFirstVisiblePosition();
        if (firstVisiblePosition <= i2 && i2 <= ((MemoryListView) U9(i3)).getLastVisiblePosition()) {
            View childAt = ((MemoryListView) U9(i3)).getChildAt(i2 - firstVisiblePosition);
            if (childAt == null) {
                return;
            }
            ((ImageView) childAt.findViewById(R.id.mIvFav)).setVisibility(z ? 0 : 4);
        }
    }

    private final void Ma(int i2, boolean z) {
        int i3 = R.id.mLvChannelList;
        int firstVisiblePosition = ((MemoryListView) U9(i3)).getFirstVisiblePosition();
        if (firstVisiblePosition <= i2 && i2 <= ((MemoryListView) U9(i3)).getLastVisiblePosition()) {
            View childAt = ((MemoryListView) U9(i3)).getChildAt(i2 - firstVisiblePosition);
            if (childAt == null) {
                return;
            }
            ((ImageView) childAt.findViewById(R.id.mIvLock)).setVisibility(z ? 0 : 4);
        }
    }

    private final void Wa() {
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        int i2 = R.id.mLvChannelList;
        bVar.l(((MemoryListView) U9(i2)).getSelectedItemPosition());
        Channel channelZ1 = ((j7.a) u9()).z1(((MemoryListView) U9(i2)).getSelectedItemPosition());
        if (channelZ1 != null) {
            channelZ1.setChannelNumber(Integer.valueOf(((MemoryListView) U9(i2)).getSelectedItemPosition() + 1));
            g7.v vVar = g7.v.a;
            vVar.l0(channelZ1);
            Fragment fragmentT6 = T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            ((e1) fragmentT6).ta(channelZ1);
            vVar.m0(channelZ1.getChannelCode());
        }
    }

    private final void Ya() {
        ia.l.a aVar = ia.l.P0;
        ia.l.c cVar = ia.l.c.d;
        if (aVar.b(cVar)) {
            re.c.d().m(new LiveGuideShow(false));
            return;
        }
        ia.l lVar = new ia.l();
        LinearLayout linearLayout = (LinearLayout) U9(R.id.mLlMenu);
        kotlin.jvm.internal.k.e(linearLayout, "mLlMenu");
        lVar.ba(linearLayout);
        lVar.Z9(ia.l.b.d);
        lVar.X9(R.layout.layout_guide_menu);
        lVar.Y9(-AutoSizeUtils.dp2px(G6(), 30.0f), AutoSizeUtils.dp2px(G6(), 13.0f));
        lVar.aa(n.e);
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        lVar.B9(oVarF6, "GuideDialog");
        aVar.d(cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(k0 k0Var) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        ia.l.a aVar = ia.l.P0;
        if (aVar.b(ia.l.c.b)) {
            ia.l.c cVar = ia.l.c.d;
            if (aVar.b(cVar)) {
                return;
            }
            aVar.d(cVar, true);
            k0Var.Ya();
            re.c.d().m(new LiveGuideShow(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void da() {
        if (ca.j.a.a()) {
            return;
        }
        ((j7.a) u9()).w2(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition());
    }

    private final void ea(final ArrayList<Channel> arrayList, final boolean z) {
        final kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        if (!arrayList.isEmpty()) {
            kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
            Observable observableCompose = Observable.range(0, arrayList.size()).filter(new b0(new b(arrayList, this))).compose(v2.f.a());
            c0 c0Var = new c0(new c(wVar, uVar, this, arrayList, z));
            final d dVar = d.e;
            Consumer consumer = new Consumer() { // from class: p7.d0
                public final void accept(Object obj) {
                    k0.ha(dVar, obj);
                }
            };
            Action action = new Action() { // from class: p7.e0
                public final void run() {
                    k0.ia(this.a, uVar, arrayList, z);
                }
            };
            final e eVar = new e(wVar);
            observableCompose.subscribe(c0Var, consumer, action, new Consumer() { // from class: p7.f0
                public final void accept(Object obj) {
                    k0.ja(eVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(k0 k0Var, kotlin.jvm.internal.u uVar, ArrayList arrayList, boolean z) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        kotlin.jvm.internal.k.f(uVar, "$playIndex");
        kotlin.jvm.internal.k.f(arrayList, "$data");
        k0Var.Ga(uVar.a, arrayList);
        if (z) {
            return;
        }
        ((j7.a) k0Var.u9()).r2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ja(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void la(k0 k0Var, kotlin.jvm.internal.u uVar) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        kotlin.jvm.internal.k.f(uVar, "$playIndex");
        f7.b bVar = k0Var.A0;
        f7.b bVar2 = null;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        if (bVar.getCount() > 0) {
            f7.b bVar3 = k0Var.A0;
            if (bVar3 == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
                bVar3 = null;
            }
            bVar3.h();
            ((MemoryListView) k0Var.U9(R.id.mLvChannelList)).setSelection(uVar.a);
            f7.b bVar4 = k0Var.A0;
            if (bVar4 == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
            } else {
                bVar2 = bVar4;
            }
            bVar2.notifyDataSetChanged();
        }
        ((MemoryListView) k0Var.U9(R.id.mLvChannelList)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ma(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean na(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void va(k0 k0Var, boolean z, ee.a aVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        k0Var.ua(z, aVar);
    }

    private final void xa() {
        int i2 = R.id.mLvChannelList;
        ((MemoryListView) U9(i2)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.g0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return k0.ya(this.a, view, i3, keyEvent);
            }
        });
        ((MemoryListView) U9(i2)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: p7.h0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
                k0.za(this.a, adapterView, view, i3, j2);
            }
        });
        ((MemoryListView) U9(i2)).setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: p7.i0
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i3, long j2) {
                return k0.Aa(this.a, adapterView, view, i3, j2);
            }
        });
        ((MemoryListView) U9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.j0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                k0.Ba(this.a, view, z);
            }
        });
        int i3 = R.id.mTvAdultDisable;
        TextView textView = (TextView) U9(i3);
        kotlin.jvm.internal.k.e(textView, "mTvAdultDisable");
        ca.c0.e(textView, new l(), 0L, 2, null);
        ((TextView) U9(i3)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.v
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return k0.Ca(this.a, view, i4, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean ya(k0 k0Var, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        if (keyEvent.getAction() == 0) {
            f7.b bVar = null;
            switch (i2) {
                case 19:
                    f7.b bVar2 = k0Var.A0;
                    if (bVar2 == null) {
                        kotlin.jvm.internal.k.u("mChannelAdapter");
                        bVar2 = null;
                    }
                    if (bVar2.getCount() < 0) {
                        return true;
                    }
                    int i3 = R.id.mLvChannelList;
                    if (((MemoryListView) k0Var.U9(i3)).getSelectedItemPosition() == 0) {
                        int i4 = R.id.mTvAdultDisable;
                        if (((TextView) k0Var.U9(i4)).getVisibility() == 0) {
                            ((TextView) k0Var.U9(i4)).requestFocus();
                        } else {
                            MemoryListView memoryListView = (MemoryListView) k0Var.U9(i3);
                            f7.b bVar3 = k0Var.A0;
                            if (bVar3 == null) {
                                kotlin.jvm.internal.k.u("mChannelAdapter");
                            } else {
                                bVar = bVar3;
                            }
                            memoryListView.setSelectionTriggerItemSelect(bVar.getCount() - 1);
                        }
                        return true;
                    }
                    break;
                case 20:
                    f7.b bVar4 = k0Var.A0;
                    if (bVar4 == null) {
                        kotlin.jvm.internal.k.u("mChannelAdapter");
                        bVar4 = null;
                    }
                    if (bVar4.getCount() < 0) {
                        return true;
                    }
                    int i5 = R.id.mLvChannelList;
                    int selectedItemPosition = ((MemoryListView) k0Var.U9(i5)).getSelectedItemPosition();
                    f7.b bVar5 = k0Var.A0;
                    if (bVar5 == null) {
                        kotlin.jvm.internal.k.u("mChannelAdapter");
                    } else {
                        bVar = bVar5;
                    }
                    if (selectedItemPosition == bVar.getCount() - 1) {
                        int i6 = R.id.mTvAdultDisable;
                        if (((TextView) k0Var.U9(i6)).getVisibility() == 0) {
                            ((TextView) k0Var.U9(i6)).requestFocus();
                        } else {
                            ((MemoryListView) k0Var.U9(i5)).setSelectionTriggerItemSelect(0);
                        }
                        return true;
                    }
                    break;
                case 21:
                    Fragment fragmentT6 = k0Var.T6();
                    kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                    ((e1) fragmentT6).pa();
                    return true;
                case 22:
                    f7.b bVar6 = k0Var.A0;
                    if (bVar6 == null) {
                        kotlin.jvm.internal.k.u("mChannelAdapter");
                    } else {
                        bVar = bVar6;
                    }
                    int i7 = R.id.mLvChannelList;
                    bVar.l(((MemoryListView) k0Var.U9(i7)).getSelectedItemPosition());
                    Channel channelZ1 = ((j7.a) k0Var.u9()).z1(((MemoryListView) k0Var.U9(i7)).getSelectedItemPosition());
                    if (channelZ1 != null) {
                        channelZ1.setChannelNumber(Integer.valueOf(((MemoryListView) k0Var.U9(i7)).getSelectedItemPosition() + 1));
                        g7.v vVar = g7.v.a;
                        vVar.l0(channelZ1);
                        Fragment fragmentT7 = k0Var.T6();
                        kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                        ((e1) fragmentT7).ta(channelZ1);
                        vVar.m0(channelZ1.getChannelCode());
                    }
                    return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void za(k0 k0Var, AdapterView adapterView, View view, int i2, long j2) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        re.c.d().m(new HideContentFragmentEvent());
        Fragment fragmentT6 = k0Var.T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        g7.f.a.a0(((e1) fragmentT6).Da() == 3);
        ((j7.a) k0Var.u9()).h3(i2, k0Var.B0);
    }

    public void D2(ArrayList<Channel> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "data");
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        bVar.i(arrayList);
    }

    public final boolean Da() {
        int i2 = R.id.mRootView;
        return (((ChannelPanelRootView) U9(i2)) == null || this.E0 == null || ((ChannelPanelRootView) U9(i2)).indexOfChild(this.E0) == -1) ? false : true;
    }

    public final boolean Ea() {
        int i2 = R.id.mLvChannelList;
        return ((MemoryListView) U9(i2)) != null && ((MemoryListView) U9(i2)).getCount() > 0;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void EventShowGuide(ShowGuideEvent showGuideEvent) {
        kotlin.jvm.internal.k.f(showGuideEvent, "event");
        if (showGuideEvent.getType() == ia.l.c.d && z7()) {
            Ya();
        }
    }

    public void H3(int i2) {
        ((MemoryListView) U9(R.id.mLvChannelList)).setSelectionTriggerItemSelect(i2);
    }

    public final void Na(View.OnFocusChangeListener onFocusChangeListener) {
        kotlin.jvm.internal.k.f(onFocusChangeListener, "listener");
        this.z0 = onFocusChangeListener;
    }

    public final void Oa(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.F0 = aVar;
    }

    public final void Qa() {
        ((MemoryListView) U9(R.id.mLvChannelList)).requestFocus();
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        bVar.l(-1);
    }

    public final void Sa() {
        String str = this.B0;
        if (kotlin.jvm.internal.k.a(str, "FreeLive")) {
            j7.a aVar = (j7.a) u9();
            g7.f fVar = g7.f.a;
            j7.a.a.a(aVar, fVar.q(), false, 4, fVar.q(), false, false, 32, null);
        } else if (kotlin.jvm.internal.k.a(str, "MatchLive")) {
            j7.a aVar2 = (j7.a) u9();
            g7.f fVar2 = g7.f.a;
            j7.a.a.a(aVar2, fVar2.o(), true, 3, fVar2.o(), false, false, 32, null);
        }
    }

    public final void Ta(String str) {
        kotlin.jvm.internal.k.f(str, "name");
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) U9(R.id.mTvColumnTitle);
        if (autoFocusedTextView == null) {
            return;
        }
        autoFocusedTextView.setText(str);
    }

    public final void Ua() {
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) U9(R.id.mTvColumnTitle);
        if (autoFocusedTextView != null) {
            autoFocusedTextView.setVisibility(8);
        }
        TextView textView = (TextView) U9(R.id.mTvAdultDisable);
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final void Va() {
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) U9(R.id.mTvColumnTitle);
        if (autoFocusedTextView != null) {
            autoFocusedTextView.setVisibility(0);
        }
        TextView textView = (TextView) U9(R.id.mTvAdultDisable);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void ba() {
        f7.b bVar = this.A0;
        if (bVar != null) {
            f7.b bVar2 = null;
            if (bVar == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
                bVar = null;
            }
            bVar.i(new ArrayList());
            f7.b bVar3 = this.A0;
            if (bVar3 == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
            } else {
                bVar2 = bVar3;
            }
            bVar2.j(new HashMap());
        }
        if (z9()) {
            ((j7.a) u9()).c3();
        }
    }

    public void c6(HashMap<String, ChannelEpg> map) {
        kotlin.jvm.internal.k.f(map, "epgMap");
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        bVar.j(map);
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void getAllChannelData(GetAllLiveDataSuccessEvent getAllLiveDataSuccessEvent) {
        kotlin.jvm.internal.k.f(getAllLiveDataSuccessEvent, "event");
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        int iDa = ((e1) fragmentT6).Da();
        Fragment fragmentT7 = T6();
        kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        j7.a.a.a((j7.a) u9(), getAllLiveDataSuccessEvent.getColumnId(), true, iDa, ((e1) fragmentT7).Ca(), false, false, 32, null);
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void getChildChannelData(GetChildLiveDataSuccessEvent getChildLiveDataSuccessEvent) {
        kotlin.jvm.internal.k.f(getChildLiveDataSuccessEvent, "event");
        if (kotlin.jvm.internal.k.a(this.B0, getChildLiveDataSuccessEvent.getParentType())) {
            Fragment fragmentT6 = T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            int iDa = ((e1) fragmentT6).Da();
            Fragment fragmentT7 = T6();
            kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            j7.a.a.a((j7.a) u9(), getChildLiveDataSuccessEvent.getColumnId(), false, iDa, ((e1) fragmentT7).Ca(), false, false, 32, null);
        }
    }

    @re.m
    public final void getFavListSucMessage(GetLiveFavoriteSucEvent getLiveFavoriteSucEvent) {
        kotlin.jvm.internal.k.f(getLiveFavoriteSucEvent, "event");
        f7.b bVar = this.A0;
        if (bVar != null) {
            if (this.D0) {
                Fragment fragmentT6 = T6();
                kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                int iDa = ((e1) fragmentT6).Da();
                Fragment fragmentT7 = T6();
                kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                j7.a.a.a((j7.a) u9(), -1, false, iDa, ((e1) fragmentT7).Ca(), true, false, 32, null);
                return;
            }
            f7.b bVar2 = null;
            if (bVar == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
                bVar = null;
            }
            g7.w.a.f(bVar.g());
            f7.b bVar3 = this.A0;
            if (bVar3 == null) {
                kotlin.jvm.internal.k.u("mChannelAdapter");
            } else {
                bVar2 = bVar3;
            }
            bVar2.notifyDataSetChanged();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void hideLockView(HideLockViewEvent hideLockViewEvent) {
        kotlin.jvm.internal.k.f(hideLockViewEvent, "event");
        ((MemoryListView) U9(R.id.mLvChannelList)).requestFocus();
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        Sa();
    }

    protected void o9() {
        ((ChannelPanelRootView) U9(R.id.mRootView)).setVisibility(0);
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (n9() && keyEvent.getRepeatCount() == 0) {
            int i3 = R.id.mLvChannelList;
            if (((MemoryListView) U9(i3)).isFocused() || i2 == 21) {
                if (i2 != 21) {
                    if (i2 != 77) {
                        if (i2 == 82) {
                            if (keyEvent.getAction() == 0) {
                                Xa();
                            }
                            return true;
                        }
                        if (i2 != 168) {
                            if (i2 != 222 && i2 != 2012) {
                                if (i2 != 59) {
                                    if (i2 != 60) {
                                        if (i2 != 92) {
                                            if (i2 != 93) {
                                                switch (i2) {
                                                }
                                            }
                                        }
                                    }
                                    Ja();
                                    return true;
                                }
                                Ka();
                                return true;
                            }
                            if (kotlin.jvm.internal.k.a(this.B0, "FreeLive")) {
                                ca.o1 o1Var = ca.o1.a;
                                Context contextG6 = G6();
                                kotlin.jvm.internal.k.c(contextG6);
                                String string = a7().getString(R.string.personal_goto_personal_get_vip);
                                kotlin.jvm.internal.k.e(string, "resources.getString(R.st…al_goto_personal_get_vip)");
                                ca.o1.f(o1Var, contextG6, string, 0, 0, 12, null);
                            } else {
                                Za();
                            }
                            return true;
                        }
                        if (kotlin.jvm.internal.k.a(this.B0, "FreeLive")) {
                            ca.o1 o1Var2 = ca.o1.a;
                            Context contextG7 = G6();
                            kotlin.jvm.internal.k.c(contextG7);
                            String string2 = a7().getString(R.string.personal_goto_personal_get_vip);
                            kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…al_goto_personal_get_vip)");
                            ca.o1.f(o1Var2, contextG7, string2, 0, 0, 12, null);
                        } else {
                            Ia();
                        }
                        return true;
                    }
                    if (kotlin.jvm.internal.k.a(this.B0, "FreeLive")) {
                        ca.o1 o1Var3 = ca.o1.a;
                        Context contextG8 = G6();
                        kotlin.jvm.internal.k.c(contextG8);
                        String string3 = a7().getString(R.string.personal_goto_personal_get_vip);
                        kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…al_goto_personal_get_vip)");
                        ca.o1.f(o1Var3, contextG8, string3, 0, 0, 12, null);
                    } else {
                        da();
                    }
                    return true;
                }
                LinearLayout linearLayout = (LinearLayout) U9(R.id.mLlBindEmail);
                if (!(linearLayout != null && linearLayout.hasFocus())) {
                    TextView textView = (TextView) U9(R.id.mTextForget);
                    if (!(textView != null && textView.hasFocus()) && !((MemoryListView) U9(i3)).hasFocus()) {
                        f7.b bVar = this.A0;
                        if (bVar == null) {
                            kotlin.jvm.internal.k.u("mChannelAdapter");
                            bVar = null;
                        }
                        if (bVar.getCount() <= 0) {
                            Fragment fragmentT6 = T6();
                            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                            ((e1) fragmentT6).pa();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void playCurrentChannel(PlaySelectedChannelListEvent playSelectedChannelListEvent) {
        kotlin.jvm.internal.k.f(playSelectedChannelListEvent, "event");
        re.c.d().m(new HideContentFragmentEvent());
        ((j7.a) u9()).h3(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition(), this.B0);
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void preAllLiveDataMessage(PreAllLiveDataEvent preAllLiveDataEvent) {
        kotlin.jvm.internal.k.f(preAllLiveDataEvent, "event");
        if (!g7.f.a.G() || kotlin.jvm.internal.k.a(this.B0, "NewVoiceLive")) {
            return;
        }
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        int iDa = ((e1) fragmentT6).Da();
        Fragment fragmentT7 = T6();
        kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        ((j7.a) u9()).m0(preAllLiveDataEvent.getColumnId(), true, iDa, ((e1) fragmentT7).Ca(), false, true);
    }

    public final int qa() {
        return ((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition();
    }

    public final boolean ra() {
        return this.D0;
    }

    public final String sa() {
        return this.B0;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void setLockStatus(RefreshLockEvent refreshLockEvent) {
        kotlin.jvm.internal.k.f(refreshLockEvent, "event");
        ((j7.a) u9()).x3(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition(), refreshLockEvent.isLocked());
    }

    @re.m(sticky = true)
    public final void setVoiceSearchLiveData(SetVoiceSearchLiveDataEvent setVoiceSearchLiveDataEvent) {
        kotlin.jvm.internal.k.f(setVoiceSearchLiveDataEvent, "event");
        if (kotlin.jvm.internal.k.a(this.B0, "VoiceLive")) {
            j7.a aVar = (j7.a) u9();
            g7.f fVar = g7.f.a;
            j7.a.a.a(aVar, fVar.o(), true, 3, fVar.o(), false, false, 32, null);
            re.c.d().t(setVoiceSearchLiveDataEvent);
        }
    }

    /* JADX INFO: renamed from: ta, reason: from bridge method before code generation */
    public j7.a w9() {
        return new l7.k(this, this);
    }

    public final void ua(boolean z, ee.a<td.t> aVar) {
        String str;
        kotlin.jvm.internal.k.f(aVar, "callBack");
        Ua();
        UserInfo userInfoX = eb.e0.a.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
            str = j9.e.a.b().length() == 0 ? "type_set" : "type_check";
        } else {
            str = "";
        }
        if (str.length() == 0) {
            return;
        }
        if (Da()) {
            com.live.view.d dVar = this.E0;
            if (dVar != null) {
                dVar.m(str);
            }
        } else {
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            androidx.fragment.app.o oVarF6 = F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            com.live.view.d dVar2 = new com.live.view.d(contextG6, null, 0, this, oVarF6, 6, null);
            this.E0 = dVar2;
            dVar2.m(str);
            com.live.view.d dVar3 = this.E0;
            if (dVar3 != null) {
                dVar3.setCallBack(new j(aVar, this));
            }
            com.live.view.d dVar4 = this.E0;
            if (dVar4 != null) {
                dVar4.n(new k());
            }
            ((ChannelPanelRootView) U9(R.id.mRootView)).addView(this.E0, 3);
        }
        if (z) {
            ((TextView) U9(R.id.mTvAdultDisable)).requestFocus();
        }
    }

    @re.m
    public final void updatePlayIndexItem(UpdatePlayIndexItemEvent updatePlayIndexItemEvent) {
        kotlin.jvm.internal.k.f(updatePlayIndexItemEvent, "event");
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        bVar.notifyDataSetChanged();
    }

    public boolean v9() {
        return this.G0;
    }

    public final void wa() {
        o7.a aVar = this.C0;
        if (aVar != null) {
            aVar.n9();
        }
    }

    public void x5(ArrayList<Channel> arrayList, boolean z) {
        kotlin.jvm.internal.k.f(arrayList, "data");
        ea(arrayList, z);
    }

    public int y9() {
        return R.layout.frag_live_channel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ga(int i2, ArrayList<Channel> arrayList) {
        if (z6() != null && !r7()) {
            int i3 = R.id.mLvChannelList;
            if (((MemoryListView) U9(i3)) != null) {
                ((MemoryListView) U9(i3)).setSelection(i2);
                f7.b bVar = this.A0;
                f7.b bVar2 = null;
                if (bVar == null) {
                    kotlin.jvm.internal.k.u("mChannelAdapter");
                    bVar = null;
                }
                bVar.h();
                f7.b bVar3 = this.A0;
                if (bVar3 == null) {
                    kotlin.jvm.internal.k.u("mChannelAdapter");
                } else {
                    bVar2 = bVar3;
                }
                bVar2.i(arrayList);
                Fragment fragmentT6 = T6();
                kotlin.jvm.internal.k.c(fragmentT6);
                if (fragmentT6.B7()) {
                    Fragment fragmentT7 = T6();
                    kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                    if (!((e1) fragmentT7).Qa()) {
                        ((MemoryListView) U9(i3)).requestFocus();
                        if (g7.v.a.G()) {
                            Fragment fragmentT8 = T6();
                            kotlin.jvm.internal.k.d(fragmentT8, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                            if (((e1) fragmentT8).a4()) {
                                Wa();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ia() {
        ((j7.a) u9()).I2(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition());
    }

    private final void Xa() {
        if (((j7.a) u9()).V1(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition())) {
            return;
        }
        o7.a aVar = new o7.a();
        this.C0 = aVar;
        aVar.F9(new m());
        o7.a aVar2 = this.C0;
        if (aVar2 != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aVar2.B9(oVarO6, "LiveMenuDialog");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Za() {
        ((j7.a) u9()).J0(((MemoryListView) U9(R.id.mLvChannelList)).getSelectedItemPosition());
    }

    public void E2() {
        Pa();
        Va();
    }

    public final boolean Fa() {
        return n9();
    }

    public final void Ha(int i2, boolean z, boolean z2) {
        if (T6() == null) {
            return;
        }
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        int iDa = ((e1) fragmentT6).Da();
        Fragment fragmentT7 = T6();
        kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        int iCa = ((e1) fragmentT7).Ca();
        this.D0 = z2;
        j7.a.a.a((j7.a) u9(), i2, z, iDa, iCa, z2, false, 32, null);
    }

    public void L2(int i2, boolean z) {
        Ma(i2, z);
    }

    public final void Pa() {
        if (Da()) {
            ((ChannelPanelRootView) U9(R.id.mRootView)).removeView(this.E0);
            this.E0 = null;
        }
    }

    public void Q7() {
        super.Q7();
        k9();
    }

    public final void Ra() {
        if (Da()) {
            ((TextView) U9(R.id.mTvAdultDisable)).requestFocus();
        } else {
            ((MemoryListView) U9(R.id.mLvChannelList)).requestFocus();
        }
    }

    public void T7(boolean z) {
        super.T7(z);
    }

    public void e9(boolean z) {
        super.e9(z);
    }

    public void g2(int i2, boolean z) {
        La(i2, z);
    }

    public final void ka() {
        if (!n9()) {
            return;
        }
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        f7.b bVar = this.A0;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        wVar.a = bVar.g();
        final kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        if (!((Collection) wVar.a).isEmpty()) {
            kotlin.jvm.internal.w wVar2 = new kotlin.jvm.internal.w();
            Observable observableRange = Observable.range(0, ((ArrayList) wVar.a).size());
            final f fVar = new f(wVar);
            Observable observableCompose = observableRange.filter(new Predicate() { // from class: p7.w
                public final boolean test(Object obj) {
                    return k0.na(fVar, obj);
                }
            }).compose(v2.f.a());
            final g gVar = new g(wVar2, uVar, this);
            Consumer consumer = new Consumer() { // from class: p7.x
                public final void accept(Object obj) {
                    k0.oa(gVar, obj);
                }
            };
            final h hVar = h.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: p7.y
                public final void accept(Object obj) {
                    k0.pa(hVar, obj);
                }
            }, new Action() { // from class: p7.z
                public final void run() {
                    k0.la(this.a, uVar);
                }
            }, new a0(new i(wVar2)));
        }
    }

    public void l9() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        this.B0 = ((e1) fragmentT6).Ga();
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        int i2 = R.id.mLvChannelList;
        MemoryListView memoryListView = (MemoryListView) U9(i2);
        kotlin.jvm.internal.k.e(memoryListView, "mLvChannelList");
        this.A0 = new f7.b(contextG6, memoryListView, new a());
        MemoryListView memoryListView2 = (MemoryListView) U9(i2);
        f7.b bVar = this.A0;
        f7.b bVar2 = null;
        if (bVar == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
            bVar = null;
        }
        memoryListView2.setAdapter((ListAdapter) bVar);
        f7.b bVar3 = this.A0;
        if (bVar3 == null) {
            kotlin.jvm.internal.k.u("mChannelAdapter");
        } else {
            bVar2 = bVar3;
        }
        bVar2.notifyDataSetChanged();
        xa();
        Fragment fragmentT7 = T6();
        kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        if (((e1) fragmentT7).Da() == 3) {
            ((AutoFocusedTextView) U9(R.id.mTvColumnTitle)).setText(a7().getString(R.string.live_tab_channel));
        } else {
            AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) U9(R.id.mTvColumnTitle);
            Fragment fragmentT8 = T6();
            kotlin.jvm.internal.k.d(fragmentT8, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
            autoFocusedTextView.setText(((e1) fragmentT8).Ba());
        }
        ((LinearLayout) U9(R.id.mLlMenu)).post(new Runnable() { // from class: p7.u
            @Override // java.lang.Runnable
            public final void run() {
                k0.ca(this.a);
            }
        });
    }
}
