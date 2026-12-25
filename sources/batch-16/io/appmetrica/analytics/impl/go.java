package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class go extends MessageNano {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static volatile go[] i;
    public byte[] a;
    public int b;
    public ho c;
    public io d;

    public static go[] b() {
        if (i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (i == null) {
                    i = new go[0];
                }
            }
        }
        return i;
    }

    public final go a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.b = 0;
        this.c = null;
        this.d = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        codedOutputByteBufferNano.writeBytes(1, this.a);
        codedOutputByteBufferNano.writeInt32(2, this.b);
        ho hoVar = this.c;
        if (hoVar != null) {
            codedOutputByteBufferNano.writeMessage(3, hoVar);
        }
        io ioVar = this.d;
        if (ioVar != null) {
            codedOutputByteBufferNano.writeMessage(4, ioVar);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public go() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(2, this.b) + CodedOutputByteBufferNano.computeBytesSize(1, this.a) + super.computeSerializedSize();
        ho hoVar = this.c;
        if (hoVar != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, hoVar);
        }
        io ioVar = this.d;
        if (ioVar != null) {
            return iComputeInt32Size + CodedOutputByteBufferNano.computeMessageSize(4, ioVar);
        }
        return iComputeInt32Size;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final go mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.b = int32;
                }
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new ho();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.d == null) {
                    this.d = new io();
                }
                codedInputByteBufferNano.readMessage(this.d);
            }
        }
    }

    public static go b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new go().mergeFrom(codedInputByteBufferNano);
    }

    public static go a(byte[] bArr) {
        return (go) MessageNano.mergeFrom(new go(), bArr);
    }
}
