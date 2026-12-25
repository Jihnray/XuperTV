package androidx.lifecycle;

import android.annotation.SuppressLint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j extends d {
    public static final a j = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j.a<h, b> f25c;
    private d.b d;
    private final WeakReference<i> e;
    private int f;
    private boolean g;
    private boolean h;
    private ArrayList<d.b> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final d.b a(d.b bVar, d.b bVar2) {
            kotlin.jvm.internal.k.f(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }
    }

    public static final class b {
        private d.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f26b;

        public b(h hVar, d.b bVar) {
            kotlin.jvm.internal.k.f(bVar, "initialState");
            kotlin.jvm.internal.k.c(hVar);
            this.f26b = l.f(hVar);
            this.a = bVar;
        }

        public final void a(i iVar, d.a aVar) {
            kotlin.jvm.internal.k.f(aVar, "event");
            d.b bVarE = aVar.e();
            this.a = j.j.a(this.a, bVarE);
            g gVar = this.f26b;
            kotlin.jvm.internal.k.c(iVar);
            gVar.onStateChanged(iVar, aVar);
            this.a = bVarE;
        }

        public final d.b b() {
            return this.a;
        }
    }

    private j(i iVar, boolean z) {
        this.f24b = z;
        this.f25c = new j.a<>();
        this.d = d.b.INITIALIZED;
        this.i = new ArrayList<>();
        this.e = new WeakReference<>(iVar);
    }

    private final void d(i iVar) {
        Iterator itDescendingIterator = this.f25c.descendingIterator();
        kotlin.jvm.internal.k.e(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            kotlin.jvm.internal.k.e(entry, "next()");
            h hVar = (h) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.f25c.contains(hVar)) {
                d.a aVarA = d.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(aVarA.e());
                bVar.a(iVar, aVarA);
                l();
            }
        }
    }

    private final d.b e(h hVar) {
        b bVar;
        Map.Entry entryO = this.f25c.o(hVar);
        d.b bVar2 = null;
        d.b bVarB = (entryO == null || (bVar = (b) entryO.getValue()) == null) ? null : bVar.b();
        if (!this.i.isEmpty()) {
            ArrayList<d.b> arrayList = this.i;
            bVar2 = arrayList.get(arrayList.size() - 1);
        }
        a aVar = j;
        return aVar.a(aVar.a(this.d, bVarB), bVar2);
    }

    @SuppressLint({"RestrictedApi"})
    private final void f(String str) {
        if (!this.f24b || i.c.f().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(i iVar) {
        j.b.d dVarH = this.f25c.h();
        kotlin.jvm.internal.k.e(dVarH, "observerMap.iteratorWithAdditions()");
        while (dVarH.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) dVarH.next();
            h hVar = (h) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.f25c.contains(hVar)) {
                m(bVar.b());
                d.a aVarB = d.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(iVar, aVarB);
                l();
            }
        }
    }

    private final boolean i() {
        if (this.f25c.size() == 0) {
            return true;
        }
        Map.Entry entryE = this.f25c.e();
        kotlin.jvm.internal.k.c(entryE);
        d.b bVarB = ((b) entryE.getValue()).b();
        Map.Entry entryI = this.f25c.i();
        kotlin.jvm.internal.k.c(entryI);
        d.b bVarB2 = ((b) entryI.getValue()).b();
        return bVarB == bVarB2 && this.d == bVarB2;
    }

    private final void k(d.b bVar) {
        d.b bVar2 = this.d;
        if (bVar2 == bVar) {
            return;
        }
        if (!((bVar2 == d.b.INITIALIZED && bVar == d.b.DESTROYED) ? false : true)) {
            throw new IllegalStateException(("no event down from " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = bVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        o();
        this.g = false;
        if (this.d == d.b.DESTROYED) {
            this.f25c = new j.a<>();
        }
    }

    private final void l() {
        ArrayList<d.b> arrayList = this.i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void m(d.b bVar) {
        this.i.add(bVar);
    }

    private final void o() {
        i iVar = this.e.get();
        if (iVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.h = false;
            d.b bVar = this.d;
            Map.Entry entryE = this.f25c.e();
            kotlin.jvm.internal.k.c(entryE);
            if (bVar.compareTo(((b) entryE.getValue()).b()) < 0) {
                d(iVar);
            }
            Map.Entry entryI = this.f25c.i();
            if (!this.h && entryI != null && this.d.compareTo(((b) entryI.getValue()).b()) > 0) {
                g(iVar);
            }
        }
        this.h = false;
    }

    @Override // androidx.lifecycle.d
    public void a(h hVar) {
        i iVar;
        kotlin.jvm.internal.k.f(hVar, "observer");
        f("addObserver");
        d.b bVar = this.d;
        d.b bVar2 = d.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = d.b.INITIALIZED;
        }
        b bVar3 = new b(hVar, bVar2);
        if (((b) this.f25c.l(hVar, bVar3)) == null && (iVar = this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            d.b bVarE = e(hVar);
            this.f++;
            while (bVar3.b().compareTo(bVarE) < 0 && this.f25c.contains(hVar)) {
                m(bVar3.b());
                d.a aVarB = d.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(iVar, aVarB);
                l();
                bVarE = e(hVar);
            }
            if (!z) {
                o();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.d
    public d.b b() {
        return this.d;
    }

    @Override // androidx.lifecycle.d
    public void c(h hVar) {
        kotlin.jvm.internal.k.f(hVar, "observer");
        f("removeObserver");
        this.f25c.m(hVar);
    }

    public void h(d.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "event");
        f("handleLifecycleEvent");
        k(aVar.e());
    }

    public void j(d.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "state");
        f("markState");
        n(bVar);
    }

    public void n(d.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "state");
        f("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(i iVar) {
        this(iVar, true);
        kotlin.jvm.internal.k.f(iVar, "provider");
    }
}
