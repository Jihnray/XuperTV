package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class I8 {
    public final Ec a;
    public final Ec b;

    public I8() {
        this(new W7(), new M9(), new b());
    }

    public I8(W7 w7, M9 m9, b bVar) {
        Ec ec2 = new Ec(w7);
        this.a = ec2;
        ec2.a(J8.NONE, w7);
        ec2.a(J8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, m9);
        ec2.a(J8.AES_VALUE_ENCRYPTION, bVar);
        this.b = new Ec(w7);
    }
}
