package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l {
    final Map<androidx.lifecycle.d, com.bumptech.glide.l> a = new HashMap();
    private final n.b b;

    class a implements k {
        final /* synthetic */ androidx.lifecycle.d a;

        public void onStart() {
        }

        public void onStop() {
        }

        a(androidx.lifecycle.d dVar) {
            this.a = dVar;
        }

        public void onDestroy() {
            l.this.a.remove(this.a);
        }
    }

    private final class b implements o {
        private final androidx.fragment.app.o a;

        b(androidx.fragment.app.o oVar) {
            this.a = oVar;
        }

        @Override // com.bumptech.glide.manager.o
        public Set<com.bumptech.glide.l> a() {
            HashSet hashSet = new HashSet();
            b(this.a, hashSet);
            return hashSet;
        }

        private void b(androidx.fragment.app.o oVar, Set<com.bumptech.glide.l> set) {
            List listS0 = oVar.s0();
            int size = listS0.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) listS0.get(i);
                b(fragment.F6(), set);
                com.bumptech.glide.l lVarA = l.this.a(fragment.q0());
                if (lVarA != null) {
                    set.add(lVarA);
                }
            }
        }
    }

    l(n.b bVar) {
        this.b = bVar;
    }

    com.bumptech.glide.l a(androidx.lifecycle.d dVar) {
        f2.l.b();
        return this.a.get(dVar);
    }

    com.bumptech.glide.l b(Context context, com.bumptech.glide.c cVar, androidx.lifecycle.d dVar, androidx.fragment.app.o oVar, boolean z) {
        f2.l.b();
        com.bumptech.glide.l lVarA = a(dVar);
        if (lVarA == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(dVar);
            com.bumptech.glide.l lVarA2 = this.b.a(cVar, lifecycleLifecycle, new b(oVar), context);
            this.a.put(dVar, lVarA2);
            lifecycleLifecycle.d(new a(dVar));
            if (z) {
                lVarA2.onStart();
            }
            return lVarA2;
        }
        return lVarA;
    }
}
