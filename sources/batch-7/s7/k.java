package s7;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.live.R;
import com.live.bean.EpgDate;
import com.module.event.HideContentFragmentEvent;
import com.module.view.AutoFocusedTextView;
import com.swlauthnew.view.ScrollTextView;
import com.widget.custom.MemoryListView;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import g7.v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k extends LinearLayout implements View.OnKeyListener, s {
    private String a;
    private final long b;
    private f7.d c;
    private f7.e d;
    private a e;
    private Boolean f;
    private int g;
    private String h;
    public Map<Integer, View> i;

    public interface a {
        void G4();

        String H0();

        void V(ArrayList<EpgDate> arrayList, int i, boolean z);

        void Y3(EpgDate epgDate);

        boolean a4();

        void g6(EpgDate epgDate, EpgProgram epgProgram);

        void i0(EpgProgram epgProgram);
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            return Boolean.valueOf(((MemoryListView) k.this.e(R.id.mMlvEpg)).hasFocus());
        }
    }

    public static final class c implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            k.this.g = 0;
            if ((!((MemoryListView) k.this.e(R.id.mMlvEpg)).hasFocus() && !((TextView) k.this.e(R.id.mTvLoading)).hasFocus()) || k.this.f == null) {
                k.this.p(i);
                return;
            }
            k kVar = k.this;
            Boolean bool = kVar.f;
            kotlin.jvm.internal.k.c(bool);
            kVar.w(i, bool.booleanValue());
        }
    }

    public static final class d implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        d() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            v.a.k0(false);
            f7.e eVar = k.this.d;
            if (eVar != null) {
                eVar.h(i);
            }
            k.this.E();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        this(context, null);
        kotlin.jvm.internal.k.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(int i) {
        String strH0;
        if (i == 0) {
            ((ImageView) e(R.id.mIvUp)).setVisibility(4);
        } else {
            ((ImageView) e(R.id.mIvUp)).setVisibility(0);
        }
        f7.d dVar = this.c;
        kotlin.jvm.internal.k.c(dVar);
        if (i == dVar.getCount() - 1) {
            ((ImageView) e(R.id.mIvDown)).setVisibility(4);
        } else {
            ((ImageView) e(R.id.mIvDown)).setVisibility(0);
        }
        int i2 = R.id.mTvLoading;
        ((TextView) e(i2)).setText(R.string.loading);
        ((TextView) e(i2)).setVisibility(0);
        f7.e eVar = this.d;
        if (eVar != null) {
            a aVar = this.e;
            boolean zA4 = aVar != null ? aVar.a4() : false;
            a aVar2 = this.e;
            if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                strH0 = "";
            }
            g7.f fVar = g7.f.a;
            String strI = v.a.I();
            a aVar3 = this.e;
            eVar.g(zA4, strH0, null, fVar.E(strI, aVar3 != null ? aVar3.a4() : false));
        }
        a aVar4 = this.e;
        if (aVar4 != null) {
            f7.d dVar2 = this.c;
            aVar4.Y3(dVar2 != null ? dVar2.c(i) : null);
        }
    }

    public void B(boolean z) {
        String strH0;
        this.f = null;
        if (ab.a.a.f() <= this.b) {
            ((TextView) e(R.id.mTvLoading)).setText(R.string.no_data);
        } else {
            ((TextView) e(R.id.mTvLoading)).setText(R.string.no_data_because_timezone);
        }
        ((TextView) e(R.id.mTvLoading)).setVisibility(0);
        f7.e eVar = this.d;
        if (eVar != null) {
            a aVar = this.e;
            boolean zA4 = aVar != null ? aVar.a4() : false;
            a aVar2 = this.e;
            if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                strH0 = "";
            }
            g7.f fVar = g7.f.a;
            String strI = v.a.I();
            a aVar3 = this.e;
            eVar.g(zA4, strH0, null, fVar.E(strI, aVar3 != null ? aVar3.a4() : false));
        }
        f7.d dVar = this.c;
        if (dVar != null) {
            dVar.e(-1);
        }
        ((MemoryListView) e(R.id.mMlvDate)).requestFocus();
    }

    public View e(int i) {
        Map<Integer, View> map = this.i;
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        boolean z = false;
        if (!(keyEvent != null && keyEvent.getAction() == 0)) {
            return false;
        }
        if (view != null && view.getId() == R.id.mMlvDate) {
            switch (i) {
                case 19:
                    f7.d dVar = this.c;
                    if ((dVar != null && dVar.getCount() == 0) || ((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition() == 0) {
                        return true;
                    }
                    break;
                case 20:
                    f7.d dVar2 = this.c;
                    if (!(dVar2 != null && dVar2.getCount() == 0)) {
                        int selectedItemPosition = ((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition();
                        f7.d dVar3 = this.c;
                        kotlin.jvm.internal.k.c(dVar3);
                        if (selectedItemPosition == dVar3.getCount() - 1) {
                        }
                    }
                    return true;
                case 21:
                    a aVar = this.e;
                    if (aVar != null) {
                        aVar.G4();
                    }
                    return true;
                case 22:
                    f7.e eVar = this.d;
                    if (eVar != null && eVar.getCount() == 0) {
                        z = true;
                    }
                    if (!z) {
                        f7.d dVar4 = this.c;
                        if (dVar4 != null) {
                            dVar4.e(((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition());
                        }
                        q();
                    }
                    return true;
            }
        } else {
            if (view != null && view.getId() == R.id.mMlvEpg) {
                switch (i) {
                    case 19:
                        f7.e eVar2 = this.d;
                        if (!(eVar2 != null && eVar2.getCount() == 0) && ((MemoryListView) e(R.id.mMlvEpg)).getSelectedItemPosition() == 0) {
                            if (((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition() == 0) {
                                return true;
                            }
                            r(true, true);
                            return true;
                        }
                        break;
                    case 20:
                        f7.e eVar3 = this.d;
                        if (!(eVar3 != null && eVar3.getCount() == 0)) {
                            int selectedItemPosition2 = ((MemoryListView) e(R.id.mMlvEpg)).getSelectedItemPosition();
                            f7.e eVar4 = this.d;
                            kotlin.jvm.internal.k.c(eVar4);
                            if (selectedItemPosition2 == eVar4.getCount() - 1) {
                                int i2 = R.id.mMlvDate;
                                if (((MemoryListView) e(i2)).getSelectedItemPosition() == ((MemoryListView) e(i2)).getCount() - 1) {
                                    return true;
                                }
                                r(false, true);
                                return true;
                            }
                        }
                        break;
                    case 21:
                        f7.d dVar5 = this.c;
                        if (dVar5 != null) {
                            dVar5.e(-1);
                        }
                        ((MemoryListView) e(R.id.mMlvDate)).requestFocus();
                        f7.e eVar5 = this.d;
                        if (eVar5 != null) {
                            eVar5.h(-1);
                        }
                        return true;
                    case 22:
                        return true;
                }
            }
        }
        return false;
    }

    public void x(boolean z) {
        r(z, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.k.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(k kVar) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        f7.e eVar = kVar.d;
        boolean z = false;
        if (eVar != null && eVar.getCount() == 0) {
            z = true;
        }
        if (z) {
            return;
        }
        kVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        f7.e eVar = this.d;
        EpgProgram epgProgramC = eVar != null ? eVar.c(((MemoryListView) e(R.id.mMlvEpg)).getSelectedItemPosition()) : null;
        if (epgProgramC == null || TextUtils.isEmpty(epgProgramC.getRemark()) || !((MemoryListView) e(R.id.mMlvEpg)).hasFocus()) {
            ((LinearLayout) e(R.id.llEpgDes)).setVisibility(8);
            return;
        }
        ((LinearLayout) e(R.id.llEpgDes)).setVisibility(0);
        ((TextView) e(R.id.tvEpgTitle)).setText(epgProgramC.getProgramName());
        ((TextView) e(R.id.tvEpgDate)).setText(epgProgramC.getStart() + '-' + epgProgramC.getStop());
        ((ScrollTextView) e(R.id.tvEpgDes)).setText(epgProgramC.getRemark());
    }

    private final void l(int i) {
        f7.e eVar = this.d;
        EpgProgram epgProgramC = eVar != null ? eVar.c(i) : null;
        if (epgProgramC == null) {
            return;
        }
        f7.e eVar2 = this.d;
        if (eVar2 != null ? eVar2.e(epgProgramC, v.a.V(epgProgramC)) : false) {
            re.c.d().m(new HideContentFragmentEvent());
            return;
        }
        int iV = v.a.V(epgProgramC);
        if (iV == 0) {
            n(epgProgramC, i);
        } else if (iV != 1) {
            o(epgProgramC);
        } else {
            m(epgProgramC);
        }
    }

    private final void m(EpgProgram epgProgram) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.i0(epgProgram);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 */
    private final void n(EpgProgram epgProgram, int i) {
        f7.d dVar = this.c;
        EpgDate epgDateC = dVar != null ? dVar.c(this.g) : null;
        if (wa.b.c(epgDateC != null ? epgDateC.getYearInfo() : null)) {
            return;
        }
        if (wa.b.c(epgProgram.getContentId())) {
            Toast toastMakeText = Toast.makeText(getContext(), getResources().getString(R.string.no_back_play_data), 0);
            u2.a.a(toastMakeText);
            if (getContext() instanceof Activity) {
                Context context = getContext();
                kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    toastMakeText.show();
                }
            } else {
                toastMakeText.show();
            }
        }
        v vVar = v.a;
        vVar.o0(((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition());
        vVar.q0(vVar.H());
        re.c.d().m(new HideContentFragmentEvent());
        f7.e eVar = this.d;
        vVar.r(eVar != null ? eVar.d() : null, i, this.h);
    }

    private final void o(EpgProgram epgProgram) {
        a aVar;
        int selectedItemPosition = ((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition();
        if (selectedItemPosition >= 0) {
            f7.d dVar = this.c;
            if (selectedItemPosition >= (dVar != null ? dVar.getCount() : 0)) {
                return;
            }
            f7.d dVar2 = this.c;
            EpgDate epgDateC = dVar2 != null ? dVar2.c(selectedItemPosition) : null;
            if (wa.b.c(epgDateC != null ? epgDateC.getYearInfo() : null) || (aVar = this.e) == null) {
                return;
            }
            kotlin.jvm.internal.k.c(epgDateC);
            aVar.g6(epgDateC, epgProgram);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030 */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 */
    private final void q() {
        f7.e eVar;
        int iB;
        boolean z;
        int i = R.id.mMlvEpg;
        ((MemoryListView) e(i)).requestFocus();
        a aVar = this.e;
        int i2 = 0;
        boolean zA4 = aVar != null ? aVar.a4() : false;
        if (!zA4) {
            f7.d dVar = this.c;
            if (dVar != null) {
                z = dVar.a(((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition());
            }
            if (z) {
                f7.e eVar2 = this.d;
                iB = eVar2 != null ? eVar2.a() : -1;
                if (iB != -1) {
                    i2 = iB;
                }
            } else if (zA4) {
                iB = eVar.b();
                i2 = iB;
            }
        } else if (zA4 && (eVar = this.d) != null) {
            iB = eVar.b();
            i2 = iB;
        }
        ((MemoryListView) e(i)).setSelectionTriggerItemSelect(i2);
        f7.e eVar3 = this.d;
        if (eVar3 != null) {
            eVar3.h(i2);
        }
    }

    private final void s() {
        String strA;
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) e(R.id.mTvChannel);
        Channel channelH = v.a.H();
        if (channelH == null || (strA = q7.a.a(channelH)) == null) {
            strA = "";
        }
        autoFocusedTextView.setText(strA);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        int i = R.id.mMlvDate;
        MemoryListView memoryListView = (MemoryListView) e(i);
        kotlin.jvm.internal.k.e(memoryListView, "mMlvDate");
        this.c = new f7.d(context, memoryListView);
        ((MemoryListView) e(i)).setAdapter((ListAdapter) this.c);
        Context context2 = getContext();
        kotlin.jvm.internal.k.e(context2, "context");
        f7.e eVar = new f7.e(context2);
        this.d = eVar;
        eVar.f(new b());
        ((MemoryListView) e(R.id.mMlvEpg)).setAdapter((ListAdapter) this.d);
    }

    private final void t() {
        int i = R.id.mMlvDate;
        ((MemoryListView) e(i)).setOnKeyListener(this);
        int i2 = R.id.mMlvEpg;
        ((MemoryListView) e(i2)).setOnKeyListener(this);
        ((MemoryListView) e(i)).setOnItemSelectedListener(new c());
        ((MemoryListView) e(i2)).setOnItemSelectedListener(new d());
        ((MemoryListView) e(i2)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: s7.h
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
                k.u(this.a, adapterView, view, i3, j);
            }
        });
        ((MemoryListView) e(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s7.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                k.v(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(k kVar, AdapterView adapterView, View view, int i, long j) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        kVar.l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(k kVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        kVar.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i, boolean z) {
        a aVar = this.e;
        if (aVar != null) {
            f7.d dVar = this.c;
            kotlin.jvm.internal.k.c(dVar);
            aVar.V(dVar.b(), i, z);
        }
    }

    public void C() {
        String strH0;
        if (ab.a.a.f() <= this.b) {
            ((TextView) e(R.id.mTvLoading)).setText(R.string.no_data);
        } else {
            ((TextView) e(R.id.mTvLoading)).setText(R.string.no_data_because_timezone);
        }
        ((TextView) e(R.id.mTvLoading)).setVisibility(0);
        f7.e eVar = this.d;
        if (eVar != null) {
            a aVar = this.e;
            boolean zA4 = aVar != null ? aVar.a4() : false;
            a aVar2 = this.e;
            if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                strH0 = "";
            }
            g7.f fVar = g7.f.a;
            String strI = v.a.I();
            a aVar3 = this.e;
            eVar.g(zA4, strH0, null, fVar.E(strI, aVar3 != null ? aVar3.a4() : false));
        }
    }

    public final void D() {
        f7.e eVar = this.d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // s7.s
    public void a(ArrayList<EpgDate> arrayList, int i) {
        kotlin.jvm.internal.k.f(arrayList, "dates");
        v vVar = v.a;
        if (vVar.G()) {
            String strI = vVar.I();
            Channel channelP = vVar.P();
            if (kotlin.jvm.internal.k.a(strI, channelP != null ? channelP.getChannelCode() : null) && vVar.K() != -1) {
                i = vVar.K();
            }
        }
        f7.d dVar = this.c;
        if (dVar != null) {
            dVar.d(arrayList);
        }
        int i2 = R.id.mMlvDate;
        ((MemoryListView) e(i2)).requestFocus();
        if (i >= 3) {
            ((MemoryListView) e(i2)).setSelectionFromTop(i, AutoSizeUtils.dp2px(getContext(), 260.0f));
        } else {
            ((MemoryListView) e(i2)).setSelectionTriggerItemSelect(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.k.f(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public final void setOnLiveEpgListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.e = aVar;
    }

    public final void setParentType(String str) {
        kotlin.jvm.internal.k.f(str, "parentType");
        this.h = str;
    }

    public void y(ArrayList<EpgProgram> arrayList) {
        String strH0;
        kotlin.jvm.internal.k.f(arrayList, "epgPrograms");
        ((TextView) e(R.id.mTvLoading)).setVisibility(8);
        f7.e eVar = this.d;
        boolean z = false;
        if (eVar != null) {
            a aVar = this.e;
            boolean zA4 = aVar != null ? aVar.a4() : false;
            a aVar2 = this.e;
            if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                strH0 = "";
            }
            g7.f fVar = g7.f.a;
            String strI = v.a.I();
            a aVar3 = this.e;
            eVar.g(zA4, strH0, arrayList, fVar.E(strI, aVar3 != null ? aVar3.a4() : false));
        }
        v vVar = v.a;
        if (vVar.G()) {
            String strI2 = vVar.I();
            Channel channelP = vVar.P();
            if (!kotlin.jvm.internal.k.a(strI2, channelP != null ? channelP.getChannelCode() : null) || vVar.K() == -1) {
                return;
            }
            f7.e eVar2 = this.d;
            if (eVar2 != null && eVar2.getCount() == 0) {
                z = true;
            }
            if (z) {
                return;
            }
            ((MemoryListView) e(R.id.mMlvDate)).setSelection(vVar.K());
            f7.d dVar = this.c;
            if (dVar != null) {
                dVar.e(vVar.K());
            }
            q();
        }
    }

    public void z(ArrayList<EpgProgram> arrayList, int i) {
        String strH0;
        kotlin.jvm.internal.k.f(arrayList, "epgPrograms");
        this.f = null;
        ((TextView) e(R.id.mTvLoading)).setVisibility(8);
        f7.e eVar = this.d;
        if (eVar != null) {
            a aVar = this.e;
            boolean zA4 = aVar != null ? aVar.a4() : false;
            a aVar2 = this.e;
            if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                strH0 = "";
            }
            g7.f fVar = g7.f.a;
            String strI = v.a.I();
            a aVar3 = this.e;
            eVar.g(zA4, strH0, arrayList, fVar.E(strI, aVar3 != null ? aVar3.a4() : false));
        }
        ((MemoryListView) e(R.id.mMlvEpg)).postDelayed(new Runnable() { // from class: s7.j
            @Override // java.lang.Runnable
            public final void run() {
                k.A(this.a);
            }
        }, 200L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.k.f(context, "context");
        this.i = new LinkedHashMap();
        this.a = k.class.getSimpleName();
        this.b = 604800000L;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.layout_live_epg, (ViewGroup) this, true);
        t();
        s();
    }

    private final void r(boolean z, boolean z2) {
        int selectedItemPosition;
        boolean zA4;
        String strH0;
        this.f = Boolean.valueOf(z);
        if (z2) {
            int i = R.id.mTvLoading;
            ((TextView) e(i)).setText(R.string.loading);
            boolean zA5 = false;
            ((TextView) e(i)).setVisibility(0);
            ((TextView) e(i)).requestFocus();
            f7.e eVar = this.d;
            if (eVar != null) {
                a aVar = this.e;
                if (aVar != null) {
                    zA4 = aVar.a4();
                } else {
                    zA4 = false;
                }
                a aVar2 = this.e;
                if (aVar2 == null || (strH0 = aVar2.H0()) == null) {
                    strH0 = "";
                }
                g7.f fVar = g7.f.a;
                String strI = v.a.I();
                a aVar3 = this.e;
                if (aVar3 != null) {
                    zA5 = aVar3.a4();
                }
                eVar.g(zA4, strH0, null, fVar.E(strI, zA5));
            }
        }
        if (z) {
            selectedItemPosition = ((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition() - 1;
        } else {
            selectedItemPosition = ((MemoryListView) e(R.id.mMlvDate)).getSelectedItemPosition() + 1;
        }
        if (selectedItemPosition >= 0) {
            int i2 = R.id.mMlvDate;
            if (selectedItemPosition < ((MemoryListView) e(i2)).getCount() - 1) {
                f7.d dVar = this.c;
                if (dVar != null) {
                    dVar.e(-1);
                }
                ((MemoryListView) e(i2)).setSelectionTriggerItemSelect(selectedItemPosition);
                f7.d dVar2 = this.c;
                if (dVar2 != null) {
                    dVar2.e(selectedItemPosition);
                    return;
                }
                return;
            }
        }
        B(z);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }
}
