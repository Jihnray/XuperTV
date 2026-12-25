package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h9 extends MessageNano {
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final int j = 6;
    public static final int k = 7;
    public static final int l = 8;
    public static final int m = 9;
    public static final int n = 10;
    public static final int o = 11;
    public static final int p = 12;
    public static volatile h9[] q;
    public long a;
    public g9 b;
    public f9[] c;

    public static h9[] b() {
        if (q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (q == null) {
                    q = new h9[0];
                }
            }
        }
        return q;
    }

    public final h9 a() {
        this.a = 0L;
        this.b = null;
        this.c = f9.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        codedOutputByteBufferNano.writeUInt64(1, this.a);
        g9 g9Var = this.b;
        if (g9Var != null) {
            codedOutputByteBufferNano.writeMessage(2, g9Var);
        }
        f9[] f9VarArr = this.c;
        if (f9VarArr != null && f9VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                f9[] f9VarArr2 = this.c;
                if (i2 >= f9VarArr2.length) {
                    break;
                }
                f9 f9Var = f9VarArr2[i2];
                if (f9Var != null) {
                    codedOutputByteBufferNano.writeMessage(3, f9Var);
                }
                i2++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public h9() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeUInt64Size = CodedOutputByteBufferNano.computeUInt64Size(1, this.a) + super.computeSerializedSize();
        g9 g9Var = this.b;
        if (g9Var != null) {
            iComputeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(2, g9Var);
        }
        f9[] f9VarArr = this.c;
        if (f9VarArr != null && f9VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                f9[] f9VarArr2 = this.c;
                if (i2 >= f9VarArr2.length) {
                    break;
                }
                f9 f9Var = f9VarArr2[i2];
                if (f9Var != null) {
                    iComputeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(3, f9Var);
                }
                i2++;
            }
        }
        return iComputeUInt64Size;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final h9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new g9();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                f9[] f9VarArr = this.c;
                int length = f9VarArr == null ? 0 : f9VarArr.length;
                int i2 = repeatedFieldArrayLength + length;
                f9[] f9VarArr2 = new f9[i2];
                if (length != 0) {
                    System.arraycopy(f9VarArr, 0, f9VarArr2, 0, length);
                }
                while (length < i2 - 1) {
                    f9 f9Var = new f9();
                    f9VarArr2[length] = f9Var;
                    codedInputByteBufferNano.readMessage(f9Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                f9 f9Var2 = new f9();
                f9VarArr2[length] = f9Var2;
                codedInputByteBufferNano.readMessage(f9Var2);
                this.c = f9VarArr2;
            }
        }
    }

    public static h9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new h9().mergeFrom(codedInputByteBufferNano);
    }

    public static h9 a(byte[] bArr) {
        return (h9) MessageNano.mergeFrom(new h9(), bArr);
    }
}
