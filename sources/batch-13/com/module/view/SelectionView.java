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
import ia.a1;
import ia.b1;
import ia.c1;
import ia.d1;
import ia.e1;
import ia.f1;
import ia.z0;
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
public final class SelectionView extends AutoLinearLayout {
    public static final a t = new a(null);
    private static int u;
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
    private final g r;
    public Map<Integer, View> s = new LinkedHashMap();

    static final class b extends l implements q<View, Integer, SimpleProgramList, t> {
        b() {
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
            int i2 = SelectionView.this.d;
            HorizontalGridView horizontalGridView = SelectionView.this.c;
            int selectedPosition = i + (i2 * (horizontalGridView != null ? horizontalGridView.getSelectedPosition() : 0));
            p pVar = SelectionView.this.j;
            if ((pVar != null ? ((Boolean) pVar.invoke(Integer.valueOf(selectedPosition), simpleProgramList)).booleanValue() : false) && (popupWindow = SelectionView.this.l) != null) {
                popupWindow.dismiss();
            }
            if (SelectionView.this.n) {
                SelectionView.this.q = selectedPosition;
            }
            if (!SelectionView.this.n || SelectionView.this.p == SelectionView.this.o) {
                return;
            }
            Iterator it = ((List) SelectionView.this.f.get(SelectionView.this.p)).iterator();
            while (it.hasNext()) {
                ((SimpleProgramList) it.next()).setSelected(false);
            }
            SelectionView selectionView = SelectionView.this;
            selectionView.p = selectionView.o;
        }
    }

