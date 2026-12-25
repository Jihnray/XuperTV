package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.m7;
import com.google.android.gms.internal.measurement.n7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m7<MessageType extends n7<MessageType, BuilderType>, BuilderType extends m7<MessageType, BuilderType>> implements ka {
    protected abstract m7 g(n7 n7Var);

    public abstract m7 h(byte[] bArr, int i, int i2);

    public abstract m7 i(byte[] bArr, int i, int i2, r8 r8Var);

    @Override // com.google.android.gms.internal.measurement.ka
    public final /* synthetic */ ka r(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.ka
    public final /* synthetic */ ka x(byte[] bArr, r8 r8Var) {
        return i(bArr, 0, bArr.length, r8Var);
    }

    @Override // com.google.android.gms.internal.measurement.ka
    public final /* bridge */ /* synthetic */ ka P(la laVar) {
        if (b().getClass().isInstance(laVar)) {
            return g((n7) laVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
