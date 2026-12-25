package com.open.leanback.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.FocusFinder;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x.d0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GridLayoutManager extends RecyclerView.p {
    private static final Rect T = new Rect();
    static int[] U = new int[2];
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    int G;
    com.open.leanback.widget.d I;
    private int M;
    private int N;
    private com.open.leanback.widget.c Q;
    final com.open.leanback.widget.a b;
    RecyclerView.b0 g;
    int h;
    int i;
    int[] k;
    RecyclerView.w l;
    d r;
    f s;
    private int u;
    int w;
    private int x;
    private int y;
    private int[] z;
    int a = 10;
    int c = 0;
    private boolean d = false;
    private boolean e = false;
    private androidx.recyclerview.widget.i f = androidx.recyclerview.widget.i.a(this);
    final SparseIntArray j = new SparseIntArray();
    int m = 221696;
    private i n = null;
    private ArrayList<j> o = null;
    int p = -1;
    int q = 0;
    private int t = 0;
    private int F = 8388659;
    private int H = 1;
    private int J = 0;
    final o K = new o();
    private final com.open.leanback.widget.e L = new com.open.leanback.widget.e();
    private int[] O = new int[2];
    final n P = new n();
    private final Runnable R = new a();
    private com.open.leanback.widget.d.b S = new b();
    int v = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GridLayoutManager.this.requestLayout();
        }
    }

    class b implements com.open.leanback.widget.d.b {
        @Override // com.open.leanback.widget.d.b
        public void d(Object obj, int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            f fVar;
            View view = (View) obj;
            if (i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE) {
                i4 = !GridLayoutManager.this.I.u() ? GridLayoutManager.this.K.a().g() : GridLayoutManager.this.K.a().i() - GridLayoutManager.this.K.a().f();
            }
            if (!GridLayoutManager.this.I.u()) {
                i6 = i2 + i4;
                i5 = i4;
            } else {
                i5 = i4 - i2;
                i6 = i4;
            }
            int iH = GridLayoutManager.this.H(i3) + GridLayoutManager.this.K.c().g();
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            int i7 = iH - gridLayoutManager.w;
            gridLayoutManager.P.g(view, i);
            GridLayoutManager.this.n0(i3, view, i5, i6, i7);
            if (!GridLayoutManager.this.g.h()) {
                GridLayoutManager.this.A1();
            }
            GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
            if ((gridLayoutManager2.m & 3) != 1 && (fVar = gridLayoutManager2.s) != null) {
                fVar.b();
            }
            GridLayoutManager.this.getClass();
        }

        b() {
        }

        @Override // com.open.leanback.widget.d.b
        public int a() {
            return GridLayoutManager.this.h;
        }

        @Override // com.open.leanback.widget.d.b
        public int b(int i) {
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            return gridLayoutManager.Y(gridLayoutManager.findViewByPosition(i - gridLayoutManager.h));
        }

        @Override // com.open.leanback.widget.d.b
        public int c(int i) {
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i - gridLayoutManager.h);
            GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
            return (gridLayoutManager2.m & 262144) != 0 ? gridLayoutManager2.W(viewFindViewByPosition) : gridLayoutManager2.X(viewFindViewByPosition);
        }

        @Override // com.open.leanback.widget.d.b
        public int e(int i, boolean z, Object[] objArr, boolean z2) {
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            View viewV = gridLayoutManager.V(i - gridLayoutManager.h);
            e eVar = (e) viewV.getLayoutParams();
            eVar.v((com.open.leanback.widget.f) GridLayoutManager.this.v(GridLayoutManager.this.b.getChildViewHolder(viewV), com.open.leanback.widget.f.class));
            if (!eVar.d()) {
                if (z2) {
                    if (z) {
                        GridLayoutManager.this.addDisappearingView(viewV);
                    } else {
                        GridLayoutManager.this.addDisappearingView(viewV, 0);
                    }
                } else if (z) {
                    GridLayoutManager.this.addView(viewV);
                } else {
                    GridLayoutManager.this.addView(viewV, 0);
                }
                int i2 = GridLayoutManager.this.v;
                if (i2 != -1) {
                    viewV.setVisibility(i2);
                }
                f fVar = GridLayoutManager.this.s;
                if (fVar != null) {
                    fVar.c();
                }
                int iN = GridLayoutManager.this.N(viewV, viewV.findFocus());
                GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
                int i3 = gridLayoutManager2.m;
                if ((i3 & 3) != 1) {
                    if (i == gridLayoutManager2.p && iN == gridLayoutManager2.q && gridLayoutManager2.s == null) {
                        gridLayoutManager2.e();
                    }
                } else if ((i3 & 4) == 0) {
                    if ((i3 & 16) == 0 && i == gridLayoutManager2.p && iN == gridLayoutManager2.q) {
                        gridLayoutManager2.e();
                    } else if ((i3 & 16) != 0 && i >= gridLayoutManager2.p && viewV.hasFocusable()) {
                        GridLayoutManager gridLayoutManager3 = GridLayoutManager.this;
                        gridLayoutManager3.p = i;
                        gridLayoutManager3.q = iN;
                        gridLayoutManager3.m &= -17;
                        gridLayoutManager3.e();
                    }
                }
                GridLayoutManager.this.q0(viewV);
            }
            objArr[0] = viewV;
            GridLayoutManager gridLayoutManager4 = GridLayoutManager.this;
            return gridLayoutManager4.c == 0 ? gridLayoutManager4.t(viewV) : gridLayoutManager4.s(viewV);
        }

        @Override // com.open.leanback.widget.d.b
        public int getCount() {
            return GridLayoutManager.this.g.c() + GridLayoutManager.this.h;
        }

        @Override // com.open.leanback.widget.d.b
        public void removeItem(int i) {
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i - gridLayoutManager.h);
            GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
            if ((gridLayoutManager2.m & 3) == 1) {
                gridLayoutManager2.detachAndScrapView(viewFindViewByPosition, gridLayoutManager2.l);
            } else {
                gridLayoutManager2.removeAndRecycleView(viewFindViewByPosition, gridLayoutManager2.l);
            }
        }
    }

    class c extends d {
        c() {
            super();
        }

        public PointF computeScrollVectorForPosition(int i) {
            if (getChildCount() == 0) {
                return null;
            }
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            boolean z = false;
            int position = gridLayoutManager.getPosition(gridLayoutManager.getChildAt(0));
            GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
            int i2 = 1;
            if ((gridLayoutManager2.m & 262144) == 0 ? i < position : i > position) {
                z = true;
            }
            if (z) {
                i2 = -1;
            }
            if (gridLayoutManager2.c == 0) {
                return new PointF(i2, 0.0f);
            }
            return new PointF(0.0f, i2);
        }
    }

    abstract class d extends androidx.recyclerview.widget.g {
        boolean a;

        d() {
            super(GridLayoutManager.this.b.getContext());
        }

        protected void onTargetFound(View view, RecyclerView.b0 b0Var, RecyclerView.a0.a aVar) {
            int i;
            int i2;
            if (GridLayoutManager.this.I(view, null, GridLayoutManager.U)) {
                if (GridLayoutManager.this.c == 0) {
                    int[] iArr = GridLayoutManager.U;
                    i2 = iArr[0];
                    i = iArr[1];
                } else {
                    int[] iArr2 = GridLayoutManager.U;
                    int i3 = iArr2[1];
                    i = iArr2[0];
                    i2 = i3;
                }
                aVar.d(i2, i, calculateTimeForDeceleration((int) Math.sqrt((i2 * i2) + (i * i))), ((androidx.recyclerview.widget.g) this).mDecelerateInterpolator);
            }
        }

        protected void a() {
            View viewFindViewByPosition = findViewByPosition(getTargetPosition());
            if (viewFindViewByPosition == null) {
                if (getTargetPosition() >= 0) {
                    GridLayoutManager.this.I0(getTargetPosition(), 0, false, 0);
                    return;
                }
                return;
            }
            if (GridLayoutManager.this.p != getTargetPosition()) {
                GridLayoutManager.this.p = getTargetPosition();
            }
            if (GridLayoutManager.this.hasFocus()) {
                GridLayoutManager.this.m |= 32;
                viewFindViewByPosition.requestFocus();
                GridLayoutManager.this.m &= -33;
            }
            GridLayoutManager.this.e();
            GridLayoutManager.this.f();
        }

        protected int calculateTimeForScrolling(int i) {
            int iCalculateTimeForScrolling = super.calculateTimeForScrolling(i);
            if (GridLayoutManager.this.K.a().i() > 0) {
                float fI = (30.0f / GridLayoutManager.this.K.a().i()) * i;
                if (iCalculateTimeForScrolling < fI) {
                    return (int) fI;
                }
                return iCalculateTimeForScrolling;
            }
            return iCalculateTimeForScrolling;
        }

        protected void onStop() {
            super.onStop();
            if (!this.a) {
                a();
            }
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            if (gridLayoutManager.r == this) {
                gridLayoutManager.r = null;
            }
            if (gridLayoutManager.s == this) {
                gridLayoutManager.s = null;
            }
        }
    }

    static final class e extends RecyclerView.q {
        int e;
        int f;
        int g;
        int h;
        private int i;
        private int j;
        private int[] k;
        private com.open.leanback.widget.f l;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i, int i2) {
            super(i, i2);
        }

        void g(int i, View view) {
            com.open.leanback.widget.f.a[] aVarArrA = this.l.a();
            int[] iArr = this.k;
            if (iArr == null || iArr.length != aVarArrA.length) {
                this.k = new int[aVarArrA.length];
            }
            for (int i2 = 0; i2 < aVarArrA.length; i2++) {
                this.k[i2] = com.open.leanback.widget.g.a(view, aVarArrA[i2], i);
            }
            if (i == 0) {
                this.i = this.k[0];
            } else {
                this.j = this.k[0];
            }
        }

        int[] h() {
            return this.k;
        }

        int i() {
            return this.i;
        }

        int j() {
            return this.j;
        }

        com.open.leanback.widget.f k() {
            return this.l;
        }

        int n() {
            return this.e;
        }

        int p() {
            return this.g;
        }

        int r() {
            return this.f;
        }

        void t(int i) {
            this.i = i;
        }

        void u(int i) {
            this.j = i;
        }

        void v(com.open.leanback.widget.f fVar) {
            this.l = fVar;
        }

        void w(int i, int i2, int i3, int i4) {
            this.e = i;
            this.f = i2;
            this.g = i3;
            this.h = i4;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        int l(View view) {
            return (view.getHeight() - this.f) - this.h;
        }

        int m(View view) {
            return view.getLeft() + this.e;
        }

        int o(View view) {
            return view.getRight() - this.g;
        }

        int q(View view) {
            return view.getTop() + this.f;
        }

        int s(View view) {
            return (view.getWidth() - this.e) - this.g;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(RecyclerView.q qVar) {
            super(qVar);
        }

        public e(e eVar) {
            super(eVar);
        }
    }

    final class f extends d {
        private final boolean c;
        private int d;

        f(int i, boolean z) {
            super();
            this.d = i;
            this.c = z;
            setTargetPosition(-2);
        }

        void b() {
            int i;
            if (this.c && (i = this.d) != 0) {
                this.d = GridLayoutManager.this.B0(true, i);
            }
            int i2 = this.d;
            if (i2 == 0 || ((i2 > 0 && GridLayoutManager.this.g0()) || (this.d < 0 && GridLayoutManager.this.f0()))) {
                setTargetPosition(GridLayoutManager.this.p);
                stop();
            }
        }

        void c() {
            int i;
            int i2;
            View viewFindViewByPosition;
            if (this.c || (i = this.d) == 0) {
                return;
            }
            if (i > 0) {
                GridLayoutManager gridLayoutManager = GridLayoutManager.this;
                i2 = gridLayoutManager.p + gridLayoutManager.G;
            } else {
                GridLayoutManager gridLayoutManager2 = GridLayoutManager.this;
                i2 = gridLayoutManager2.p - gridLayoutManager2.G;
            }
            View view = null;
            while (this.d != 0 && (viewFindViewByPosition = findViewByPosition(i2)) != null) {
                if (GridLayoutManager.this.c(viewFindViewByPosition)) {
                    GridLayoutManager gridLayoutManager3 = GridLayoutManager.this;
                    gridLayoutManager3.p = i2;
                    gridLayoutManager3.q = 0;
                    int i3 = this.d;
                    if (i3 > 0) {
                        this.d = i3 - 1;
                    } else {
                        this.d = i3 + 1;
                    }
                    view = viewFindViewByPosition;
                }
                i2 = this.d > 0 ? i2 + GridLayoutManager.this.G : i2 - GridLayoutManager.this.G;
            }
            if (view == null || !GridLayoutManager.this.hasFocus()) {
                return;
            }
            GridLayoutManager.this.m |= 32;
            view.requestFocus();
            GridLayoutManager.this.m &= -33;
        }

        public PointF computeScrollVectorForPosition(int i) {
            int i2 = this.d;
            if (i2 == 0) {
                return null;
            }
            GridLayoutManager gridLayoutManager = GridLayoutManager.this;
            int i3 = ((gridLayoutManager.m & 262144) == 0 ? i2 >= 0 : i2 <= 0) ? 1 : -1;
            return gridLayoutManager.c == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
        }

        void d() {
            int i = this.d;
            if (i > (-GridLayoutManager.this.a)) {
                this.d = i - 1;
            }
        }

        void e() {
            int i = this.d;
            if (i < GridLayoutManager.this.a) {
                this.d = i + 1;
            }
        }

        protected void updateActionForInterimTarget(RecyclerView.a0.a aVar) {
            if (this.d == 0) {
                return;
            }
            super.updateActionForInterimTarget(aVar);
        }

        @Override // com.open.leanback.widget.GridLayoutManager.d
        protected void a() {
            super.a();
            this.d = 0;
            View viewFindViewByPosition = findViewByPosition(getTargetPosition());
            if (viewFindViewByPosition != null) {
                GridLayoutManager.this.L0(viewFindViewByPosition, true);
            }
        }
    }

    static final class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();
        int a;
        Bundle b;

        class a implements Parcelable.Creator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public g[] newArray(int i) {
                return new g[i];
            }
        }

        g(Parcel parcel) {
            this.b = Bundle.EMPTY;
            this.a = parcel.readInt();
            this.b = parcel.readBundle(GridLayoutManager.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeBundle(this.b);
        }

        g() {
            this.b = Bundle.EMPTY;
        }
    }

    private void J0(View view, View view2, boolean z) {
        K0(view, view2, z, 0, 0);
    }

    private void d() {
        this.I = null;
        this.z = null;
        this.m &= -1025;
    }

    private int o(View view) {
        e eVar;
        if (view == null || (eVar = (e) view.getLayoutParams()) == null || eVar.d()) {
            return -1;
        }
        return eVar.a();
    }

    private void p0() {
        this.l = null;
        this.g = null;
        this.h = 0;
        this.i = 0;
    }

    int N(View view, View view2) {
        com.open.leanback.widget.f fVarK;
        if (view != null && view2 != null && (fVarK = ((e) view.getLayoutParams()).k()) != null) {
            com.open.leanback.widget.f.a[] aVarArrA = fVarK.a();
            if (aVarArrA.length > 1) {
                while (view2 != view) {
                    int id = view2.getId();
                    if (id != -1) {
                        for (int i = 1; i < aVarArrA.length; i++) {
                            if (aVarArrA[i].a() == id) {
                                return i;
                            }
                        }
                    }
                    view2 = (View) view2.getParent();
                }
            }
        }
        return 0;
    }

    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        try {
            E0(null, b0Var);
            if (this.c != 0) {
                i = i2;
            }
            if (getChildCount() != 0 && i != 0) {
                this.I.f(i < 0 ? -this.N : this.M + this.N, i, cVar);
            }
        } finally {
            p0();
        }
    }

    void e1(h hVar) {
    }

    public RecyclerView.q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new e(context, attributeSet);
    }

    public void k1(int i, int i2) {
        l1(i, 0, false, i2);
    }

    public void m1(int i) {
        l1(i, 0, true, 0);
    }

    public void n1(int i, int i2, int i3) {
        l1(i, i2, false, i3);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0096 */
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        View childAt;
        int i3;
        if ((this.m & 32768) != 0) {
            return true;
        }
        if (!recyclerView.hasFocus()) {
            int size = arrayList.size();
            if (this.J != 0) {
                int iG = this.K.a().g();
                int iC = this.K.a().c() + iG;
                int childCount = getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt2 = getChildAt(i4);
                    if (childAt2.getVisibility() == 0 && X(childAt2) >= iG && W(childAt2) <= iC) {
                        childAt2.addFocusables(arrayList, i, i2);
                    }
                }
                if (arrayList.size() == size) {
                    int childCount2 = getChildCount();
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        View childAt3 = getChildAt(i5);
                        if (childAt3.getVisibility() == 0) {
                            childAt3.addFocusables(arrayList, i, i2);
                        }
                    }
                }
            } else {
                View viewFindViewByPosition = findViewByPosition(this.p);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.addFocusables(arrayList, i, i2);
                }
            }
            if (arrayList.size() == size && recyclerView.isFocusable()) {
                arrayList.add(recyclerView);
            }
        } else {
            if (this.s != null) {
                return true;
            }
            int iB = B(i);
            int i6 = i(recyclerView.findFocus());
            int iN = n(i6);
            View viewFindViewByPosition2 = iN == -1 ? null : findViewByPosition(iN);
            if (viewFindViewByPosition2 != null) {
                viewFindViewByPosition2.addFocusables(arrayList, i, i2);
            }
            if (this.I == null || getChildCount() == 0) {
                return true;
            }
            if ((iB == 3 || iB == 2) && this.I.r() <= 1) {
                return true;
            }
            com.open.leanback.widget.d dVar = this.I;
            int i7 = (dVar == null || viewFindViewByPosition2 == null) ? -1 : dVar.q(iN).a;
            int size2 = arrayList.size();
            int i8 = (iB == 1 || iB == 3) ? 1 : -1;
            int childCount3 = i8 > 0 ? getChildCount() - 1 : 0;
            int childCount4 = i6 == -1 ? i8 > 0 ? 0 : getChildCount() - 1 : i6 + i8;
            while (true) {
                if (i8 <= 0) {
                    if (childCount4 < childCount3) {
                        break;
                    }
                    childAt = getChildAt(childCount4);
                    if (childAt.getVisibility() != 0) {
                    }
                    childCount4 += i8;
                } else {
                    if (childCount4 > childCount3) {
                        break;
                    }
                    childAt = getChildAt(childCount4);
                    if (childAt.getVisibility() != 0 && childAt.hasFocusable()) {
                        if (viewFindViewByPosition2 == null) {
                            childAt.addFocusables(arrayList, i, i2);
                            if (arrayList.size() > size2) {
                                break;
                            }
                        } else {
                            int iN2 = n(childCount4);
                            com.open.leanback.widget.d.a aVarQ = this.I.q(iN2);
                            if (aVarQ != null) {
                                if (iB == 1) {
                                    if (aVarQ.a == i7 && iN2 > iN) {
                                        childAt.addFocusables(arrayList, i, i2);
                                        if (arrayList.size() > size2) {
                                            break;
                                        }
                                    }
                                } else if (iB == 0) {
                                    if (aVarQ.a == i7 && iN2 < iN) {
                                        childAt.addFocusables(arrayList, i, i2);
                                        if (arrayList.size() > size2) {
                                            break;
                                        }
                                    }
                                } else if (iB == 3) {
                                    int i9 = aVarQ.a;
                                    if (i9 != i7) {
                                        if (i9 < i7) {
                                            break;
                                        }
                                        childAt.addFocusables(arrayList, i, i2);
                                    }
                                } else if (iB == 2 && (i3 = aVarQ.a) != i7) {
                                    if (i3 > i7) {
                                        break;
                                    }
                                    childAt.addFocusables(arrayList, i, i2);
                                }
                            }
                        }
                    }
                    childCount4 += i8;
                }
            }
        }
        return true;
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.t = 0;
        this.P.b();
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            this.P.h(i);
            i++;
        }
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    public void scrollToPosition(int i) {
        l1(i, 0, false, 0);
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        l1(i, 0, true, 0);
    }

    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    private boolean A0(boolean z) {
        if (this.y != 0 || this.z == null) {
            return false;
        }
        com.open.leanback.widget.d dVar = this.I;
        l.d[] dVarArrN = dVar == null ? null : dVar.n();
        boolean z2 = false;
        int i = -1;
        for (int i2 = 0; i2 < this.G; i2++) {
            l.d dVar2 = dVarArrN == null ? null : dVarArrN[i2];
            int iG = dVar2 == null ? 0 : dVar2.g();
            int i3 = -1;
            for (int i4 = 0; i4 < iG; i4 += 2) {
                int iD = dVar2.d(i4 + 1);
                for (int iD2 = dVar2.d(i4); iD2 <= iD; iD2++) {
                    View viewFindViewByPosition = findViewByPosition(iD2 - this.h);
                    if (viewFindViewByPosition != null) {
                        if (z) {
                            q0(viewFindViewByPosition);
                        }
                        int iS = this.c == 0 ? s(viewFindViewByPosition) : t(viewFindViewByPosition);
                        if (iS > i3) {
                            i3 = iS;
                        }
                    }
                }
            }
            int iC = this.g.c();
            if (!this.b.hasFixedSize() && z && i3 < 0 && iC > 0) {
                if (i < 0) {
                    int i5 = this.p;
                    if (i5 < 0) {
                        i5 = 0;
                    } else if (i5 >= iC) {
                        i5 = iC - 1;
                    }
                    if (getChildCount() > 0) {
                        int layoutPosition = this.b.getChildViewHolder(getChildAt(0)).getLayoutPosition();
                        int layoutPosition2 = this.b.getChildViewHolder(getChildAt(getChildCount() - 1)).getLayoutPosition();
                        if (i5 >= layoutPosition && i5 <= layoutPosition2) {
                            i5 = i5 - layoutPosition <= layoutPosition2 - i5 ? layoutPosition - 1 : layoutPosition2 + 1;
                            if (i5 < 0 && layoutPosition2 < iC - 1) {
                                i5 = layoutPosition2 + 1;
                            } else if (i5 >= iC && layoutPosition > 0) {
                                i5 = layoutPosition - 1;
                            }
                        }
                    }
                    if (i5 >= 0 && i5 < iC) {
                        r0(i5, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), this.O);
                        i = this.c == 0 ? this.O[1] : this.O[0];
                    }
                }
                if (i >= 0) {
                    i3 = i;
                }
            }
            if (i3 < 0) {
                i3 = 0;
            }
            int[] iArr = this.z;
            if (iArr[i2] != i3) {
                iArr[i2] = i3;
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b */
    /* JADX WARN: Code duplicated, block: B:14:0x0023 */
    private int B(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            return 17;
                        }
                        return 3;
                    }
                    if ((this.m & 262144) != 0) {
                        return 0;
                    }
                }
                return 2;
            }
            if ((this.m & 262144) == 0) {
                return 0;
            }
            return 1;
        }
        if (i2 == 1) {
            if (i == 17) {
                if ((this.m & 524288) == 0) {
                    return 2;
                }
                return 3;
            }
            if (i == 33) {
                return 0;
            }
            if (i == 66) {
                if ((this.m & 524288) == 0) {
                    return 3;
                }
                return 2;
            }
            if (i == 130) {
                return 1;
            }
        }
        return 17;
    }

    private void B1() {
        o.a aVarC = this.K.c();
        int iG = aVarC.g() - this.w;
        int iL = L() + iG;
        aVarC.B(iG, iL, iG, iL);
    }

    private void C0() {
        int i = this.m;
        if ((65600 & i) == 65536) {
            this.I.y(this.p, (i & 262144) != 0 ? -this.N : this.M + this.N);
        }
    }

    private void D0() {
        int i = this.m;
        if ((65600 & i) == 65536) {
            this.I.z(this.p, (i & 262144) != 0 ? this.M + this.N : -this.N);
        }
    }

    private void E0(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.l != null || this.g != null) {
            Log.e("GridLayoutManager", "Recycler information was not released, bug!");
        }
        this.l = wVar;
        this.g = b0Var;
        this.h = 0;
        this.i = 0;
    }

    private int F(View view) {
        return this.K.a().h(R(view));
    }

    private int F0(int i) {
        int iE;
        int i2 = this.m;
        if ((i2 & 64) == 0 && (i2 & 3) != 1 && (i <= 0 ? !(i >= 0 || this.K.a().p() || i >= (iE = this.K.a().e())) : !(this.K.a().o() || i <= (iE = this.K.a().d())))) {
            i = iE;
        }
        if (i == 0) {
            return 0;
        }
        s0(-i);
        if ((this.m & 3) == 1) {
            A1();
            return i;
        }
        int childCount = getChildCount();
        if ((this.m & 262144) == 0 ? i >= 0 : i <= 0) {
            b();
        } else {
            y0();
        }
        boolean z = getChildCount() > childCount;
        int childCount2 = getChildCount();
        if ((262144 & this.m) == 0 ? i >= 0 : i <= 0) {
            D0();
        } else {
            C0();
        }
        if (z | (getChildCount() < childCount2)) {
            y1();
        }
        this.b.invalidate();
        A1();
        return i;
    }

    private int G(int i) {
        int i2 = this.y;
        if (i2 != 0) {
            return i2;
        }
        int[] iArr = this.z;
        if (iArr == null) {
            return 0;
        }
        return iArr[i];
    }

    private int G0(int i) {
        if (i == 0) {
            return 0;
        }
        t0(-i);
        this.w += i;
        B1();
        this.b.invalidate();
        return i;
    }

    private void H0(int i, int i2, boolean z) {
        if ((this.m & 3) == 1) {
            F0(i);
            G0(i2);
            return;
        }
        if (this.c != 0) {
            i2 = i;
            i = i2;
        }
        if (z) {
            this.b.smoothScrollBy(i, i2);
        } else {
            this.b.scrollBy(i, i2);
            f();
        }
    }

    private void K0(View view, View view2, boolean z, int i, int i2) {
        if ((this.m & 64) != 0) {
            return;
        }
        int iO = o(view);
        int iN = N(view, view2);
        if (iO != this.p || iN != this.q) {
            this.p = iO;
            this.q = iN;
            this.t = 0;
            if ((this.m & 3) != 1) {
                e();
            }
            if (this.b.e()) {
                this.b.invalidate();
            }
        }
        if (view == null) {
            return;
        }
        if (!view.hasFocus() && this.b.hasFocus()) {
            view.requestFocus();
        }
        if ((this.m & 131072) == 0 && z) {
            return;
        }
        if (!I(view, view2, U) && i == 0 && i2 == 0) {
            return;
        }
        int[] iArr = U;
        H0(iArr[0] + i, iArr[1] + i2, z);
    }

    private int L() {
        int i = (this.m & 524288) != 0 ? 0 : this.G - 1;
        return H(i) + G(i);
    }

    private int R(View view) {
        return this.c == 0 ? T(view) : U(view);
    }

    private int S(View view) {
        return this.c == 0 ? U(view) : T(view);
    }

    private boolean a() {
        return this.I.a();
    }

    private void b() {
        this.I.b((this.m & 262144) != 0 ? (-this.N) - this.i : this.M + this.N + this.i);
    }

    private boolean d0(RecyclerView recyclerView, int i, Rect rect) {
        View viewFindViewByPosition = findViewByPosition(this.p);
        if (viewFindViewByPosition != null) {
            return viewFindViewByPosition.requestFocus(i, rect);
        }
        return false;
    }

    private int i(View view) {
        View viewFindContainingItemView;
        com.open.leanback.widget.a aVar = this.b;
        if (aVar == null || view == aVar || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return -1;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i) == viewFindContainingItemView) {
                return i;
            }
        }
        return -1;
    }

    private void j0() {
        this.K.b();
        this.K.c.x(getWidth());
        this.K.b.x(getHeight());
        this.K.c.t(getPaddingLeft(), getPaddingRight());
        this.K.b.t(getPaddingTop(), getPaddingBottom());
        this.M = this.K.a().i();
        this.w = 0;
    }

    private void l(boolean z, boolean z2, int i, int i2) {
        View viewFindViewByPosition = findViewByPosition(this.p);
        if (viewFindViewByPosition != null && z2) {
            M0(viewFindViewByPosition, false, i, i2);
        }
        if (viewFindViewByPosition != null && z && !viewFindViewByPosition.hasFocus()) {
            viewFindViewByPosition.requestFocus();
            return;
        }
        if (z || this.b.hasFocus()) {
            return;
        }
        if (viewFindViewByPosition == null || !viewFindViewByPosition.hasFocusable()) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                viewFindViewByPosition = getChildAt(i3);
                if (viewFindViewByPosition != null && viewFindViewByPosition.hasFocusable()) {
                    this.b.focusableViewAvailable(viewFindViewByPosition);
                    break;
                }
            }
        } else {
            this.b.focusableViewAvailable(viewFindViewByPosition);
        }
        if (z2 && viewFindViewByPosition != null && viewFindViewByPosition.hasFocus()) {
            M0(viewFindViewByPosition, false, i, i2);
        }
    }

    private void m() {
        q0.R(this.b, this.R);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0076 */
    /* JADX WARN: Code duplicated, block: B:36:0x008b */
    private boolean o0() {
        com.open.leanback.widget.d dVar;
        int iC = this.g.c();
        if (iC == 0) {
            this.p = -1;
            this.q = 0;
        } else {
            int i = this.p;
            if (i >= iC) {
                this.p = iC - 1;
                this.q = 0;
            } else if (i == -1 && iC > 0) {
                this.p = 0;
                this.q = 0;
            }
        }
        if (!this.g.b() && (dVar = this.I) != null && dVar.m() >= 0 && (this.m & 256) == 0 && this.I.r() == this.G) {
            z1();
            B1();
            this.I.F(this.D);
            return true;
        }
        this.m &= -257;
        com.open.leanback.widget.d dVar2 = this.I;
        if (dVar2 == null || this.G != dVar2.r()) {
            com.open.leanback.widget.d dVarG = com.open.leanback.widget.d.g(this.G);
            this.I = dVarG;
            dVarG.D(this.S);
            this.I.E((262144 & this.m) != 0);
        } else {
            if (((this.m & 262144) != 0) != this.I.u()) {
                com.open.leanback.widget.d dVarG2 = com.open.leanback.widget.d.g(this.G);
                this.I = dVarG2;
                dVarG2.D(this.S);
                this.I.E((262144 & this.m) != 0);
            }
        }
        j0();
        B1();
        this.I.F(this.D);
        detachAndScrapAttachedViews(this.l);
        this.I.A();
        this.K.a().n();
        this.K.a().m();
        return false;
    }

    private void r0(int i, int i2, int i3, int[] iArr) {
        View viewO = this.l.o(i);
        if (viewO != null) {
            e eVar = (e) viewO.getLayoutParams();
            Rect rect = T;
            calculateItemDecorationsForChild(viewO, rect);
            viewO.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + rect.left + rect.right, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin + rect.top + rect.bottom, ((ViewGroup.MarginLayoutParams) eVar).height));
            iArr[0] = t(viewO);
            iArr[1] = s(viewO);
            this.l.G(viewO);
        }
    }

    private boolean x0() {
        return this.I.v();
    }

    private void y0() {
        this.I.w((this.m & 262144) != 0 ? this.M + this.N + this.i : (-this.N) - this.i);
    }

    private void y1() {
        int i = (this.m & (-1025)) | (A0(false) ? 1024 : 0);
        this.m = i;
        if ((i & 1024) != 0) {
            m();
        }
    }

    private void z0(boolean z) {
        if (z) {
            if (g0()) {
                return;
            }
        } else if (f0()) {
            return;
        }
        f fVar = this.s;
        if (fVar == null) {
            this.b.stopScroll();
            f fVar2 = new f(z ? 1 : -1, this.G > 1);
            this.t = 0;
            startSmoothScroll(fVar2);
            return;
        }
        if (z) {
            fVar.e();
        } else {
            fVar.d();
        }
    }

    private void z1() {
        this.K.c.x(getWidth());
        this.K.b.x(getHeight());
        this.K.c.t(getPaddingLeft(), getPaddingRight());
        this.K.b.t(getPaddingTop(), getPaddingBottom());
        this.M = this.K.a().i();
    }

    public int A() {
        return this.L.a().d();
    }

    void A1() {
        int iM;
        int iP;
        int iC;
        int iC2;
        int iJ;
        int iR;
        int iL;
        int iR2;
        if (this.g.c() == 0) {
            return;
        }
        if ((this.m & 262144) == 0) {
            iM = this.I.p();
            iC2 = this.g.c() - 1;
            iP = this.I.m();
            iC = 0;
        } else {
            iM = this.I.m();
            iP = this.I.p();
            iC = this.g.c() - 1;
            iC2 = 0;
        }
        if (iM < 0 || iP < 0) {
            return;
        }
        boolean z = iM == iC2;
        boolean z2 = iP == iC;
        if (z || !this.K.a().o() || z2 || !this.K.a().p()) {
            if (z) {
                iJ = this.I.j(true, U);
                View viewFindViewByPosition = findViewByPosition(U[1]);
                iR = R(viewFindViewByPosition);
                int[] iArrH = ((e) viewFindViewByPosition.getLayoutParams()).h();
                if (iArrH != null && iArrH.length > 0) {
                    iR += iArrH[iArrH.length - 1] - iArrH[0];
                }
            } else {
                iJ = Integer.MAX_VALUE;
                iR = Integer.MAX_VALUE;
            }
            if (z2) {
                iL = this.I.l(false, U);
                iR2 = R(findViewByPosition(U[1]));
            } else {
                iL = Integer.MIN_VALUE;
                iR2 = Integer.MIN_VALUE;
            }
            this.K.a().B(iL, iJ, iR2, iR);
        }
    }

    int B0(boolean z, int i) {
        com.open.leanback.widget.d dVar = this.I;
        if (dVar == null) {
            return i;
        }
        int i2 = this.p;
        int iS = i2 != -1 ? dVar.s(i2) : -1;
        int childCount = getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount && i != 0; i3++) {
            int i4 = i > 0 ? i3 : (childCount - 1) - i3;
            View childAt = getChildAt(i4);
            if (c(childAt)) {
                int iN = n(i4);
                int iS2 = this.I.s(iN);
                if (iS == -1) {
                    i2 = iN;
                    view = childAt;
                    iS = iS2;
                } else if (iS2 == iS && ((i > 0 && iN > i2) || (i < 0 && iN < i2))) {
                    i = i > 0 ? i - 1 : i + 1;
                    i2 = iN;
                    view = childAt;
                }
            }
        }
        if (view != null) {
            if (z) {
                if (hasFocus()) {
                    this.m |= 32;
                    view.requestFocus();
                    this.m &= -33;
                }
                this.p = i2;
                this.q = 0;
            } else {
                L0(view, true);
            }
        }
        return i;
    }

    int H(int i) {
        int iG = 0;
        if ((this.m & 524288) != 0) {
            for (int i2 = this.G - 1; i2 > i; i2--) {
                iG += G(i2) + this.E;
            }
            return iG;
        }
        int iG2 = 0;
        while (iG < i) {
            iG2 += G(iG) + this.E;
            iG++;
        }
        return iG2;
    }

    boolean I(View view, View view2, int[] iArr) {
        int i = this.J;
        return (i == 1 || i == 2) ? C(view, iArr) : q(view, view2, iArr);
    }

    void I0(int i, int i2, boolean z, int i3) {
        this.u = i3;
        View viewFindViewByPosition = findViewByPosition(i);
        boolean z2 = !isSmoothScrolling();
        if (z2 && !this.b.isLayoutRequested() && viewFindViewByPosition != null && o(viewFindViewByPosition) == i) {
            this.m |= 32;
            L0(viewFindViewByPosition, z);
            this.m &= -33;
            return;
        }
        int i4 = this.m;
        if ((i4 & 512) == 0 || (i4 & 64) != 0) {
            this.p = i;
            this.q = i2;
            this.t = Integer.MIN_VALUE;
            return;
        }
        if (z && !this.b.isLayoutRequested()) {
            this.p = i;
            this.q = i2;
            this.t = Integer.MIN_VALUE;
            if (!h0()) {
                Log.w(P(), "setSelectionSmooth should not be called before first layout pass");
                return;
            }
            int iT1 = t1(i);
            if (iT1 != this.p) {
                this.p = iT1;
                this.q = 0;
                return;
            }
            return;
        }
        if (!z2) {
            s1();
            this.b.stopScroll();
        }
        if (!this.b.isLayoutRequested() && viewFindViewByPosition != null && o(viewFindViewByPosition) == i) {
            this.m |= 32;
            L0(viewFindViewByPosition, z);
            this.m &= -33;
        } else {
            this.p = i;
            this.q = i2;
            this.t = Integer.MIN_VALUE;
            this.m |= 256;
            requestLayout();
        }
    }

    public int K() {
        return this.p;
    }

    void L0(View view, boolean z) {
        J0(view, view == null ? null : view.findFocus(), z);
    }

    int M() {
        int i;
        int left;
        int right;
        if (this.c == 1) {
            i = -getHeight();
            if (getChildCount() <= 0 || (left = getChildAt(0).getTop()) >= 0) {
                return i;
            }
        } else {
            if ((this.m & 262144) != 0) {
                int width = getWidth();
                return (getChildCount() <= 0 || (right = getChildAt(0).getRight()) <= width) ? width : right;
            }
            i = -getWidth();
            if (getChildCount() <= 0 || (left = getChildAt(0).getLeft()) >= 0) {
                return i;
            }
        }
        return i + left;
    }

    void M0(View view, boolean z, int i, int i2) {
        K0(view, view == null ? null : view.findFocus(), z, i, i2);
    }

    void N0(int i) {
        this.v = i;
        if (i != -1) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                getChildAt(i2).setVisibility(this.v);
            }
        }
    }

    public int O() {
        return this.q;
    }

    void O0(int i) {
        int i2 = this.N;
        if (i2 == i) {
            return;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("ExtraLayoutSpace must >= 0");
        }
        this.N = i;
        requestLayout();
    }

    String P() {
        return "GridLayoutManager:" + this.b.getId();
    }

    public void P0(boolean z, boolean z2) {
        this.m = (z ? 2048 : 0) | (this.m & (-6145)) | (z2 ? 4096 : 0);
    }

    public int Q() {
        return this.C;
    }

    public void Q0(boolean z, boolean z2) {
        this.m = (z ? 8192 : 0) | (this.m & (-24577)) | (z2 ? 16384 : 0);
    }

    public void R0(int i) {
        this.J = i;
    }

    void S0(boolean z) {
        this.m = (z ? 32768 : 0) | (this.m & (-32769));
    }

    public void T0(boolean z) {
        this.d = z;
    }

    public void U0(boolean z) {
        this.e = z;
    }

    protected View V(int i) {
        return this.l.o(i);
    }

    public void V0(int i) {
        this.F = i;
    }

    int W(View view) {
        return this.f.d(view);
    }

    public void W0(int i) {
        if (this.c == 0) {
            this.B = i;
            this.D = i;
        } else {
            this.B = i;
            this.E = i;
        }
    }

    int X(View view) {
        return this.f.g(view);
    }

    public void X0(int i) {
        this.L.a().f(i);
        u1();
    }

    int Y(View view) {
        Rect rect = T;
        getDecoratedBoundsWithMargins(view, rect);
        return this.c == 0 ? rect.width() : rect.height();
    }

    public void Y0(float f2) {
        this.L.a().g(f2);
        u1();
    }

    public int Z() {
        return this.K.a().j();
    }

    public void Z0(boolean z) {
        this.L.a().h(z);
        u1();
    }

    public int a0() {
        return this.K.a().k();
    }

    public void a1(int i) {
        this.L.a().i(i);
        u1();
    }

    public float b0() {
        return this.K.a().l();
    }

    public void b1(int i) {
        this.B = i;
        this.C = i;
        this.E = i;
        this.D = i;
    }

    boolean c0(RecyclerView recyclerView, int i, Rect rect) {
        int i2 = this.J;
        return (i2 == 1 || i2 == 2) ? e0(recyclerView, i, rect) : d0(recyclerView, i, rect);
    }

    public void c1(boolean z) {
        int i = this.m;
        if (((i & 512) != 0) != z) {
            this.m = (i & (-513)) | (z ? 512 : 0);
            requestLayout();
        }
    }

    public boolean canScrollHorizontally() {
        if (this.d) {
            return false;
        }
        return this.c == 0 || this.G > 1;
    }

    public boolean canScrollVertically() {
        if (this.e) {
            return false;
        }
        return this.c == 1 || this.G > 1;
    }

    public void collectInitialPrefetchPositions(int i, RecyclerView.p.c cVar) {
        int i2 = this.b.l;
        if (i == 0 || i2 == 0) {
            return;
        }
        int iMax = Math.max(0, Math.min(this.p - ((i2 - 1) / 2), i - i2));
        for (int i3 = iMax; i3 < i && i3 < iMax + i2; i3++) {
            cVar.a(i3, 0);
        }
    }

    public void d1(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        this.H = i;
    }

    void e() {
        if (this.n != null || i0()) {
            int i = this.p;
            View viewFindViewByPosition = i == -1 ? null : findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                RecyclerView.f0 childViewHolder = this.b.getChildViewHolder(viewFindViewByPosition);
                i iVar = this.n;
                if (iVar != null) {
                    iVar.a(this.b, viewFindViewByPosition, this.p, childViewHolder == null ? -1L : childViewHolder.getItemId());
                }
                j(this.b, childViewHolder, this.p, this.q);
            } else {
                i iVar2 = this.n;
                if (iVar2 != null) {
                    iVar2.a(this.b, null, -1, -1L);
                }
                j(this.b, null, -1, 0);
            }
            if ((this.m & 3) == 1 || this.b.isLayoutRequested()) {
                return;
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (getChildAt(i2).isLayoutRequested()) {
                    m();
                    return;
                }
            }
        }
    }

    public void f1(i iVar) {
        this.n = iVar;
    }

    public void g1(j jVar) {
        if (jVar == null) {
            this.o = null;
            return;
        }
        ArrayList<j> arrayList = this.o;
        if (arrayList == null) {
            this.o = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.o.add(jVar);
    }

    public RecyclerView.q generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    public RecyclerView.q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof RecyclerView.q) {
            return new e((RecyclerView.q) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public int getColumnCountForAccessibility(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        com.open.leanback.widget.d dVar;
        return (this.c != 1 || (dVar = this.I) == null) ? super.getColumnCountForAccessibility(wVar, b0Var) : dVar.r();
    }

    public int getRowCountForAccessibility(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        com.open.leanback.widget.d dVar;
        return (this.c != 0 || (dVar = this.I) == null) ? super.getRowCountForAccessibility(wVar, b0Var) : dVar.r();
    }

    void h() {
        List listK = this.l.k();
        int size = listK.size();
        if (size == 0) {
            return;
        }
        int[] iArr = this.k;
        if (iArr == null || size > iArr.length) {
            int length = iArr == null ? 16 : iArr.length;
            while (length < size) {
                length <<= 1;
            }
            this.k = new int[length];
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int adapterPosition = ((RecyclerView.f0) listK.get(i2)).getAdapterPosition();
            if (adapterPosition >= 0) {
                this.k[i] = adapterPosition;
                i++;
            }
        }
        if (i > 0) {
            Arrays.sort(this.k, 0, i);
            this.I.h(this.k, i, this.j);
        }
        this.j.clear();
    }

    protected boolean h0() {
        return this.I != null;
    }

    public void h1(boolean z) {
        int i = this.m;
        if (((i & 65536) != 0) != z) {
            this.m = (i & (-65537)) | (z ? 65536 : 0);
            if (z) {
                requestLayout();
            }
        }
    }

    boolean i0() {
        ArrayList<j> arrayList = this.o;
        return arrayList != null && arrayList.size() > 0;
    }

    public void i1(int i) {
        if (i >= 0 || i == -2) {
            this.x = i;
            return;
        }
        throw new IllegalArgumentException("Invalid row height: " + i);
    }

    void j(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
        ArrayList<j> arrayList = this.o;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.o.get(size).a(recyclerView, f0Var, i, i2);
        }
    }

    public void j1(boolean z) {
        int i;
        int i2 = this.m;
        if (((i2 & 131072) != 0) != z) {
            int i3 = (i2 & (-131073)) | (z ? 131072 : 0);
            this.m = i3;
            if ((i3 & 131072) == 0 || this.J != 0 || (i = this.p) == -1) {
                return;
            }
            I0(i, this.q, true, this.u);
        }
    }

    void k(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
        ArrayList<j> arrayList = this.o;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.o.get(size).b(recyclerView, f0Var, i, i2);
        }
    }

    boolean k0(int i) {
        RecyclerView.f0 f0VarFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(i);
        return f0VarFindViewHolderForAdapterPosition != null && f0VarFindViewHolderForAdapterPosition.itemView.getLeft() >= 0 && f0VarFindViewHolderForAdapterPosition.itemView.getRight() <= this.b.getWidth() && f0VarFindViewHolderForAdapterPosition.itemView.getTop() >= 0 && f0VarFindViewHolderForAdapterPosition.itemView.getBottom() <= this.b.getHeight();
    }

    public boolean l0() {
        return (this.m & 131072) != 0;
    }

    public void l1(int i, int i2, boolean z, int i3) {
        if ((this.p == i || i == -1) && i2 == this.q && i3 == this.u) {
            return;
        }
        I0(i, i2, z, i3);
    }

    boolean m0() {
        return (this.m & 64) != 0;
    }

    void n0(int i, View view, int i2, int i3, int i4) {
        int iG;
        int i5;
        int iS = this.c == 0 ? s(view) : t(view);
        int i6 = this.y;
        if (i6 > 0) {
            iS = Math.min(iS, i6);
        }
        int i7 = this.F;
        int i8 = i7 & 112;
        int absoluteGravity = (this.m & 786432) != 0 ? Gravity.getAbsoluteGravity(i7 & 8388615, 1) : i7 & 7;
        int i9 = this.c;
        if ((i9 != 0 || i8 != 48) && (i9 != 1 || absoluteGravity != 3)) {
            if ((i9 == 0 && i8 == 80) || (i9 == 1 && absoluteGravity == 5)) {
                iG = G(i) - iS;
            } else if ((i9 == 0 && i8 == 16) || (i9 == 1 && absoluteGravity == 1)) {
                iG = (G(i) - iS) / 2;
            }
            i4 += iG;
        }
        if (this.c == 0) {
            i5 = iS + i4;
        } else {
            int i10 = iS + i4;
            int i11 = i4;
            i4 = i2;
            i2 = i11;
            i5 = i3;
            i3 = i10;
        }
        e eVar = (e) view.getLayoutParams();
        layoutDecoratedWithMargins(view, i2, i4, i3, i5);
        Rect rect = T;
        super.getDecoratedBoundsWithMargins(view, rect);
        eVar.w(i2 - rect.left, i4 - rect.top, rect.right - i3, rect.bottom - i5);
        v1(view);
    }

    public void o1(int i) {
        if (this.c == 1) {
            this.C = i;
            this.D = i;
        } else {
            this.C = i;
            this.E = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        if (hVar != null) {
            d();
            this.p = -1;
            this.t = 0;
            this.P.b();
        }
        if (hVar2 instanceof com.open.leanback.widget.c) {
            this.Q = (com.open.leanback.widget.c) hVar2;
        } else {
            this.Q = null;
        }
        super.onAdapterChanged(hVar, hVar2);
    }

    public View onInterceptFocusSearch(View view, int i) {
        View viewFindNextFocus;
        View viewFindNextFocus2;
        if ((this.m & 32768) != 0) {
            return view;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (i == 2 || i == 1) {
            if (canScrollVertically()) {
                viewFindNextFocus = focusFinder.findNextFocus(this.b, view, i == 2 ? 130 : 33);
            } else {
                viewFindNextFocus = null;
            }
            if (canScrollHorizontally()) {
                viewFindNextFocus2 = focusFinder.findNextFocus(this.b, view, (getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17);
            } else {
                viewFindNextFocus2 = viewFindNextFocus;
            }
        } else {
            viewFindNextFocus2 = focusFinder.findNextFocus(this.b, view, i);
        }
        if (viewFindNextFocus2 != null) {
            return viewFindNextFocus2;
        }
        if (this.b.getDescendantFocusability() == 393216) {
            return this.b.getParent().focusSearch(view, i);
        }
        int iB = B(i);
        boolean z = this.b.getScrollState() != 0;
        if (iB == 1) {
            if (z || (this.m & 4096) == 0) {
                viewFindNextFocus2 = view;
            }
            if ((this.m & 131072) != 0 && !g0()) {
                z0(true);
                viewFindNextFocus2 = view;
            }
        } else if (iB == 0) {
            if (z || (this.m & 2048) == 0) {
                viewFindNextFocus2 = view;
            }
            if ((this.m & 131072) != 0 && !f0()) {
                z0(false);
                viewFindNextFocus2 = view;
            }
        } else if (iB == 3) {
        }
        if (viewFindNextFocus2 != null) {
            return viewFindNextFocus2;
        }
        View viewFocusSearch = this.b.getParent().focusSearch(view, i);
        if (viewFocusSearch != null) {
            return viewFocusSearch;
        }
        return view != null ? view : this.b;
    }

    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        com.open.leanback.widget.d dVar;
        int i3;
        if (this.p != -1 && (dVar = this.I) != null && dVar.m() >= 0 && (i3 = this.t) != Integer.MIN_VALUE && i <= this.p + i3) {
            this.t = i3 + i2;
        }
        this.P.b();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        int i4;
        int i5 = this.p;
        if (i5 != -1 && (i4 = this.t) != Integer.MIN_VALUE) {
            int i6 = i5 + i4;
            if (i <= i6 && i6 < i + i3) {
                this.t = i4 + (i2 - i);
            } else if (i < i6 && i2 > i6 - i3) {
                this.t = i4 - i3;
            } else if (i > i6 && i2 < i6) {
                this.t = i4 + i3;
            }
        }
        this.P.b();
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        com.open.leanback.widget.d dVar;
        int i3;
        int i4;
        int i5;
        if (this.p != -1 && (dVar = this.I) != null && dVar.m() >= 0 && (i3 = this.t) != Integer.MIN_VALUE && i <= (i5 = (i4 = this.p) + i3)) {
            if (i + i2 > i5) {
                this.p = i4 + i3 + (i - i5);
                this.t = Integer.MIN_VALUE;
            } else {
                this.t = i3 - i2;
            }
        }
        this.P.b();
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int iD;
        int iE;
        int i;
        int i2;
        int i3;
        if (this.G != 0 && b0Var.c() >= 0) {
            if ((this.m & 64) != 0 && getChildCount() > 0) {
                this.m |= 128;
                return;
            }
            int i4 = this.m;
            if ((i4 & 512) == 0) {
                d();
                removeAndRecycleAllViews(wVar);
                return;
            }
            this.m = (i4 & (-4)) | 1;
            E0(wVar, b0Var);
            int iMax = Integer.MIN_VALUE;
            if (b0Var.h()) {
                w1();
                int childCount = getChildCount();
                if (this.I != null && childCount > 0) {
                    int oldPosition = this.b.getChildViewHolder(getChildAt(0)).getOldPosition();
                    int oldPosition2 = this.b.getChildViewHolder(getChildAt(childCount - 1)).getOldPosition();
                    int iMin = Integer.MAX_VALUE;
                    for (int i5 = 0; i5 < childCount; i5++) {
                        View childAt = getChildAt(i5);
                        e eVar = (e) childAt.getLayoutParams();
                        int childAdapterPosition = this.b.getChildAdapterPosition(childAt);
                        if (eVar.c() || eVar.d() || childAt.isLayoutRequested() || ((!childAt.hasFocus() && this.p == eVar.a()) || ((childAt.hasFocus() && this.p != eVar.a()) || childAdapterPosition < oldPosition || childAdapterPosition > oldPosition2))) {
                            iMin = Math.min(iMin, X(childAt));
                            iMax = Math.max(iMax, W(childAt));
                        }
                    }
                    if (iMax > iMin) {
                        this.i = iMax - iMin;
                    }
                    b();
                    y0();
                }
                this.m &= -4;
                p0();
                return;
            }
            if (b0Var.j()) {
                x1();
            }
            boolean z = !isSmoothScrolling() && this.J == 0;
            int i6 = this.p;
            if (i6 != -1 && (i3 = this.t) != Integer.MIN_VALUE) {
                this.p = i6 + i3;
                this.q = 0;
            }
            this.t = 0;
            View viewFindViewByPosition = findViewByPosition(this.p);
            int i7 = this.p;
            int i8 = this.q;
            boolean zHasFocus = this.b.hasFocus();
            com.open.leanback.widget.d dVar = this.I;
            int iM = dVar != null ? dVar.m() : -1;
            com.open.leanback.widget.d dVar2 = this.I;
            int iP = dVar2 != null ? dVar2.p() : -1;
            if (this.c == 0) {
                iE = b0Var.d();
                iD = b0Var.e();
            } else {
                iD = b0Var.d();
                iE = b0Var.e();
            }
            if (o0()) {
                this.m |= 4;
                this.I.G(this.p);
                g();
            } else {
                int i9 = this.m & (-5);
                this.m = i9;
                this.m = (zHasFocus ? 16 : 0) | (i9 & (-17));
                if (z && (iM < 0 || (i = this.p) > iP || i < iM)) {
                    iM = this.p;
                    iP = iM;
                }
                this.I.G(iM);
                if (iP != -1) {
                    while (a() && findViewByPosition(iP) == null) {
                    }
                }
            }
            while (true) {
                A1();
                int iM2 = this.I.m();
                int iP2 = this.I.p();
                l(zHasFocus, z, -iE, -iD);
                b();
                y0();
                if (this.I.m() == iM2 && this.I.p() == iP2) {
                    break;
                }
            }
            D0();
            C0();
            if (b0Var.j()) {
                h();
            }
            int i10 = this.m;
            if ((i10 & 1024) != 0) {
                this.m = i10 & (-1025);
            } else {
                y1();
            }
            if (((this.m & 4) != 0 && ((i2 = this.p) != i7 || this.q != i8 || findViewByPosition(i2) != viewFindViewByPosition || (this.m & 8) != 0)) || (this.m & 20) == 16) {
                e();
            }
            f();
            if ((this.m & 64) != 0) {
                F0(M());
            }
            this.m &= -4;
            p0();
        }
    }

    public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        if ((this.m & 32768) == 0 && o(view) != -1 && (this.m & 35) == 0) {
            J0(view, view2, true);
        }
        return true;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof g) {
            g gVar = (g) parcelable;
            this.p = gVar.a;
            this.t = 0;
            this.P.f(gVar.b);
            this.m |= 256;
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        g gVar = new g();
        gVar.a = K();
        Bundle bundleI = this.P.i();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int iO = o(childAt);
            if (iO != -1) {
                bundleI = this.P.k(bundleI, childAt, iO);
            }
        }
        gVar.b = bundleI;
        return gVar;
    }

    public void p1(int i) {
        this.K.a().y(i);
    }

    public void q1(int i) {
        this.K.a().z(i);
    }

    int r(RecyclerView recyclerView, int i, int i2) {
        int iIndexOfChild;
        View viewFindViewByPosition = findViewByPosition(this.p);
        if (viewFindViewByPosition != null && i2 >= (iIndexOfChild = recyclerView.indexOfChild(viewFindViewByPosition))) {
            return i2 < i + (-1) ? ((iIndexOfChild + i) - 1) - i2 : iIndexOfChild;
        }
        return i2;
    }

    public void r1(float f2) {
        this.K.a().A(f2);
    }

    void s1() {
        d dVar = this.r;
        if (dVar != null) {
            dVar.a = true;
        }
    }

    public int scrollHorizontallyBy(int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if ((this.m & 512) == 0 || !h0()) {
            return 0;
        }
        E0(wVar, b0Var);
        this.m = (this.m & (-4)) | 2;
        int iF0 = this.c == 0 ? F0(i) : G0(i);
        p0();
        this.m &= -4;
        return iF0;
    }

    public int scrollVerticallyBy(int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if ((this.m & 512) == 0 || !h0()) {
            return 0;
        }
        this.m = (this.m & (-4)) | 2;
        E0(wVar, b0Var);
        int iF0 = this.c == 1 ? F0(i) : G0(i);
        p0();
        this.m &= -4;
        return iF0;
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            this.c = i;
            this.f = androidx.recyclerview.widget.i.b(this, i);
            this.K.d(i);
            this.L.b(i);
            this.m |= 256;
        }
    }

    int t1(int i) {
        c cVar = new c();
        cVar.setTargetPosition(i);
        startSmoothScroll(cVar);
        return cVar.getTargetPosition();
    }

    int u() {
        return this.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <E> E v(RecyclerView.f0 f0Var, Class<? extends E> cls) {
        com.open.leanback.widget.c cVar;
        com.open.leanback.widget.b bVarA;
        E e2 = f0Var instanceof com.open.leanback.widget.b ? (E) ((com.open.leanback.widget.b) f0Var).a(cls) : null;
        return (e2 != null || (cVar = this.Q) == null || (bVarA = cVar.a(f0Var.getItemViewType())) == null) ? e2 : (E) bVarA.a(cls);
    }

    void v0(boolean z, int i, Rect rect) {
        if (!z) {
            return;
        }
        int i2 = this.p;
        while (true) {
            View viewFindViewByPosition = findViewByPosition(i2);
            if (viewFindViewByPosition == null) {
                return;
            }
            if (viewFindViewByPosition.getVisibility() == 0 && viewFindViewByPosition.hasFocusable()) {
                viewFindViewByPosition.requestFocus();
                return;
            }
            i2++;
        }
    }

    public int w() {
        return this.J;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b */
    public void w0(int i) {
        int i2;
        if (this.c == 0) {
            if (i == 1) {
                i2 = 262144;
            } else {
                i2 = 0;
            }
        } else if (i == 1) {
            i2 = 524288;
        } else {
            i2 = 0;
        }
        int i3 = this.m;
        if ((786432 & i3) == i2) {
            return;
        }
        this.m = i2 | (i3 & (-786433)) | 256;
        this.K.c.w(i == 1);
    }

    public int x() {
        return this.B;
    }

    void x1() {
        com.open.leanback.widget.d.a aVarQ;
        this.j.clear();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            int oldPosition = this.b.getChildViewHolder(getChildAt(i)).getOldPosition();
            if (oldPosition >= 0 && (aVarQ = this.I.q(oldPosition)) != null) {
                this.j.put(oldPosition, aVarQ.a);
            }
        }
    }

    public int y() {
        return this.L.a().b();
    }

    public float z() {
        return this.L.a().c();
    }

    public GridLayoutManager(com.open.leanback.widget.a aVar) {
        this.b = aVar;
        setItemPrefetchEnabled(false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc */
    private boolean C(View view, int[] iArr) {
        View viewFindViewByPosition;
        int i;
        int iW;
        int iJ;
        int iO = o(view);
        int iX = X(view);
        int iW2 = W(view);
        int iG = this.K.a().g();
        int iC = this.K.a().c();
        int iS = this.I.s(iO);
        View viewFindViewByPosition2 = null;
        if (iX < iG) {
            if (this.J == 2) {
                View view2 = view;
                while (true) {
                    if (x0()) {
                        com.open.leanback.widget.d dVar = this.I;
                        l.d dVar2 = dVar.o(dVar.m(), iO)[iS];
                        View viewFindViewByPosition3 = findViewByPosition(dVar2.d(0));
                        if (iW2 - X(viewFindViewByPosition3) > iC) {
                            if (dVar2.g() > 2) {
                                viewFindViewByPosition = null;
                                viewFindViewByPosition2 = findViewByPosition(dVar2.d(2));
                                break;
                            }
                            viewFindViewByPosition = null;
                            viewFindViewByPosition2 = viewFindViewByPosition3;
                            break;
                        }
                        view2 = viewFindViewByPosition3;
                    } else {
                        viewFindViewByPosition = null;
                        viewFindViewByPosition2 = view2;
                        break;
                    }
                }
            } else {
                viewFindViewByPosition = null;
                viewFindViewByPosition2 = view;
            }
        } else if (iW2 > iC + iG) {
            if (this.J == 2) {
                do {
                    com.open.leanback.widget.d dVar3 = this.I;
                    l.d dVar4 = dVar3.o(iO, dVar3.p())[iS];
                    viewFindViewByPosition = findViewByPosition(dVar4.d(dVar4.g() - 1));
                    if (W(viewFindViewByPosition) - iX > iC) {
                        viewFindViewByPosition = null;
                        break;
                    }
                } while (a());
                if (viewFindViewByPosition == null) {
                    viewFindViewByPosition2 = view;
                }
            } else {
                viewFindViewByPosition = view;
            }
        } else {
            viewFindViewByPosition = null;
        }
        if (viewFindViewByPosition2 != null) {
            iW = X(viewFindViewByPosition2);
        } else {
            if (viewFindViewByPosition != null) {
                iW = W(viewFindViewByPosition);
                iG += iC;
            } else {
                i = 0;
            }
            if (viewFindViewByPosition2 != null) {
                view = viewFindViewByPosition2;
            } else if (viewFindViewByPosition != null) {
                view = viewFindViewByPosition;
            }
            iJ = J(view);
            if (i != 0 && iJ == 0) {
                return false;
            }
            iArr[0] = i;
            iArr[1] = iJ;
            return true;
        }
        i = iW - iG;
        if (viewFindViewByPosition2 != null) {
            view = viewFindViewByPosition2;
        } else if (viewFindViewByPosition != null) {
            view = viewFindViewByPosition;
        }
        iJ = J(view);
        if (i != 0) {
        }
        iArr[0] = i;
        iArr[1] = iJ;
        return true;
    }

    private int J(View view) {
        return this.K.c().h(S(view));
    }

    private int T(View view) {
        e eVar = (e) view.getLayoutParams();
        return eVar.m(view) + eVar.i();
    }

    private int U(View view) {
        e eVar = (e) view.getLayoutParams();
        return eVar.q(view) + eVar.j();
    }

    private boolean e0(RecyclerView recyclerView, int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        int iG = this.K.a().g();
        int iC = this.K.a().c() + iG;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && X(childAt) >= iG && W(childAt) <= iC && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    private void g() {
        com.open.leanback.widget.d.a aVarQ;
        int iS;
        int childCount = getChildCount();
        int iM = this.I.m();
        this.m &= -9;
        boolean z = false;
        int i = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (iM == o(childAt) && (aVarQ = this.I.q(iM)) != null) {
                int iH = (H(aVarQ.a) + this.K.c().g()) - this.w;
                int iX = X(childAt);
                int iY = Y(childAt);
                if (((e) childAt.getLayoutParams()).f()) {
                    this.m |= 8;
                    detachAndScrapView(childAt, this.l);
                    childAt = V(iM);
                    addView(childAt, i);
                }
                View view = childAt;
                q0(view);
                if (this.c == 0) {
                    iS = t(view);
                } else {
                    iS = s(view);
                }
                n0(aVarQ.a, view, iX, iX + iS, iH);
                if (iY == iS) {
                    i++;
                    iM++;
                    continue;
                }
            }
            z = true;
        }
        if (z) {
            int iP = this.I.p();
            for (int i2 = childCount - 1; i2 >= i; i2--) {
                detachAndScrapView(getChildAt(i2), this.l);
            }
            this.I.t(iM);
            if ((this.m & 65536) != 0) {
                b();
                int i3 = this.p;
                if (i3 >= 0 && i3 <= iP) {
                    while (this.I.p() < this.p) {
                        this.I.a();
                    }
                }
            } else {
                while (this.I.a() && this.I.p() < iP) {
                }
            }
        }
        A1();
        B1();
    }

    private int n(int i) {
        return o(getChildAt(i));
    }

    private int p(int i, View view, View view2) {
        int iN = N(view, view2);
        if (iN != 0) {
            e eVar = (e) view.getLayoutParams();
            return i + (eVar.h()[iN] - eVar.h()[0]);
        }
        return i;
    }

    private boolean q(View view, View view2, int[] iArr) {
        int iF = F(view);
        if (view2 != null) {
            iF = p(iF, view, view2);
        }
        int iJ = J(view);
        int i = iF + this.u;
        if (i == 0 && iJ == 0) {
            iArr[0] = 0;
            iArr[1] = 0;
            return false;
        }
        iArr[0] = i;
        iArr[1] = iJ;
        return true;
    }

    private void s0(int i) {
        int childCount = getChildCount();
        int i2 = 0;
        if (this.c == 1) {
            while (i2 < childCount) {
                getChildAt(i2).offsetTopAndBottom(i);
                i2++;
            }
        } else {
            while (i2 < childCount) {
                getChildAt(i2).offsetLeftAndRight(i);
                i2++;
            }
        }
    }

    private void t0(int i) {
        int childCount = getChildCount();
        int i2 = 0;
        if (this.c == 0) {
            while (i2 < childCount) {
                getChildAt(i2).offsetTopAndBottom(i);
                i2++;
            }
        } else {
            while (i2 < childCount) {
                getChildAt(i2).offsetLeftAndRight(i);
                i2++;
            }
        }
    }

    private void u1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            v1(getChildAt(i));
        }
    }

    private void v1(View view) {
        e eVar = (e) view.getLayoutParams();
        if (eVar.k() == null) {
            eVar.t(this.L.c.j(view));
            eVar.u(this.L.b.j(view));
            return;
        }
        eVar.g(this.c, view);
        if (this.c == 0) {
            eVar.u(this.L.b.j(view));
        } else {
            eVar.t(this.L.c.j(view));
        }
    }

    final int D(View view) {
        return ((e) view.getLayoutParams()).m(view);
    }

    final int E(View view) {
        return ((e) view.getLayoutParams()).o(view);
    }

    boolean c(View view) {
        if (view.getVisibility() == 0 && (!hasFocus() || view.hasFocusable())) {
            return true;
        }
        return false;
    }

    void f() {
        View viewFindViewByPosition;
        if (!i0()) {
            return;
        }
        int i = this.p;
        if (i == -1) {
            viewFindViewByPosition = null;
        } else {
            viewFindViewByPosition = findViewByPosition(i);
        }
        if (viewFindViewByPosition != null) {
            k(this.b, this.b.getChildViewHolder(viewFindViewByPosition), this.p, this.q);
        } else {
            i iVar = this.n;
            if (iVar != null) {
                iVar.a(this.b, null, -1, -1L);
            }
            k(this.b, null, -1, 0);
        }
    }

    boolean f0() {
        if (getItemCount() != 0 && this.b.findViewHolderForAdapterPosition(0) == null) {
            return false;
        }
        return true;
    }

    boolean g0() {
        int itemCount = getItemCount();
        if (itemCount == 0 || this.b.findViewHolderForAdapterPosition(itemCount - 1) != null) {
            return true;
        }
        return false;
    }

    public int getDecoratedBottom(View view) {
        return super.getDecoratedBottom(view) - ((e) view.getLayoutParams()).h;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        e eVar = (e) view.getLayoutParams();
        rect.left += eVar.e;
        rect.top += eVar.f;
        rect.right -= eVar.g;
        rect.bottom -= eVar.h;
    }

    public int getDecoratedLeft(View view) {
        return super.getDecoratedLeft(view) + ((e) view.getLayoutParams()).e;
    }

    public int getDecoratedRight(View view) {
        return super.getDecoratedRight(view) - ((e) view.getLayoutParams()).g;
    }

    public int getDecoratedTop(View view) {
        return super.getDecoratedTop(view) + ((e) view.getLayoutParams()).f;
    }

    public void onInitializeAccessibilityNodeInfo(RecyclerView.w wVar, RecyclerView.b0 b0Var, d0 d0Var) {
        boolean z;
        d0.a aVar;
        d0.a aVar2;
        E0(wVar, b0Var);
        int iC = b0Var.c();
        if ((this.m & 262144) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (iC > 1 && !k0(0)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.c == 0) {
                    if (z) {
                        aVar2 = d0.a.F;
                    } else {
                        aVar2 = d0.a.D;
                    }
                    d0Var.b(aVar2);
                } else {
                    d0Var.b(d0.a.C);
                }
            } else {
                d0Var.a(8192);
            }
            d0Var.Q(true);
        }
        if (iC > 1 && !k0(iC - 1)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.c == 0) {
                    if (z) {
                        aVar = d0.a.D;
                    } else {
                        aVar = d0.a.F;
                    }
                    d0Var.b(aVar);
                } else {
                    d0Var.b(d0.a.E);
                }
            } else {
                d0Var.a(4096);
            }
            d0Var.Q(true);
        }
        d0Var.L(d0.b.a(getRowCountForAccessibility(wVar, b0Var), getColumnCountForAccessibility(wVar, b0Var), isLayoutHierarchical(wVar, b0Var), getSelectionModeForAccessibility(wVar, b0Var)));
        p0();
    }

    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.w wVar, RecyclerView.b0 b0Var, View view, d0 d0Var) {
        int iS;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.I != null && (layoutParams instanceof e)) {
            int iA = ((e) layoutParams).a();
            if (iA >= 0) {
                iS = this.I.s(iA);
            } else {
                iS = -1;
            }
            if (iS < 0) {
                return;
            }
            int iR = iA / this.I.r();
            if (this.c == 0) {
                d0Var.M(d0.c.a(iS, 1, iR, 1, false, false));
            } else {
                d0Var.M(d0.c.a(iR, 1, iS, 1, false, false));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec */
    public void onMeasure(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i, int i2) {
        int size;
        int size2;
        int mode;
        int paddingLeft;
        int paddingRight;
        int i3;
        int i4;
        E0(wVar, b0Var);
        if (this.c == 0) {
            size2 = View.MeasureSpec.getSize(i);
            size = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i2);
            paddingLeft = getPaddingTop();
            paddingRight = getPaddingBottom();
        } else {
            size = View.MeasureSpec.getSize(i);
            size2 = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i);
            paddingLeft = getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int i5 = paddingLeft + paddingRight;
        this.A = size;
        int i6 = this.x;
        if (i6 == -2) {
            int i7 = this.H;
            if (i7 == 0) {
                i7 = 1;
            }
            this.G = i7;
            this.y = 0;
            int[] iArr = this.z;
            if (iArr == null || iArr.length != i7) {
                this.z = new int[i7];
            }
            if (this.g.h()) {
                w1();
            }
            A0(true);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    if (mode == 1073741824) {
                        size = this.A;
                    } else {
                        throw new IllegalStateException("wrong spec");
                    }
                } else {
                    size = L() + i5;
                }
            } else {
                size = Math.min(L() + i5, this.A);
            }
        } else if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalStateException("wrong spec");
                }
                i3 = this.H;
                if (i3 != 0) {
                    if (i3 == 0) {
                        this.y = i6;
                        int i8 = this.E;
                        this.G = (size + i8) / (i6 + i8);
                    } else if (i6 == 0) {
                        this.G = i3;
                        this.y = ((size - i5) - (this.E * (i3 - 1))) / i3;
                    } else {
                        this.G = i3;
                        this.y = i6;
                    }
                } else if (i3 == 0) {
                    this.y = i6;
                    int i9 = this.E;
                    this.G = (size + i9) / (i6 + i9);
                } else if (i6 == 0) {
                    this.G = i3;
                    this.y = ((size - i5) - (this.E * (i3 - 1))) / i3;
                } else {
                    this.G = i3;
                    this.y = i6;
                }
                if (mode == Integer.MIN_VALUE) {
                    int i10 = this.y;
                    int i11 = this.G;
                    i4 = (i10 * i11) + (this.E * (i11 - 1)) + i5;
                    if (i4 < size) {
                        size = i4;
                    }
                }
            } else {
                if (i6 == 0) {
                    i6 = size - i5;
                }
                this.y = i6;
                int i12 = this.H;
                if (i12 == 0) {
                    i12 = 1;
                }
                this.G = i12;
                size = (i6 * i12) + (this.E * (i12 - 1)) + i5;
            }
        } else {
            i3 = this.H;
            if (i3 != 0 && i6 == 0) {
                this.G = 1;
                this.y = size - i5;
            } else if (i3 == 0) {
                this.y = i6;
                int i13 = this.E;
                this.G = (size + i13) / (i6 + i13);
            } else if (i6 == 0) {
                this.G = i3;
                this.y = ((size - i5) - (this.E * (i3 - 1))) / i3;
            } else {
                this.G = i3;
                this.y = i6;
            }
            if (mode == Integer.MIN_VALUE) {
                int i14 = this.y;
                int i15 = this.G;
                i4 = (i14 * i15) + (this.E * (i15 - 1)) + i5;
                if (i4 < size) {
                    size = i4;
                }
            }
        }
        if (this.c == 0) {
            setMeasuredDimension(size2, size);
        } else {
            setMeasuredDimension(size, size2);
        }
        p0();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e */
    /* JADX WARN: Code duplicated, block: B:17:0x0031 */
    public boolean performAccessibilityAction(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i, Bundle bundle) {
        boolean z;
        if (!l0()) {
            return true;
        }
        E0(wVar, b0Var);
        if ((this.m & 262144) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.c == 0) {
                if (i == d0.a.D.b()) {
                    if (z) {
                        i = 4096;
                    } else {
                        i = 8192;
                    }
                } else if (i == d0.a.F.b()) {
                    if (!z) {
                        i = 4096;
                    } else {
                        i = 8192;
                    }
                }
            } else if (i == d0.a.C.b()) {
                i = 8192;
            } else if (i == d0.a.E.b()) {
                i = 4096;
            }
        }
        if (i != 4096) {
            if (i == 8192) {
                z0(false);
                B0(false, -1);
            }
        } else {
            z0(true);
            B0(false, 1);
        }
        p0();
        return true;
    }

    void q0(View view) {
        int iMakeMeasureSpec;
        int childMeasureSpec;
        int childMeasureSpec2;
        e eVar = (e) view.getLayoutParams();
        Rect rect = T;
        calculateItemDecorationsForChild(view, rect);
        int i = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + rect.left + rect.right;
        int i2 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin + rect.top + rect.bottom;
        if (this.x == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.y, 1073741824);
        }
        if (this.c == 0) {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i, ((ViewGroup.MarginLayoutParams) eVar).width);
            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i2, ((ViewGroup.MarginLayoutParams) eVar).height);
        } else {
            int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i2, ((ViewGroup.MarginLayoutParams) eVar).height);
            childMeasureSpec = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i, ((ViewGroup.MarginLayoutParams) eVar).width);
            childMeasureSpec2 = childMeasureSpec3;
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void removeAndRecycleAllViews(RecyclerView.w wVar) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            removeAndRecycleViewAt(childCount, wVar);
        }
    }

    int s(View view) {
        e eVar = (e) view.getLayoutParams();
        return getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
    }

    public void startSmoothScroll(RecyclerView.a0 a0Var) {
        s1();
        super.startSmoothScroll(a0Var);
        if (a0Var.isRunning() && (a0Var instanceof d)) {
            d dVar = (d) a0Var;
            this.r = dVar;
            if (dVar instanceof f) {
                this.s = (f) dVar;
                return;
            } else {
                this.s = null;
                return;
            }
        }
        this.r = null;
        this.s = null;
    }

    int t(View view) {
        e eVar = (e) view.getLayoutParams();
        return getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    void u0(RecyclerView.f0 f0Var) {
        int adapterPosition = f0Var.getAdapterPosition();
        if (adapterPosition != -1) {
            this.P.j(f0Var.itemView, adapterPosition);
        }
    }

    void w1() {
        if (getChildCount() > 0) {
            this.h = this.I.m() - ((e) getChildAt(0).getLayoutParams()).b();
        } else {
            this.h = 0;
        }
    }
}
