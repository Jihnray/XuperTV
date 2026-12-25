package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewParent f1252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewParent f1253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f1254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1255d;
    private int[] e;

    private boolean h(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentI;
        int i6;
        int i7;
        int[] iArr3;
        if (!m() || (viewParentI = i(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f1254c.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrJ = j();
            iArrJ[0] = 0;
            iArrJ[1] = 0;
            iArr3 = iArrJ;
        } else {
            iArr3 = iArr2;
        }
        i1.d(viewParentI, this.f1254c, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f1254c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public boolean c(int i, int i2, int[] iArr, int[] iArr2) {
        return d(i, i2, iArr, iArr2, 0);
    }

    public boolean f(int i, int i2, int i3, int i4, int[] iArr) {
        return h(i, i2, i3, i4, iArr, 0, null);
    }

    public boolean g(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return h(i, i2, i3, i4, iArr, i5, null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean p(int i) {
        return q(i, 0);
    }

    public void r() {
        s(0);
    }

    private ViewParent i(int i) {
        if (i == 0) {
            return this.f1252a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1253b;
    }

    private int[] j() {
        if (this.e == null) {
            this.e = new int[2];
        }
        return this.e;
    }

    private void o(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f1252a = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.f1253b = viewParent;
        }
    }

    public boolean m() {
        return this.f1255d;
    }

    public void n(boolean z2) {
        if (this.f1255d) {
            q0.l0(this.f1254c);
        }
        this.f1255d = z2;
    }

    public e0(View view) {
        this.f1254c = view;
    }

    public boolean a(float f2, float f3, boolean z2) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return i1.a(viewParentI, this.f1254c, f2, f3, z2);
    }

    public boolean b(float f2, float f3) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return i1.b(viewParentI, this.f1254c, f2, f3);
    }

    public boolean d(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentI;
        int i4;
        int i5;
        if (!m() || (viewParentI = i(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f1254c.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = j();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        i1.c(viewParentI, this.f1254c, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f1254c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public void e(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        h(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public boolean l(int i) {
        if (i(i) != null) {
            return true;
        }
        return false;
    }

    public boolean q(int i, int i2) {
        if (l(i2)) {
            return true;
        }
        if (m()) {
            View view = this.f1254c;
            for (ViewParent parent = this.f1254c.getParent(); parent != null; parent = parent.getParent()) {
                if (i1.f(parent, view, this.f1254c, i, i2)) {
                    o(i2, parent);
                    i1.e(parent, view, this.f1254c, i, i2);
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
            return false;
        }
        return false;
    }

    public void s(int i) {
        ViewParent viewParentI = i(i);
        if (viewParentI != null) {
            i1.g(viewParentI, this.f1254c, i);
            o(i, null);
        }
    }
}
