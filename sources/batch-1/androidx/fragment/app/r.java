package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r extends androidx.lifecycle.s {
    private static final androidx.lifecycle.u.a k = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f1655g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, Fragment> f1653d = new HashMap<>();
    private final HashMap<String, r> e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.v> f1654f = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1656h = false;
    private boolean i = false;
    private boolean j = false;

    class a implements androidx.lifecycle.u.a {
        a() {
        }

        @Override // androidx.lifecycle.u.a
        public /* synthetic */ androidx.lifecycle.s b(Class cls, e0.a aVar) {
            return androidx.lifecycle.t.a(this, cls, aVar);
        }

        @Override // androidx.lifecycle.u.a
        public <T extends androidx.lifecycle.s> T a(Class<T> cls) {
            return new r(true);
        }
    }

    @Override // androidx.lifecycle.s
    protected void d() {
        if (o.F0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1656h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return this.f1653d.equals(rVar.f1653d) && this.e.equals(rVar.e) && this.f1654f.equals(rVar.f1654f);
    }

    void f(Fragment fragment) {
        if (o.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        r rVar = this.e.get(fragment.f1429f);
        if (rVar != null) {
            rVar.d();
            this.e.remove(fragment.f1429f);
        }
        androidx.lifecycle.v vVar = this.f1654f.get(fragment.f1429f);
        if (vVar != null) {
            vVar.a();
            this.f1654f.remove(fragment.f1429f);
        }
    }

    static r i(androidx.lifecycle.v vVar) {
        return (r) new androidx.lifecycle.u(vVar, k).a(r.class);
    }

    void e(Fragment fragment) {
        if (this.j) {
            if (o.F0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f1653d.containsKey(fragment.f1429f)) {
                return;
            }
            this.f1653d.put(fragment.f1429f, fragment);
            if (o.F0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    Fragment g(String str) {
        return this.f1653d.get(str);
    }

    r h(Fragment fragment) {
        r rVar = this.e.get(fragment.f1429f);
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(this.f1655g);
        this.e.put(fragment.f1429f, rVar2);
        return rVar2;
    }

    public int hashCode() {
        return (((this.f1653d.hashCode() * 31) + this.e.hashCode()) * 31) + this.f1654f.hashCode();
    }

    Collection<Fragment> j() {
        return new ArrayList(this.f1653d.values());
    }

    androidx.lifecycle.v k(Fragment fragment) {
        androidx.lifecycle.v vVar = this.f1654f.get(fragment.f1429f);
        if (vVar != null) {
            return vVar;
        }
        androidx.lifecycle.v vVar2 = new androidx.lifecycle.v();
        this.f1654f.put(fragment.f1429f, vVar2);
        return vVar2;
    }

    boolean l() {
        return this.f1656h;
    }

    void m(Fragment fragment) {
        if (this.j) {
            if (o.F0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f1653d.remove(fragment.f1429f) != null) && o.F0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void n(boolean z2) {
        this.j = z2;
    }

    boolean o(Fragment fragment) {
        if (this.f1653d.containsKey(fragment.f1429f)) {
            return this.f1655g ? this.f1656h : !this.i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1653d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1654f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    r(boolean z2) {
        this.f1655g = z2;
    }
}
