package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d8 extends MessageNano {
    public static volatile d8[] c;
    public byte[] a;
    public h8 b;

    public static d8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new d8[0];
                }
            }
        }
        return c;
    }

    public final d8 a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.b = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        h8 h8Var = this.b;
        if (h8Var != null) {
            codedOutputByteBufferNano.writeMessage(2, h8Var);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public d8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        h8 h8Var = this.b;
        if (h8Var != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, h8Var);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final d8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new h8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static d8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new d8().mergeFrom(codedInputByteBufferNano);
    }

    public static d8 a(byte[] bArr) {
        return (d8) MessageNano.mergeFrom(new d8(), bArr);
    }
}
