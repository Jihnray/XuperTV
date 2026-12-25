package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h8 extends MessageNano {
    public static volatile h8[] c;
    public long a;
    public int b;

    public static h8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new h8[0];
                }
            }
        }
        return c;
    }

    public final h8 a() {
        this.a = 0L;
        this.b = 0;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        long j = this.a;
        if (j != 0) {
            codedOutputByteBufferNano.writeInt64(1, j);
        }
        int i = this.b;
        if (i != 0) {
            codedOutputByteBufferNano.writeInt32(2, i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public h8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j = this.a;
        if (j != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j);
        }
        int i = this.b;
        if (i != 0) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final h8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.b = codedInputByteBufferNano.readInt32();
            }
        }
    }

    public static h8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new h8().mergeFrom(codedInputByteBufferNano);
    }

    public static h8 a(byte[] bArr) {
        return (h8) MessageNano.mergeFrom(new h8(), bArr);
    }
}
