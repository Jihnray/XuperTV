package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n8 extends MessageNano {
    public static volatile n8[] c;
    public d8 a;
    public d8[] b;

    public static n8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new n8[0];
                }
            }
        }
        return c;
    }

    public final n8 a() {
        this.a = null;
        this.b = d8.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        d8 d8Var = this.a;
        if (d8Var != null) {
            codedOutputByteBufferNano.writeMessage(1, d8Var);
        }
        d8[] d8VarArr = this.b;
        if (d8VarArr != null && d8VarArr.length > 0) {
            int i = 0;
            while (true) {
                d8[] d8VarArr2 = this.b;
                if (i >= d8VarArr2.length) {
                    break;
                }
                d8 d8Var2 = d8VarArr2[i];
                if (d8Var2 != null) {
                    codedOutputByteBufferNano.writeMessage(2, d8Var2);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public n8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        d8 d8Var = this.a;
        if (d8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, d8Var);
        }
        d8[] d8VarArr = this.b;
        if (d8VarArr != null && d8VarArr.length > 0) {
            int i = 0;
            while (true) {
                d8[] d8VarArr2 = this.b;
                if (i >= d8VarArr2.length) {
                    break;
                }
                d8 d8Var2 = d8VarArr2[i];
                if (d8Var2 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, d8Var2);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final n8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new d8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                d8[] d8VarArr = this.b;
                int length = d8VarArr == null ? 0 : d8VarArr.length;
                int i = repeatedFieldArrayLength + length;
                d8[] d8VarArr2 = new d8[i];
                if (length != 0) {
                    System.arraycopy(d8VarArr, 0, d8VarArr2, 0, length);
                }
                while (length < i - 1) {
                    d8 d8Var = new d8();
                    d8VarArr2[length] = d8Var;
                    codedInputByteBufferNano.readMessage(d8Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                d8 d8Var2 = new d8();
                d8VarArr2[length] = d8Var2;
                codedInputByteBufferNano.readMessage(d8Var2);
                this.b = d8VarArr2;
            }
        }
    }

    public static n8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new n8().mergeFrom(codedInputByteBufferNano);
    }

    public static n8 a(byte[] bArr) {
        return (n8) MessageNano.mergeFrom(new n8(), bArr);
    }
}
