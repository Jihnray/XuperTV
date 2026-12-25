package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0059pm extends MessageNano {
    public static volatile C0059pm[] b;
    public long a;

    public static C0059pm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0059pm[0];
                }
            }
        }
        return b;
    }

    public final C0059pm a() {
        this.a = 10000L;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        long j = this.a;
        if (j != 10000) {
            codedOutputByteBufferNano.writeInt64(1, j);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0059pm() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0059pm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag != 8) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.a = codedInputByteBufferNano.readInt64();
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j = this.a;
        if (j != 10000) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(1, j);
        }
        return iComputeSerializedSize;
    }

    public static C0059pm a(byte[] bArr) {
        return (C0059pm) MessageNano.mergeFrom(new C0059pm(), bArr);
    }

    public static C0059pm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0059pm().mergeFrom(codedInputByteBufferNano);
    }
}
