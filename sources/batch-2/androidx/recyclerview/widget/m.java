package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m extends RecyclerView.m {
    boolean g = true;

    @SuppressLint({"UnknownNullness"})
    public abstract boolean A(RecyclerView.f0 f0Var);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean B(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean C(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean D(RecyclerView.f0 f0Var);

    @SuppressLint({"UnknownNullness"})
    public void M(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void N(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void O(RecyclerView.f0 f0Var, boolean z) {
    }

    @SuppressLint({"UnknownNullness"})
    public void P(RecyclerView.f0 f0Var, boolean z) {
    }

    @SuppressLint({"UnknownNullness"})
    public void Q(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void R(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void S(RecyclerView.f0 f0Var) {
    }

    @SuppressLint({"UnknownNullness"})
    public void T(RecyclerView.f0 f0Var) {
    }

    public void U(boolean z) {
        this.g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i;
        int i2;
        return (cVar == null || ((i = cVar.a) == (i2 = cVar2.a) && cVar.f86b == cVar2.f86b)) ? A(f0Var) : C(f0Var, i, cVar.f86b, i2, cVar2.f86b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean b(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.f86b;
        if (f0Var2.shouldIgnore()) {
            int i5 = cVar.a;
            i2 = cVar.f86b;
            i = i5;
        } else {
            i = cVar2.a;
            i2 = cVar2.f86b;
        }
        return B(f0Var, f0Var2, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean c(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i = cVar.a;
        int i2 = cVar.f86b;
        View view = f0Var.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.a;
        int top = cVar2 == null ? view.getTop() : cVar2.f86b;
        if (f0Var.isRemoved() || (i == left && i2 == top)) {
            return D(f0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return C(f0Var, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean d(RecyclerView.f0 f0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i = cVar.a;
        int i2 = cVar2.a;
        if (i != i2 || cVar.f86b != cVar2.f86b) {
            return C(f0Var, i, cVar.f86b, i2, cVar2.f86b);
        }
        I(f0Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f(RecyclerView.f0 f0Var) {
        return !this.g || f0Var.isInvalid();
    }

    @SuppressLint({"UnknownNullness"})
    public final void E(RecyclerView.f0 f0Var) {
        M(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void F(RecyclerView.f0 f0Var) {
        N(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void G(RecyclerView.f0 f0Var, boolean z) {
        O(f0Var, z);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void H(RecyclerView.f0 f0Var, boolean z) {
        P(f0Var, z);
    }

    @SuppressLint({"UnknownNullness"})
    public final void I(RecyclerView.f0 f0Var) {
        Q(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void J(RecyclerView.f0 f0Var) {
        R(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void K(RecyclerView.f0 f0Var) {
        S(f0Var);
        h(f0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public final void L(RecyclerView.f0 f0Var) {
        T(f0Var);
    }
}
