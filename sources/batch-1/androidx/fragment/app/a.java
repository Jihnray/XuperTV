package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a extends x implements o.InterfaceC0026o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final o f1461t;
    boolean u;
    int v;

    boolean E(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1681c.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f1681c.get(i4).f1690b;
            int i5 = fragment != null ? fragment.x : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f1681c.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.f1681c.get(i7).f1690b;
                        if ((fragment2 != null ? fragment2.x : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    boolean G() {
        for (int i = 0; i < this.f1681c.size(); i++) {
            if (F(this.f1681c.get(i))) {
                return true;
            }
        }
        return false;
    }

    void I(Fragment.h hVar) {
        for (int i = 0; i < this.f1681c.size(); i++) {
            x.a aVar = this.f1681c.get(i);
            if (F(aVar)) {
                aVar.f1690b.Z8(hVar);
            }
        }
    }

    @Override // androidx.fragment.app.o.InterfaceC0026o
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.i) {
            return true;
        }
        this.f1461t.e(this);
        return true;
    }

    @Override // androidx.fragment.app.x
    public int g() {
        return w(false);
    }

    @Override // androidx.fragment.app.x
    public int h() {
        return w(true);
    }

    public void x(String str, PrintWriter printWriter) {
        y(str, printWriter, true);
    }

    private static boolean F(x.a aVar) {
        Fragment fragment = aVar.f1690b;
        return (fragment == null || !fragment.f1433l || fragment.H == null || fragment.A || fragment.f1439z || !fragment.w7()) ? false : true;
    }

    void A(boolean z2) {
        for (int size = this.f1681c.size() - 1; size >= 0; size--) {
            x.a aVar = this.f1681c.get(size);
            Fragment fragment = aVar.f1690b;
            if (fragment != null) {
                fragment.a9(true);
                fragment.Y8(o.i1(this.f1685h));
                fragment.d9(this.q, this.p);
            }
            switch (aVar.f1689a) {
                case 1:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, true);
                    this.f1461t.d1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1689a);
                case 3:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.g(fragment);
                    break;
                case 4:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.q1(fragment);
                    break;
                case 5:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, true);
                    this.f1461t.C0(fragment);
                    break;
                case 6:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.l(fragment);
                    break;
                case 7:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, true);
                    this.f1461t.x(fragment);
                    break;
                case 8:
                    this.f1461t.o1(null);
                    break;
                case 9:
                    this.f1461t.o1(fragment);
                    break;
                case 10:
                    this.f1461t.n1(fragment, aVar.f1694g);
                    break;
            }
            if (!this.f1688r && aVar.f1689a != 3 && fragment != null && !o.P) {
                this.f1461t.O0(fragment);
            }
        }
        if (this.f1688r || !z2 || o.P) {
            return;
        }
        o oVar = this.f1461t;
        oVar.P0(oVar.q, true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2 */
    Fragment B(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f1681c.size()) {
            x.a aVar = this.f1681c.get(i);
            int i2 = aVar.f1689a;
            if (i2 == 1) {
                arrayList.add(aVar.f1690b);
            } else if (i2 == 2) {
                Fragment fragment3 = aVar.f1690b;
                int i3 = fragment3.x;
                boolean z2 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.x == i3) {
                        if (fragment4 == fragment3) {
                            z2 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f1681c.add(i, new x.a(9, fragment4));
                                i++;
                                fragment2 = null;
                            }
                            x.a aVar2 = new x.a(3, fragment4);
                            aVar2.f1691c = aVar.f1691c;
                            aVar2.e = aVar.e;
                            aVar2.f1692d = aVar.f1692d;
                            aVar2.f1693f = aVar.f1693f;
                            this.f1681c.add(i, aVar2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z2) {
                    this.f1681c.remove(i);
                    i--;
                } else {
                    aVar.f1689a = 1;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(aVar.f1690b);
                Fragment fragment5 = aVar.f1690b;
                if (fragment5 == fragment2) {
                    this.f1681c.add(i, new x.a(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(aVar.f1690b);
            } else if (i2 == 8) {
                this.f1681c.add(i, new x.a(9, fragment2));
                i++;
                fragment2 = aVar.f1690b;
            }
            i++;
        }
        return fragment2;
    }

    public String C() {
        return this.k;
    }

    boolean D(int i) {
        int size = this.f1681c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f1681c.get(i2).f1690b;
            int i3 = fragment != null ? fragment.x : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public void H() {
        if (this.s != null) {
            for (int i = 0; i < this.s.size(); i++) {
                this.s.get(i).run();
            }
            this.s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 */
    /* JADX WARN: Code duplicated, block: B:14:0x002d */
    Fragment J(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f1681c.size() - 1; size >= 0; size--) {
            x.a aVar = this.f1681c.get(size);
            int i = aVar.f1689a;
            if (i == 1) {
                arrayList.remove(aVar.f1690b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(aVar.f1690b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f1690b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f1690b;
                        break;
                    case 10:
                        aVar.f1695h = aVar.f1694g;
                        break;
                }
            } else {
                arrayList.add(aVar.f1690b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.x
    public x k(Fragment fragment) {
        o oVar = fragment.s;
        if (oVar == null || oVar == this.f1461t) {
            return super.k(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.x
    public x n(Fragment fragment) {
        o oVar = fragment.s;
        if (oVar == null || oVar == this.f1461t) {
            return super.n(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.x
    public boolean o() {
        return this.f1681c.isEmpty();
    }

    @Override // androidx.fragment.app.x
    public x p(Fragment fragment) {
        o oVar = fragment.s;
        if (oVar == null || oVar == this.f1461t) {
            return super.p(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.x
    public x s(Fragment fragment, androidx.lifecycle.d.b bVar) {
        if (fragment.s != this.f1461t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f1461t);
        }
        if (bVar == androidx.lifecycle.d.b.b && fragment.f1425a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != androidx.lifecycle.d.b.a) {
            return super.s(fragment, bVar);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.v >= 0) {
            sb.append(" #");
            sb.append(this.v);
        }
        if (this.k != null) {
            sb.append(" ");
            sb.append(this.k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.x
    public x u(Fragment fragment) {
        o oVar = fragment.s;
        if (oVar == null || oVar == this.f1461t) {
            return super.u(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void v(int i) {
        if (this.i) {
            if (o.F0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f1681c.size();
            for (int i2 = 0; i2 < size; i2++) {
                x.a aVar = this.f1681c.get(i2);
                Fragment fragment = aVar.f1690b;
                if (fragment != null) {
                    fragment.f1436r += i;
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f1690b + " to " + aVar.f1690b.f1436r);
                    }
                }
            }
        }
    }

    int w(boolean z2) {
        if (this.u) {
            throw new IllegalStateException("commit already called");
        }
        if (o.F0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new h0("FragmentManager"));
            x("  ", printWriter);
            printWriter.close();
        }
        this.u = true;
        if (this.i) {
            this.v = this.f1461t.j();
        } else {
            this.v = -1;
        }
        this.f1461t.Y(this, z2);
        return this.v;
    }

    public void y(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.k);
            printWriter.print(" mIndex=");
            printWriter.print(this.v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.u);
            if (this.f1685h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1685h));
            }
            if (this.f1682d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1682d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f1683f != 0 || this.f1684g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1683f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1684g));
            }
            if (this.f1686l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1686l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.m);
            }
            if (this.n != 0 || this.f1687o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1687o);
            }
        }
        if (this.f1681c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f1681c.size();
        for (int i = 0; i < size; i++) {
            x.a aVar = this.f1681c.get(i);
            switch (aVar.f1689a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f1689a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f1690b);
            if (z2) {
                if (aVar.f1691c != 0 || aVar.f1692d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1691c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1692d));
                }
                if (aVar.e != 0 || aVar.f1693f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1693f));
                }
            }
        }
    }

    void z() {
        int size = this.f1681c.size();
        for (int i = 0; i < size; i++) {
            x.a aVar = this.f1681c.get(i);
            Fragment fragment = aVar.f1690b;
            if (fragment != null) {
                fragment.a9(false);
                fragment.Y8(this.f1685h);
                fragment.d9(this.p, this.q);
            }
            switch (aVar.f1689a) {
                case 1:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, false);
                    this.f1461t.g(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1689a);
                case 3:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.d1(fragment);
                    break;
                case 4:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.C0(fragment);
                    break;
                case 5:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, false);
                    this.f1461t.q1(fragment);
                    break;
                case 6:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.x(fragment);
                    break;
                case 7:
                    fragment.R8(aVar.f1691c, aVar.f1692d, aVar.e, aVar.f1693f);
                    this.f1461t.m1(fragment, false);
                    this.f1461t.l(fragment);
                    break;
                case 8:
                    this.f1461t.o1(fragment);
                    break;
                case 9:
                    this.f1461t.o1(null);
                    break;
                case 10:
                    this.f1461t.n1(fragment, aVar.f1695h);
                    break;
            }
            if (!this.f1688r && aVar.f1689a != 1 && fragment != null && !o.P) {
                this.f1461t.O0(fragment);
            }
        }
        if (this.f1688r || o.P) {
            return;
        }
        o oVar = this.f1461t;
        oVar.P0(oVar.q, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    a(o oVar) {
        ClassLoader classLoader;
        k kVarQ0 = oVar.q0();
        if (oVar.t0() != null) {
            classLoader = oVar.t0().f().getClassLoader();
        } else {
            classLoader = null;
        }
        super(kVarQ0, classLoader);
        this.v = -1;
        this.f1461t = oVar;
    }

    @Override // androidx.fragment.app.x
    public void i() {
        l();
        this.f1461t.b0(this, false);
    }

    @Override // androidx.fragment.app.x
    public void j() {
        l();
        this.f1461t.b0(this, true);
    }

    @Override // androidx.fragment.app.x
    void m(int i, Fragment fragment, String str, int i2) {
        super.m(i, fragment, str, i2);
        fragment.s = this.f1461t;
    }
}
