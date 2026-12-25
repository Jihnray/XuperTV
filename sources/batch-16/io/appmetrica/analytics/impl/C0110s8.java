package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0110s8 extends MessageNano {
    public static volatile C0110s8[] c;
    public C0024o8 a;
    public C0091r8 b;

    public static C0110s8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new C0110s8[0];
                }
            }
        }
        return c;
    }

    public final C0110s8 a() {
        this.a = null;
        this.b = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0024o8 c0024o8 = this.a;
        if (c0024o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0024o8);
        }
        C0091r8 c0091r8 = this.b;
        if (c0091r8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0091r8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0110s8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0024o8 c0024o8 = this.a;
        if (c0024o8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0024o8);
        }
        C0091r8 c0091r8 = this.b;
        if (c0091r8 != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0091r8);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0110s8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0024o8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0091r8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0110s8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0110s8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0110s8 a(byte[] bArr) {
        return (C0110s8) MessageNano.mergeFrom(new C0110s8(), bArr);
    }
}
