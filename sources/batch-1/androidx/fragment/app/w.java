package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f1676a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, v> f1677b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f1678c;

    void a(Fragment fragment) {
        if (this.f1676a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f1676a) {
            this.f1676a.add(fragment);
        }
        fragment.f1433l = true;
    }

    void b() {
        this.f1677b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f1677b.get(str) != null;
    }

    void d(int i) {
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                vVar.u(i);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f1677b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (v vVar : this.f1677b.values()) {
                printWriter.print(str);
                if (vVar != null) {
                    Fragment fragmentK = vVar.k();
                    printWriter.println(fragmentK);
                    fragmentK.w6(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f1676a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = this.f1676a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        v vVar = this.f1677b.get(str);
        if (vVar != null) {
            return vVar.k();
        }
        return null;
    }

    Fragment g(int i) {
        for (int size = this.f1676a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f1676a.get(size);
            if (fragment != null && fragment.w == i) {
                return fragment;
            }
        }
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                Fragment fragmentK = vVar.k();
                if (fragmentK.w == i) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f1676a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f1676a.get(size);
                if (fragment != null && str.equals(fragment.f1438y)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                Fragment fragmentK = vVar.k();
                if (str.equals(fragmentK.f1438y)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentY6;
        for (v vVar : this.f1677b.values()) {
            if (vVar != null && (fragmentY6 = vVar.k().y6(str)) != null) {
                return fragmentY6;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.G;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f1676a.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.f1676a.get(i);
            if (fragment2.G == viewGroup && (view2 = fragment2.H) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f1676a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f1676a.get(iIndexOf);
            if (fragment3.G == viewGroup && (view = fragment3.H) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<v> k() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                arrayList.add(vVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    v m(String str) {
        return this.f1677b.get(str);
    }

    List<Fragment> n() {
        ArrayList arrayList;
        if (this.f1676a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1676a) {
            arrayList = new ArrayList(this.f1676a);
        }
        return arrayList;
    }

    r o() {
        return this.f1678c;
    }

    void r() {
        Iterator<Fragment> it = this.f1676a.iterator();
        while (it.hasNext()) {
            v vVar = this.f1677b.get(it.next().f1429f);
            if (vVar != null) {
                vVar.m();
            }
        }
        for (v vVar2 : this.f1677b.values()) {
            if (vVar2 != null) {
                vVar2.m();
                Fragment fragmentK = vVar2.k();
                if (fragmentK.m && !fragmentK.u7()) {
                    q(vVar2);
                }
            }
        }
    }

    void s(Fragment fragment) {
        synchronized (this.f1676a) {
            this.f1676a.remove(fragment);
        }
        fragment.f1433l = false;
    }

    void t() {
        this.f1677b.clear();
    }

    void u(List<String> list) {
        this.f1676a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (o.F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    ArrayList<u> v() {
        ArrayList<u> arrayList = new ArrayList<>(this.f1677b.size());
        for (v vVar : this.f1677b.values()) {
            if (vVar != null) {
                Fragment fragmentK = vVar.k();
                u uVarS = vVar.s();
                arrayList.add(uVarS);
                if (o.F0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + uVarS.m);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> w() {
        synchronized (this.f1676a) {
            if (this.f1676a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f1676a.size());
            for (Fragment fragment : this.f1676a) {
                arrayList.add(fragment.f1429f);
                if (o.F0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f1429f + "): " + fragment);
                }
            }
            return arrayList;
        }
    }

    void x(r rVar) {
        this.f1678c = rVar;
    }

    w() {
    }

    void p(v vVar) {
        Fragment fragmentK = vVar.k();
        if (c(fragmentK.f1429f)) {
            return;
        }
        this.f1677b.put(fragmentK.f1429f, vVar);
        if (fragmentK.C) {
            if (fragmentK.B) {
                this.f1678c.e(fragmentK);
            } else {
                this.f1678c.m(fragmentK);
            }
            fragmentK.C = false;
        }
        if (o.F0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void q(v vVar) {
        Fragment fragmentK = vVar.k();
        if (fragmentK.B) {
            this.f1678c.m(fragmentK);
        }
        if (this.f1677b.put(fragmentK.f1429f, null) != null && o.F0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }
}
