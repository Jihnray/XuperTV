package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n4 extends Thread {
    private final Object a;
    private final BlockingQueue b;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o4 f113d;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f113d.j.acquire();
                z = true;
            } catch (InterruptedException e8) {
                c(e8);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                m4 m4Var = (m4) this.b.poll();
                if (m4Var != null) {
                    Process.setThreadPriority(true != m4Var.b ? 10 : threadPriority);
                    m4Var.run();
                } else {
                    synchronized (this.a) {
                        if (this.b.peek() == null) {
                            o4.B(this.f113d);
                            try {
                                this.a.wait(30000L);
                            } catch (InterruptedException e9) {
                                c(e9);
                            }
                        }
                    }
                    synchronized (this.f113d.i) {
                        if (this.b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }

    public n4(o4 o4Var, String str, BlockingQueue blockingQueue) {
        this.f113d = o4Var;
        a4.n.i(str);
        a4.n.i(blockingQueue);
        this.a = new Object();
        this.b = blockingQueue;
        setName(str);
    }

    private final void b() {
        synchronized (this.f113d.i) {
            if (!this.c) {
                this.f113d.j.release();
                this.f113d.i.notifyAll();
                o4 o4Var = this.f113d;
                if (this == o4Var.c) {
                    o4Var.c = null;
                } else if (this == o4Var.f119d) {
                    o4Var.f119d = null;
                } else {
                    ((j5) o4Var).a.b().r().a("Current scheduler thread is neither worker nor network");
                }
                this.c = true;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        ((j5) this.f113d).a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }
}
