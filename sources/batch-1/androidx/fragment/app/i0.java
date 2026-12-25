package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.q0;
import androidx.fragment.R$id;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f1571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<e> f1572b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<e> f1573c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1574d = false;
    boolean e = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f1575a;

        a(d dVar) {
            this.f1575a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i0.this.f1572b.contains(this.f1575a)) {
                this.f1575a.e().a(this.f1575a.f().H);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f1577a;

        b(d dVar) {
            this.f1577a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.this.f1572b.remove(this.f1577a);
            i0.this.f1573c.remove(this.f1577a);
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f1582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f1583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Fragment f1584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Runnable> f1585d = new ArrayList();
        private final HashSet<t.b> e = new HashSet<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1586f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1587g = false;

        class a implements t.b.a {
            a() {
            }

            @Override // t.b.a
            public void a() {
                e.this.b();
            }
        }

        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static c e(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i);
            }

            void a(View view) {
                int i = c.f1579a[ordinal()];
                if (i == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (o.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (o.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }

            static c f(View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return e(view.getVisibility());
            }
        }

        void l() {
        }

        final void a(Runnable runnable) {
            this.f1585d.add(runnable);
        }

        public void c() {
            if (this.f1587g) {
                return;
            }
            if (o.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1587g = true;
            Iterator<Runnable> it = this.f1585d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void d(t.b bVar) {
            if (this.e.remove(bVar) && this.e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f1582a;
        }

        public final Fragment f() {
            return this.f1584c;
        }

        b g() {
            return this.f1583b;
        }

        final boolean h() {
            return this.f1586f;
        }

        final boolean i() {
            return this.f1587g;
        }

        final void k(c cVar, b bVar) {
            int i = c.f1580b[bVar.ordinal()];
            if (i == 1) {
                if (this.f1582a == c.REMOVED) {
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f1584c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f1583b + " to ADDING.");
                    }
                    this.f1582a = c.VISIBLE;
                    this.f1583b = b.ADDING;
                    return;
                }
                return;
            }
            if (i == 2) {
                if (o.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f1584c + " mFinalState = " + this.f1582a + " -> REMOVED. mLifecycleImpact  = " + this.f1583b + " to REMOVING.");
                }
                this.f1582a = c.REMOVED;
                this.f1583b = b.REMOVING;
                return;
            }
            if (i == 3 && this.f1582a != c.REMOVED) {
                if (o.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f1584c + " mFinalState = " + this.f1582a + " -> " + cVar + ". ");
                }
                this.f1582a = cVar;
            }
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f1582a + "} {mLifecycleImpact = " + this.f1583b + "} {mFragment = " + this.f1584c + "}";
        }

        e(c cVar, b bVar, Fragment fragment, t.b bVar2) {
            this.f1582a = cVar;
            this.f1583b = bVar;
            this.f1584c = fragment;
            bVar2.c(new a());
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f1586f = true;
            if (this.e.isEmpty()) {
                c();
                return;
            }
            Iterator it = new ArrayList(this.e).iterator();
            while (it.hasNext()) {
                ((t.b) it.next()).a();
            }
        }

        public final void j(t.b bVar) {
            l();
            this.e.add(bVar);
        }
    }

    void b(e.c cVar, v vVar) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + vVar.k());
        }
        a(cVar, e.b.ADDING, vVar);
    }

    void c(v vVar) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + vVar.k());
        }
        a(e.c.GONE, e.b.NONE, vVar);
    }

    void d(v vVar) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + vVar.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, vVar);
    }

    void e(v vVar) {
        if (o.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + vVar.k());
        }
        a(e.c.VISIBLE, e.b.NONE, vVar);
    }

    abstract void f(List<e> list, boolean z2);

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1580b;

        static {
            int[] iArr = new int[e.b.values().length];
            f1580b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1580b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1580b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f1579a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1579a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1579a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1579a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class d extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final v f1581h;

        d(e.c cVar, e.b bVar, v vVar, t.b bVar2) {
            super(cVar, bVar, vVar.k(), bVar2);
            this.f1581h = vVar;
        }

        @Override // androidx.fragment.app.i0.e
        public void c() {
            super.c();
            this.f1581h.m();
        }

        @Override // androidx.fragment.app.i0.e
        void l() {
            if (g() == e.b.ADDING) {
                Fragment fragmentK = this.f1581h.k();
                View viewFindFocus = fragmentK.H.findFocus();
                if (viewFindFocus != null) {
                    fragmentK.U8(viewFindFocus);
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK);
                    }
                }
                View viewM8 = f().M8();
                if (viewM8.getParent() == null) {
                    this.f1581h.b();
                    viewM8.setAlpha(0.0f);
                }
                if (viewM8.getAlpha() == 0.0f && viewM8.getVisibility() == 0) {
                    viewM8.setVisibility(4);
                }
                viewM8.setAlpha(fragmentK.Y6());
            }
        }
    }

    private void a(e.c cVar, e.b bVar, v vVar) {
        synchronized (this.f1572b) {
            t.b bVar2 = new t.b();
            e eVarH = h(vVar.k());
            if (eVarH != null) {
                eVarH.k(cVar, bVar);
                return;
            }
            d dVar = new d(cVar, bVar, vVar, bVar2);
            this.f1572b.add(dVar);
            dVar.a(new a(dVar));
            dVar.a(new b(dVar));
        }
    }

    private e h(Fragment fragment) {
        for (e eVar : this.f1572b) {
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        for (e eVar : this.f1573c) {
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    static i0 o(ViewGroup viewGroup, j0 j0Var) {
        int i = R$id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof i0) {
            return (i0) tag;
        }
        i0 i0VarA = j0Var.a(viewGroup);
        viewGroup.setTag(i, i0VarA);
        return i0VarA;
    }

    private void q() {
        for (e eVar : this.f1572b) {
            if (eVar.g() == e.b.ADDING) {
                eVar.k(e.c.e(eVar.f().M8().getVisibility()), e.b.NONE);
            }
        }
    }

    void g() {
        if (this.e) {
            return;
        }
        if (!q0.I(this.f1571a)) {
            j();
            this.f1574d = false;
            return;
        }
        synchronized (this.f1572b) {
            if (!this.f1572b.isEmpty()) {
                ArrayList<e> arrayList = new ArrayList(this.f1573c);
                this.f1573c.clear();
                for (e eVar : arrayList) {
                    if (o.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                    }
                    eVar.b();
                    if (!eVar.i()) {
                        this.f1573c.add(eVar);
                    }
                }
                q();
                ArrayList arrayList2 = new ArrayList(this.f1572b);
                this.f1572b.clear();
                this.f1573c.addAll(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).l();
                }
                f(arrayList2, this.f1574d);
                this.f1574d = false;
            }
        }
    }

    void j() {
        boolean zI = q0.I(this.f1571a);
        synchronized (this.f1572b) {
            q();
            Iterator<e> it = this.f1572b.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
            for (e eVar : new ArrayList(this.f1573c)) {
                if (o.F0(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    sb.append(zI ? "" : "Container " + this.f1571a + " is not attached to window. ");
                    sb.append("Cancelling running operation ");
                    sb.append(eVar);
                    Log.v("FragmentManager", sb.toString());
                }
                eVar.b();
            }
            for (e eVar2 : new ArrayList(this.f1572b)) {
                if (o.F0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    sb2.append(zI ? "" : "Container " + this.f1571a + " is not attached to window. ");
                    sb2.append("Cancelling pending operation ");
                    sb2.append(eVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                eVar2.b();
            }
        }
    }

    void k() {
        if (this.e) {
            this.e = false;
            g();
        }
    }

    public ViewGroup m() {
        return this.f1571a;
    }

    void p() {
        synchronized (this.f1572b) {
            q();
            this.e = false;
            for (int size = this.f1572b.size() - 1; size >= 0; size--) {
                e eVar = this.f1572b.get(size);
                e.c cVarF = e.c.f(eVar.f().H);
                e.c cVarE = eVar.e();
                e.c cVar = e.c.VISIBLE;
                if (cVarE == cVar && cVarF != cVar) {
                    this.e = eVar.f().w7();
                    break;
                }
            }
        }
    }

    void r(boolean z2) {
        this.f1574d = z2;
    }

    i0(ViewGroup viewGroup) {
        this.f1571a = viewGroup;
    }

    static i0 n(ViewGroup viewGroup, o oVar) {
        return o(viewGroup, oVar.y0());
    }

    e.b l(v vVar) {
        e.b bVarG;
        e eVarH = h(vVar.k());
        if (eVarH != null) {
            bVarG = eVarH.g();
        } else {
            bVarG = null;
        }
        e eVarI = i(vVar.k());
        if (eVarI != null && (bVarG == null || bVarG == e.b.NONE)) {
            return eVarI.g();
        }
        return bVarG;
    }
}
