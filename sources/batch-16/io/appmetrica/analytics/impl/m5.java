package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m5 implements Runnable {
    public final /* synthetic */ be a;
    public final /* synthetic */ n5 b;

    public m5(n5 n5Var, be beVar) {
        this.b = n5Var;
        this.a = beVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b) {
            n5 n5Var = this.b;
            Object obj = n5Var.a;
            if (obj == null) {
                n5Var.b.add(this.a);
            } else {
                this.a.consume(obj);
            }
        }
    }
}