    static final class c extends l implements ee.l<Integer, Observable<SparseArray<List<? extends SimpleProgramList>>>> {
        final /* synthetic */ int e;
        final /* synthetic */ ArrayList<SimpleProgramList> f;
        final /* synthetic */ SelectionView g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, ArrayList<SimpleProgramList> arrayList, SelectionView selectionView) {
            super(1);
            this.e = i;
            this.f = arrayList;
            this.g = selectionView;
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

    static final class d extends l implements ee.l<Observable<SparseArray<List<? extends SimpleProgramList>>>, t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void b(Observable<SparseArray<List<SimpleProgramList>>> observable) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Observable) obj);
            return t.a;
        }
    }

    static final class e extends l implements ee.l<Throwable, t> {
        public static final e e = new e();

        e() {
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

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        PopupWindow popupWindow;
        View focusedChild;
        int i = 0;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                HorizontalGridView horizontalGridView = this.c;
                if ((horizontalGridView != null ? horizontalGridView.getFocusedChild() : null) != null) {
                    HorizontalGridView horizontalGridView2 = this.b;
                    if (horizontalGridView2 != null) {
                        horizontalGridView2.requestFocus(33);
                    }
                    HorizontalGridView horizontalGridView3 = this.b;
                    if (horizontalGridView3 != null && (focusedChild = horizontalGridView3.getFocusedChild()) != null) {
                        HorizontalGridView horizontalGridView4 = this.b;
                        N(focusedChild, horizontalGridView4 != null ? horizontalGridView4.getSelectedPosition() : 0);
                    }
                    i = 1;
                } else {
                    HorizontalGridView horizontalGridView5 = this.b;
                    if ((horizontalGridView5 != null ? horizontalGridView5.getFocusedChild() : null) != null && (popupWindow = this.l) != null) {
                        popupWindow.dismiss();
                    }
                }
            } else if (keyCode == 20) {
                HorizontalGridView horizontalGridView6 = this.b;
                if ((horizontalGridView6 != null ? horizontalGridView6.getFocusedChild() : null) != null) {
                    PopupWindow popupWindow2 = this.l;
                    if (popupWindow2 != null) {
                        popupWindow2.dismiss();
                    }
                    HorizontalGridView horizontalGridView7 = this.c;
                    if (horizontalGridView7 != null) {
                        horizontalGridView7.requestFocus(130);
                    }
                    i = 1;
                }
            }
        }
        if (i != 0) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a() {
            return SelectionView.u;
        }

        public final void b(int i) {
            SelectionView.u = i;
        }
    }

    public SelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 20;
        this.e = new ArrayList<>();
        this.f = new SparseArray<>();
        this.g = new ArrayList<>();
        this.h = new s();
        this.i = new u(new h(this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        B();
        this.r = new g(this, Looper.getMainLooper());
    }

    private final void A() {
        HorizontalGridView horizontalGridView = this.c;
        if (horizontalGridView == null) {
            this.c = new HorizontalGridView(getContext());
            AutoLinearLayout.a aVar = new AutoLinearLayout.a(-1, -2);
            ((LinearLayout.LayoutParams) aVar).height = bd.b.g(70);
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
            horizontalGridView7.setPadding(0, bd.b.g(20), bd.b.j(90), 0);
        }
        HorizontalGridView horizontalGridView8 = this.c;
        if (horizontalGridView8 != null) {
            horizontalGridView8.setAdapter(this.i);
        }
        addView(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(SelectionView selectionView, View view) {
        k.f(selectionView, "this$0");
        k.f(view, "$it");
        HorizontalGridView horizontalGridView = selectionView.b;
        selectionView.N(view, horizontalGridView != null ? horizontalGridView.getSelectedPosition() : 0);
    }

    private final void D() {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView != null) {
            horizontalGridView.setOnChildSelectedListener(new z0(this));
        }
        HorizontalGridView horizontalGridView2 = this.c;
        if (horizontalGridView2 != null) {
            horizontalGridView2.setOnChildSelectedListener(new a1(this));
        }
        this.h.t(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(SelectionView selectionView, ViewGroup viewGroup, View view, int i, long j) {
        k.f(selectionView, "this$0");
        if (view == null) {
            return;
        }
        selectionView.m = view;
        selectionView.N(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(SelectionView selectionView, ViewGroup viewGroup, View view, int i, long j) {
        k.f(selectionView, "this$0");
        if (view == null) {
            return;
        }
        if (selectionView.f.size() > i) {
            List<SimpleProgramList> list = selectionView.f.get(i);
            k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
            List listB = a0.b(list);
            if (selectionView.n && i == 0 && selectionView.q == 0) {
                ((SimpleProgramList) listB.get(0)).setSelected(true);
            }
            selectionView.h.n(listB);
            HorizontalGridView horizontalGridView = selectionView.b;
            if (horizontalGridView != null) {
                horizontalGridView.setSelectedPosition(0);
            }
        }
        TextView textView = selectionView.k;
        if (textView != null) {
            k.c(textView);
            textView.setTextColor(selectionView.getContext().getResources().getColorStateList(R.color.text_filter_color));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.mTextTitle);
        if (textView2 != null) {
            textView2.setTextColor(selectionView.getContext().getResources().getColorStateList(R.color.text_selection_interval_remember_color));
            selectionView.k = textView2;
        }
        selectionView.o = i;
    }

    public static /* synthetic */ void H(SelectionView selectionView, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        selectionView.G(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable J(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (Observable) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(SelectionView selectionView, ee.a aVar) {
        HorizontalGridView horizontalGridView;
        k.f(selectionView, "this$0");
        selectionView.i.l(selectionView.g);
        HorizontalGridView horizontalGridView2 = selectionView.c;
        int selectedPosition = ((horizontalGridView2 != null && horizontalGridView2.getSelectedPosition() == -1) || (horizontalGridView = selectionView.c) == null) ? 0 : horizontalGridView.getSelectedPosition();
        if (selectedPosition > selectionView.f.size() - 1) {
            selectedPosition = selectionView.f.size() - 1;
        }
        selectionView.q = 0;
        List<SimpleProgramList> list = selectionView.f.get(selectedPosition);
        k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.SimpleProgramList>");
        List listB = a0.b(list);
        if (selectionView.n && selectedPosition == 0) {
            ((SimpleProgramList) listB.get(0)).setSelected(true);
        }
        selectionView.h.l(listB);
        HorizontalGridView horizontalGridView3 = selectionView.b;
        if (horizontalGridView3 != null) {
            horizontalGridView3.setSelectedPosition(0);
        }
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0130 */
    private final void N(View view, int i) {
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
                this.r.removeMessages(this.a);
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
                        this.r.removeMessages(this.a);
                        g gVar = this.r;
                        gVar.sendMessageDelayed(gVar.obtainMessage(this.a, textView), 2000L);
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
                    this.r.removeMessages(this.a);
                    g gVar2 = this.r;
                    gVar2.sendMessageDelayed(gVar2.obtainMessage(this.a, textView), 2000L);
                }
            }
        }
    }

    private final int x(int i) {
        int i2 = this.d;
        int i3 = i % i2;
        int i4 = i / i2;
        return i3 == 0 ? i4 : i4 + 1;
    }

    private final void z() {
        HorizontalGridView horizontalGridView = this.b;
        if (horizontalGridView == null) {
            this.b = new HorizontalGridView(getContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            layoutParams.height = bd.b.g(72);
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
            horizontalGridView7.setPadding(0, 0, bd.b.j(90), 0);
        }
        this.h.setHasStableIds(true);
        HorizontalGridView horizontalGridView8 = this.b;
        if (horizontalGridView8 != null) {
            horizontalGridView8.setAdapter(this.h);
        }
        addView(this.b);
    }

    public final void G(int i, int i2) {
        int iX = x(i + 1) - 1;
        if (i2 == -1 && this.e.size() > i) {
            i2 = this.e.get(i).getSeriesNumber();
        }
        HorizontalGridView horizontalGridView = this.c;
        if (horizontalGridView != null) {
            horizontalGridView.setSelectedPosition(iX);
        }
        this.h.u(i, i2);
    }

    public final void I(ArrayList<SimpleProgramList> arrayList, ee.a<t> aVar) {
        k.f(arrayList, "list");
        if (this.e.size() == arrayList.size() && this.e.containsAll(arrayList)) {
            return;
        }
        int iX = x(arrayList.size());
        this.e.clear();
        this.g.clear();
        this.f.clear();
        this.e.addAll(arrayList);
        Observable.range(0, iX).map(new b1(new c(iX, arrayList, this))).compose(v2.f.a()).subscribe(new c1(d.e), new d1(e.e), new e1(this, aVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        View view;
        if (i == 130 && (view = this.m) != null) {
            view.post(new f1(this, view));
        }
        return super.requestFocus(i, rect);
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

    public final void setOnItemClickListener(p<? super Integer, ? super SimpleProgramList, Boolean> pVar) {
        k.f(pVar, "listener");
        this.j = pVar;
    }

    public final void y() {
        PopupWindow popupWindow = this.l;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    private final void B() {
        z();
        A();
        D();
    }
}
