package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f1606a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f1607b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final o.l f1608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f1609b;

        a(o.l lVar, boolean z2) {
            this.f1608a = lVar;
            this.f1609b = z2;
        }
    }

    void a(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().a(fragment, bundle, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentActivityCreated(this.f1607b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z2) {
        Context contextF = this.f1607b.t0().f();
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().b(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentAttached(this.f1607b, fragment, contextF);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().c(fragment, bundle, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentCreated(this.f1607b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().d(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentDestroyed(this.f1607b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().e(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentDetached(this.f1607b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().f(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentPaused(this.f1607b, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z2) {
        Context contextF = this.f1607b.t0().f();
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().g(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentPreAttached(this.f1607b, fragment, contextF);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().h(fragment, bundle, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentPreCreated(this.f1607b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().i(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentResumed(this.f1607b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().j(fragment, bundle, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentSaveInstanceState(this.f1607b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().k(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentStarted(this.f1607b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().l(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentStopped(this.f1607b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentViewCreated(this.f1607b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z2) {
        Fragment fragmentW0 = this.f1607b.w0();
        if (fragmentW0 != null) {
            fragmentW0.U6().v0().n(fragment, true);
        }
        for (a aVar : this.f1606a) {
            if (!z2 || aVar.f1609b) {
                aVar.f1608a.onFragmentViewDestroyed(this.f1607b, fragment);
            }
        }
    }

    public void o(o.l lVar, boolean z2) {
        this.f1606a.add(new a(lVar, z2));
    }

    public void p(o.l lVar) {
        synchronized (this.f1606a) {
            int size = this.f1606a.size();
            for (int i = 0; i < size; i++) {
                if (this.f1606a.get(i).f1608a == lVar) {
                    this.f1606a.remove(i);
                    break;
                }
            }
        }
    }

    n(o oVar) {
        this.f1607b = oVar;
    }
}
