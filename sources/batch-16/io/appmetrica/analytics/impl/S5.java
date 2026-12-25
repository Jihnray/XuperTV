package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class S5 extends MessageNano {
    public static volatile S5[] d;
    public b6 a;
    public b6[] b;
    public String c;

    public static S5[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (d == null) {
                    d = new S5[0];
                }
            }
        }
        return d;
    }

    public final S5 a() {
        this.a = null;
        this.b = b6.b();
        this.c = "";
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        b6 b6Var = this.a;
        if (b6Var != null) {
            codedOutputByteBufferNano.writeMessage(1, b6Var);
        }
        b6[] b6VarArr = this.b;
        if (b6VarArr != null && b6VarArr.length > 0) {
            int i = 0;
            while (true) {
                b6[] b6VarArr2 = this.b;
                if (i >= b6VarArr2.length) {
                    break;
                }
                b6 b6Var2 = b6VarArr2[i];
                if (b6Var2 != null) {
                    codedOutputByteBufferNano.writeMessage(2, b6Var2);
                }
                i++;
            }
        }
        if (!this.c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public S5() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        b6 b6Var = this.a;
        if (b6Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, b6Var);
        }
        b6[] b6VarArr = this.b;
        if (b6VarArr != null && b6VarArr.length > 0) {
            int i = 0;
            while (true) {
                b6[] b6VarArr2 = this.b;
                if (i >= b6VarArr2.length) {
                    break;
                }
                b6 b6Var2 = b6VarArr2[i];
                if (b6Var2 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, b6Var2);
                }
                i++;
            }
        }
        if (!this.c.equals("")) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.c);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final S5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new b6();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                b6[] b6VarArr = this.b;
                int length = b6VarArr == null ? 0 : b6VarArr.length;
                int i = repeatedFieldArrayLength + length;
                b6[] b6VarArr2 = new b6[i];
                if (length != 0) {
                    System.arraycopy(b6VarArr, 0, b6VarArr2, 0, length);
                }
                while (length < i - 1) {
                    b6 b6Var = new b6();
                    b6VarArr2[length] = b6Var;
                    codedInputByteBufferNano.readMessage(b6Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                b6 b6Var2 = new b6();
                b6VarArr2[length] = b6Var2;
                codedInputByteBufferNano.readMessage(b6Var2);
                this.b = b6VarArr2;
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.c = codedInputByteBufferNano.readString();
            }
        }
    }

    public static S5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new S5().mergeFrom(codedInputByteBufferNano);
    }

    public static S5 a(byte[] bArr) {
        return (S5) MessageNano.mergeFrom(new S5(), bArr);
    }
}
