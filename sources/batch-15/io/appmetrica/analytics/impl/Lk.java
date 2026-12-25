package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Lk extends MessageNano {
    public static volatile Lk[] b;
    public Mk[] a;

    public static Lk[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new Lk[0];
                }
            }
        }
        return b;
    }

    public final Lk a() {
        this.a = Mk.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        Mk[] mkArr = this.a;
        if (mkArr != null && mkArr.length > 0) {
            int i = 0;
            while (true) {
                Mk[] mkArr2 = this.a;
                if (i >= mkArr2.length) {
                    break;
                }
                Mk mk = mkArr2[i];
                if (mk != null) {
                    codedOutputByteBufferNano.writeMessage(1, mk);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public Lk() {
        a();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Lk mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                Mk[] mkArr = this.a;
                int length = mkArr == null ? 0 : mkArr.length;
                int i = repeatedFieldArrayLength + length;
                Mk[] mkArr2 = new Mk[i];
                if (length != 0) {
                    System.arraycopy(mkArr, 0, mkArr2, 0, length);
                }
                while (length < i - 1) {
                    Mk mk = new Mk();
                    mkArr2[length] = mk;
                    codedInputByteBufferNano.readMessage(mk);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                Mk mk2 = new Mk();
                mkArr2[length] = mk2;
                codedInputByteBufferNano.readMessage(mk2);
                this.a = mkArr2;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        Mk[] mkArr = this.a;
        if (mkArr != null && mkArr.length > 0) {
            int i = 0;
            while (true) {
                Mk[] mkArr2 = this.a;
                if (i >= mkArr2.length) {
                    break;
                }
                Mk mk = mkArr2[i];
                if (mk != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, mk);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static Lk b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Lk().mergeFrom(codedInputByteBufferNano);
    }

    public static Lk a(byte[] bArr) {
        return (Lk) MessageNano.mergeFrom(new Lk(), bArr);
    }
}
