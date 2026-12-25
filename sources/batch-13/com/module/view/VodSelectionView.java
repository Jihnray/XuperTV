package com.module.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import c9.s;
import c9.u;
import com.module.R;
import com.open.leanback.widget.HorizontalGridView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.SimpleProgramList;
import ee.p;
import ee.q;
import ia.m1;
import ia.n1;
import ia.o1;
import ia.p1;
import ia.q1;
import ia.r1;
import ia.s1;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodSelectionView extends AutoLinearLayout {
    public static final a u = new a(null);
    private final int a;
    private HorizontalGridView b;
    private HorizontalGridView c;
    private final int d;
    private ArrayList<SimpleProgramList> e;
    private SparseArray<List<SimpleProgramList>> f;
    private ArrayList<String> g;
    private s h;
    private u i;
    private p<? super Integer, ? super SimpleProgramList, Boolean> j;
    private TextView k;
    private PopupWindow l;
    private View m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private b r;
    private final i s;
    public Map<Integer, View> t = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public interface b {
        boolean a();
    }

    static final class c extends l implements q<View, Integer, SimpleProgramList, t> {
        c() {
            super(3);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
            b((View) obj, ((Number) obj2).intValue(), (SimpleProgramList) obj3);
            return t.a;
        }

        public final void b(View view, int i, SimpleProgramList simpleProgramList) {
            PopupWindow popupWindow;
            k.f(view, "view");
            k.f(simpleProgramList, "simpleProgramList");
            int i2 = VodSelectionView.this.d;
            HorizontalGridView horizontalGridView = VodSelectionView.this.c;
            int selectedPosition = i + (i2 * (horizontalGridView != null ? horizontalGridView.getSelectedPosition() : 0));
            p pVar = VodSelectionView.this.j;
            if ((pVar != null ? ((Boolean) pVar.invoke(Integer.valueOf(selectedPosition), simpleProgramList)).booleanValue() : false) && (popupWindow = VodSelectionView.this.l) != null) {
                popupWindow.dismiss();
            }
            if (VodSelectionView.this.n) {
                VodSelectionView.this.q = selectedPosition;
            }
            if (!VodSelectionView.this.n || VodSelectionView.this.p == VodSelectionView.this.o) {
                return;
            }
            Iterator it = ((List) VodSelectionView.this.f.get(VodSelectionView.this.p)).iterator();
            while (it.hasNext()) {
                ((SimpleProgramList) it.next()).setSelected(false);
            }
            VodSelectionView vodSelectionView = VodSelectionView.this;
            vodSelectionView.p = vodSelectionView.o;
        }
    }

    static final class d extends l implements ee.l<Integer, Observable<SparseArray<List<? extends SimpleProgramList>>>> {
        final /* synthetic */ int e;
        final /* synthetic */ ArrayList<SimpleProgramList> f;
        final /* synthetic */ VodSelectionView g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, ArrayList<SimpleProgramList> arrayList, VodSelectionView vodSelectionView) {
            super(1);
            this.e = i;
            this.f = arrayList;
            this.g = vodSelectionView;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Observable<SparseArray<List<SimpleProgramList>>> invoke(Integer num) {
            k.f(num, "index");
            ArrayList arrayList = new ArrayList(this.f.subList(num.intValue() * this.g.d, num.intValue() == this.e - 1 ? this.f.size() : (num.intValue() + 1) * this.g.d));
            this.g.f.put(num.intValue(), arrayList);
            ArrayList arrayList2 = this.g.g;
            StringBuilder sb = new StringBuilder();
            sb.append(((SimpleProgramList) arrayList.get(0)).getSeriesNumber());
            sb.append('-');
            sb.append(((SimpleProgramList) arrayList.get(arrayList.size() - 1)).getSeriesNumber());
            arrayList2.add(sb.toString());
            return Observable.fromArray(new SparseArray[]{this.g.f});
        }
    }

    static final class e extends l implements ee.l<Observable<SparseArray<List<? extends SimpleProgramList>>>, t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public final void b(Observable<SparseArray<List<SimpleProgramList>>> observable) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Observable) obj);
            return t.a;
        }
    }

    static final class f extends l implements ee.l<Throwable, t> {
        public static final f e = new f();

        f() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x023d */
    /* JADX WARN: Code duplicated, block: B:214:0x031e */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar;
        HorizontalGridView horizontalGridView;
        HorizontalGridView horizontalGridView2;
        PopupWindow popupWindow;
        View focusedChild;
        TextView textView;
        b bVar2;
        TextView textView2;
        int i = 0;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            switch (keyEvent.getKeyCode()) {
                case 19:
                    HorizontalGridView horizontalGridView3 = this.b;
                    if ((horizontalGridView3 != null ? horizontalGridView3.getFocusedChild() : null) != null) {
                        HorizontalGridView horizontalGridView4 = this.b;
                        Integer numValueOf = horizontalGridView4 != null ? Integer.valueOf(horizontalGridView4.getChildCount()) : null;
                        k.c(numValueOf);
                        if (numValueOf.intValue() <= 2) {
                            b bVar3 = this.r;
                            if (bVar3 != null && bVar3.a()) {
                                i = 1;
                            }
                            if (i == 0 && (horizontalGridView2 = this.c) != null) {
                                horizontalGridView2.requestFocus(33);
                            }
                        } else {
                            HorizontalGridView horizontalGridView5 = this.b;
                            View focusedChild2 = horizontalGridView5 != null ? horizontalGridView5.getFocusedChild() : null;
                            HorizontalGridView horizontalGridView6 = this.b;
                            if (k.a(focusedChild2, horizontalGridView6 != null ? horizontalGridView6.getChildAt(0) : null)) {
                                bVar = this.r;
                                if (bVar != null && bVar.a()) {
                                    i = 1;
                                }
                                if (i == 0 && (horizontalGridView = this.c) != null) {
                                    horizontalGridView.requestFocus(33);
                                }
                            } else {
                                HorizontalGridView horizontalGridView7 = this.b;
                                View focusedChild3 = horizontalGridView7 != null ? horizontalGridView7.getFocusedChild() : null;
                                HorizontalGridView horizontalGridView8 = this.b;
                                if (k.a(focusedChild3, horizontalGridView8 != null ? horizontalGridView8.getChildAt(1) : null)) {
                                    bVar = this.r;
                                    if (bVar != null) {
                                        i = 1;
                                    }
                                    if (i == 0) {
                                        horizontalGridView.requestFocus(33);
                                    }
                                } else {
                                    HorizontalGridView horizontalGridView9 = this.c;
                                    if (horizontalGridView9 != null) {
                                        horizontalGridView9.requestFocus(33);
                                    }
                                }
                            }
                        }
                        PopupWindow popupWindow2 = this.l;
                        if (popupWindow2 != null) {
                            popupWindow2.dismiss();
                        }
                        i = 1;
                    }
                    break;
                case 20:
                    HorizontalGridView horizontalGridView10 = this.c;
                    if ((horizontalGridView10 != null ? horizontalGridView10.getFocusedChild() : null) != null) {
                        HorizontalGridView horizontalGridView11 = this.b;
                        if (horizontalGridView11 != null) {
                            horizontalGridView11.requestFocus(130);
                        }
                        HorizontalGridView horizontalGridView12 = this.b;
                        if (horizontalGridView12 != null && (focusedChild = horizontalGridView12.getFocusedChild()) != null) {
                            HorizontalGridView horizontalGridView13 = this.b;
                            M(focusedChild, horizontalGridView13 != null ? horizontalGridView13.getSelectedPosition() : 0);
                        }
                        i = 1;
                    }
                    HorizontalGridView horizontalGridView14 = this.b;
                    if ((horizontalGridView14 != null ? horizontalGridView14.getFocusedChild() : null) != null && (popupWindow = this.l) != null) {
                        popupWindow.dismiss();
                    }
                    break;
                case 21:
                    HorizontalGridView horizontalGridView15 = this.c;
                    if ((horizontalGridView15 != null ? horizontalGridView15.getFocusedChild() : null) != null) {
                        HorizontalGridView horizontalGridView16 = this.c;
                        View focusedChild4 = horizontalGridView16 != null ? horizontalGridView16.getFocusedChild() : null;
                        HorizontalGridView horizontalGridView17 = this.c;
                        if (k.a(focusedChild4, horizontalGridView17 != null ? horizontalGridView17.getChildAt(0) : null) && (bVar2 = this.r) != null && bVar2 != null) {
                            bVar2.a();
                        }
                    }
                    HorizontalGridView horizontalGridView18 = this.b;
                    if ((horizontalGridView18 != null ? horizontalGridView18.getFocusedChild() : null) != null) {
                        HorizontalGridView horizontalGridView19 = this.b;
                        View focusedChild5 = horizontalGridView19 != null ? horizontalGridView19.getFocusedChild() : null;
                        HorizontalGridView horizontalGridView20 = this.b;
                        if (k.a(focusedChild5, horizontalGridView20 != null ? horizontalGridView20.getChildAt(0) : null)) {
                            HorizontalGridView horizontalGridView21 = this.c;
                            if ((horizontalGridView21 != null ? Integer.valueOf(horizontalGridView21.getSelectedPosition()) : null) != null) {
                                HorizontalGridView horizontalGridView22 = this.c;
                                Integer numValueOf2 = horizontalGridView22 != null ? Integer.valueOf(horizontalGridView22.getSelectedPosition()) : null;
                                k.c(numValueOf2);
                                if (numValueOf2.intValue() > 0) {
                                    SparseArray<List<SimpleProgramList>> sparseArray = this.f;
                                    HorizontalGridView horizontalGridView23 = this.c;
                                    Integer numValueOf3 = horizontalGridView23 != null ? Integer.valueOf(horizontalGridView23.getSelectedPosition()) : null;
                                    k.c(numValueOf3);
                                    List<SimpleProgramList> list = sparseArray.get(numValueOf3.intValue() - 1);
                                    k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
                                    List listB = a0.b(list);
                                    HorizontalGridView horizontalGridView24 = this.c;
                                    if (horizontalGridView24 != null) {
                                        Integer numValueOf4 = horizontalGridView24 != null ? Integer.valueOf(horizontalGridView24.getSelectedPosition()) : null;
                                        k.c(numValueOf4);
                                        horizontalGridView24.setSelectedPosition(numValueOf4.intValue() - 1);
                                    }
                                    this.h.n(listB);
                                    HorizontalGridView horizontalGridView25 = this.b;
                                    if (horizontalGridView25 != null) {
                                        horizontalGridView25.setSelectedPosition(this.h.g().size() - 1);
                                    }
                                    TextView textView3 = this.k;
                                    if (textView3 != null) {
                                        k.c(textView3);
                                        textView3.setTextColor(getContext().getResources().getColorStateList(R.color.text_filter_color));
                                    }
                                    HorizontalGridView horizontalGridView26 = this.c;
                                    if (horizontalGridView26 == null) {
                                        textView = null;
                                    } else {
                                        Integer numValueOf5 = horizontalGridView26 != null ? Integer.valueOf(horizontalGridView26.getSelectedPosition()) : null;
                                        k.c(numValueOf5);
                                        View childAt = horizontalGridView26.getChildAt(numValueOf5.intValue());
                                        if (childAt != null) {
                                            textView = (TextView) childAt.findViewById(R.id.mTextTitle);
                                        } else {
                                            textView = null;
                                        }
                                    }
                                    if (textView != null) {
                                        textView.setTextColor(getContext().getResources().getColorStateList(R.color.text_selection_interval_remember_color));
                                        this.k = textView;
                                    }
                                    HorizontalGridView horizontalGridView27 = this.c;
                                    Integer numValueOf6 = horizontalGridView27 != null ? Integer.valueOf(horizontalGridView27.getSelectedPosition()) : null;
                                    k.c(numValueOf6);
                                    this.o = numValueOf6.intValue();
                                }
                            }
                            i = 1;
                        }
                    }
                    break;
                case 22:
                    HorizontalGridView horizontalGridView28 = this.b;
                    if ((horizontalGridView28 != null ? Integer.valueOf(horizontalGridView28.getSelectedPosition()) : null) != null) {
                        HorizontalGridView horizontalGridView29 = this.b;
                        if (horizontalGridView29 != null && horizontalGridView29.getSelectedPosition() == this.h.g().size() - 1) {
                            HorizontalGridView horizontalGridView30 = this.c;
                            if ((horizontalGridView30 != null ? Integer.valueOf(horizontalGridView30.getSelectedPosition()) : null) != null) {
                                int size = this.f.size();
                                HorizontalGridView horizontalGridView31 = this.c;
                                Integer numValueOf7 = horizontalGridView31 != null ? Integer.valueOf(horizontalGridView31.getSelectedPosition()) : null;
                                k.c(numValueOf7);
                                if (size > numValueOf7.intValue() + 1) {
                                    SparseArray<List<SimpleProgramList>> sparseArray2 = this.f;
                                    HorizontalGridView horizontalGridView32 = this.c;
                                    Integer numValueOf8 = horizontalGridView32 != null ? Integer.valueOf(horizontalGridView32.getSelectedPosition()) : null;
                                    k.c(numValueOf8);
                                    List<SimpleProgramList> list2 = sparseArray2.get(numValueOf8.intValue() + 1);
                                    k.d(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
                                    List listB2 = a0.b(list2);
                                    HorizontalGridView horizontalGridView33 = this.c;
                                    if (horizontalGridView33 != null) {
                                        Integer numValueOf9 = horizontalGridView33 != null ? Integer.valueOf(horizontalGridView33.getSelectedPosition()) : null;
                                        k.c(numValueOf9);
                                        horizontalGridView33.setSelectedPosition(numValueOf9.intValue() + 1);
                                    }
                                    this.h.n(listB2);
                                    HorizontalGridView horizontalGridView34 = this.b;
                                    if (horizontalGridView34 != null) {
                                        horizontalGridView34.setSelectedPosition(0);
                                    }
                                    TextView textView4 = this.k;
                                    if (textView4 != null) {
                                        k.c(textView4);
                                        textView4.setTextColor(getContext().getResources().getColorStateList(R.color.text_filter_color));
                                    }
                                    HorizontalGridView horizontalGridView35 = this.c;
                                    if (horizontalGridView35 == null) {
                                        textView2 = null;
                                    } else {
                                        Integer numValueOf10 = horizontalGridView35 != null ? Integer.valueOf(horizontalGridView35.getSelectedPosition()) : null;
                                        k.c(numValueOf10);
                                        View childAt2 = horizontalGridView35.getChildAt(numValueOf10.intValue());
                                        if (childAt2 != null) {
                                            textView2 = (TextView) childAt2.findViewById(R.id.mTextTitle);
                                        } else {
                                            textView2 = null;
                                        }
                                    }
                                    if (textView2 != null) {
                                        textView2.setTextColor(getContext().getResources().getColorStateList(R.color.text_selection_interval_remember_color));
                                        this.k = textView2;
                                    }
                                    HorizontalGridView horizontalGridView36 = this.c;
                                    Integer numValueOf11 = horizontalGridView36 != null ? Integer.valueOf(horizontalGridView36.getSelectedPosition()) : null;
                                    k.c(numValueOf11);
                                    this.o = numValueOf11.intValue();
                                }
                            }
                            i = 1;
                        }
                    }
                    break;
            }
        }
        if (i != 0) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public VodSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 20;
        this.e = new ArrayList<>();
        this.f = new SparseArray<>();
        this.g = new ArrayList<>();
        this.h = new s();
        this.i = new u(new j(this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        y();
        this.s = new i(this, Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(VodSelectionView vodSelectionView, View view) {
        k.f(vodSelectionView, "this$0");
        k.f(view, "$it");
        HorizontalGridView horizontalGridView = vodSelectionView.b;
        vodSelectionView.M(view, horizontalGridView != null ? horizontalGridView.getSelectedPosition() : 0);
    }

    private final void C() {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView != null) {
            horizontalGridView.setOnChildSelectedListener(new m1(this));
        }
        HorizontalGridView horizontalGridView2 = this.c;
        if (horizontalGridView2 != null) {
            horizontalGridView2.setOnChildSelectedListener(new n1(this));
        }
        this.h.t(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(VodSelectionView vodSelectionView, ViewGroup viewGroup, View view, int i, long j) {
        k.f(vodSelectionView, "this$0");
        if (view == null) {
            return;
        }
        vodSelectionView.m = view;
        vodSelectionView.M(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(VodSelectionView vodSelectionView, ViewGroup viewGroup, View view, int i, long j) {
        k.f(vodSelectionView, "this$0");
        if (view == null) {
            return;
        }
        if (vodSelectionView.f.size() > i) {
            List<SimpleProgramList> list = vodSelectionView.f.get(i);
            k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
            List listB = a0.b(list);
            if (vodSelectionView.n && i == 0 && vodSelectionView.q == 0) {
                ((SimpleProgramList) listB.get(0)).setSelected(true);
            }
            vodSelectionView.h.n(listB);
            HorizontalGridView horizontalGridView = vodSelectionView.b;
            if (horizontalGridView != null) {
                horizontalGridView.setSelectedPosition(0);
            }
        }
        TextView textView = vodSelectionView.k;
        if (textView != null) {
            k.c(textView);
            textView.setTextColor(vodSelectionView.getContext().getResources().getColorStateList(R.color.text_filter_color));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.mTextTitle);
        if (textView2 != null) {
            textView2.setTextColor(vodSelectionView.getContext().getResources().getColorStateList(R.color.text_selection_interval_remember_color));
            vodSelectionView.k = textView2;
        }
        vodSelectionView.o = i;
    }

    public static /* synthetic */ void G(VodSelectionView vodSelectionView, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        vodSelectionView.F(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable I(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (Observable) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(VodSelectionView vodSelectionView, ee.a aVar) {
        HorizontalGridView horizontalGridView;
        k.f(vodSelectionView, "this$0");
        vodSelectionView.i.l(vodSelectionView.g);
        HorizontalGridView horizontalGridView2 = vodSelectionView.c;
        int selectedPosition = ((horizontalGridView2 != null && horizontalGridView2.getSelectedPosition() == -1) || (horizontalGridView = vodSelectionView.c) == null) ? 0 : horizontalGridView.getSelectedPosition();
        if (selectedPosition > vodSelectionView.f.size() - 1) {
            selectedPosition = vodSelectionView.f.size() - 1;
        }
        vodSelectionView.q = 0;
        List<SimpleProgramList> list = vodSelectionView.f.get(selectedPosition);
        k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
        List listB = a0.b(list);
        if (vodSelectionView.n && selectedPosition == 0) {
            ((SimpleProgramList) listB.get(0)).setSelected(true);
        }
        vodSelectionView.h.l(listB);
        HorizontalGridView horizontalGridView3 = vodSelectionView.b;
        if (horizontalGridView3 != null) {
            horizontalGridView3.setSelectedPosition(0);
        }
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0130 */
    private final void M(View view, int i) {
        int width;
        PopupWindow popupWindow;
        if (this.n) {
            return;
        }
        HorizontalGridView horizontalGridView = this.b;
        int i2 = 0;
        if (horizontalGridView != null && horizontalGridView.hasFocus()) {
            if (i >= 0 && i < this.h.g().size()) {
                PopupWindow popupWindow2 = this.l;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
                this.s.removeMessages(this.a);
                String viewPoint = ((SimpleProgramList) this.h.g().get(i)).getViewPoint();
                if (wa.b.f(viewPoint)) {
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    TextView textView = new TextView(getContext());
                    textView.setGravity(17);
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setMarqueeRepeatLimit(-1);
                    textView.setMinWidth(bd.b.j(86));
                    textView.setTextSize(0, bd.b.g(28));
                    textView.setTextColor(-1);
                    textView.setText(viewPoint);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1, 17);
                    layoutParams.leftMargin = bd.b.j(32);
                    layoutParams.rightMargin = bd.b.j(32);
                    frameLayout.addView(textView, layoutParams);
                    frameLayout.measure(View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().widthPixels / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bd.b.g(56), 1073741824));
                    int measuredWidth = frameLayout.getMeasuredWidth();
                    int measuredHeight = frameLayout.getMeasuredHeight();
                    PopupWindow popupWindow3 = new PopupWindow(frameLayout, measuredWidth, bd.b.g(56));
                    this.l = popupWindow3;
                    popupWindow3.setOutsideTouchable(false);
                    if (i <= 5) {
                        if (measuredWidth <= 214) {
                            frameLayout.setBackgroundResource(R.drawable.bg_series_title_pop);
                            width = view.getWidth() / 2;
                            measuredWidth /= 2;
                        } else {
                            frameLayout.setBackgroundResource(R.drawable.bg_series_right_title_pop);
                        }
                        popupWindow = this.l;
                        if (popupWindow != null) {
                            popupWindow.showAsDropDown(view, i2, (-bd.b.g(82)) - measuredHeight);
                        }
                        this.s.removeMessages(this.a);
                        i iVar = this.s;
                        iVar.sendMessageDelayed(iVar.obtainMessage(this.a, textView), 2000L);
                    }
                    if (this.h.g().size() - i > 5 || measuredWidth <= 214) {
                        frameLayout.setBackgroundResource(R.drawable.bg_series_title_pop);
                        width = view.getWidth() / 2;
                        measuredWidth /= 2;
                    } else {
                        frameLayout.setBackgroundResource(R.drawable.bg_series_left_title_pop);
                        width = view.getWidth();
                    }
                    i2 = width - measuredWidth;
                    popupWindow = this.l;
                    if (popupWindow != null) {
                        popupWindow.showAsDropDown(view, i2, (-bd.b.g(82)) - measuredHeight);
                    }
                    this.s.removeMessages(this.a);
                    i iVar2 = this.s;
                    iVar2.sendMessageDelayed(iVar2.obtainMessage(this.a, textView), 2000L);
                }
            }
        }
    }

    private final int v(int i) {
        int i2 = this.d;
        int i3 = i % i2;
        int i4 = i / i2;
        return i3 == 0 ? i4 : i4 + 1;
    }

    private final void w() {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView == null) {
            this.b = new HorizontalGridView(getContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            layoutParams.height = bd.b.g(80);
            HorizontalGridView horizontalGridView2 = this.b;
            if (horizontalGridView2 != null) {
                horizontalGridView2.setLayoutParams(layoutParams);
            }
            HorizontalGridView horizontalGridView3 = this.b;
            if (horizontalGridView3 != null) {
                horizontalGridView3.setClipChildren(false);
            }
            HorizontalGridView horizontalGridView4 = this.b;
            if (horizontalGridView4 != null) {
                horizontalGridView4.setClipToPadding(false);
            }
            HorizontalGridView horizontalGridView5 = this.b;
            if (horizontalGridView5 != null) {
                horizontalGridView5.setHorizontalSpacing(bd.b.j(10));
            }
        } else {
            if ((horizontalGridView != null ? horizontalGridView.getParent() : null) != null) {
                HorizontalGridView horizontalGridView6 = this.b;
                ViewParent parent = horizontalGridView6 != null ? horizontalGridView6.getParent() : null;
                k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(this.b);
            }
        }
        HorizontalGridView horizontalGridView7 = this.b;
        if (horizontalGridView7 != null) {
            horizontalGridView7.setPadding(0, bd.b.g(5), bd.b.j(90), 0);
        }
        this.h.setHasStableIds(true);
        HorizontalGridView horizontalGridView8 = this.b;
        if (horizontalGridView8 != null) {
            horizontalGridView8.setAdapter(this.h);
        }
        addView(this.b);
    }

    private final void x() {
        HorizontalGridView horizontalGridView = this.c;
        if (horizontalGridView == null) {
            this.c = new HorizontalGridView(getContext());
            AutoLinearLayout.a aVar = new AutoLinearLayout.a(-1, -2);
            ((LinearLayout.LayoutParams) aVar).height = bd.b.g(70);
            ((LinearLayout.LayoutParams) aVar).bottomMargin = bd.b.g(28);
            HorizontalGridView horizontalGridView2 = this.c;
            if (horizontalGridView2 != null) {
                horizontalGridView2.setLayoutParams(aVar);
            }
            HorizontalGridView horizontalGridView3 = this.c;
            if (horizontalGridView3 != null) {
                horizontalGridView3.setClipChildren(false);
            }
            HorizontalGridView horizontalGridView4 = this.c;
            if (horizontalGridView4 != null) {
                horizontalGridView4.setClipToPadding(false);
            }
            HorizontalGridView horizontalGridView5 = this.c;
            if (horizontalGridView5 != null) {
                horizontalGridView5.setHorizontalSpacing(bd.b.j(10));
            }
        } else {
            if ((horizontalGridView != null ? horizontalGridView.getParent() : null) != null) {
                HorizontalGridView horizontalGridView6 = this.c;
                ViewParent parent = horizontalGridView6 != null ? horizontalGridView6.getParent() : null;
                k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(this.c);
            }
        }
        HorizontalGridView horizontalGridView7 = this.c;
        if (horizontalGridView7 != null) {
            horizontalGridView7.setPadding(0, 0, bd.b.j(90), 0);
        }
        HorizontalGridView horizontalGridView8 = this.c;
        if (horizontalGridView8 != null) {
            horizontalGridView8.setAdapter(this.i);
        }
        addView(this.c);
    }

    public final void B() {
        HorizontalGridView horizontalGridView = this.c;
        if (horizontalGridView == null) {
            return;
        }
        horizontalGridView.setSelectedPosition(0);
    }

    public final void F(int i, int i2) {
        int iV = v(i + 1) - 1;
        if (i2 == -1 && this.e.size() > i) {
            i2 = this.e.get(i).getSeriesNumber();
        }
        HorizontalGridView horizontalGridView = this.c;
        if (horizontalGridView != null) {
            horizontalGridView.setSelectedPosition(iV);
        }
        this.h.u(i, i2);
    }

    public final void H(ArrayList<SimpleProgramList> arrayList, ee.a<t> aVar) {
        k.f(arrayList, "list");
        int iV = v(arrayList.size());
        this.e.clear();
        this.g.clear();
        this.f.clear();
        this.e.addAll(arrayList);
        Observable.range(0, iV).map(new p1(new d(iV, arrayList, this))).compose(v2.f.a()).subscribe(new q1(e.e), new r1(f.e), new s1(this, aVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        View view;
        if (i == 130 && (view = this.m) != null) {
            view.post(new o1(this, view));
        }
        return super.requestFocus(i, rect);
    }

    public final void setFocusListener(b bVar) {
        k.f(bVar, "listener");
        this.r = bVar;
    }

    public final void setLeftRightPadding(int i) {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView != null) {
            horizontalGridView.setPadding(bd.b.j(i), 0, bd.b.j(i), 0);
        }
        HorizontalGridView horizontalGridView2 = this.c;
        if (horizontalGridView2 != null) {
            horizontalGridView2.setPadding(bd.b.j(i), bd.b.g(10), bd.b.j(i), 0);
        }
    }

    public final void setOffset(boolean z) {
        HorizontalGridView horizontalGridView = this.c;
        ViewGroup.LayoutParams layoutParams = horizontalGridView != null ? horizontalGridView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = z ? bd.b.j(318) : 0;
        }
        HorizontalGridView horizontalGridView2 = this.c;
        if (horizontalGridView2 == null) {
            return;
        }
        horizontalGridView2.setLayoutParams(marginLayoutParams);
    }

    public final void setOnItemClickListener(p<? super Integer, ? super SimpleProgramList, Boolean> pVar) {
        k.f(pVar, "listener");
        this.j = pVar;
    }

    public final void z() {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView != null) {
            horizontalGridView.requestFocus();
        }
    }

    private final void y() {
        x();
        w();
        C();
    }
}
