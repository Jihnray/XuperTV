package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j8 extends MessageNano {
    public static volatile j8[] c;
    public int a;
    public f8 b;

    public static j8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new j8[0];
                }
            }
        }
        return c;
    }

    public final j8 a() {
        this.a = 0;
        this.b = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        int i = this.a;
        if (i != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i);
        }
        f8 f8Var = this.b;
        if (f8Var != null) {
            codedOutputByteBufferNano.writeMessage(2, f8Var);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public j8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.a;
        if (i != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i);
        }
        f8 f8Var = this.b;
        if (f8Var != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, f8Var);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final j8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new f8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static j8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new j8().mergeFrom(codedInputByteBufferNano);
    }

    public static j8 a(byte[] bArr) {
        return (j8) MessageNano.mergeFrom(new j8(), bArr);
    }
}
