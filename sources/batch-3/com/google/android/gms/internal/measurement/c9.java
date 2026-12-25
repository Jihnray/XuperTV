package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.c9;
import com.google.android.gms.internal.measurement.f9;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c9<MessageType extends f9<MessageType, BuilderType>, BuilderType extends c9<MessageType, BuilderType>> extends m7<MessageType, BuilderType> {
    private final f9 a;
    protected f9 b;
    protected boolean c = false;

    @Override // com.google.android.gms.internal.measurement.ma
    public final /* synthetic */ la b() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.m7
    public final /* bridge */ /* synthetic */ m7 h(byte[] bArr, int i, int i2) throws o9 {
        m(bArr, 0, i2, r8.c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.m7
    public final /* bridge */ /* synthetic */ m7 i(byte[] bArr, int i, int i2, r8 r8Var) throws o9 {
        m(bArr, 0, i2, r8Var);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.m7
    protected final /* synthetic */ m7 g(n7 n7Var) {
        l((f9) n7Var);
        return this;
    }

    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public final c9 clone() {
        c9 c9Var = (c9) this.a.w(5, null, null);
        c9Var.l(E());
        return c9Var;
    }

    public final c9 l(f9 f9Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        j(this.b, f9Var);
        return this;
    }

    public final c9 m(byte[] bArr, int i, int i2, r8 r8Var) throws o9 {
        if (this.c) {
            p();
            this.c = false;
        }
        try {
            ta.a().b(this.b.getClass()).h(this.b, bArr, 0, i2, new q7(r8Var));
            return this;
        } catch (o9 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw o9.f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.ka
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public MessageType E() {
        if (this.c) {
            return (MessageType) this.b;
        }
        f9 f9Var = this.b;
        ta.a().b(f9Var.getClass()).a(f9Var);
        this.c = true;
        return (MessageType) this.b;
    }

    protected void p() {
        f9 f9Var = (f9) this.b.w(4, null, null);
        j(f9Var, this.b);
        this.b = f9Var;
    }

    protected c9(MessageType messagetype) {
        this.a = messagetype;
        this.b = (f9) messagetype.w(4, null, null);
    }

    private static final void j(f9 f9Var, f9 f9Var2) {
        ta.a().b(f9Var.getClass()).f(f9Var, f9Var2);
    }

    public final MessageType n() {
        MessageType messagetype;
        MessageType messagetype2 = (MessageType) E();
        byte bByteValue = ((Byte) messagetype2.w(1, null, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zB = ta.a().b(messagetype2.getClass()).b(messagetype2);
                if (true != zB) {
                    messagetype = null;
                } else {
                    messagetype = messagetype2;
                }
                messagetype2.w(2, messagetype, null);
                if (zB) {
                    return messagetype2;
                }
            }
            throw new nb(messagetype2);
        }
        return messagetype2;
    }
}
