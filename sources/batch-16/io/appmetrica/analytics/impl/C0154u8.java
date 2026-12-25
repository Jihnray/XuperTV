package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0154u8 extends MessageNano {
    public static volatile C0154u8[] b;
    public C0091r8 a;

    public static C0154u8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0154u8[0];
                }
            }
        }
        return b;
    }

    public final C0154u8 a() {
        this.a = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0091r8 c0091r8 = this.a;
        if (c0091r8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0091r8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0154u8() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0154u8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
                if (this.a == null) {
                    this.a = new C0091r8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0091r8 c0091r8 = this.a;
        if (c0091r8 != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c0091r8);
        }
        return iComputeSerializedSize;
    }

    public static C0154u8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0154u8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0154u8 a(byte[] bArr) {
        return (C0154u8) MessageNano.mergeFrom(new C0154u8(), bArr);
    }
}
