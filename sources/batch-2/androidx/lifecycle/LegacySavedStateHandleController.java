package androidx.lifecycle;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController a = new LegacySavedStateHandleController();

    public static final class a implements androidx.savedstate.a.a {
        public void a(i0.c cVar) {
            kotlin.jvm.internal.k.f(cVar, "owner");
            if (!(cVar instanceof w)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
            }
            v vVarC3 = ((w) cVar).c3();
            androidx.savedstate.a aVarG3 = cVar.G3();
            Iterator<String> it = vVarC3.c().iterator();
            while (it.hasNext()) {
                s sVarB = vVarC3.b(it.next());
                kotlin.jvm.internal.k.c(sVarB);
                LegacySavedStateHandleController.a(sVarB, aVarG3, cVar.q0());
            }
            if (!vVarC3.c().isEmpty()) {
                aVarG3.h(a.class);
            }
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(s sVar, androidx.savedstate.a aVar, d dVar) {
        kotlin.jvm.internal.k.f(sVar, "viewModel");
        kotlin.jvm.internal.k.f(aVar, "registry");
        kotlin.jvm.internal.k.f(dVar, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) sVar.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.e()) {
            return;
        }
        savedStateHandleController.d(aVar, dVar);
        a.b(aVar, dVar);
    }

    private final void b(final androidx.savedstate.a aVar, final d dVar) {
        d.b bVarB = dVar.b();
        if (bVarB != d.b.INITIALIZED && !bVarB.e(d.b.STARTED)) {
            dVar.a(new g() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                public void onStateChanged(i iVar, d.a aVar2) {
                    kotlin.jvm.internal.k.f(iVar, "source");
                    kotlin.jvm.internal.k.f(aVar2, "event");
                    if (aVar2 == d.a.ON_START) {
                        dVar.c(this);
                        aVar.h(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        } else {
            aVar.h(a.class);
        }
    }
}
