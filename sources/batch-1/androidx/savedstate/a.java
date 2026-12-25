package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.i;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f1741g = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f1744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1745d;
    private Recreator.b e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j.b<String, c> f1742a = new j.b<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1746f = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0028a {
        void a(i0.c cVar);
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    public interface c {
        Bundle saveState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a aVar, i iVar, d.a aVar2) {
        k.f(aVar, "this$0");
        k.f(iVar, "<anonymous parameter 0>");
        k.f(aVar2, "event");
        if (aVar2 == d.a.ON_START) {
            aVar.f1746f = true;
        } else if (aVar2 == d.a.ON_STOP) {
            aVar.f1746f = false;
        }
    }

    public final Bundle b(String str) {
        k.f(str, "key");
        if (!this.f1745d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f1744c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f1744c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f1744c;
        boolean z2 = false;
        if (bundle4 != null && !bundle4.isEmpty()) {
            z2 = true;
        }
        if (!z2) {
            this.f1744c = null;
        }
        return bundle2;
    }

    public final void d(d dVar) {
        k.f(dVar, "lifecycle");
        if (!(!this.f1743b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        dVar.a(new i0.a(this));
        this.f1743b = true;
    }

    public final void e(Bundle bundle) {
        if (!this.f1743b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.f1745d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.f1744c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f1745d = true;
    }

    public final void f(Bundle bundle) {
        k.f(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f1744c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        j.b.d dVarH = this.f1742a.h();
        k.e(dVarH, "this.components.iteratorWithAdditions()");
        while (dVarH.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarH.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void g(String str, c cVar) {
        k.f(str, "key");
        k.f(cVar, "provider");
        if (!(((c) this.f1742a.l(str, cVar)) == null)) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void h(Class<? extends InterfaceC0028a> cls) {
        k.f(cls, "clazz");
        if (!this.f1746f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.b bVar = this.e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.e = bVar;
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.b bVar2 = this.e;
            if (bVar2 != null) {
                String name = cls.getName();
                k.e(name, "clazz.name");
                bVar2.a(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
