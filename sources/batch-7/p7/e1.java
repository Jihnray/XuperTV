package p7;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.fragment.app.Fragment;
import com.live.R;
import com.live.bean.EpgDate;
import com.live.db.ReservationList;
import com.live.view.MonitorKeyView;
import com.module.event.ChangeListToAllChannelEvent;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.GetAllLiveDataSuccessEvent;
import com.module.event.GetChildLiveDataSuccessEvent;
import com.module.event.GetLiveDataSuccessEvent;
import com.module.event.LiveGuideShow;
import com.module.event.RequestLiveColumnSuccessEvent;
import com.module.event.SelectAllChannelTabEvent;
import com.module.event.ShowGuideEvent;
import com.module.event.UpdateRestrictStateEvent;
import com.widget.custom.MemoryListView;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.EpgProgram;
import core.request.result.GetColumnContentsResultData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 extends g9.d<j7.c> implements j7.d, s7.k.a {
    private static final int V0 = 0;
    private f7.a A0;
    private s7.k C0;
    private x2 D0;
    private z1 E0;
    private k0 F0;
    private i9.e G0;
    private o7.d H0;
    private ee.a<td.t> I0;
    private int J0;
    private int K0;
    private int L0;
    private int M0;
    private long N0;
    private String O0;
    private boolean P0;
    private HashMap<Integer, ia.f> Q0;
    private Disposable R0;
    private boolean S0;
    private f7.q0 z0;
    public static final a U0 = new a(null);
    private static final int W0 = 1;
    private static final int X0 = 2;
    private static final int Y0 = 3;
    private static final int Z0 = 4;
    public Map<Integer, View> T0 = new LinkedHashMap();
    private final String y0 = "LiveContentFrag";
    private ArrayList<ChildColumn> B0 = new ArrayList<>();

    static final class b extends kotlin.jvm.internal.l implements ee.p<View, Integer, td.t> {
        b() {
            super(2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(e1 e1Var) {
            kotlin.jvm.internal.k.f(e1Var, "this$0");
            k0 k0Var = e1Var.F0;
            if (k0Var != null) {
                String string = e1Var.a7().getString(R.string.favorite);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.string.favorite)");
                k0Var.Ta(string);
            }
            e1Var.jb();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(e1 e1Var) {
            kotlin.jvm.internal.k.f(e1Var, "this$0");
            if (e1Var.B0.size() > 0) {
                g7.f fVar = g7.f.a;
                e1Var.hb(fVar.o());
                k0 k0Var = e1Var.F0;
                if (k0Var != null) {
                    String string = e1Var.a7().getString(R.string.live_tab_channel);
                    kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
                    k0Var.Ta(string);
                }
                e1Var.lb(fVar.o());
            }
        }

        public final void e(View view, int i) {
            kotlin.jvm.internal.k.f(view, "<anonymous parameter 0>");
            if (e1.this.Da() != i) {
                e1.this.ib(i);
                e1.this.Ia();
                a aVar = e1.U0;
                if (i == aVar.e()) {
                    e1 e1Var = e1.this;
                    e1Var.pb(e1Var.Da());
                    return;
                }
                if (i == aVar.d()) {
                    e1 e1Var2 = e1.this;
                    e1Var2.pb(e1Var2.Da());
                    return;
                }
                if (i == aVar.c()) {
                    e1 e1Var3 = e1.this;
                    e1Var3.pb(e1Var3.Da());
                    LinearLayout linearLayout = (LinearLayout) e1.this.X9(R.id.mLlTab);
                    final e1 e1Var4 = e1.this;
                    linearLayout.post(new Runnable() { // from class: p7.f1
                        @Override // java.lang.Runnable
                        public final void run() {
                            e1.b.f(e1Var4);
                        }
                    });
                    return;
                }
                if (i == aVar.b()) {
                    k0 k0Var = e1.this.F0;
                    boolean z = false;
                    if (k0Var != null && k0Var.B7()) {
                        z = true;
                    }
                    if (!z) {
                        e1 e1Var5 = e1.this;
                        e1Var5.pb(e1Var5.Da());
                    }
                    LinearLayout linearLayout2 = (LinearLayout) e1.this.X9(R.id.mLlTab);
                    final e1 e1Var6 = e1.this;
                    linearLayout2.post(new Runnable() { // from class: p7.g1
                        @Override // java.lang.Runnable
                        public final void run() {
                            e1.b.g(e1Var6);
                        }
                    });
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            e((View) obj, ((Number) obj2).intValue());
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<td.t> {
        c() {
            super(0);
        }

        public final void b() {
            e1.this.P0 = true;
            e1 e1Var = e1.this;
            e1Var.lb(e1Var.Ca());
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<td.t> {
        d() {
            super(0);
        }

        public final void b() {
            ee.a aVar = e1.this.I0;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public static final class e implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(e1 e1Var) {
            kotlin.jvm.internal.k.f(e1Var, "this$0");
            k0 k0Var = e1Var.F0;
            if (k0Var != null) {
                String string = e1Var.a7().getString(R.string.favorite);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.string.favorite)");
                k0Var.Ta(string);
            }
            e1Var.jb();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(e1 e1Var) {
            kotlin.jvm.internal.k.f(e1Var, "this$0");
            if (e1Var.B0.size() > 0) {
                g7.f fVar = g7.f.a;
                e1Var.hb(fVar.o());
                k0 k0Var = e1Var.F0;
                if (k0Var != null) {
                    String string = e1Var.a7().getString(R.string.live_tab_channel);
                    kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
                    k0Var.Ta(string);
                }
                e1Var.lb(fVar.o());
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (!((MemoryListView) e1.this.X9(R.id.mLvTab)).hasFocus() || e1.this.Da() == i) {
                return;
            }
            e1.this.ib(i);
            e1.this.Ia();
            a aVar = e1.U0;
            if (i == aVar.e()) {
                e1 e1Var = e1.this;
                e1Var.pb(e1Var.Da());
                return;
            }
            if (i == aVar.d()) {
                e1 e1Var2 = e1.this;
                e1Var2.pb(e1Var2.Da());
                return;
            }
            if (i == aVar.c()) {
                e1 e1Var3 = e1.this;
                e1Var3.pb(e1Var3.Da());
                LinearLayout linearLayout = (LinearLayout) e1.this.X9(R.id.mLlTab);
                final e1 e1Var4 = e1.this;
                linearLayout.post(new Runnable() { // from class: p7.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        e1.e.c(e1Var4);
                    }
                });
                return;
            }
            if (i == aVar.b()) {
                k0 k0Var = e1.this.F0;
                boolean z = false;
                if (k0Var != null && k0Var.B7()) {
                    z = true;
                }
                if (!z) {
                    e1 e1Var5 = e1.this;
                    e1Var5.pb(e1Var5.Da());
                }
                LinearLayout linearLayout2 = (LinearLayout) e1.this.X9(R.id.mLlTab);
                final e1 e1Var6 = e1.this;
                linearLayout2.post(new Runnable() { // from class: p7.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        e1.e.d(e1Var6);
                    }
                });
            }
        }
    }

    public static final class f implements AdapterView.OnItemSelectedListener {

        static final class a extends kotlin.jvm.internal.l implements ee.a<td.t> {
            final /* synthetic */ e1 e;
            final /* synthetic */ ChildColumn f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e1 e1Var, ChildColumn childColumn) {
                super(0);
                this.e = e1Var;
                this.f = childColumn;
            }

            public final void b() {
                this.e.P0 = true;
                this.e.lb(this.f.getId());
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                b();
                return td.t.a;
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        f() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            int size = e1.this.B0.size();
            if (size <= 0) {
                return;
            }
            int i2 = i + 1;
            if (size <= i2) {
                i2 = size - 1;
            }
            Object obj = e1.this.B0.get(i2);
            kotlin.jvm.internal.k.e(obj, "mLiveColumnList[adjustPos]");
            ChildColumn childColumn = (ChildColumn) obj;
            if (((MemoryListView) e1.this.X9(R.id.mLvCategory)).hasFocus()) {
                e1.this.ib(e1.U0.a());
                if (e1.this.Ca() == childColumn.getId()) {
                    k0 k0Var = e1.this.F0;
                    if (!(k0Var != null && k0Var.ra())) {
                        if (kotlin.jvm.internal.k.a(childColumn.getRestricted(), "1")) {
                            e1.this.kb(System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                }
                k0 k0Var2 = e1.this.F0;
                if (k0Var2 != null && k0Var2.s7()) {
                    e1 e1Var = e1.this;
                    e1Var.pb(e1Var.Da());
                }
                e1.this.hb(childColumn.getId());
                k0 k0Var3 = e1.this.F0;
                if (k0Var3 != null) {
                    f7.a aVar = e1.this.A0;
                    kotlin.jvm.internal.k.c(aVar);
                    k0Var3.Ta(q7.a.b(aVar.a(i)));
                }
                if (!kotlin.jvm.internal.k.a(childColumn.getRestricted(), "1")) {
                    k0 k0Var4 = e1.this.F0;
                    if (k0Var4 != null) {
                        k0Var4.Pa();
                    }
                    k0 k0Var5 = e1.this.F0;
                    if (k0Var5 != null) {
                        k0Var5.Va();
                    }
                    e1.this.lb(childColumn.getId());
                    return;
                }
                if (e1.this.P0) {
                    k0 k0Var6 = e1.this.F0;
                    if (k0Var6 != null) {
                        k0Var6.Ua();
                    }
                    e1.this.lb(childColumn.getId());
                } else {
                    k0 k0Var7 = e1.this.F0;
                    if (k0Var7 != null) {
                        k0Var7.ba();
                    }
                    k0 k0Var8 = e1.this.F0;
                    if (k0Var8 != null) {
                        k0.va(k0Var8, false, new a(e1.this, childColumn), 1, null);
                    }
                }
                e1.this.kb(System.currentTimeMillis());
            }
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<td.t, td.t> {
        g() {
            super(1);
        }

        public final void b(td.t tVar) {
            f7.a aVar = e1.this.A0;
            if (aVar != null) {
                aVar.c(e1.this.Q0);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((td.t) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final i e = new i();

        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> list) {
            kotlin.jvm.internal.k.f(list, "it");
            g7.w.a.f(list);
            return list;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        public static final j e = new j();

        j() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> list) {
            kotlin.jvm.internal.k.f(list, "it");
            g7.f.a.k0(list);
            return list;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, List<? extends Channel>> {
        final /* synthetic */ int e;
        final /* synthetic */ List<Channel> f;

        static final class a extends kotlin.jvm.internal.l implements ee.a<List<? extends Channel>> {
            final /* synthetic */ List<Channel> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<Channel> list) {
                super(0);
                this.e = list;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final List<Channel> invoke() {
                return this.e;
            }
        }

        static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
            public static final b e = new b();

            b() {
                super(1);
            }

            public final void b(int i) {
                g7.f.a.c0(i);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b(((Number) obj).intValue());
                return td.t.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i, List<Channel> list) {
            super(1);
            this.e = i;
            this.f = list;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<Channel> invoke(List<Channel> list) {
            kotlin.jvm.internal.k.f(list, "it");
            if (!wa.b.d(list)) {
                g7.f fVar = g7.f.a;
                Channel channelV = fVar.v();
                if (channelV == null) {
                    channelV = list.get(0);
                }
                if (fVar.f0(k9.b.b("last_sort", 0), channelV.getChannelCode(), list, new a(this.f), b.e)) {
                    fVar.X(this.e);
                    return list;
                }
            }
            return new ArrayList();
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<List<? extends Channel>, td.t> {
        l() {
            super(1);
        }

        public final void b(List<Channel> list) {
            g7.f fVar = g7.f.a;
            fVar.Z(false);
            kotlin.jvm.internal.k.e(list, "it");
            fVar.d0(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final m e = new m();

        m() {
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

    static final class n extends kotlin.jvm.internal.l implements ee.a<td.t> {
        n() {
            super(0);
        }

        public final void b() {
            ee.a aVar = e1.this.I0;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.a<td.t> {
        o() {
            super(0);
        }

        public final void b() {
            ee.a aVar = e1.this.I0;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ma(AdapterView adapterView, View view, int i2, long j2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oa(AdapterView adapterView, View view, int i2, long j2) {
    }

    public View X9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.T0;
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

    public void k9() {
        this.T0.clear();
    }

    protected void o9() {
    }

    public final void tb() {
        this.I0 = null;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a() {
            return e1.Z0;
        }

        public final int b() {
            return e1.Y0;
        }

        public final int c() {
            return e1.X0;
        }

        public final int d() {
            return e1.W0;
        }

        public final int e() {
            return e1.V0;
        }
    }

    static final class p extends kotlin.jvm.internal.l implements ee.a<td.t> {
        public static final p e = new p();

        p() {
            super(0);
        }

        public final void b() {
            re.c.d().m(new ShowGuideEvent(ia.l.c.d));
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    public e1() {
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        this.J0 = ((Number) aVar.a(aVar2.a(), "live_last_column_id", -1)).intValue();
        this.K0 = ((Number) aVar.a(aVar2.a(), "live_last_tab", Integer.valueOf(Y0))).intValue();
        this.L0 = -1;
        this.M0 = -1;
        this.O0 = "HomeLive";
        this.Q0 = new HashMap<>();
        this.S0 = true;
    }

    private final int Aa() {
        int i2 = -1;
        if (this.B0.size() > 1 && this.M0 != -1) {
            int i3 = 0;
            for (Object obj : this.B0) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    ud.j.l();
                }
                if (((ChildColumn) obj).getId() == this.M0) {
                    i2 = i3;
                }
                i3 = i4;
            }
        }
        return i2 - 1;
    }

    private final void La() {
        ((MonitorKeyView) X9(R.id.mArlContentRoot)).a(new d());
        int i2 = R.id.mLvTab;
        ((MemoryListView) X9(i2)).setOnItemSelectedListener(new e());
        ((MemoryListView) X9(i2)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: p7.l0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
                e1.Ma(adapterView, view, i3, j2);
            }
        });
        ((MemoryListView) X9(i2)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.v0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return e1.Na(this.a, view, i3, keyEvent);
            }
        });
        int i3 = R.id.mLvCategory;
        ((MemoryListView) X9(i3)).setOnItemSelectedListener(new f());
        ((MemoryListView) X9(i3)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: p7.w0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
                e1.Oa(adapterView, view, i4, j2);
            }
        });
        ((MemoryListView) X9(i3)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.x0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return e1.Pa(this.a, view, i4, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Na(e1 e1Var, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        int action = keyEvent.getAction();
        boolean z = false;
        if (action == 0) {
            if (i2 != 19) {
                if (i2 == 20) {
                    int selectedItemPosition = ((MemoryListView) e1Var.X9(R.id.mLvTab)).getSelectedItemPosition();
                    f7.q0 q0Var = e1Var.z0;
                    kotlin.jvm.internal.k.c(q0Var);
                    if (selectedItemPosition == q0Var.getCount() - 1) {
                        f7.q0 q0Var2 = e1Var.z0;
                        kotlin.jvm.internal.k.c(q0Var2);
                        q0Var2.c(false);
                        if (e1Var.B0.size() > 1) {
                            int i3 = R.id.mLvCategory;
                            ((MemoryListView) e1Var.X9(i3)).setForceSelectWhenGetFocus(0, 66);
                            ((MemoryListView) e1Var.X9(i3)).requestFocus();
                            e1Var.Ka();
                        }
                        return true;
                    }
                } else if (i2 == 22) {
                    x2 x2Var = e1Var.D0;
                    if (x2Var != null) {
                        if (x2Var != null && x2Var.B7()) {
                            e1Var.Ja();
                            x2 x2Var2 = e1Var.D0;
                            kotlin.jvm.internal.k.c(x2Var2);
                            x2Var2.ba();
                        }
                    }
                    z1 z1Var = e1Var.E0;
                    if (z1Var != null) {
                        if (z1Var != null && z1Var.B7()) {
                            z = true;
                        }
                        if (z) {
                            e1Var.Ja();
                            z1 z1Var2 = e1Var.E0;
                            kotlin.jvm.internal.k.c(z1Var2);
                            z1Var2.ca();
                        }
                    }
                    k0 k0Var = e1Var.F0;
                    if (k0Var != null) {
                        kotlin.jvm.internal.k.c(k0Var);
                        if (k0Var.B7()) {
                            k0 k0Var2 = e1Var.F0;
                            kotlin.jvm.internal.k.c(k0Var2);
                            if (k0Var2.Ea()) {
                                e1Var.Ja();
                                k0 k0Var3 = e1Var.F0;
                                kotlin.jvm.internal.k.c(k0Var3);
                                k0Var3.Ra();
                            }
                        }
                    }
                    return true;
                }
            } else if (((MemoryListView) e1Var.X9(R.id.mLvTab)).getSelectedItemPosition() == 0) {
                f7.q0 q0Var3 = e1Var.z0;
                kotlin.jvm.internal.k.c(q0Var3);
                q0Var3.c(false);
                if (e1Var.B0.size() > 1) {
                    int i4 = R.id.mLvCategory;
                    MemoryListView memoryListView = (MemoryListView) e1Var.X9(i4);
                    f7.a aVar = e1Var.A0;
                    kotlin.jvm.internal.k.c(aVar);
                    memoryListView.setForceSelectWhenGetFocus(aVar.getCount() - 1, 66);
                    ((MemoryListView) e1Var.X9(i4)).requestFocus();
                    e1Var.Ka();
                    e1Var.pb(Z0);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0040 */
    public static final boolean Pa(e1 e1Var, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i2 == 19) {
            if (e1Var.cb()) {
                e1Var.N0 = System.currentTimeMillis();
                return true;
            }
            if (((MemoryListView) e1Var.X9(R.id.mLvCategory)).getSelectedItemPosition() != 0) {
                return false;
            }
            int i3 = R.id.mLvTab;
            ((MemoryListView) e1Var.X9(i3)).setForceSelectWhenGetFocus(Y0, 66);
            ((MemoryListView) e1Var.X9(i3)).requestFocus();
            return true;
        }
        if (i2 == 20) {
            if (e1Var.cb()) {
                e1Var.N0 = System.currentTimeMillis();
                return true;
            }
            int selectedItemPosition = ((MemoryListView) e1Var.X9(R.id.mLvCategory)).getSelectedItemPosition();
            f7.a aVar = e1Var.A0;
            kotlin.jvm.internal.k.c(aVar);
            if (selectedItemPosition != aVar.getCount() - 1) {
                return false;
            }
            int i4 = R.id.mLvTab;
            ((MemoryListView) e1Var.X9(i4)).setForceSelectWhenGetFocus(V0, 66);
            ((MemoryListView) e1Var.X9(i4)).requestFocus();
            return true;
        }
        if (i2 != 22) {
            return false;
        }
        k0 k0Var = e1Var.F0;
        if (k0Var != null) {
            kotlin.jvm.internal.k.c(k0Var);
            if (k0Var.B7()) {
                k0 k0Var2 = e1Var.F0;
                kotlin.jvm.internal.k.c(k0Var2);
                if (k0Var2.Ea()) {
                    e1Var.Ja();
                    f7.q0 q0Var = e1Var.z0;
                    kotlin.jvm.internal.k.c(q0Var);
                    q0Var.setSecondPosition(Y0);
                    k0 k0Var3 = e1Var.F0;
                    kotlin.jvm.internal.k.c(k0Var3);
                    k0Var3.Ra();
                } else {
                    k0 k0Var4 = e1Var.F0;
                    kotlin.jvm.internal.k.c(k0Var4);
                    if (k0Var4.Da()) {
                        e1Var.Ja();
                        f7.q0 q0Var2 = e1Var.z0;
                        kotlin.jvm.internal.k.c(q0Var2);
                        q0Var2.setSecondPosition(Y0);
                        k0 k0Var5 = e1Var.F0;
                        kotlin.jvm.internal.k.c(k0Var5);
                        k0Var5.Ra();
                    }
                }
            }
        }
        return true;
    }

    private final void Ra(final List<ChildColumn> list) {
        Disposable disposable = this.R0;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: p7.q0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.Sa(list, this);
            }
        }).compose(v2.f.b());
        final g gVar = new g();
        Consumer consumer = new Consumer() { // from class: p7.r0
            public final void accept(Object obj) {
                e1.Ta(gVar, obj);
            }
        };
        final h hVar = h.e;
        this.R0 = observableCompose.subscribe(consumer, new Consumer() { // from class: p7.s0
            public final void accept(Object obj) {
                e1.Ua(hVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final td.t Sa(List list, e1 e1Var) {
        kotlin.jvm.internal.k.f(list, "$list");
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChildColumn childColumn = (ChildColumn) it.next();
            ca.l lVar = ca.l.a;
            String strE = lVar.e(childColumn.getPosterList(), ca.q0.a.b.e());
            String strE2 = lVar.e(childColumn.getPosterList(), ca.q0.a.d.e());
            if (strE != null && strE2 != null) {
                Drawable drawableC = lVar.c(strE);
                Drawable drawableC2 = lVar.c(strE2);
                if (drawableC != null && drawableC2 != null) {
                    e1Var.Q0.put(Integer.valueOf(childColumn.getId()), new ia.f(drawableC, drawableC2, drawableC2));
                }
            }
        }
        return td.t.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ta(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ua(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Va(int i2) {
        int i3 = Y0;
        this.L0 = i3;
        this.M0 = i2;
        ((MemoryListView) X9(R.id.mLvTab)).setSelection(i3);
        List listG = g7.f.a.g(i2);
        Observable observableJust = Observable.just(listG);
        final i iVar = i.e;
        Observable map = observableJust.map(new Function() { // from class: p7.d1
            public final Object apply(Object obj) {
                return e1.Wa(iVar, obj);
            }
        });
        final j jVar = j.e;
        Observable map2 = map.map(new Function() { // from class: p7.m0
            public final Object apply(Object obj) {
                return e1.Xa(jVar, obj);
            }
        });
        final k kVar = new k(i2, listG);
        Observable observableCompose = map2.map(new Function() { // from class: p7.n0
            public final Object apply(Object obj) {
                return e1.Ya(kVar, obj);
            }
        }).compose(v2.f.b());
        final l lVar = new l();
        Consumer consumer = new Consumer() { // from class: p7.o0
            public final void accept(Object obj) {
                e1.Za(lVar, obj);
            }
        };
        final m mVar = m.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: p7.p0
            public final void accept(Object obj) {
                e1.ab(mVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Wa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Xa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Ya(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Za(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ab(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void fb() {
        int i2 = R.id.mArlContentRoot;
        s7.k kVar = (s7.k) ((MonitorKeyView) X9(i2)).findViewById(R.id.live_epg_panel);
        if (kVar != null) {
            ((MonitorKeyView) X9(i2)).removeView(kVar);
        }
        this.C0 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nb(e1 e1Var, Channel channel, EpgDate epgDate, EpgProgram epgProgram, ReservationList reservationList) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        kotlin.jvm.internal.k.f(channel, "$channel");
        kotlin.jvm.internal.k.f(epgDate, "$epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "$epgItem");
        kotlin.jvm.internal.k.f(reservationList, "$reserveList");
        ((j7.c) e1Var.u9()).R2(channel, epgDate, epgProgram, reservationList);
        o7.d dVar = e1Var.H0;
        if (dVar != null) {
            dVar.m9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ob(e1 e1Var, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        e1Var.H0 = null;
    }

    private final void qa() {
        ia.l.a aVar = ia.l.P0;
        if (!aVar.b(ia.l.c.b) || aVar.a()) {
            return;
        }
        rb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qb(e1 e1Var, View view, boolean z) {
        int i2;
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        FrameLayout frameLayout = (FrameLayout) e1Var.X9(R.id.mAflRightArrow);
        if (z) {
            e1Var.qa();
            i2 = 0;
        } else {
            i2 = 8;
        }
        frameLayout.setVisibility(i2);
    }

    private final void ra(int i2) {
        int i3 = 0;
        for (Object obj : this.B0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                ud.j.l();
            }
            if (((ChildColumn) obj).getId() == i2) {
                ((MemoryListView) X9(R.id.mLvCategory)).setSelection(i3 - 1);
                return;
            }
            i3 = i4;
        }
    }

    private final void rb() {
        if (((FrameLayout) X9(R.id.mAflRightArrow)).getVisibility() == 0) {
            ia.l.a aVar = ia.l.P0;
            ia.l.c cVar = ia.l.c.c;
            if (!aVar.b(cVar)) {
                ia.l lVar = new ia.l();
                ImageView imageView = (ImageView) X9(R.id.mIvRightArrow);
                kotlin.jvm.internal.k.e(imageView, "mIvRightArrow");
                lVar.ba(imageView);
                lVar.Z9(ia.l.b.f);
                lVar.X9(R.layout.layout_guide_epg_right);
                lVar.Y9(-AutoSizeUtils.dp2px(G6(), 33.0f), 0);
                lVar.aa(p.e);
                androidx.fragment.app.o oVarF6 = F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                lVar.B9(oVarF6, "GuideDialog");
                aVar.d(cVar, true);
                return;
            }
        }
        re.c.d().m(new LiveGuideShow(false));
    }

    private final void ua() {
        int i2 = this.L0;
        boolean z = false;
        if (i2 == V0 || i2 == W0) {
            int i3 = Y0;
            this.L0 = i3;
            k0 k0Var = this.F0;
            if (k0Var != null) {
                k0Var.ba();
            }
            ChildColumn childColumnM = g7.f.a.m();
            if (childColumnM != null && this.M0 == childColumnM.getId()) {
                z = true;
            }
            if (z) {
                k0 k0Var2 = this.F0;
                if (k0Var2 != null) {
                    k0Var2.Pa();
                }
                k0 k0Var3 = this.F0;
                if (k0Var3 != null) {
                    k0Var3.Va();
                }
            }
            pb(i3);
            Ja();
            int i4 = R.id.mLvTab;
            ((MemoryListView) X9(i4)).setSelection(i3);
            f7.q0 q0Var = this.z0;
            kotlin.jvm.internal.k.c(q0Var);
            q0Var.setSecondPosition(i3);
            ((MemoryListView) X9(i4)).post(new Runnable() { // from class: p7.y0
                @Override // java.lang.Runnable
                public final void run() {
                    e1.va(this.a);
                }
            });
        } else {
            int i5 = Y0;
            if (i2 == i5) {
                pb(i5);
                Ja();
                k0 k0Var4 = this.F0;
                if (k0Var4 != null) {
                    k0Var4.Pa();
                }
                k0 k0Var5 = this.F0;
                if (k0Var5 != null) {
                    k0Var5.Va();
                }
                k0 k0Var6 = this.F0;
                if (k0Var6 != null) {
                    k0Var6.ka();
                }
                f7.q0 q0Var2 = this.z0;
                kotlin.jvm.internal.k.c(q0Var2);
                q0Var2.setSecondPosition(i5);
            } else {
                int i6 = Z0;
                if (i2 == i6) {
                    pb(i6);
                    Ja();
                    g7.f fVar = g7.f.a;
                    ChildColumn childColumnM2 = fVar.m();
                    if (childColumnM2 != null && this.M0 == childColumnM2.getId()) {
                        z = true;
                    }
                    if (z) {
                        Channel channelV = fVar.v();
                        if (kotlin.jvm.internal.k.a(channelV != null ? channelV.getRestricted() : null, "1") || this.P0) {
                            ((MemoryListView) X9(R.id.mLvTab)).post(new a1(this));
                        } else {
                            k0 k0Var7 = this.F0;
                            if (k0Var7 != null) {
                                k0Var7.ba();
                            }
                            ((MemoryListView) X9(R.id.mLvTab)).post(new Runnable() { // from class: p7.z0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    e1.wa(this.a);
                                }
                            });
                            this.N0 = System.currentTimeMillis();
                        }
                    } else {
                        k0 k0Var8 = this.F0;
                        if (k0Var8 != null) {
                            k0Var8.ka();
                        }
                        int size = this.B0.size();
                        int i7 = R.id.mLvCategory;
                        if (size > ((MemoryListView) X9(i7)).getSelectedItemPosition() + 1) {
                            int id = this.B0.get(((MemoryListView) X9(i7)).getSelectedItemPosition() + 1).getId();
                            int i8 = this.M0;
                            if (id != i8) {
                                ra(i8);
                            }
                        }
                    }
                    f7.q0 q0Var3 = this.z0;
                    kotlin.jvm.internal.k.c(q0Var3);
                    q0Var3.setSecondPosition(i5);
                } else {
                    int i9 = X0;
                    if (i2 == i9) {
                        pb(i9);
                        Ja();
                        f7.q0 q0Var4 = this.z0;
                        kotlin.jvm.internal.k.c(q0Var4);
                        q0Var4.setSecondPosition(i9);
                        ((MemoryListView) X9(R.id.mLvTab)).post(new b1(this));
                    }
                }
            }
        }
        Ia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void va(e1 e1Var) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        g7.f fVar = g7.f.a;
        e1Var.M0 = fVar.o();
        k0 k0Var = e1Var.F0;
        if (k0Var != null) {
            String string = e1Var.a7().getString(R.string.live_tab_channel);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
            k0Var.Ta(string);
        }
        e1Var.lb(fVar.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wa(e1 e1Var) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        k0 k0Var = e1Var.F0;
        if (k0Var != null) {
            k0Var.ua(true, e1Var.new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xa(e1 e1Var) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        ChildColumn childColumnM = g7.f.a.m();
        kotlin.jvm.internal.k.c(childColumnM);
        e1Var.lb(childColumnM.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ya(e1 e1Var) {
        kotlin.jvm.internal.k.f(e1Var, "this$0");
        e1Var.jb();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 */
    /* JADX WARN: Code duplicated, block: B:25:0x0089 */
    /* JADX WARN: Code duplicated, block: B:26:0x008b */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 */
    /* JADX WARN: Code duplicated, block: B:37:0x009d */
    /* JADX WARN: Code duplicated, block: B:38:0x009f */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc */
    /* JADX WARN: Code duplicated, block: B:47:0x0102 */
    private final void za() {
        boolean z;
        boolean z2;
        String str = this.O0;
        switch (str) {
            case "MatchLive":
                this.M0 = g7.f.a.s();
                this.K0 = Y0;
            case "FreeLive":
                int i2 = Z0;
                this.L0 = i2;
                this.M0 = g7.f.a.q();
                pb(i2);
                Ja();
                int i3 = R.id.mFlChildContent;
                ((FrameLayout) X9(i3)).setFocusable(true);
                ((FrameLayout) X9(i3)).requestFocus();
                int iAa = Aa();
                if (iAa > 0) {
                    ((MemoryListView) X9(R.id.mLvCategory)).setSelection(iAa);
                }
                f7.q0 q0Var = this.z0;
                kotlin.jvm.internal.k.c(q0Var);
                q0Var.setSecondPosition(Y0);
                break;
            case "NewVoiceLive":
            case "VoiceLive":
                this.M0 = g7.f.a.s();
                this.K0 = Y0;
            default:
                if (str.equals("MatchLive")) {
                    this.M0 = g7.f.a.s();
                    this.K0 = Y0;
                }
                int i4 = this.K0;
                if (i4 == V0 && i4 != W0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && i4 != X0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 || i4 == Y0) {
                    int i5 = Y0;
                    this.L0 = i5;
                    pb(i5);
                    Ja();
                    int i6 = R.id.mFlChildContent;
                    ((FrameLayout) X9(i6)).setFocusable(true);
                    ((FrameLayout) X9(i6)).requestFocus();
                    ((MemoryListView) X9(R.id.mLvTab)).setSelection(i5);
                    f7.q0 q0Var2 = this.z0;
                    kotlin.jvm.internal.k.c(q0Var2);
                    q0Var2.setSecondPosition(i5);
                    break;
                } else {
                    int i7 = Z0;
                    if (i4 == i7) {
                        this.L0 = i7;
                        this.M0 = this.J0;
                        pb(i7);
                        Ja();
                        int i8 = R.id.mFlChildContent;
                        ((FrameLayout) X9(i8)).setFocusable(true);
                        ((FrameLayout) X9(i8)).requestFocus();
                        int iAa2 = Aa();
                        if (iAa2 > 0) {
                            ((MemoryListView) X9(R.id.mLvCategory)).setSelection(iAa2);
                        }
                        f7.q0 q0Var3 = this.z0;
                        kotlin.jvm.internal.k.c(q0Var3);
                        q0Var3.setSecondPosition(Y0);
                    }
                    break;
                }
                break;
        }
    }

    public void A5(final Channel channel, final EpgDate epgDate, final EpgProgram epgProgram, final ReservationList reservationList) {
        String str;
        kotlin.jvm.internal.k.f(channel, "channel");
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        kotlin.jvm.internal.k.f(reservationList, "reserveList");
        if (m2.i.g()) {
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = g7(R.string.dialog_exist_tip_format);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_exist_tip_format)");
            str = String.format(strG7, Arrays.copyOf(new Object[]{reservationList.getStartTime(), reservationList.getName(), channel.getName()}, 3));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
        } else {
            kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
            String strG8 = g7(R.string.dialog_exist_tip_format);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.dialog_exist_tip_format)");
            str = String.format(strG8, Arrays.copyOf(new Object[]{reservationList.getName(), reservationList.getStartTime(), channel.getName()}, 3));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
        }
        o7.d dVarE9 = o7.d.E9(0, str, true);
        this.H0 = dVarE9;
        if (dVarE9 != null) {
            dVarE9.F9(new o7.d.b() { // from class: p7.t0
                public final void a() {
                    e1.nb(this.a, channel, epgDate, epgProgram, reservationList);
                }
            });
        }
        o7.d dVar = this.H0;
        if (dVar != null) {
            dVar.G9(new DialogInterface.OnDismissListener() { // from class: p7.u0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    e1.ob(this.a, dialogInterface);
                }
            });
        }
        o7.d dVar2 = this.H0;
        if (dVar2 != null) {
            dVar2.I9(O6(), "ExistReserveDialog");
        }
    }

    public void B0(ArrayList<EpgProgram> arrayList, int i2) {
        kotlin.jvm.internal.k.f(arrayList, "epgPrograms");
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.z(arrayList, i2);
        }
    }

    public final String Ba() {
        if (this.B0.size() <= 1 || this.M0 == -1) {
            return "";
        }
        for (ChildColumn childColumn : this.B0) {
            if (this.M0 == childColumn.getId()) {
                return q7.a.b(childColumn);
            }
        }
        return "";
    }

    public final int Ca() {
        return this.M0;
    }

    public final int Da() {
        return this.L0;
    }

    public final int Ea() {
        return this.J0;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void EventShowGuide(ShowGuideEvent showGuideEvent) {
        kotlin.jvm.internal.k.f(showGuideEvent, "event");
        if (showGuideEvent.getType() == ia.l.c.c && z7()) {
            rb();
        }
    }

    public final int Fa() {
        return this.K0;
    }

    public void G() {
        Disposable disposable = this.R0;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String Ga() {
        return this.O0;
    }

    /* JADX INFO: renamed from: Ha, reason: from bridge method before code generation */
    public j7.c w9() {
        return new l7.y0(this, this);
    }

    public final void Ja() {
        f7.q0 q0Var = this.z0;
        if (q0Var != null) {
            kotlin.jvm.internal.k.c(q0Var);
            q0Var.d(false);
        }
        f7.a aVar = this.A0;
        if (aVar != null) {
            kotlin.jvm.internal.k.c(aVar);
            aVar.d(false);
        }
        ((LinearLayout) X9(R.id.mLlTab)).setLayoutParams(new FrameLayout.LayoutParams(AutoSizeUtils.dp2px(G6(), 80.0f), -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = AutoSizeUtils.dp2px(G6(), 80.0f);
        ((FrameLayout) X9(R.id.mFlChildContent)).setLayoutParams(layoutParams);
    }

    public void N0(int i2) {
        g7.f fVar = g7.f.a;
        if (fVar.o() == i2) {
            v2.e.b("n");
            re.c.d().p(new GetAllLiveDataSuccessEvent(i2));
            if (kotlin.jvm.internal.k.a(this.O0, "NewVoiceLive") && fVar.u()) {
                Va(i2);
            }
        } else {
            re.c.d().p(new GetChildLiveDataSuccessEvent(i2, this.O0));
        }
        if ((this.J0 == -1 && fVar.o() == i2) || this.J0 == i2) {
            fVar.a0(false);
            re.c.d().m(new GetLiveDataSuccessEvent(i2, this.O0));
        }
    }

    public void N5(ArrayList<ChildColumn> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "datas");
        this.B0.clear();
        this.B0.addAll(arrayList);
        g7.f fVar = g7.f.a;
        fVar.j0(arrayList);
        if (this.B0.size() > 1) {
            fVar.Q(this.B0.get(0).getId());
            v2.e.b("m");
            f7.a aVar = this.A0;
            if (aVar != null) {
                aVar.b(this.B0);
            }
            Ra(this.B0);
            if (T6() == null) {
                return;
            }
            Fragment fragmentT6 = T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            if (!kotlin.jvm.internal.k.a(((s1) fragmentT6).ua(), "HomeLive")) {
                Fragment fragmentT7 = T6();
                kotlin.jvm.internal.k.d(fragmentT7, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
                if (!kotlin.jvm.internal.k.a(((s1) fragmentT7).ua(), "NewVoiceLive")) {
                    return;
                }
            }
            ((j7.c) u9()).l0(fVar.o());
            int i2 = this.J0;
            if (i2 != -1 && i2 != fVar.o()) {
                ((j7.c) u9()).l0(this.J0);
            }
            ChildColumn childColumnP = fVar.p();
            if ((childColumnP != null ? Integer.valueOf(childColumnP.getId()) : null) != null) {
                ChildColumn childColumnP2 = fVar.p();
                if (childColumnP2 != null && this.J0 == childColumnP2.getId()) {
                    return;
                }
                j7.c cVar = (j7.c) u9();
                ChildColumn childColumnP3 = fVar.p();
                kotlin.jvm.internal.k.c(childColumnP3);
                cVar.l0(childColumnP3.getId());
            }
        }
    }

    public void Q7() {
        t.O0.a(this.M0);
        super.Q7();
        k9();
    }

    public final boolean Qa() {
        return ((MemoryListView) X9(R.id.mLvTab)).hasFocus() || ((MemoryListView) X9(R.id.mLvCategory)).hasFocus();
    }

    @Override // s7.k.a
    public void V(ArrayList<EpgDate> arrayList, int i2, boolean z) {
        kotlin.jvm.internal.k.f(arrayList, "dates");
        ((j7.c) u9()).V(arrayList, i2, z);
    }

    @Override // s7.k.a
    public void Y3(EpgDate epgDate) {
        int i2 = this.L0;
        ((j7.c) u9()).v3(epgDate, (i2 == X0 || i2 == Y0) ? g7.f.a.o() : this.M0);
    }

    @re.m
    public final void changeListToAllChannel(ChangeListToAllChannelEvent changeListToAllChannelEvent) {
        kotlin.jvm.internal.k.f(changeListToAllChannelEvent, "event");
        if (this.L0 == -1) {
            this.K0 = Y0;
        } else {
            this.L0 = Y0;
        }
        g7.f fVar = g7.f.a;
        this.M0 = fVar.o();
        k0 k0Var = this.F0;
        if (k0Var != null) {
            String string = a7().getString(R.string.live_tab_channel);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
            k0Var.Ta(string);
        }
        lb(fVar.o());
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void changeUserAccountSuccess(ChangeUserAccountSuccessEvent changeUserAccountSuccessEvent) {
        boolean z;
        kotlin.jvm.internal.k.f(changeUserAccountSuccessEvent, "event");
        this.B0.clear();
        boolean z2 = false;
        this.P0 = false;
        Object objA = o9.a.a.a(k9.d.a.h());
        GetColumnContentsResultData getColumnContentsResultData = objA instanceof GetColumnContentsResultData ? (GetColumnContentsResultData) objA : null;
        if ((getColumnContentsResultData != null ? getColumnContentsResultData.getChildColumnList() : null) != null) {
            ArrayList<ChildColumn> arrayList = this.B0;
            List childColumnList = getColumnContentsResultData.getChildColumnList();
            kotlin.jvm.internal.k.c(childColumnList);
            arrayList.addAll(childColumnList);
            ChildColumn childColumn = this.B0.get(g7.f.a.n());
            kotlin.jvm.internal.k.e(childColumn, "mLiveColumnList[ChannelL…Helper.mAdultColumnIndex]");
            ChildColumn childColumn2 = childColumn;
            UserInfo userInfoX = eb.e0.a.x();
            if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
                k2.a aVar = k2.a.a;
                if (aVar.a().H() || aVar.a().r()) {
                    this.B0.remove(childColumn2);
                    if (this.B0.size() > 1) {
                        this.B0.add(2, childColumn2);
                    } else {
                        this.B0.add(childColumn2);
                    }
                    z = false;
                }
            }
            this.B0.remove(childColumn2);
            k0 k0Var = this.F0;
            if (k0Var != null) {
                k0Var.Pa();
            }
            k0 k0Var2 = this.F0;
            if (k0Var2 != null) {
                k0Var2.Va();
            }
            z = true;
        } else {
            z = false;
        }
        if (this.B0.size() > 1) {
            if (z) {
                ChildColumn childColumnM = g7.f.a.m();
                if (childColumnM != null && this.M0 == childColumnM.getId()) {
                    z2 = true;
                }
                if (z2 && this.L0 != -1) {
                    this.L0 = V0;
                }
            }
            f7.a aVar2 = this.A0;
            if (aVar2 != null) {
                aVar2.b(this.B0);
            }
        }
    }

    public final void db(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.I0 = aVar;
    }

    @Override // s7.k.a
    public void g6(EpgDate epgDate, EpgProgram epgProgram) {
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        ((j7.c) u9()).W0(epgDate, epgProgram);
    }

    public final void gb() {
        if (this.L0 == -1) {
            za();
        } else {
            ua();
        }
    }

    public final void hb(int i2) {
        this.M0 = i2;
    }

    @Override // s7.k.a
    public void i0(EpgProgram epgProgram) {
        kotlin.jvm.internal.k.f(epgProgram, "epgItem");
        ((j7.c) u9()).i0(epgProgram);
    }

    public final void ib(int i2) {
        this.L0 = i2;
    }

    public final void jb() {
        k0 k0Var = this.F0;
        if (k0Var != null) {
            k0Var.ba();
        }
        k0 k0Var2 = this.F0;
        if (k0Var2 != null) {
            k0Var2.Ha(-1, false, true);
        }
    }

    public final void kb(long j2) {
        this.N0 = j2;
    }

    public final void lb(int i2) {
        g7.f fVar = g7.f.a;
        boolean z = i2 == fVar.o();
        if (!wa.b.d(fVar.j(i2))) {
            k0 k0Var = this.F0;
            if (k0Var != null) {
                k0Var.Ha(i2, z, false);
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        k0 k0Var2 = this.F0;
        if (k0Var2 != null) {
            k0Var2.ba();
        }
        ((j7.c) u9()).l0(i2);
    }

    public void m6(boolean z) {
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.B(z);
        }
    }

    public final void mb() {
        g7.v.a.k0(true);
        int i2 = Y0;
        this.L0 = i2;
        k0 k0Var = this.F0;
        if (k0Var != null) {
            k0Var.ba();
        }
        Ia();
        pb(i2);
        Ja();
        k0 k0Var2 = this.F0;
        if (k0Var2 != null) {
            k0Var2.Pa();
        }
        k0 k0Var3 = this.F0;
        if (k0Var3 != null) {
            k0Var3.Va();
        }
        ((MemoryListView) X9(R.id.mLvTab)).setSelection(i2);
        f7.q0 q0Var = this.z0;
        kotlin.jvm.internal.k.c(q0Var);
        q0Var.setSecondPosition(i2);
        g7.f fVar = g7.f.a;
        this.M0 = fVar.o();
        k0 k0Var4 = this.F0;
        if (k0Var4 != null && k0Var4.Fa()) {
            k0 k0Var5 = this.F0;
            if (k0Var5 != null) {
                String string = a7().getString(R.string.live_tab_channel);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
                k0Var5.Ta(string);
            }
            lb(fVar.o());
        }
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        x2 x2Var = this.D0;
        if (x2Var != null) {
            if (x2Var != null && x2Var.B7()) {
                x2 x2Var2 = this.D0;
                if (x2Var2 != null ? x2Var2.onKeyDown(i2, keyEvent) : false) {
                    return true;
                }
            }
        }
        z1 z1Var = this.E0;
        if (z1Var != null) {
            if (z1Var != null && z1Var.B7()) {
                z1 z1Var2 = this.E0;
                if (z1Var2 != null ? z1Var2.onKeyDown(i2, keyEvent) : false) {
                    return true;
                }
            }
        }
        k0 k0Var = this.F0;
        if (k0Var != null) {
            if (k0Var != null && k0Var.B7()) {
                k0 k0Var2 = this.F0;
                if (k0Var2 != null ? k0Var2.onKeyDown(i2, keyEvent) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void p4(ArrayList<EpgProgram> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "epgPrograms");
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.y(arrayList);
        }
    }

    public void r1(boolean z) {
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.x(z);
        }
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void requestLiveColumnSuccess(RequestLiveColumnSuccessEvent requestLiveColumnSuccessEvent) {
        kotlin.jvm.internal.k.f(requestLiveColumnSuccessEvent, "event");
        ((j7.c) u9()).k3();
    }

    public final void sa() {
        i9.e eVar;
        i9.e eVar2 = this.G0;
        boolean z = false;
        if (eVar2 != null && eVar2.B7()) {
            z = true;
        }
        if (z && (eVar = this.G0) != null) {
            eVar.n9();
        }
        this.G0 = null;
    }

    public final void sb() {
        f7.q0 q0Var = this.z0;
        if (q0Var != null) {
            kotlin.jvm.internal.k.c(q0Var);
            q0Var.d(true);
        }
        f7.a aVar = this.A0;
        if (aVar != null) {
            kotlin.jvm.internal.k.c(aVar);
            aVar.d(true);
        }
        ((LinearLayout) X9(R.id.mLlTab)).setLayoutParams(new FrameLayout.LayoutParams(AutoSizeUtils.dp2px(G6(), 253.0f), -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = AutoSizeUtils.dp2px(G6(), 253.0f);
        ((FrameLayout) X9(R.id.mFlChildContent)).setLayoutParams(layoutParams);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void selectChannelTab(SelectAllChannelTabEvent selectAllChannelTabEvent) {
        kotlin.jvm.internal.k.f(selectAllChannelTabEvent, "event");
        if (kotlin.jvm.internal.k.a(this.O0, "VoiceLive")) {
            int i2 = this.L0;
            int i3 = Y0;
            if (i2 == i3) {
                return;
            }
            if (B7()) {
                int i4 = R.id.mLvTab;
                ((MemoryListView) X9(i4)).setForceSelectWhenGetFocus(i3, 66);
                ((MemoryListView) X9(i4)).requestFocus();
                return;
            }
            this.L0 = i3;
            Ia();
            if (this.B0.size() > 0) {
                g7.f fVar = g7.f.a;
                this.M0 = fVar.o();
                k0 k0Var = this.F0;
                if (k0Var != null) {
                    String string = a7().getString(R.string.live_tab_channel);
                    kotlin.jvm.internal.k.e(string, "resources.getString(R.string.live_tab_channel)");
                    k0Var.Ta(string);
                }
                lb(fVar.o());
            }
        }
    }

    public void t3() {
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.C();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void updateRestrictStateEvent(UpdateRestrictStateEvent updateRestrictStateEvent) {
        kotlin.jvm.internal.k.f(updateRestrictStateEvent, "event");
        boolean z = false;
        this.P0 = false;
        UserInfo userInfoX = eb.e0.a.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getRestrictedStatus() : null, "1")) {
            k2.a aVar = k2.a.a;
            if (aVar.a().H() || aVar.a().r()) {
                g7.f fVar = g7.f.a;
                if (fVar.m() != null) {
                    if (this.B0.size() > 1) {
                        ArrayList<ChildColumn> arrayList = this.B0;
                        ChildColumn childColumnM = fVar.m();
                        kotlin.jvm.internal.k.c(childColumnM);
                        arrayList.add(2, childColumnM);
                    } else {
                        ArrayList<ChildColumn> arrayList2 = this.B0;
                        ChildColumn childColumnM2 = fVar.m();
                        kotlin.jvm.internal.k.c(childColumnM2);
                        arrayList2.add(childColumnM2);
                    }
                    f7.a aVar2 = this.A0;
                    if (aVar2 != null) {
                        aVar2.b(this.B0);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        int size = this.B0.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            ChildColumn childColumnM3 = g7.f.a.m();
            if (childColumnM3 != null && this.B0.get(i2).getId() == childColumnM3.getId()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            this.B0.remove(i2);
        }
        f7.a aVar3 = this.A0;
        if (aVar3 != null) {
            aVar3.b(this.B0);
        }
        ChildColumn childColumnM4 = g7.f.a.m();
        if (childColumnM4 != null && this.M0 == childColumnM4.getId()) {
            z = true;
        }
        if (z) {
            if (this.L0 != -1) {
                this.L0 = V0;
            }
            k0 k0Var = this.F0;
            if (k0Var != null) {
                k0Var.Pa();
            }
            k0 k0Var2 = this.F0;
            if (k0Var2 != null) {
                k0Var2.Va();
            }
            Fragment fragmentT6 = T6();
            kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
            ((s1) fragmentT6).za();
        }
    }

    public boolean v9() {
        return this.S0;
    }

    public void x0() {
        s7.k kVar = this.C0;
        if (kVar != null) {
            kVar.D();
        }
    }

    public int y9() {
        return R.layout.frag_live_content;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ia() {
        boolean z;
        boolean z2;
        boolean z3;
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        int i2 = this.L0;
        boolean z4 = true;
        if (i2 == V0) {
            z1 z1Var = this.E0;
            if (z1Var != null && z1Var.q7()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                z1 z1Var2 = this.E0;
                kotlin.jvm.internal.k.c(z1Var2);
                xVarM.n(z1Var2);
            }
            k0 k0Var = this.F0;
            if (k0Var == null || !k0Var.q7()) {
                z4 = false;
            }
            if (z4) {
                k0 k0Var2 = this.F0;
                kotlin.jvm.internal.k.c(k0Var2);
                xVarM.n(k0Var2);
            }
        } else if (i2 == W0) {
            x2 x2Var = this.D0;
            if (x2Var != null && x2Var.q7()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                x2 x2Var2 = this.D0;
                kotlin.jvm.internal.k.c(x2Var2);
                xVarM.n(x2Var2);
            }
            k0 k0Var3 = this.F0;
            if (k0Var3 == null || !k0Var3.q7()) {
                z4 = false;
            }
            if (z4) {
                k0 k0Var4 = this.F0;
                kotlin.jvm.internal.k.c(k0Var4);
                xVarM.n(k0Var4);
            }
        } else {
            x2 x2Var3 = this.D0;
            if (x2Var3 != null && x2Var3.q7()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                x2 x2Var4 = this.D0;
                kotlin.jvm.internal.k.c(x2Var4);
                xVarM.n(x2Var4);
            }
            z1 z1Var3 = this.E0;
            if (z1Var3 == null || !z1Var3.q7()) {
                z4 = false;
            }
            if (z4) {
                z1 z1Var4 = this.E0;
                kotlin.jvm.internal.k.c(z1Var4);
                xVarM.n(z1Var4);
            }
        }
        xVarM.h();
    }

    private final void Ka() {
        boolean z;
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        z1 z1Var = this.E0;
        boolean z2 = true;
        if (z1Var != null && z1Var.q7()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z1 z1Var2 = this.E0;
            kotlin.jvm.internal.k.c(z1Var2);
            xVarM.n(z1Var2);
        }
        x2 x2Var = this.D0;
        if (x2Var == null || !x2Var.q7()) {
            z2 = false;
        }
        if (z2) {
            x2 x2Var2 = this.D0;
            kotlin.jvm.internal.k.c(x2Var2);
            xVarM.n(x2Var2);
        }
        xVarM.h();
    }

    private final boolean cb() {
        if (System.currentTimeMillis() - this.N0 < 400) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pb(int i2) {
        boolean z;
        androidx.fragment.app.x xVarM = F6().m();
        kotlin.jvm.internal.k.e(xVarM, "childFragmentManager.beginTransaction()");
        if (i2 == V0) {
            if (this.D0 == null) {
                x2 x2Var = new x2();
                this.D0 = x2Var;
                x2Var.aa(new n());
            }
            x2 x2Var2 = this.D0;
            kotlin.jvm.internal.k.c(x2Var2);
            if (x2Var2.q7()) {
                x2 x2Var3 = this.D0;
                kotlin.jvm.internal.k.c(x2Var3);
                xVarM.u(x2Var3).h();
                return;
            } else {
                int i3 = R.id.mFlChildContent;
                x2 x2Var4 = this.D0;
                kotlin.jvm.internal.k.c(x2Var4);
                xVarM.b(i3, x2Var4, "liveSearchFrag").h();
                return;
            }
        }
        if (i2 == W0) {
            if (this.E0 == null) {
                this.E0 = new z1();
            }
            z1 z1Var = this.E0;
            kotlin.jvm.internal.k.c(z1Var);
            if (z1Var.q7()) {
                z1 z1Var2 = this.E0;
                kotlin.jvm.internal.k.c(z1Var2);
                xVarM.u(z1Var2).h();
                return;
            } else {
                int i4 = R.id.mFlChildContent;
                z1 z1Var3 = this.E0;
                kotlin.jvm.internal.k.c(z1Var3);
                xVarM.b(i4, z1Var3, "liveReserveFrag").h();
                return;
            }
        }
        boolean z2 = false;
        if (i2 == X0 || i2 == Y0) {
            z = true;
        } else {
            z = false;
        }
        if (z || i2 == Z0) {
            z2 = true;
        }
        if (z2) {
            if (this.F0 == null) {
                k0 k0Var = new k0();
                this.F0 = k0Var;
                k0Var.Na(new c1(this));
                k0 k0Var2 = this.F0;
                if (k0Var2 != null) {
                    k0Var2.Oa(new o());
                }
            }
            k0 k0Var3 = this.F0;
            kotlin.jvm.internal.k.c(k0Var3);
            if (k0Var3.q7()) {
                k0 k0Var4 = this.F0;
                kotlin.jvm.internal.k.c(k0Var4);
                xVarM.u(k0Var4).h();
            } else if (F6().h0("liveChannelFrag") == null) {
                int i5 = R.id.mFlChildContent;
                k0 k0Var5 = this.F0;
                kotlin.jvm.internal.k.c(k0Var5);
                xVarM.b(i5, k0Var5, "liveChannelFrag").h();
            }
        }
    }

    @Override // s7.k.a
    public void G4() {
        fb();
        k0 k0Var = this.F0;
        if (k0Var != null) {
            k0Var.Qa();
        }
        ((j7.c) u9()).j0();
    }

    @Override // s7.k.a
    public String H0() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        String strH0 = ((s1) fragmentT6).H0();
        if (strH0 == null) {
            return "";
        }
        return strH0;
    }

    public void T7(boolean z) {
        super.T7(z);
        if (z) {
            k0 k0Var = this.F0;
            if (k0Var != null) {
                k0Var.wa();
            }
            eb();
        }
    }

    @Override // s7.k.a
    public boolean a4() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        return ((s1) fragmentT6).a4();
    }

    public final void bb() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        ((s1) fragmentT6).Na();
    }

    public final void eb() {
        fb();
        ((j7.c) u9()).j0();
    }

    public void l9() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveFrag");
        this.O0 = ((s1) fragmentT6).ua();
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        this.z0 = new f7.q0(contextG6, new b());
        ((MemoryListView) X9(R.id.mLvTab)).setAdapter((ListAdapter) this.z0);
        f7.q0 q0Var = this.z0;
        kotlin.jvm.internal.k.c(q0Var);
        q0Var.notifyDataSetChanged();
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        this.A0 = new f7.a(contextG7);
        ((MemoryListView) X9(R.id.mLvCategory)).setAdapter((ListAdapter) this.A0);
        f7.a aVar = this.A0;
        kotlin.jvm.internal.k.c(aVar);
        aVar.notifyDataSetChanged();
        La();
    }

    public final void ma() {
        sb();
        ((FrameLayout) X9(R.id.mAflRightArrow)).setVisibility(8);
        this.L0 = -1;
        int i2 = R.id.mLvTab;
        int selectedItemPosition = ((MemoryListView) X9(i2)).getSelectedItemPosition();
        int i3 = X0;
        if (selectedItemPosition == i3) {
            ((MemoryListView) X9(i2)).setSelection(-1);
            ((MemoryListView) X9(i2)).setForceSelectWhenGetFocus(i3, 66);
        } else {
            ((MemoryListView) X9(i2)).setSelection(i3);
        }
        ((MemoryListView) X9(i2)).requestFocus();
    }

    public final void na() {
        sb();
        ((FrameLayout) X9(R.id.mAflRightArrow)).setVisibility(8);
        this.L0 = -1;
        int i2 = R.id.mLvTab;
        int selectedItemPosition = ((MemoryListView) X9(i2)).getSelectedItemPosition();
        int i3 = Y0;
        if (selectedItemPosition == i3) {
            ((MemoryListView) X9(i2)).setSelection(-1);
            ((MemoryListView) X9(i2)).setForceSelectWhenGetFocus(i3, 66);
        } else {
            ((MemoryListView) X9(i2)).setSelection(i3);
        }
        ((MemoryListView) X9(i2)).requestFocus();
    }

    public final void oa() {
        sb();
        ((FrameLayout) X9(R.id.mAflRightArrow)).setVisibility(8);
        this.L0 = -1;
        int i2 = R.id.mLvTab;
        int selectedItemPosition = ((MemoryListView) X9(i2)).getSelectedItemPosition();
        int i3 = V0;
        if (selectedItemPosition == i3) {
            ((MemoryListView) X9(i2)).setSelection(-1);
            ((MemoryListView) X9(i2)).setForceSelectWhenGetFocus(i3, 66);
        } else {
            ((MemoryListView) X9(i2)).setSelection(i3);
        }
        ((MemoryListView) X9(i2)).requestFocus();
    }

    public final void pa() {
        sb();
        ((FrameLayout) X9(R.id.mAflRightArrow)).setVisibility(8);
        if (this.L0 == Z0) {
            ((MemoryListView) X9(R.id.mLvCategory)).requestFocus();
            f7.q0 q0Var = this.z0;
            kotlin.jvm.internal.k.c(q0Var);
            q0Var.setSecondPosition(-1);
            return;
        }
        ((MemoryListView) X9(R.id.mLvTab)).requestFocus();
    }

    public final void ta(Channel channel) {
        fb();
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        s7.k kVar = new s7.k(contextG6);
        this.C0 = kVar;
        kVar.setParentType(this.O0);
        s7.k kVar2 = this.C0;
        if (kVar2 != null) {
            kVar2.setId(R.id.live_epg_panel);
        }
        s7.k kVar3 = this.C0;
        if (kVar3 != null) {
            kVar3.setOnLiveEpgListener(this);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = AutoSizeUtils.dp2px(G6(), 533.0f);
        ((MonitorKeyView) X9(R.id.mArlContentRoot)).addView(this.C0, layoutParams);
        ((j7.c) u9()).N0(channel, this.C0);
        int i2 = this.M0;
        if (i2 == -1) {
            g7.v.a.n0(g7.f.a.o());
        } else {
            g7.v.a.n0(i2);
        }
    }
}
