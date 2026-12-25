package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Uf implements Runnable {
    public final File a;
    public final Function b;
    public final Consumer c;
    public final Consumer d;
    public final aa e;
    public final bl f;

    public static final void a(File file) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.exists()) {
            C0248y9 c0248y9B = this.e.b(this.a.getName());
            Consumer consumer = this.c;
            try {
                c0248y9B.a.lock();
                c0248y9B.b.a();
                if (!this.a.exists()) {
                    consumer.consume(this.a);
                    c0248y9B.c();
                    aa aaVar = this.e;
                    String name = this.a.getName();
                    synchronized (aaVar) {
                        aaVar.b.remove(name);
                    }
                    return;
                }
                Object objApply = this.b.apply(this.a);
                if (objApply != null) {
                    if (this.f.a(objApply)) {
                        this.d.consume(objApply);
                    } else {
                        consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.xp
                            public final void consume(Object obj) {
                                Uf.a((File) obj);
                            }
                        };
                    }
                }
            } catch (Throwable unused) {
            }
            consumer.consume(this.a);
            c0248y9B.c();
            this.e.a(this.a.getName());
        }
    }

    public Uf(File file, Function function, Consumer consumer, Consumer consumer2, aa aaVar, bl blVar) {
        this.a = file;
        this.b = function;
        this.c = consumer;
        this.d = consumer2;
        this.e = aaVar;
        this.f = blVar;
    }
}
