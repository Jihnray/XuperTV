package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f8 extends MessageNano {
    public static volatile f8[] e;
    public C0024o8 a;
    public C0068q8 b;
    public h8 c;
    public n8 d;

    public static f8[] b() {
        if (e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (e == null) {
                    e = new f8[0];
                }
            }
        }
        return e;
    }

    public final f8 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0024o8 c0024o8 = this.a;
        if (c0024o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0024o8);
        }
        C0068q8 c0068q8 = this.b;
        if (c0068q8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0068q8);
        }
        h8 h8Var = this.c;
        if (h8Var != null) {
            codedOutputByteBufferNano.writeMessage(3, h8Var);
        }
        n8 n8Var = this.d;
        if (n8Var != null) {
            codedOutputByteBufferNano.writeMessage(4, n8Var);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public f8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0024o8 c0024o8 = this.a;
        if (c0024o8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0024o8);
        }
        C0068q8 c0068q8 = this.b;
        if (c0068q8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0068q8);
        }
        h8 h8Var = this.c;
        if (h8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, h8Var);
        }
        n8 n8Var = this.d;
        if (n8Var != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, n8Var);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final f8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new C0068q8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new h8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.d == null) {
                    this.d = new n8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            }
        }
    }

    public static f8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new f8().mergeFrom(codedInputByteBufferNano);
    }

    public static f8 a(byte[] bArr) {
        return (f8) MessageNano.mergeFrom(new f8(), bArr);
    }
}
