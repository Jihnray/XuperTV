package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0190vm extends MessageNano {
    public static volatile C0190vm[] b;
    public int a;

    public static C0190vm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0190vm[0];
                }
            }
        }
        return b;
    }

    public final C0190vm a() {
        this.a = 86400;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        int i = this.a;
        if (i != 86400) {
            codedOutputByteBufferNano.writeUInt32(1, i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0190vm() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0190vm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                this.a = codedInputByteBufferNano.readUInt32();
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.a;
        if (i != 86400) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(1, i);
        }
        return iComputeSerializedSize;
    }

    public static C0190vm a(byte[] bArr) {
        return (C0190vm) MessageNano.mergeFrom(new C0190vm(), bArr);
    }

    public static C0190vm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0190vm().mergeFrom(codedInputByteBufferNano);
    }
}
