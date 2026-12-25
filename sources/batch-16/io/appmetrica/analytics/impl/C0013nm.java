package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0013nm extends MessageNano {
    public static volatile C0013nm[] c;
    public String a;
    public mm b;

    public static C0013nm[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new C0013nm[0];
                }
            }
        }
        return c;
    }

    public final C0013nm a() {
        this.a = "";
        this.b = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        mm mmVar = this.b;
        if (mmVar != null) {
            codedOutputByteBufferNano.writeMessage(2, mmVar);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0013nm() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        mm mmVar = this.b;
        if (mmVar != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, mmVar);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0013nm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.b == null) {
                    this.b = new mm();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
    }

    public static C0013nm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0013nm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0013nm a(byte[] bArr) {
        return (C0013nm) MessageNano.mergeFrom(new C0013nm(), bArr);
    }
}
