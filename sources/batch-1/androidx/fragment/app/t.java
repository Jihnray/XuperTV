package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public abstract class t extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f1657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f1659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Fragment f1660d;
    private boolean e;

    @Deprecated
    public t(o oVar) {
        this(oVar, 0);
    }

    public abstract Fragment a(int i);

    public long b(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.a
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable saveState() {
        return null;
    }

    public t(o oVar, int i) {
        this.f1659c = null;
        this.f1660d = null;
        this.f1657a = oVar;
        this.f1658b = i;
    }

    private static String c(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f1659c == null) {
            this.f1659c = this.f1657a.m();
        }
        this.f1659c.k(fragment);
        if (fragment.equals(this.f1660d)) {
            this.f1660d = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup viewGroup) {
        x xVar = this.f1659c;
        if (xVar != null) {
            if (!this.e) {
                try {
                    this.e = true;
                    xVar.j();
                    this.e = false;
                } catch (Throwable th) {
                    this.e = false;
                    throw th;
                }
            }
            this.f1659c = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.f1659c == null) {
            this.f1659c = this.f1657a.m();
        }
        long jB = b(i);
        Fragment fragmentH0 = this.f1657a.h0(c(viewGroup.getId(), jB));
        if (fragmentH0 != null) {
            this.f1659c.f(fragmentH0);
        } else {
            fragmentH0 = a(i);
            this.f1659c.b(viewGroup.getId(), fragmentH0, c(viewGroup.getId(), jB));
        }
        if (fragmentH0 != this.f1660d) {
            fragmentH0.X8(false);
            if (this.f1658b == 1) {
                this.f1659c.s(fragmentH0, androidx.lifecycle.d.b.d);
            } else {
                fragmentH0.e9(false);
            }
        }
        return fragmentH0;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).l7() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f1660d;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.X8(false);
                if (this.f1658b == 1) {
                    if (this.f1659c == null) {
                        this.f1659c = this.f1657a.m();
                    }
                    this.f1659c.s(this.f1660d, androidx.lifecycle.d.b.d);
                } else {
                    this.f1660d.e9(false);
                }
            }
            fragment.X8(true);
            if (this.f1658b == 1) {
                if (this.f1659c == null) {
                    this.f1659c = this.f1657a.m();
                }
                this.f1659c.s(fragment, androidx.lifecycle.d.b.e);
            } else {
                fragment.e9(true);
            }
            this.f1660d = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
