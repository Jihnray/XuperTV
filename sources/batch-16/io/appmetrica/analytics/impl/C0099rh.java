package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0099rh extends Sg {
    public final boolean a(Q5 q5) {
        ((l5) ((Sg) this).a.p).e();
        Sk sk = ((Sg) this).a.j;
        synchronized (sk) {
            Ek ekB = sk.b(q5);
            if (ekB.g) {
                ekB.g = false;
                Vk vk = ekB.b;
                vk.a(Vk.i, Boolean.FALSE);
                vk.b();
            }
            if (sk.g != 1) {
                sk.b(sk.f, q5);
            }
            sk.g = 1;
        }
        return true;
    }

    public C0099rh(Y4 y4) {
        super(y4);
    }
}
