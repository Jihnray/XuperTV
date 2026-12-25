package androidx.fragment.app;

import android.view.ViewGroup;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f1679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f1680b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1682d;
    int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1685h;
    boolean i;
    String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f1686l;
    CharSequence m;
    int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f1687o;
    ArrayList<String> p;
    ArrayList<String> q;
    ArrayList<Runnable> s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f1681c = new ArrayList<>();
    boolean j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f1688r = false;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f1690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1692d;
        int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1693f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.lifecycle.d.b f1694g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.lifecycle.d.b f1695h;

        a() {
        }

        a(int i, Fragment fragment) {
            this.f1689a = i;
            this.f1690b = fragment;
            androidx.lifecycle.d.b bVar = androidx.lifecycle.d.b.e;
            this.f1694g = bVar;
            this.f1695h = bVar;
        }

        a(int i, Fragment fragment, androidx.lifecycle.d.b bVar) {
            this.f1689a = i;
            this.f1690b = fragment;
            this.f1694g = fragment.d0;
            this.f1695h = bVar;
        }
    }

    public x b(int i, Fragment fragment, String str) {
        m(i, fragment, str, 1);
        return this;
    }

    public x d(Fragment fragment, String str) {
        m(0, fragment, str, 1);
        return this;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public abstract boolean o();

    public x q(int i, Fragment fragment) {
        return r(i, fragment, null);
    }

    x c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.G = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    void e(a aVar) {
        this.f1681c.add(aVar);
        aVar.f1691c = this.f1682d;
        aVar.f1692d = this.e;
        aVar.e = this.f1683f;
        aVar.f1693f = this.f1684g;
    }

    public x f(Fragment fragment) {
        e(new a(7, fragment));
        return this;
    }

    public x k(Fragment fragment) {
        e(new a(6, fragment));
        return this;
    }

    public x l() {
        if (this.i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.j = false;
        return this;
    }

    public x n(Fragment fragment) {
        e(new a(4, fragment));
        return this;
    }

    public x p(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public x r(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        m(i, fragment, str, 2);
        return this;
    }

    public x s(Fragment fragment, androidx.lifecycle.d.b bVar) {
        e(new a(10, fragment, bVar));
        return this;
    }

    public x t(boolean z2) {
        this.f1688r = z2;
        return this;
    }

    public x u(Fragment fragment) {
        e(new a(5, fragment));
        return this;
    }

    x(k kVar, ClassLoader classLoader) {
        this.f1679a = kVar;
        this.f1680b = classLoader;
    }

    void m(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str2 = fragment.f1438y;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f1438y + " now " + str);
                }
                fragment.f1438y = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i3 = fragment.w;
                    if (i3 != 0 && i3 != i) {
                        throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.w + " now " + i);
                    }
                    fragment.w = i;
                    fragment.x = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
                }
            }
            e(new a(i2, fragment));
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }
}
