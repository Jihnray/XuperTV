package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m4 extends FutureTask implements Comparable {
    private final long a;
    final boolean b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o4 f103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m4(o4 o4Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f103d = o4Var;
        a4.n.i(str);
        long andIncrement = o4.f118l.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            ((j5) o4Var).a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        m4 m4Var = (m4) obj;
        boolean z = this.b;
        if (z != m4Var.b) {
            return !z ? 1 : -1;
        }
        long j = this.a;
        long j2 = m4Var.a;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        ((j5) this.f103d).a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        ((j5) this.f103d).a.b().r().b(this.c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m4(o4 o4Var, Callable callable, boolean z, String str) {
        super(callable);
        this.f103d = o4Var;
        a4.n.i("Task exception on worker thread");
        long andIncrement = o4.f118l.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            ((j5) o4Var).a.b().r().a("Tasks index overflow");
        }
    }
}
