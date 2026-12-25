package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import antlr.GrammarAnalyzer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.a0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f[] f99b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f100c;
    i d;
    private int e;
    private int f;
    private final androidx.recyclerview.widget.f g;
    private BitSet j;
    private boolean o;
    private boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f101q;
    private int r;
    private int[] w;
    private int a = -1;
    boolean h = false;
    boolean i = false;
    int k = -1;
    int l = Integer.MIN_VALUE;
    d m = new d();
    private int n = 2;
    private final Rect s = new Rect();
    private final b t = new b();
    private boolean u = false;
    private boolean v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f102x = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.g();
        }
    }

    class b {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f104c;
        boolean d;
        boolean e;
        int[] f;

        void c() {
            this.a = -1;
            this.f103b = Integer.MIN_VALUE;
            this.f104c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.f99b.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = fVarArr[i].p(Integer.MIN_VALUE);
            }
        }

        b() {
            c();
        }

        void a() {
            this.f103b = this.f104c ? StaggeredGridLayoutManager.this.f100c.i() : StaggeredGridLayoutManager.this.f100c.m();
        }

        void b(int i) {
            if (this.f104c) {
                this.f103b = StaggeredGridLayoutManager.this.f100c.i() - i;
            } else {
                this.f103b = StaggeredGridLayoutManager.this.f100c.m() + i;
            }
        }
    }

    public static class c extends RecyclerView.q {
        f e;
        boolean f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(int i, int i2) {
            super(i, i2);
        }

        public boolean g() {
            return this.f;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    static class d {
        int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f105b;

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0006a();
            int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f106b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f107c;
            boolean d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0006a implements Parcelable.Creator<a> {
                C0006a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
                public a[] newArray(int i) {
                    return new a[i];
                }
            }

            a(Parcel parcel) {
                this.a = parcel.readInt();
                this.f106b = parcel.readInt();
                this.d = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f107c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int a(int i) {
                int[] iArr = this.f107c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.a + ", mGapDir=" + this.f106b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.f107c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.f106b);
                parcel.writeInt(this.d ? 1 : 0);
                int[] iArr = this.f107c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f107c);
                }
            }

            a() {
            }
        }

        d() {
        }

        private int i(int i) {
            if (this.f105b == null) {
                return -1;
            }
            a aVarF = f(i);
            if (aVarF != null) {
                this.f105b.remove(aVarF);
            }
            int size = this.f105b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.f105b.get(i2).a >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            a aVar = this.f105b.get(i2);
            this.f105b.remove(i2);
            return aVar.a;
        }

        private void l(int i, int i2) {
            List<a> list = this.f105b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f105b.get(size);
                int i3 = aVar.a;
                if (i3 >= i) {
                    aVar.a = i3 + i2;
                }
            }
        }

        private void m(int i, int i2) {
            List<a> list = this.f105b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f105b.get(size);
                int i4 = aVar.a;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f105b.remove(size);
                    } else {
                        aVar.a = i4 - i2;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f105b == null) {
                this.f105b = new ArrayList();
            }
            int size = this.f105b.size();
            for (int i = 0; i < size; i++) {
                a aVar2 = this.f105b.get(i);
                if (aVar2.a == aVar.a) {
                    this.f105b.remove(i);
                }
                if (aVar2.a >= aVar.a) {
                    this.f105b.add(i, aVar);
                    return;
                }
            }
            this.f105b.add(aVar);
        }

        void b() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f105b = null;
        }

        void c(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[o(i)];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i) {
            List<a> list = this.f105b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f105b.get(size).a >= i) {
                        this.f105b.remove(size);
                    }
                }
            }
            return h(i);
        }

        public a e(int i, int i2, int i3, boolean z) {
            List<a> list = this.f105b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.f105b.get(i4);
                int i5 = aVar.a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || aVar.f106b == i3 || (z && aVar.d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i) {
            List<a> list = this.f105b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f105b.get(size);
                if (aVar.a == i) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        int h(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int i2 = i(i);
            if (i2 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int iMin = Math.min(i2 + 1, this.a.length);
            Arrays.fill(this.a, i, iMin, -1);
            return iMin;
        }

        void j(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            l(i, i2);
        }

        void k(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m(i, i2);
        }

        int o(int i) {
            int length = this.a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        void n(int i, f fVar) {
            c(i);
            this.a[i] = fVar.e;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109c;
        int[] d;
        int e;
        int[] f;
        List<d.a> g;
        boolean h;
        boolean i;
        boolean j;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        void a() {
            this.d = null;
            this.f109c = 0;
            this.a = -1;
            this.f108b = -1;
        }

        void b() {
            this.d = null;
            this.f109c = 0;
            this.e = 0;
            this.f = null;
            this.g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        e(Parcel parcel) {
            this.a = parcel.readInt();
            this.f108b = parcel.readInt();
            int i = parcel.readInt();
            this.f109c = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.d = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.e = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.h = parcel.readInt() == 1;
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.f108b);
            parcel.writeInt(this.f109c);
            if (this.f109c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }

        public e(e eVar) {
            this.f109c = eVar.f109c;
            this.a = eVar.a;
            this.f108b = eVar.f108b;
            this.d = eVar.d;
            this.e = eVar.e;
            this.f = eVar.f;
            this.h = eVar.h;
            this.i = eVar.i;
            this.j = eVar.j;
            this.g = eVar.g;
        }
    }

    class f {
        ArrayList<View> a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f110b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f111c = Integer.MIN_VALUE;
        int d = 0;
        final int e;

        int i(int i, int i2, boolean z) {
            return h(i, i2, false, false, z);
        }

        public View m(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.a.size() - 1;
                while (size >= 0) {
                    View view2 = this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.h && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.h && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.h && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.h && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        f(int i) {
            this.e = i;
        }

        void b(boolean z, int i) {
            int iL = z ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iL >= StaggeredGridLayoutManager.this.f100c.i()) {
                if (z || iL <= StaggeredGridLayoutManager.this.f100c.m()) {
                    if (i != Integer.MIN_VALUE) {
                        iL += i;
                    }
                    this.f111c = iL;
                    this.f110b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f111c = StaggeredGridLayoutManager.this.f100c.d(view);
            if (cVarN.f && (aVarF = StaggeredGridLayoutManager.this.m.f(cVarN.b())) != null && aVarF.f106b == 1) {
                this.f111c += aVarF.a(this.e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.a.get(0);
            c cVarN = n(view);
            this.f110b = StaggeredGridLayoutManager.this.f100c.g(view);
            if (cVarN.f && (aVarF = StaggeredGridLayoutManager.this.m.f(cVarN.b())) != null && aVarF.f106b == -1) {
                this.f110b -= aVarF.a(this.e);
            }
        }

        void e() {
            this.a.clear();
            q();
            this.d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.h ? i(this.a.size() - 1, -1, true) : i(0, this.a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.h ? i(0, this.a.size(), true) : i(this.a.size() - 1, -1, true);
        }

        int h(int i, int i2, boolean z, boolean z2, boolean z4) {
            int iM = StaggeredGridLayoutManager.this.f100c.m();
            int i3 = StaggeredGridLayoutManager.this.f100c.i();
            int i4 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.a.get(i);
                int iG = StaggeredGridLayoutManager.this.f100c.g(view);
                int iD = StaggeredGridLayoutManager.this.f100c.d(view);
                boolean z5 = false;
                boolean z6 = !z4 ? iG >= i3 : iG > i3;
                if (!z4 ? iD > iM : iD >= iM) {
                    z5 = true;
                }
                if (z6 && z5) {
                    if (z && z2) {
                        if (iG >= iM && iD <= i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iG < iM || iD > i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i += i4;
            }
            return -1;
        }

        public int j() {
            return this.d;
        }

        int k() {
            int i = this.f111c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            c();
            return this.f111c;
        }

        int l(int i) {
            int i2 = this.f111c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            c();
            return this.f111c;
        }

        int o() {
            int i = this.f110b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            d();
            return this.f110b;
        }

        int p(int i) {
            int i2 = this.f110b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            d();
            return this.f110b;
        }

        void q() {
            this.f110b = Integer.MIN_VALUE;
            this.f111c = Integer.MIN_VALUE;
        }

        void r(int i) {
            int i2 = this.f110b;
            if (i2 != Integer.MIN_VALUE) {
                this.f110b = i2 + i;
            }
            int i3 = this.f111c;
            if (i3 != Integer.MIN_VALUE) {
                this.f111c = i3 + i;
            }
        }

        void s() {
            int size = this.a.size();
            View viewRemove = this.a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.e = null;
            if (cVarN.d() || cVarN.c()) {
                this.d -= StaggeredGridLayoutManager.this.f100c.e(viewRemove);
            }
            if (size == 1) {
                this.f110b = Integer.MIN_VALUE;
            }
            this.f111c = Integer.MIN_VALUE;
        }

        void t() {
            View viewRemove = this.a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.e = null;
            if (this.a.size() == 0) {
                this.f111c = Integer.MIN_VALUE;
            }
            if (cVarN.d() || cVarN.c()) {
                this.d -= StaggeredGridLayoutManager.this.f100c.e(viewRemove);
            }
            this.f110b = Integer.MIN_VALUE;
        }

        void v(int i) {
            this.f110b = i;
            this.f111c = i;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.e = this;
            this.a.add(view);
            this.f111c = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.f110b = Integer.MIN_VALUE;
            }
            if (cVarN.d() || cVarN.c()) {
                this.d += StaggeredGridLayoutManager.this.f100c.e(view);
            }
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.e = this;
            this.a.add(0, view);
            this.f110b = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.f111c = Integer.MIN_VALUE;
            }
            if (cVarN.d() || cVarN.c()) {
                this.d += StaggeredGridLayoutManager.this.f100c.e(view);
            }
        }
    }

    private void N(int i, int i2) {
        for (int i3 = 0; i3 < this.a; i3++) {
            if (!this.f99b[i3].a.isEmpty()) {
                T(this.f99b[i3], i, i2);
            }
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i) {
        if (i == 1) {
            return (this.e != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.e != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i == 17) {
            return this.e == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.e == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.e == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.e == 0 ? 1 : Integer.MIN_VALUE;
    }

    void G(int i, RecyclerView.b0 b0Var) {
        int iT;
        int i2;
        if (i > 0) {
            iT = u();
            i2 = 1;
        } else {
            iT = t();
            i2 = -1;
        }
        this.g.a = true;
        R(iT, b0Var);
        M(i2);
        androidx.recyclerview.widget.f fVar = this.g;
        fVar.f149c = iT + fVar.d;
        fVar.f148b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        A(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        A(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        A(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        E(wVar, b0Var, true);
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        e eVar = this.f101q;
        if (eVar != null && eVar.h != z) {
            eVar.h = z;
        }
        this.h = z;
        requestLayout();
    }

    public void setSpanCount(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.a) {
            C();
            this.a = i;
            this.j = new BitSet(this.a);
            this.f99b = new f[this.a];
            for (int i2 = 0; i2 < this.a; i2++) {
                this.f99b[i2] = new f(i2);
            }
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025 */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 */
    /* JADX WARN: Code duplicated, block: B:19:0x002b */
    /* JADX WARN: Code duplicated, block: B:20:0x0036 */
    /* JADX WARN: Code duplicated, block: B:21:0x003c */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 */
    /* JADX WARN: Code duplicated, block: B:24:0x0044 */
    /* JADX WARN: Code duplicated, block: B:26:0x0048 */
    /* JADX WARN: Code duplicated, block: B:27:0x004d */
    /* JADX WARN: Code duplicated, block: B:29:0x0053 */
    /* JADX WARN: Code duplicated, block: B:31:? */
    private void A(int i, int i2, int i3) {
        int i4;
        int i5;
        int iU;
        int iU2 = this.i ? u() : t();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.m.h(i5);
            if (i3 != 1) {
                this.m.j(i, i2);
            } else if (i3 != 2) {
                this.m.k(i, i2);
            } else if (i3 == 8) {
                this.m.k(i, 1);
                this.m.j(i2, 1);
            }
            if (i4 <= iU2) {
                return;
            }
            if (this.i) {
                iU = t();
            } else {
                iU = u();
            }
            if (i5 <= iU) {
                requestLayout();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.m.h(i5);
        if (i3 != 1) {
            this.m.j(i, i2);
        } else if (i3 != 2) {
            this.m.k(i, i2);
        } else if (i3 == 8) {
            this.m.k(i, 1);
            this.m.j(i2, 1);
        }
        if (i4 <= iU2) {
            return;
        }
        if (this.i) {
            iU = t();
        } else {
            iU = u();
        }
        if (i5 <= iU) {
            requestLayout();
        }
    }

    private void D(View view, c cVar, boolean z) {
        if (cVar.f) {
            if (this.e == 1) {
                measureChildWithDecorationsAndMargin(view, this.r, RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
                return;
            } else {
                measureChildWithDecorationsAndMargin(view, RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.r, z);
                return;
            }
        }
        if (this.e == 1) {
            measureChildWithDecorationsAndMargin(view, RecyclerView.p.getChildMeasureSpec(this.f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
        } else {
            measureChildWithDecorationsAndMargin(view, RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.getChildMeasureSpec(this.f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x015a */
    private void E(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z) {
        boolean z2;
        e eVar;
        b bVar = this.t;
        if (!(this.f101q == null && this.k == -1) && b0Var.c() == 0) {
            removeAndRecycleAllViews(wVar);
            bVar.c();
            return;
        }
        boolean z4 = (bVar.e && this.k == -1 && this.f101q == null) ? false : true;
        if (z4) {
            bVar.c();
            if (this.f101q != null) {
                b(bVar);
            } else {
                resolveShouldLayoutReverse();
                bVar.f104c = this.i;
            }
            Q(b0Var, bVar);
            bVar.e = true;
        }
        if (this.f101q == null && this.k == -1 && (bVar.f104c != this.o || isLayoutRTL() != this.p)) {
            this.m.b();
            bVar.d = true;
        }
        if (getChildCount() > 0 && ((eVar = this.f101q) == null || eVar.f109c < 1)) {
            if (bVar.d) {
                for (int i = 0; i < this.a; i++) {
                    this.f99b[i].e();
                    int i2 = bVar.f103b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.f99b[i].v(i2);
                    }
                }
            } else if (z4 || this.t.f == null) {
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.f99b[i3].b(this.i, bVar.f103b);
                }
                this.t.d(this.f99b);
            } else {
                for (int i4 = 0; i4 < this.a; i4++) {
                    f fVar = this.f99b[i4];
                    fVar.e();
                    fVar.v(this.t.f[i4]);
                }
            }
        }
        detachAndScrapAttachedViews(wVar);
        this.g.a = false;
        this.u = false;
        S(this.d.n());
        R(bVar.a, b0Var);
        if (bVar.f104c) {
            M(-1);
            l(wVar, this.g, b0Var);
            M(1);
            androidx.recyclerview.widget.f fVar2 = this.g;
            fVar2.f149c = bVar.a + fVar2.d;
            l(wVar, fVar2, b0Var);
        } else {
            M(1);
            l(wVar, this.g, b0Var);
            M(-1);
            androidx.recyclerview.widget.f fVar3 = this.g;
            fVar3.f149c = bVar.a + fVar3.d;
            l(wVar, fVar3, b0Var);
        }
        L();
        if (getChildCount() > 0) {
            if (this.i) {
                r(wVar, b0Var, true);
                s(wVar, b0Var, false);
            } else {
                s(wVar, b0Var, true);
                r(wVar, b0Var, false);
            }
        }
        if (z && !b0Var.h()) {
            if (this.n != 0 && getChildCount() > 0 && (this.u || B() != null)) {
                removeCallbacks(this.f102x);
                z2 = g();
            }
        }
        if (b0Var.h()) {
            this.t.c();
        }
        this.o = bVar.f104c;
        this.p = isLayoutRTL();
        if (z2) {
            this.t.c();
            E(wVar, b0Var, false);
        }
    }

    private boolean F(int i) {
        if (this.e == 0) {
            return (i == -1) != this.i;
        }
        return ((i == -1) == this.i) == isLayoutRTL();
    }

    private void H(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.f99b[i].u(view);
        }
    }

    private void I(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.a || fVar.i) {
            return;
        }
        if (fVar.f148b == 0) {
            if (fVar.e == -1) {
                J(wVar, fVar.g);
                return;
            } else {
                K(wVar, fVar.f);
                return;
            }
        }
        if (fVar.e == -1) {
            int i = fVar.f;
            int iW = i - w(i);
            J(wVar, iW < 0 ? fVar.g : fVar.g - Math.min(iW, fVar.f148b));
        } else {
            int iX = x(fVar.g) - fVar.g;
            if (iX < 0) {
                iMin = fVar.f;
            } else {
                iMin = Math.min(iX, fVar.f148b) + fVar.f;
            }
            K(wVar, iMin);
        }
    }

    private void L() {
        if (this.d.k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float fE = this.d.e(childAt);
            if (fE >= fMax) {
                if (((c) childAt.getLayoutParams()).g()) {
                    fE = (fE * 1.0f) / this.a;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.f;
        int iRound = Math.round(fMax * this.a);
        if (this.d.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.d.n());
        }
        S(iRound);
        if (this.f == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            c cVar = (c) childAt2.getLayoutParams();
            if (!cVar.f) {
                if (isLayoutRTL() && this.e == 1) {
                    int i4 = this.a;
                    int i5 = cVar.e.e;
                    childAt2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = cVar.e.e;
                    int i7 = this.f * i6;
                    int i8 = i6 * i2;
                    if (this.e == 1) {
                        childAt2.offsetLeftAndRight(i7 - i8);
                    } else {
                        childAt2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    private void M(int i) {
        androidx.recyclerview.widget.f fVar = this.g;
        fVar.e = i;
        fVar.d = this.i != (i == -1) ? -1 : 1;
    }

    private boolean O(RecyclerView.b0 b0Var, b bVar) {
        bVar.a = this.o ? q(b0Var.c()) : m(b0Var.c());
        bVar.f103b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036 */
    /* JADX WARN: Code duplicated, block: B:18:0x004d */
    private void R(int i, RecyclerView.b0 b0Var) {
        int iN;
        int iN2;
        int iF;
        androidx.recyclerview.widget.f fVar = this.g;
        boolean z = false;
        fVar.f148b = 0;
        fVar.f149c = i;
        if (isSmoothScrolling() && (iF = b0Var.f()) != -1) {
            if (this.i == (iF < i)) {
                iN = this.f100c.n();
            } else {
                iN2 = this.f100c.n();
                iN = 0;
            }
            if (getClipToPadding()) {
                this.g.f = this.f100c.m() - iN2;
                this.g.g = this.f100c.i() + iN;
            } else {
                this.g.g = this.f100c.h() + iN;
                this.g.f = -iN2;
            }
            androidx.recyclerview.widget.f fVar2 = this.g;
            fVar2.h = false;
            fVar2.a = true;
            if (this.f100c.k() == 0 && this.f100c.h() == 0) {
                z = true;
            }
            fVar2.i = z;
        }
        iN = 0;
        iN2 = 0;
        if (getClipToPadding()) {
            this.g.f = this.f100c.m() - iN2;
            this.g.g = this.f100c.i() + iN;
        } else {
            this.g.g = this.f100c.h() + iN;
            this.g.f = -iN2;
        }
        androidx.recyclerview.widget.f fVar3 = this.g;
        fVar3.h = false;
        fVar3.a = true;
        if (this.f100c.k() == 0) {
            z = true;
        }
        fVar3.i = z;
    }

    private int U(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    private void a(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.f99b[i].a(view);
        }
    }

    private void b(b bVar) {
        e eVar = this.f101q;
        int i = eVar.f109c;
        if (i > 0) {
            if (i == this.a) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.f99b[i2].e();
                    e eVar2 = this.f101q;
                    int i3 = eVar2.d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += eVar2.i ? this.f100c.i() : this.f100c.m();
                    }
                    this.f99b[i2].v(i3);
                }
            } else {
                eVar.b();
                e eVar3 = this.f101q;
                eVar3.a = eVar3.f108b;
            }
        }
        e eVar4 = this.f101q;
        this.p = eVar4.j;
        setReverseLayout(eVar4.h);
        resolveShouldLayoutReverse();
        e eVar5 = this.f101q;
        int i4 = eVar5.a;
        if (i4 != -1) {
            this.k = i4;
            bVar.f104c = eVar5.i;
        } else {
            bVar.f104c = this.i;
        }
        if (eVar5.e > 1) {
            d dVar = this.m;
            dVar.a = eVar5.f;
            dVar.f105b = eVar5.g;
        }
    }

    private void e(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.e == 1) {
            if (cVar.f) {
                a(view);
                return;
            } else {
                cVar.e.a(view);
                return;
            }
        }
        if (cVar.f) {
            H(view);
        } else {
            cVar.e.u(view);
        }
    }

    private boolean h(f fVar) {
        if (this.i) {
            if (fVar.k() < this.f100c.i()) {
                ArrayList<View> arrayList = fVar.a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f;
            }
        } else if (fVar.o() > this.f100c.m()) {
            return !fVar.n(fVar.a.get(0)).f;
        }
        return false;
    }

    private d.a i(int i) {
        d.a aVar = new d.a();
        aVar.f107c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            aVar.f107c[i2] = i - this.f99b[i2].l(i);
        }
        return aVar;
    }

    private d.a j(int i) {
        d.a aVar = new d.a();
        aVar.f107c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            aVar.f107c[i2] = this.f99b[i2].p(i) - i;
        }
        return aVar;
    }

    private void k() {
        this.f100c = i.b(this, this.e);
        this.d = i.b(this, 1 - this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int l(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar, RecyclerView.b0 b0Var) {
        int i;
        int iV;
        f fVarZ;
        int iE;
        int i2;
        int iE2;
        int iE3;
        ?? r9 = 0;
        this.j.set(0, this.a, true);
        if (this.g.i) {
            i = fVar.e == 1 ? GrammarAnalyzer.NONDETERMINISTIC : Integer.MIN_VALUE;
        } else {
            i = fVar.e == 1 ? fVar.g + fVar.f148b : fVar.f - fVar.f148b;
        }
        N(fVar.e, i);
        int i3 = this.i ? this.f100c.i() : this.f100c.m();
        boolean z = false;
        while (fVar.a(b0Var) && (this.g.i || !this.j.isEmpty())) {
            View viewB = fVar.b(wVar);
            c cVar = (c) viewB.getLayoutParams();
            int iB = cVar.b();
            int iG = this.m.g(iB);
            boolean z2 = iG == -1;
            if (z2) {
                fVarZ = cVar.f ? this.f99b[r9] : z(fVar);
                this.m.n(iB, fVarZ);
            } else {
                fVarZ = this.f99b[iG];
            }
            f fVar2 = fVarZ;
            cVar.e = fVar2;
            if (fVar.e == 1) {
                addView(viewB);
            } else {
                addView(viewB, r9);
            }
            D(viewB, cVar, r9);
            if (fVar.e == 1) {
                int iV2 = cVar.f ? v(i3) : fVar2.l(i3);
                int iE4 = this.f100c.e(viewB) + iV2;
                if (z2 && cVar.f) {
                    d.a aVarI = i(iV2);
                    aVarI.f106b = -1;
                    aVarI.a = iB;
                    this.m.a(aVarI);
                }
                i2 = iE4;
                iE = iV2;
            } else {
                int iY = cVar.f ? y(i3) : fVar2.p(i3);
                iE = iY - this.f100c.e(viewB);
                if (z2 && cVar.f) {
                    d.a aVarJ = j(iY);
                    aVarJ.f106b = 1;
                    aVarJ.a = iB;
                    this.m.a(aVarJ);
                }
                i2 = iY;
            }
            if (cVar.f && fVar.d == -1) {
                if (z2) {
                    this.u = true;
                } else {
                    if (!(fVar.e == 1 ? c() : d())) {
                        d.a aVarF = this.m.f(iB);
                        if (aVarF != null) {
                            aVarF.d = true;
                        }
                        this.u = true;
                    }
                }
            }
            e(viewB, cVar, fVar);
            if (isLayoutRTL() && this.e == 1) {
                int i4 = cVar.f ? this.d.i() : this.d.i() - (((this.a - 1) - fVar2.e) * this.f);
                iE3 = i4;
                iE2 = i4 - this.d.e(viewB);
            } else {
                int iM = cVar.f ? this.d.m() : (fVar2.e * this.f) + this.d.m();
                iE2 = iM;
                iE3 = this.d.e(viewB) + iM;
            }
            if (this.e == 1) {
                layoutDecoratedWithMargins(viewB, iE2, iE, iE3, i2);
            } else {
                layoutDecoratedWithMargins(viewB, iE, iE2, i2, iE3);
            }
            if (cVar.f) {
                N(this.g.e, i);
            } else {
                T(fVar2, this.g.e, i);
            }
            I(wVar, this.g);
            if (this.g.h && viewB.hasFocusable()) {
                if (cVar.f) {
                    this.j.clear();
                } else {
                    this.j.set(fVar2.e, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            I(wVar, this.g);
        }
        if (this.g.e == -1) {
            iV = this.f100c.m() - y(this.f100c.m());
        } else {
            iV = v(this.f100c.i()) - this.f100c.i();
        }
        if (iV > 0) {
            return Math.min(fVar.f148b, iV);
        }
        return 0;
    }

    private void measureChildWithDecorationsAndMargin(View view, int i, int i2, boolean z) {
        calculateItemDecorationsForChild(view, this.s);
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.s;
        int iU = U(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.s;
        int iU2 = U(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z ? shouldReMeasureChild(view, iU, iU2, cVar) : shouldMeasureChild(view, iU, iU2, cVar)) {
            view.measure(iU, iU2);
        }
    }

    private void r(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z) {
        int i;
        int iV = v(Integer.MIN_VALUE);
        if (iV != Integer.MIN_VALUE && (i = this.f100c.i() - iV) > 0) {
            int i2 = i - (-scrollBy(-i, wVar, b0Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.f100c.r(i2);
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.e == 1 || !isLayoutRTL()) {
            this.i = this.h;
        } else {
            this.i = !this.h;
        }
    }

    private int v(int i) {
        int iL = this.f99b[0].l(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iL2 = this.f99b[i2].l(i);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int w(int i) {
        int iP = this.f99b[0].p(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iP2 = this.f99b[i2].p(i);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int x(int i) {
        int iL = this.f99b[0].l(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iL2 = this.f99b[i2].l(i);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int y(int i) {
        int iP = this.f99b[0].p(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iP2 = this.f99b[i2].p(i);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f z(androidx.recyclerview.widget.f fVar) {
        int i;
        int i2;
        int i3;
        if (F(fVar.e)) {
            i2 = this.a - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.a;
            i2 = 0;
            i3 = 1;
        }
        f fVar2 = null;
        if (fVar.e == 1) {
            int iM = this.f100c.m();
            int i4 = GrammarAnalyzer.NONDETERMINISTIC;
            while (i2 != i) {
                f fVar3 = this.f99b[i2];
                int iL = fVar3.l(iM);
                if (iL < i4) {
                    fVar2 = fVar3;
                    i4 = iL;
                }
                i2 += i3;
            }
            return fVar2;
        }
        int i5 = this.f100c.i();
        int i6 = Integer.MIN_VALUE;
        while (i2 != i) {
            f fVar4 = this.f99b[i2];
            int iP = fVar4.p(i5);
            if (iP > i6) {
                fVar2 = fVar4;
                i6 = iP;
            }
            i2 += i3;
        }
        return fVar2;
    }

    public void C() {
        this.m.b();
        requestLayout();
    }

    void S(int i) {
        this.f = i / this.a;
        this.r = View.MeasureSpec.makeMeasureSpec(i, this.d.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f101q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    boolean c() {
        int iL = this.f99b[0].l(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.f99b[i].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean checkLayoutParams(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.e != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        G(i, b0Var);
        int[] iArr = this.w;
        if (iArr == null || iArr.length < this.a) {
            this.w = new int[this.a];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            androidx.recyclerview.widget.f fVar = this.g;
            if (fVar.d == -1) {
                iL = fVar.f;
                iP = this.f99b[i4].p(iL);
            } else {
                iL = this.f99b[i4].l(fVar.g);
                iP = this.g.g;
            }
            int i5 = iL - iP;
            if (i5 >= 0) {
                this.w[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.w, 0, i3);
        for (int i6 = 0; i6 < i3 && this.g.a(b0Var); i6++) {
            cVar.a(this.g.f149c, this.w[i6]);
            androidx.recyclerview.widget.f fVar2 = this.g;
            fVar2.f149c += fVar2.d;
        }
    }

    boolean d() {
        int iP = this.f99b[0].p(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.f99b[i].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q generateDefaultLayoutParams() {
        return this.e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    View n(boolean z) {
        int iM = this.f100c.m();
        int i = this.f100c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iG = this.f100c.g(childAt);
            int iD = this.f100c.d(childAt);
            if (iD > iM && iG < i) {
                if (iD <= i || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    View o(boolean z) {
        int iM = this.f100c.m();
        int i = this.f100c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int iG = this.f100c.g(childAt);
            if (this.f100c.d(childAt) > iM && iG < i) {
                if (iG >= iM || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.m.b();
        for (int i = 0; i < this.a; i++) {
            this.f99b[i].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onItemsChanged(RecyclerView recyclerView) {
        this.m.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        A(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f101q = eVar;
            if (this.k != -1) {
                eVar.a();
                this.f101q.b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable onSaveInstanceState() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f101q != null) {
            return new e(this.f101q);
        }
        e eVar = new e();
        eVar.h = this.h;
        eVar.i = this.o;
        eVar.j = this.p;
        d dVar = this.m;
        if (dVar == null || (iArr = dVar.a) == null) {
            eVar.e = 0;
        } else {
            eVar.f = iArr;
            eVar.e = iArr.length;
            eVar.g = dVar.f105b;
        }
        if (getChildCount() > 0) {
            eVar.a = this.o ? u() : t();
            eVar.f108b = p();
            int i = this.a;
            eVar.f109c = i;
            eVar.d = new int[i];
            for (int i2 = 0; i2 < this.a; i2++) {
                if (this.o) {
                    iP = this.f99b[i2].l(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f100c.i();
                        iP -= iM;
                    }
                } else {
                    iP = this.f99b[i2].p(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f100c.m();
                        iP -= iM;
                    }
                }
                eVar.d[i2] = iP;
            }
        } else {
            eVar.a = -1;
            eVar.f108b = -1;
            eVar.f109c = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            g();
        }
    }

    int p() {
        View viewN = this.i ? n(true) : o(true);
        if (viewN == null) {
            return -1;
        }
        return getPosition(viewN);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void scrollToPosition(int i) {
        e eVar = this.f101q;
        if (eVar != null && eVar.a != i) {
            eVar.a();
        }
        this.k = i;
        this.l = Integer.MIN_VALUE;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.e) {
            return;
        }
        this.e = i;
        i iVar = this.f100c;
        this.f100c = this.d;
        this.d = iVar;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        g gVar = new g(recyclerView.getContext());
        gVar.setTargetPosition(i);
        startSmoothScroll(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean supportsPredictiveItemAnimations() {
        return this.f101q == null;
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.p.d properties = RecyclerView.p.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.a);
        setSpanCount(properties.f88b);
        setReverseLayout(properties.f89c);
        this.g = new androidx.recyclerview.widget.f();
        k();
    }

    private void J(RecyclerView.w wVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f100c.g(childAt) >= i && this.f100c.q(childAt) >= i) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f) {
                    for (int i2 = 0; i2 < this.a; i2++) {
                        if (this.f99b[i2].a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.a; i3++) {
                        this.f99b[i3].s();
                    }
                } else if (cVar.e.a.size() == 1) {
                    return;
                } else {
                    cVar.e.s();
                }
                removeAndRecycleView(childAt, wVar);
            } else {
                return;
            }
        }
    }

    private void K(RecyclerView.w wVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f100c.d(childAt) <= i && this.f100c.p(childAt) <= i) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f) {
                    for (int i2 = 0; i2 < this.a; i2++) {
                        if (this.f99b[i2].a.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.a; i3++) {
                        this.f99b[i3].t();
                    }
                } else if (cVar.e.a.size() == 1) {
                    return;
                } else {
                    cVar.e.t();
                }
                removeAndRecycleView(childAt, wVar);
            } else {
                return;
            }
        }
    }

    private void T(f fVar, int i, int i2) {
        int iJ = fVar.j();
        if (i == -1) {
            if (fVar.o() + iJ <= i2) {
                this.j.set(fVar.e, false);
            }
        } else if (fVar.k() - iJ >= i2) {
            this.j.set(fVar.e, false);
        }
    }

    private int computeScrollExtent(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return l.a(b0Var, this.f100c, o(!this.v), n(!this.v), this, this.v);
    }

    private int computeScrollOffset(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return l.b(b0Var, this.f100c, o(!this.v), n(!this.v), this, this.v, this.i);
    }

    private int computeScrollRange(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return l.c(b0Var, this.f100c, o(!this.v), n(!this.v), this, this.v);
    }

    private int f(int i) {
        boolean z;
        if (getChildCount() == 0) {
            if (!this.i) {
                return -1;
            }
            return 1;
        }
        if (i < t()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.i) {
            return -1;
        }
        return 1;
    }

    private int m(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private int q(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private void s(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z) {
        int iM;
        int iY = y(GrammarAnalyzer.NONDETERMINISTIC);
        if (iY != Integer.MAX_VALUE && (iM = iY - this.f100c.m()) > 0) {
            int iScrollBy = iM - scrollBy(iM, wVar, b0Var);
            if (z && iScrollBy > 0) {
                this.f100c.r(-iScrollBy);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088 */
    /* JADX WARN: Code duplicated, block: B:38:0x008a */
    View B() {
        byte b8;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z4;
        int childCount = getChildCount() - 1;
        BitSet bitSet = new BitSet(this.a);
        bitSet.set(0, this.a, true);
        int i3 = -1;
        if (this.e == 1 && isLayoutRTL()) {
            b8 = 1;
        } else {
            b8 = -1;
        }
        if (this.i) {
            i = -1;
        } else {
            i = childCount + 1;
            childCount = 0;
        }
        if (childCount < i) {
            i3 = 1;
        }
        while (childCount != i) {
            View childAt = getChildAt(childCount);
            c cVar = (c) childAt.getLayoutParams();
            if (bitSet.get(cVar.e.e)) {
                if (h(cVar.e)) {
                    return childAt;
                }
                bitSet.clear(cVar.e.e);
            }
            if (!cVar.f && (i2 = childCount + i3) != i) {
                View childAt2 = getChildAt(i2);
                if (this.i) {
                    int iD = this.f100c.d(childAt);
                    int iD2 = this.f100c.d(childAt2);
                    if (iD < iD2) {
                        return childAt;
                    }
                    if (iD == iD2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    int iG = this.f100c.g(childAt);
                    int iG2 = this.f100c.g(childAt2);
                    if (iG > iG2) {
                        return childAt;
                    }
                    if (iG == iG2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    if (cVar.e.e - ((c) childAt2.getLayoutParams()).e.e < 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (b8 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z2 != z4) {
                        return childAt;
                    }
                } else {
                    continue;
                }
            }
            childCount += i3;
        }
        return null;
    }

    boolean P(RecyclerView.b0 b0Var, b bVar) {
        int i;
        int iT;
        int iM;
        boolean z = false;
        if (!b0Var.h() && (i = this.k) != -1) {
            if (i >= 0 && i < b0Var.c()) {
                e eVar = this.f101q;
                if (eVar != null && eVar.a != -1 && eVar.f109c >= 1) {
                    bVar.f103b = Integer.MIN_VALUE;
                    bVar.a = this.k;
                } else {
                    View viewFindViewByPosition = findViewByPosition(this.k);
                    if (viewFindViewByPosition != null) {
                        if (this.i) {
                            iT = u();
                        } else {
                            iT = t();
                        }
                        bVar.a = iT;
                        if (this.l != Integer.MIN_VALUE) {
                            if (bVar.f104c) {
                                bVar.f103b = (this.f100c.i() - this.l) - this.f100c.d(viewFindViewByPosition);
                            } else {
                                bVar.f103b = (this.f100c.m() + this.l) - this.f100c.g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f100c.e(viewFindViewByPosition) > this.f100c.n()) {
                            if (bVar.f104c) {
                                iM = this.f100c.i();
                            } else {
                                iM = this.f100c.m();
                            }
                            bVar.f103b = iM;
                            return true;
                        }
                        int iG = this.f100c.g(viewFindViewByPosition) - this.f100c.m();
                        if (iG < 0) {
                            bVar.f103b = -iG;
                            return true;
                        }
                        int i2 = this.f100c.i() - this.f100c.d(viewFindViewByPosition);
                        if (i2 < 0) {
                            bVar.f103b = i2;
                            return true;
                        }
                        bVar.f103b = Integer.MIN_VALUE;
                    } else {
                        int i3 = this.k;
                        bVar.a = i3;
                        int i4 = this.l;
                        if (i4 == Integer.MIN_VALUE) {
                            if (f(i3) == 1) {
                                z = true;
                            }
                            bVar.f104c = z;
                            bVar.a();
                        } else {
                            bVar.b(i4);
                        }
                        bVar.d = true;
                    }
                }
                return true;
            }
            this.k = -1;
            this.l = Integer.MIN_VALUE;
        }
        return false;
    }

    void Q(RecyclerView.b0 b0Var, b bVar) {
        if (P(b0Var, bVar) || O(b0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeHorizontalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0.b
    public PointF computeScrollVectorForPosition(int i) {
        int iF = f(i);
        PointF pointF = new PointF();
        if (iF == 0) {
            return null;
        }
        if (this.e == 0) {
            pointF.x = iF;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iF;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeVerticalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    boolean g() {
        int iT;
        int iU;
        int i;
        if (getChildCount() == 0 || this.n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.i) {
            iT = u();
            iU = t();
        } else {
            iT = t();
            iU = u();
        }
        if (iT == 0 && B() != null) {
            this.m.b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.u) {
            return false;
        }
        if (this.i) {
            i = -1;
        } else {
            i = 1;
        }
        int i2 = iU + 1;
        d.a aVarE = this.m.e(iT, i2, i, true);
        if (aVarE == null) {
            this.u = false;
            this.m.d(i2);
            return false;
        }
        d.a aVarE2 = this.m.e(iT, aVarE.a, i * (-1), true);
        if (aVarE2 == null) {
            this.m.d(aVarE.a);
        } else {
            this.m.d(aVarE2.a + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.f99b[i2].r(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.f99b[i2].r(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        removeCallbacks(this.f102x);
        for (int i = 0; i < this.a; i++) {
            this.f99b[i].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View onFocusSearchFailed(View view, int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        View viewFindContainingItemView;
        int iT;
        boolean z;
        boolean z2;
        int iG;
        int iG2;
        int iG3;
        View viewM;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        boolean z4 = cVar.f;
        f fVar = cVar.e;
        if (iConvertFocusDirectionToLayoutDirection == 1) {
            iT = u();
        } else {
            iT = t();
        }
        R(iT, b0Var);
        M(iConvertFocusDirectionToLayoutDirection);
        androidx.recyclerview.widget.f fVar2 = this.g;
        fVar2.f149c = fVar2.d + iT;
        fVar2.f148b = (int) (this.f100c.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.g;
        fVar3.h = true;
        fVar3.a = false;
        l(wVar, fVar3, b0Var);
        this.o = this.i;
        if (!z4 && (viewM = fVar.m(iT, iConvertFocusDirectionToLayoutDirection)) != null && viewM != viewFindContainingItemView) {
            return viewM;
        }
        if (F(iConvertFocusDirectionToLayoutDirection)) {
            for (int i2 = this.a - 1; i2 >= 0; i2--) {
                View viewM2 = this.f99b[i2].m(iT, iConvertFocusDirectionToLayoutDirection);
                if (viewM2 != null && viewM2 != viewFindContainingItemView) {
                    return viewM2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.a; i3++) {
                View viewM3 = this.f99b[i3].m(iT, iConvertFocusDirectionToLayoutDirection);
                if (viewM3 != null && viewM3 != viewFindContainingItemView) {
                    return viewM3;
                }
            }
        }
        boolean z5 = !this.h;
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z5 == z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z4) {
            if (z2) {
                iG3 = fVar.f();
            } else {
                iG3 = fVar.g();
            }
            View viewFindViewByPosition = findViewByPosition(iG3);
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (F(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.a - 1; i4 >= 0; i4--) {
                if (i4 != fVar.e) {
                    if (z2) {
                        iG2 = this.f99b[i4].f();
                    } else {
                        iG2 = this.f99b[i4].g();
                    }
                    View viewFindViewByPosition2 = findViewByPosition(iG2);
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.a; i5++) {
                if (z2) {
                    iG = this.f99b[i5].f();
                } else {
                    iG = this.f99b[i5].g();
                }
                View viewFindViewByPosition3 = findViewByPosition(iG);
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewO = o(false);
            View viewN = n(false);
            if (viewO != null && viewN != null) {
                int position = getPosition(viewO);
                int position2 = getPosition(viewN);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                } else {
                    accessibilityEvent.setFromIndex(position2);
                    accessibilityEvent.setToIndex(position);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.f101q = null;
        this.t.c();
    }

    int scrollBy(int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        G(i, b0Var);
        int iL = l(wVar, this.g, b0Var);
        if (this.g.f148b >= iL) {
            if (i < 0) {
                i = -iL;
            } else {
                i = iL;
            }
        }
        this.f100c.r(-i);
        this.o = this.i;
        androidx.recyclerview.widget.f fVar = this.g;
        fVar.f148b = 0;
        I(wVar, fVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int scrollHorizontallyBy(int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return scrollBy(i, wVar, b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int scrollVerticallyBy(int i, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return scrollBy(i, wVar, b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.e == 1) {
            iChooseSize2 = RecyclerView.p.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.p.chooseSize(i, (this.f * this.a) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.p.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.p.chooseSize(i2, (this.f * this.a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    int t() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    int u() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }
}
