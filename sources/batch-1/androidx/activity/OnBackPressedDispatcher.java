package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.d;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayDeque<b> f346b = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements g, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.activity.a f349c;

        LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f347a = dVar;
            this.f348b = bVar;
            dVar.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f347a.c(this);
            this.f348b.e(this);
            androidx.activity.a aVar = this.f349c;
            if (aVar != null) {
                aVar.cancel();
                this.f349c = null;
            }
        }

        @Override // androidx.lifecycle.g
        public void onStateChanged(i iVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                this.f349c = OnBackPressedDispatcher.this.b(this.f348b);
                return;
            }
            if (aVar != d.a.ON_STOP) {
                if (aVar == d.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f349c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }
    }

    private class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f351a;

        a(b bVar) {
            this.f351a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f346b.remove(this.f351a);
            this.f351a.e(this);
        }
    }

    androidx.activity.a b(b bVar) {
        this.f346b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public void c() {
        Iterator<b> itDescendingIterator = this.f346b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.c()) {
                next.b();
                return;
            }
        }
        Runnable runnable = this.f345a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f345a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(i iVar, b bVar) {
        d dVarQ0 = iVar.q0();
        if (dVarQ0.b() == d.b.a) {
            return;
        }
        bVar.a(new LifecycleOnBackPressedCancellable(dVarQ0, bVar));
    }
}
