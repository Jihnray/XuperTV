package p7;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.common.utils.mark.live.FocusBorderView;
import com.live.R;
import com.live.bean.NotifyChannel;
import com.live.db.ReservationList;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.ChangeListToAllChannelEvent;
import com.module.event.GetAllLiveDataSuccessEvent;
import com.module.event.GetChildLiveDataSuccessEvent;
import com.module.event.LiveFullScreenEvent;
import com.module.event.PreAllLiveDataEvent;
import com.module.event.ToStartPlayEvent;
import com.module.event.UpdatePlayIndexItemEvent;
import com.widget.custom.MemoryListView;
import core.request.result.Channel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import l7.a5;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t extends e9.d<a5> implements j7.v {
    public static final a O0 = new a(null);
    private static int P0 = -1;
    private s1 A0;
    private b B0;
    private o7.d C0;
    private boolean D0;
    private boolean E0;
    private final int H0;
    private boolean J0;
    private boolean M0;
    private f7.g z0;
    public Map<Integer, View> N0 = new LinkedHashMap();
    private final String y0 = "HomeLiveFragment";
    private int F0 = -1;
    private ArrayList<Channel> G0 = new ArrayList<>();
    private final int I0 = 1;
    private boolean K0 = true;
    private ArrayList<Channel> L0 = new ArrayList<>();

    public interface b {
        void a(boolean z);
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<Disposable> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.w<Disposable> wVar) {
            super(1);
            this.f = wVar;
        }

        public final void b(Integer num) {
            f7.g gVar = t.this.z0;
            f7.g gVar2 = null;
            if (gVar == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                gVar = null;
            }
            gVar.g(-1);
            MemoryListView memoryListView = (MemoryListView) t.this.T9(R.id.mLvChannelList);
            if (memoryListView != null) {
                kotlin.jvm.internal.k.e(num, "it");
                memoryListView.setSelection(num.intValue());
            }
            f7.g gVar3 = t.this.z0;
            if (gVar3 == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            } else {
                gVar2 = gVar3;
            }
            gVar2.notifyDataSetChanged();
            Disposable disposable = (Disposable) this.f.a;
            if (disposable != null) {
                disposable.dispose();
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(View view, boolean z) {
    }

    public void C1(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "epgName");
        kotlin.jvm.internal.k.f(str2, "epgTime");
    }

    public View T9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.N0;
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

    public void k9() {
        this.N0.clear();
    }

    public void m9() {
        this.M0 = true;
        r9(false);
        if (this.z0 == null) {
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            int i = R.id.mLvChannelList;
            MemoryListView memoryListView = (MemoryListView) T9(i);
            kotlin.jvm.internal.k.e(memoryListView, "mLvChannelList");
            this.z0 = new f7.g(contextK8, memoryListView);
            MemoryListView memoryListView2 = (MemoryListView) T9(i);
            f7.g gVar = this.z0;
            if (gVar == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                gVar = null;
            }
            memoryListView2.setAdapter((ListAdapter) gVar);
            ((FrameLayout) T9(R.id.mFlMainLive)).setBackgroundColor(-16777216);
        }
        wa();
    }

    public void o9() {
    }

    public void s9() {
        this.M0 = false;
    }

    public final void ua() {
        s1 s1Var;
        this.D0 = true;
        s1 s1Var2 = this.A0;
        boolean z = false;
        if (s1Var2 != null && s1Var2.La()) {
            z = true;
        }
        if (z && (s1Var = this.A0) != null) {
            s1Var.Pa();
        }
        s1 s1Var3 = this.A0;
        if (s1Var3 != null) {
            s1Var3.bb(true);
        }
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.K();
        }
    }

    public final void va() {
        this.D0 = false;
        s1 s1Var = this.A0;
        if (s1Var != null) {
            s1Var.bb(false);
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(int i) {
            t.P0 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Aa(t tVar, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        ArrayList arrayList = new ArrayList();
        f7.g gVar = tVar.z0;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar = null;
        }
        arrayList.addAll(gVar.b());
        if (arrayList.size() > 0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                String channelCode = ((Channel) arrayList.get(i)).getChannelCode();
                Channel channelV = g7.f.a.v();
                if (kotlin.jvm.internal.k.a(channelCode, channelV != null ? channelV.getChannelCode() : null)) {
                    observableEmitter.onNext(Integer.valueOf(i));
                    break;
                }
            }
            observableEmitter.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ba(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ca(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Da(t tVar) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        f7.g gVar = tVar.z0;
        f7.g gVar2 = null;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar = null;
        }
        gVar.g(-1);
        f7.g gVar3 = tVar.z0;
        if (gVar3 == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
        } else {
            gVar2 = gVar3;
        }
        gVar2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ea(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void W9(int i) {
        f7.g gVar = null;
        if (i == this.H0) {
            f7.g gVar2 = this.z0;
            if (gVar2 == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                gVar2 = null;
            }
            gVar2.f(false);
            MemoryListView memoryListView = (MemoryListView) T9(R.id.mLvChannelList);
            f7.g gVar3 = this.z0;
            if (gVar3 == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            } else {
                gVar = gVar3;
            }
            memoryListView.setSelection(gVar.d());
            return;
        }
        if (i == this.I0) {
            f7.g gVar4 = this.z0;
            if (gVar4 == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                gVar4 = null;
            }
            if (gVar4.getCount() > 0) {
                MemoryListView memoryListView2 = (MemoryListView) T9(R.id.mLvChannelList);
                f7.g gVar5 = this.z0;
                if (gVar5 == null) {
                    kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                    gVar5 = null;
                }
                memoryListView2.setSelection(gVar5.d());
                f7.g gVar6 = this.z0;
                if (gVar6 == null) {
                    kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                } else {
                    gVar = gVar6;
                }
                gVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(t tVar, View view) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        tVar.ra();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(final t tVar, View view) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        tVar.ta(true);
        ((FocusBorderView) tVar.T9(R.id.mFocusBorderView)).post(new Runnable() { // from class: p7.i
            @Override // java.lang.Runnable
            public final void run() {
                t.da(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(t tVar) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        s1 s1Var = tVar.A0;
        if (s1Var != null) {
            s1Var.yb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(t tVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        if (z) {
            ((FocusBorderView) tVar.T9(R.id.mFocusBorderView)).setBackgroundResource(R.drawable.poster_focus);
            return;
        }
        FocusBorderView focusBorderView = (FocusBorderView) tVar.T9(R.id.mFocusBorderView);
        if (focusBorderView != null) {
            focusBorderView.setBackgroundResource(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean ga(t tVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        if (keyEvent.getAction() == 0) {
            f7.g gVar = null;
            switch (i) {
                case 19:
                    f7.g gVar2 = tVar.z0;
                    if (gVar2 == null) {
                        kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                        gVar2 = null;
                    }
                    if (gVar2.getCount() > 1) {
                        int i2 = R.id.mLvChannelList;
                        if (((MemoryListView) tVar.T9(i2)).getSelectedItemPosition() == 0) {
                            MemoryListView memoryListView = (MemoryListView) tVar.T9(i2);
                            f7.g gVar3 = tVar.z0;
                            if (gVar3 == null) {
                                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                            } else {
                                gVar = gVar3;
                            }
                            memoryListView.setSelectionTriggerItemSelect(gVar.getCount() - 1);
                            return true;
                        }
                    }
                    break;
                case 20:
                    f7.g gVar4 = tVar.z0;
                    if (gVar4 == null) {
                        kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                        gVar4 = null;
                    }
                    if (gVar4.getCount() > 1) {
                        int i3 = R.id.mLvChannelList;
                        int selectedItemPosition = ((MemoryListView) tVar.T9(i3)).getSelectedItemPosition();
                        f7.g gVar5 = tVar.z0;
                        if (gVar5 == null) {
                            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                        } else {
                            gVar = gVar5;
                        }
                        if (selectedItemPosition == gVar.getCount() - 1) {
                            ((MemoryListView) tVar.T9(i3)).setSelectionTriggerItemSelect(0);
                            return true;
                        }
                    }
                    break;
                case 21:
                    ((FocusBorderView) tVar.T9(R.id.mFocusBorderView)).requestFocus();
                    return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ha(t tVar, AdapterView adapterView, View view, int i, long j) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        f7.g gVar = tVar.z0;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar = null;
        }
        Channel channelC = gVar.c(i);
        g7.f fVar = g7.f.a;
        if (g7.f.F(fVar, channelC.getChannelCode(), false, 2, null) && !g7.j.d(g7.j.a, channelC, null, null, 4, null)) {
            if (tVar.E0) {
                return;
            }
            tVar.ta(true);
            return;
        }
        fVar.L();
        f7.g gVar2 = tVar.z0;
        if (gVar2 == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar2 = null;
        }
        fVar.d0(gVar2.b());
        fVar.c0(i);
        tVar.W2();
        fVar.Y(3);
        fVar.X(fVar.o());
        fVar.a0(true);
        if (fVar.D()) {
            Channel channelV = fVar.v();
            ca.p1.a.y(channelV != null ? channelV.getChannelCode() : null);
        }
        re.c.d().m(new ToStartPlayEvent("HomeLive"));
        re.c.d().m(new ChangeListToAllChannelEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(final t tVar, View view) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        tVar.ta(true);
        ((FocusBorderView) tVar.T9(R.id.mFocusBorderView)).post(new Runnable() { // from class: p7.j
            @Override // java.lang.Runnable
            public final void run() {
                t.ja(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ja(t tVar) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        s1 s1Var = tVar.A0;
        if (s1Var != null) {
            s1Var.gb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ka(final t tVar, View view) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        tVar.ta(true);
        ((FocusBorderView) tVar.T9(R.id.mFocusBorderView)).post(new Runnable() { // from class: p7.h
            @Override // java.lang.Runnable
            public final void run() {
                t.la(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void la(t tVar) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        s1 s1Var = tVar.A0;
        if (s1Var != null) {
            s1Var.mb();
        }
    }

    private final void qa() {
        if (this.F0 != -1) {
            int i = R.id.mLvChannelList;
            if (((MemoryListView) T9(i)) == null) {
                return;
            }
            ((MemoryListView) T9(i)).setSelection(this.F0);
            f7.g gVar = this.z0;
            if (gVar == null) {
                kotlin.jvm.internal.k.u("mHomeChannelAdapter");
                gVar = null;
            }
            gVar.e(this.G0);
            ((MemoryListView) T9(i)).setFocusable(true);
            this.F0 = -1;
        }
        if (this.J0) {
            W2();
            this.J0 = false;
        }
    }

    private final void ra() {
        if (this.E0) {
            return;
        }
        ta(true);
        W9(this.I0);
    }

    private final void wa() {
        ((MemoryListView) T9(R.id.mLvChannelList)).post(new Runnable() { // from class: p7.e
            @Override // java.lang.Runnable
            public final void run() {
                t.xa(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xa(t tVar) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        if (tVar.z6() == null) {
            return;
        }
        if (tVar.A0 == null) {
            s1 s1Var = new s1();
            tVar.A0 = s1Var;
            if (tVar.D0) {
                kotlin.jvm.internal.k.c(s1Var);
                s1Var.bb(true);
            }
        }
        androidx.fragment.app.x xVarM = tVar.F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        int i = R.id.mFlMainLive;
        s1 s1Var2 = tVar.A0;
        kotlin.jvm.internal.k.c(s1Var2);
        xVarM.r(i, s1Var2, "liveFrag").j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ya(t tVar, ReservationList reservationList) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        kotlin.jvm.internal.k.f(reservationList, "$reserve");
        o7.d dVar = tVar.C0;
        if (dVar != null) {
            dVar.m9();
        }
        a5 a5Var = (a5) tVar.v9();
        if (a5Var != null) {
            a5Var.v0(reservationList, tVar.E0);
        }
        a5 a5Var2 = (a5) tVar.v9();
        if (a5Var2 != null) {
            a5Var2.g0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void za(t tVar, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(tVar, "this$0");
        tVar.C0 = null;
        a5 a5Var = (a5) tVar.v9();
        if (a5Var != null) {
            a5Var.H();
        }
        a5 a5Var2 = (a5) tVar.v9();
        if (a5Var2 != null) {
            a5Var2.g0();
        }
    }

    public void D5(long j, String str, String str2) {
        String str3;
        if (j == 0) {
            o7.d dVar = this.C0;
            if (dVar != null) {
                dVar.m9();
                return;
            }
            return;
        }
        o7.d dVar2 = this.C0;
        if (dVar2 != null) {
            if (j < 10) {
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String strG7 = g7(R.string.dialog_time_tip_format);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_time_tip_format)");
                StringBuilder sb = new StringBuilder();
                sb.append('0');
                sb.append(j);
                str3 = String.format(strG7, Arrays.copyOf(new Object[]{sb.toString(), str, str2}, 3));
                kotlin.jvm.internal.k.e(str3, "format(format, *args)");
            } else {
                kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                String strG8 = g7(R.string.dialog_time_tip_format);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.dialog_time_tip_format)");
                str3 = String.format(strG8, Arrays.copyOf(new Object[]{String.valueOf(j), str, str2}, 3));
                kotlin.jvm.internal.k.e(str3, "format(format, *args)");
            }
            dVar2.H9(str3);
        }
    }

    public void I3(ArrayList<Channel> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "channelList");
        this.L0 = arrayList;
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.K0(this.L0);
        }
    }

    public boolean U4() {
        if (this.M0) {
            return ((MemoryListView) T9(R.id.mLvChannelList)).hasFocus() || ((FocusBorderView) T9(R.id.mFocusBorderView)).hasFocus() || ((ImageView) T9(R.id.mIvAllColumn)).hasFocus() || ((ImageView) T9(R.id.mIvFav)).hasFocus() || ((ImageView) T9(R.id.mIvSearch)).hasFocus();
        }
        return false;
    }

    public void W2() {
        String strA;
        int i = R.id.mTvChannel;
        if (((TextView) T9(i)) == null) {
            this.J0 = true;
            return;
        }
        TextView textView = (TextView) T9(i);
        Channel channelV = g7.f.a.v();
        if (channelV == null || (strA = q7.a.a(channelV)) == null) {
            strA = "";
        }
        textView.setText(strA);
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.k0();
        }
    }

    public boolean X4() {
        return this.M0;
    }

    public final void X9(boolean z) {
        MemoryListView memoryListView = (MemoryListView) T9(R.id.mLvChannelList);
        if (memoryListView != null) {
            memoryListView.setFocusable(z);
        }
        FocusBorderView focusBorderView = (FocusBorderView) T9(R.id.mFocusBorderView);
        if (focusBorderView == null) {
            return;
        }
        focusBorderView.setFocusable(z);
    }

    public void Y1(NotifyChannel notifyChannel) {
        kotlin.jvm.internal.k.f(notifyChannel, "notifyChannel");
        int i = R.id.mLvChannelList;
        if (((MemoryListView) T9(i)) == null) {
            this.F0 = 0;
            this.G0.addAll(notifyChannel.getChannels());
            return;
        }
        ((MemoryListView) T9(i)).setSelection(0);
        f7.g gVar = this.z0;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar = null;
        }
        gVar.e(notifyChannel.getChannels());
        ((MemoryListView) T9(i)).setFocusable(true);
    }

    /* JADX INFO: renamed from: Y9, reason: from bridge method before code generation */
    public a5 x9() {
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.base.BaseActivity");
        return new a5((e9.a) eVarZ6, this);
    }

    public final void Z9(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        kotlin.jvm.internal.k.f(awakenVoiceAssistEvent, "event");
        s1 s1Var = this.A0;
        if (s1Var != null) {
            s1Var.ya(awakenVoiceAssistEvent);
        }
    }

    public final void aa() {
        int i = R.id.mFocusBorderView;
        ((FocusBorderView) T9(i)).setOnClickListener(new p7.a(this));
        ((FocusBorderView) T9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                t.ea(this.a, view, z);
            }
        });
        int i2 = R.id.mLvChannelList;
        ((MemoryListView) T9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                t.fa(view, z);
            }
        });
        ((MemoryListView) T9(i2)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.m
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return t.ga(this.a, view, i3, keyEvent);
            }
        });
        ((MemoryListView) T9(i2)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: p7.n
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
                t.ha(this.a, adapterView, view, i3, j);
            }
        });
        ((ImageView) T9(R.id.mIvAllColumn)).setOnClickListener(new View.OnClickListener() { // from class: p7.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.ia(this.a, view);
            }
        });
        ((ImageView) T9(R.id.mIvFav)).setOnClickListener(new View.OnClickListener() { // from class: p7.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.ka(this.a, view);
            }
        });
        ((ImageView) T9(R.id.mIvSearch)).setOnClickListener(new View.OnClickListener() { // from class: p7.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.ca(this.a, view);
            }
        });
    }

    public void b1(final ReservationList reservationList) {
        kotlin.jvm.internal.k.f(reservationList, "reserve");
        o7.d dVar = this.C0;
        if (dVar != null && dVar.B7()) {
            return;
        }
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.dialog_time_tip_format);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_time_tip_format)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{"60", reservationList.getName(), reservationList.getContent()}, 3));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        o7.d dVarE9 = o7.d.E9(1, str, true);
        this.C0 = dVarE9;
        if (dVarE9 != null) {
            dVarE9.F9(new o7.d.b() { // from class: p7.f
                public final void a() {
                    t.ya(this.a, reservationList);
                }
            });
        }
        o7.d dVar2 = this.C0;
        if (dVar2 != null) {
            dVar2.G9(new DialogInterface.OnDismissListener() { // from class: p7.g
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    t.za(this.a, dialogInterface);
                }
            });
        }
        o7.d dVar3 = this.C0;
        if (dVar3 != null) {
            dVar3.I9(F6(), "ReserveNotifyDialog");
        }
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.M(reservationList.getName(), reservationList.getContent());
        }
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void getAllChannelData(GetAllLiveDataSuccessEvent getAllLiveDataSuccessEvent) {
        kotlin.jvm.internal.k.f(getAllLiveDataSuccessEvent, "event");
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.s0(getAllLiveDataSuccessEvent.getColumnId());
        }
        a5 a5Var2 = (a5) v9();
        if (a5Var2 != null) {
            a5Var2.g0();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void liveFullScreenEvent(LiveFullScreenEvent liveFullScreenEvent) {
        kotlin.jvm.internal.k.f(liveFullScreenEvent, "event");
        ra();
    }

    public boolean ma() {
        return ((FocusBorderView) T9(R.id.mFocusBorderView)).hasFocus() || ((ImageView) T9(R.id.mIvAllColumn)).hasFocus();
    }

    public int n9() {
        return R.layout.fragment_home_live;
    }

    public final boolean na() {
        return this.E0;
    }

    public final boolean oa(int i, KeyEvent keyEvent) {
        s1 s1Var;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (!this.M0 || !this.E0 || (s1Var = this.A0) == null) {
            return false;
        }
        kotlin.jvm.internal.k.c(s1Var);
        return s1Var.Oa(i, keyEvent);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zOnKeyDown;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (!this.M0) {
            return false;
        }
        if (this.E0) {
            s1 s1Var = this.A0;
            if (s1Var != null) {
                kotlin.jvm.internal.k.c(s1Var);
                zOnKeyDown = s1Var.onKeyDown(i, keyEvent);
            } else {
                zOnKeyDown = false;
            }
            if (!zOnKeyDown && i == 4 && keyEvent.getRepeatCount() == 0) {
                ta(false);
                zOnKeyDown = true;
            }
            if (zOnKeyDown) {
                return true;
            }
        }
        if ((i != 4 && (i != 21 || !wa.b.d(this.G0) || !ma())) || this.E0) {
            return false;
        }
        if (((MemoryListView) T9(R.id.mLvChannelList)).hasFocus()) {
            W9(this.H0);
        } else if (((FocusBorderView) T9(R.id.mFocusBorderView)).hasFocus()) {
            W9(this.I0);
        }
        ee.a aVarT9 = t9();
        if (aVarT9 != null) {
            aVarT9.invoke();
        }
        return true;
    }

    public final void pa() {
        s1 s1Var = this.A0;
        if (s1Var != null) {
            s1Var.Pa();
        }
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void preAllLiveDataMessage(PreAllLiveDataEvent preAllLiveDataEvent) {
        a5 a5Var;
        kotlin.jvm.internal.k.f(preAllLiveDataEvent, "event");
        if (!g7.f.a.G() || (a5Var = (a5) v9()) == null) {
            return;
        }
        a5Var.s0(preAllLiveDataEvent.getColumnId());
    }

    public final void sa(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "listener");
        this.B0 = bVar;
    }

    public final void ta(boolean z) {
        if (this.M0) {
            int i = R.id.mFocusBorderView;
            ((FocusBorderView) T9(i)).setVisibility(z ? 8 : 0);
            this.E0 = z;
            s1 s1Var = this.A0;
            if (s1Var != null) {
                s1Var.ab(z);
            }
            s1 s1Var2 = this.A0;
            if (s1Var2 != null) {
                s1Var2.qa();
            }
            b bVar = this.B0;
            if (bVar != null) {
                bVar.a(z);
            }
            if (z) {
                int i2 = R.id.mFlMainLive;
                ViewGroup.LayoutParams layoutParams = ((FrameLayout) T9(i2)).getLayoutParams();
                kotlin.jvm.internal.k.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                ((FrameLayout) T9(i2)).setLayoutParams(layoutParams2);
                ((ImageView) T9(R.id.mIvFullScreen)).setVisibility(8);
                ((RelativeLayout) T9(R.id.mLlBottomInfo)).setVisibility(8);
                ((LinearLayout) T9(R.id.mLlFastBtn)).setVisibility(8);
                s1 s1Var3 = this.A0;
                if (s1Var3 != null) {
                    s1Var3.eb();
                }
                ((FrameLayout) T9(i2)).requestFocus();
                return;
            }
            int i3 = R.id.mFlMainLive;
            ViewGroup.LayoutParams layoutParams3 = ((FrameLayout) T9(i3)).getLayoutParams();
            kotlin.jvm.internal.k.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.leftMargin = AutoSizeUtils.dp2px(G6(), 128.0f);
            layoutParams4.width = AutoSizeUtils.dp2px(G6(), 853.0f);
            layoutParams4.height = AutoSizeUtils.dp2px(G6(), 480.0f);
            ((FrameLayout) T9(i3)).setLayoutParams(layoutParams4);
            ((ImageView) T9(R.id.mIvFullScreen)).setVisibility(0);
            ((RelativeLayout) T9(R.id.mLlBottomInfo)).setVisibility(0);
            ((LinearLayout) T9(R.id.mLlFastBtn)).setVisibility(0);
            s1 s1Var4 = this.A0;
            if (s1Var4 != null) {
                s1Var4.eb();
            }
            ((FocusBorderView) T9(i)).requestFocus();
            a5 a5Var = (a5) v9();
            if (a5Var != null) {
                a5Var.K0(this.L0);
            }
            W2();
        }
    }

    @re.m
    public final void updatePlayIndexItem(UpdatePlayIndexItemEvent updatePlayIndexItemEvent) {
        kotlin.jvm.internal.k.f(updatePlayIndexItemEvent, "event");
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: p7.r
            public final void subscribe(ObservableEmitter observableEmitter) {
                t.Aa(this.a, observableEmitter);
            }
        }).compose(v2.f.a());
        final c cVar = new c(wVar);
        Consumer consumer = new Consumer() { // from class: p7.s
            public final void accept(Object obj) {
                t.Ba(cVar, obj);
            }
        };
        p7.b bVar = new p7.b(d.e);
        Action action = new Action() { // from class: p7.c
            public final void run() {
                t.Da(this.a);
            }
        };
        final e eVar = new e(wVar);
        observableCompose.subscribe(consumer, bVar, action, new Consumer() { // from class: p7.d
            public final void accept(Object obj) {
                t.Ea(eVar, obj);
            }
        });
    }

    public void v4(NotifyChannel notifyChannel) {
        kotlin.jvm.internal.k.f(notifyChannel, "notifyChannel");
        int i = R.id.mLvChannelList;
        if (((MemoryListView) T9(i)) == null) {
            this.F0 = notifyChannel.getPlayIndex();
            this.G0.addAll(notifyChannel.getChannels());
            return;
        }
        ((MemoryListView) T9(i)).setSelection(notifyChannel.getPlayIndex());
        f7.g gVar = this.z0;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mHomeChannelAdapter");
            gVar = null;
        }
        gVar.e(notifyChannel.getChannels());
        ((MemoryListView) T9(i)).setFocusable(true);
    }

    public boolean w9() {
        return this.K0;
    }

    public void Q7() {
        re.c.d().s(GetChildLiveDataSuccessEvent.class);
        re.c.d().p(new GetChildLiveDataSuccessEvent(P0, "HomeLive"));
        super.Q7();
        k9();
    }

    public boolean T2() {
        if (!X4()) {
            return false;
        }
        return ((FocusBorderView) T9(R.id.mFocusBorderView)).requestFocus();
    }

    public void Z7() {
        super.Z7();
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.K();
        }
    }

    public void e8() {
        boolean z;
        s1 s1Var;
        super.e8();
        if (this.D0) {
            return;
        }
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.E() && e0Var.I()) {
            e0Var.f0(false);
            s1 s1Var2 = this.A0;
            if (s1Var2 != null) {
                s1Var2.na();
            }
            s1 s1Var3 = this.A0;
            if (s1Var3 != null) {
                s1Var3.Hb(g7.f.a.s());
            }
        } else {
            s1 s1Var4 = this.A0;
            if (s1Var4 != null && s1Var4.La()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (s1Var = this.A0) != null) {
                s1.Ua(s1Var, false, 1, null);
            }
            W2();
        }
        a5 a5Var = (a5) v9();
        if (a5Var != null) {
            a5Var.g0();
        }
        qa();
    }

    public void h8() {
        super.h8();
        s1 s1Var = this.A0;
        if (s1Var != null) {
            s1Var.Pa();
        }
        s1 s1Var2 = this.A0;
        if (s1Var2 != null) {
            s1Var2.db(false);
        }
    }

    public void l9() {
        aa();
    }
}
