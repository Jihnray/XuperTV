package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f149c;
    int d;
    int e;
    boolean h;
    boolean i;
    boolean a = true;
    int f = 0;
    int g = 0;

    boolean a(RecyclerView.b0 b0Var) {
        int i = this.f149c;
        return i >= 0 && i < b0Var.c();
    }

    View b(RecyclerView.w wVar) {
        View viewO = wVar.o(this.f149c);
        this.f149c += this.d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f148b + ", mCurrentPosition=" + this.f149c + ", mItemDirection=" + this.d + ", mLayoutDirection=" + this.e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }

    f() {
    }
}
