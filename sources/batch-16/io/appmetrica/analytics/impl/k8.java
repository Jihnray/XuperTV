package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k8 extends MessageNano {
    public static volatile k8[] b;
    public i8 a;

    public static k8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new k8[0];
                }
            }
        }
        return b;
    }

    public final k8 a() {
        this.a = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        i8 i8Var = this.a;
        if (i8Var != null) {
            codedOutputByteBufferNano.writeMessage(1, i8Var);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public k8() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final k8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
                    this.a = new i8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        i8 i8Var = this.a;
        if (i8Var != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, i8Var);
        }
        return iComputeSerializedSize;
    }

    public static k8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new k8().mergeFrom(codedInputByteBufferNano);
    }

    public static k8 a(byte[] bArr) {
        return (k8) MessageNano.mergeFrom(new k8(), bArr);
    }
}
