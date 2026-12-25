package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mm extends MessageNano {
    public static volatile mm[] b;
    public String a;

    public static mm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new mm[0];
                }
            }
        }
        return b;
    }

    public final mm a() {
        this.a = "";
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public mm() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final mm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                this.a = codedInputByteBufferNano.readString();
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        return iComputeSerializedSize;
    }

    public static mm a(byte[] bArr) {
        return (mm) MessageNano.mergeFrom(new mm(), bArr);
    }

    public static mm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new mm().mergeFrom(codedInputByteBufferNano);
    }
}
