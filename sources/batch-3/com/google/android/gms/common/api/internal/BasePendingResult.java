package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import y3.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@KeepName
public abstract class BasePendingResult<R extends y3.j> extends y3.g<R> {
    static final ThreadLocal n = new c0();
    private y3.k f;
    private y3.j h;
    private Status i;
    private volatile boolean j;
    private boolean k;
    private boolean l;

    @KeepName
    private d0 mResultGuardian;
    private final Object a = new Object();
    private final CountDownLatch d = new CountDownLatch(1);
    private final ArrayList e = new ArrayList();
    private final AtomicReference g = new AtomicReference();
    private boolean m = false;
    protected final a b = new a(Looper.getMainLooper());
    protected final WeakReference c = new WeakReference(null);

    public static class a<R extends y3.j> extends l4.k {
        public final void a(y3.k kVar, y3.j jVar) {
            ThreadLocal threadLocal = BasePendingResult.n;
            sendMessage(obtainMessage(1, new Pair((y3.k) a4.n.i(kVar), jVar)));
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                y3.k kVar = (y3.k) pair.first;
                y3.j jVar = (y3.j) pair.second;
                try {
                    kVar.a(jVar);
                    return;
                } catch (RuntimeException e) {
                    BasePendingResult.h(jVar);
                    throw e;
                }
            }
            if (i == 2) {
                ((BasePendingResult) message.obj).b(Status.j);
                return;
            }
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + i, new Exception());
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    protected abstract R a(Status status);

    private final y3.j e() {
        y3.j jVar;
        synchronized (this.a) {
            a4.n.m(!this.j, "Result has already been consumed.");
            a4.n.m(c(), "Result is not ready.");
            jVar = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        if (((u) this.g.getAndSet(null)) == null) {
            return (y3.j) a4.n.i(jVar);
        }
        throw null;
    }

    private final void f(y3.j jVar) {
        this.h = jVar;
        this.i = jVar.e();
        this.d.countDown();
        z3.d0 d0Var = null;
        if (this.k) {
            this.f = null;
        } else {
            y3.k kVar = this.f;
            if (kVar != null) {
                this.b.removeMessages(2);
                this.b.a(kVar, e());
            } else if (this.h instanceof y3.h) {
                this.mResultGuardian = new d0(this, d0Var);
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((y3.g.a) arrayList.get(i)).a(this.i);
        }
        this.e.clear();
    }

    public static void h(y3.j jVar) {
        if (jVar instanceof y3.h) {
            try {
                ((y3.h) jVar).release();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(jVar)), e);
            }
        }
    }

    @Deprecated
    public final void b(Status status) {
        synchronized (this.a) {
            if (!c()) {
                d(a(status));
                this.l = true;
            }
        }
    }

    public final boolean c() {
        return this.d.getCount() == 0;
    }

    public final void d(R r) {
        synchronized (this.a) {
            if (this.l || this.k) {
                h(r);
                return;
            }
            c();
            a4.n.m(!c(), "Results have already been set");
            a4.n.m(!this.j, "Result has already been consumed");
            f(r);
        }
    }

    @Deprecated
    BasePendingResult() {
    }
}
