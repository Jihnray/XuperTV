package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class i {
    protected final RecyclerView.p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f151c;

    class a extends i {
        a(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.a.getWidth();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.a.getWidth() - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f151c);
            return this.f151c.right;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f151c);
            return this.f151c.left;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i) {
            this.a.offsetChildrenHorizontal(i);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).leftMargin;
        }
    }

    class b extends i {
        b(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.a.getHeight();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.a.getHeight() - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.a.getHeight() - this.a.getPaddingTop()) - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f151c);
            return this.f151c.bottom;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f151c);
            return this.f151c.top;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i) {
            this.a.offsetChildrenVertical(i);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).topMargin;
        }
    }

    /* synthetic */ i(RecyclerView.p pVar, a aVar) {
        this(pVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    private i(RecyclerView.p pVar) {
        this.f150b = Integer.MIN_VALUE;
        this.f151c = new Rect();
        this.a = pVar;
    }

    public static i a(RecyclerView.p pVar) {
        return new a(pVar);
    }

    public static i b(RecyclerView.p pVar, int i) {
        if (i == 0) {
            return a(pVar);
        }
        if (i == 1) {
            return c(pVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static i c(RecyclerView.p pVar) {
        return new b(pVar);
    }

    public int o() {
        if (Integer.MIN_VALUE == this.f150b) {
            return 0;
        }
        return n() - this.f150b;
    }

    public void s() {
        this.f150b = n();
    }
}
