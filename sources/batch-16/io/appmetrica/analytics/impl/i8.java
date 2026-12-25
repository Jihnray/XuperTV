package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i8 extends MessageNano {
    public static volatile i8[] f;
    public byte[] a;
    public byte[] b;
    public m8 c;
    public j8[] d;
    public int e;

    public static i8[] b() {
        if (f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (f == null) {
                    f = new i8[0];
                }
            }
        }
        return f;
    }

    public final i8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.b = bArr;
        this.c = null;
        this.d = j8.b();
        this.e = 0;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.b);
        }
        m8 m8Var = this.c;
        if (m8Var != null) {
            codedOutputByteBufferNano.writeMessage(3, m8Var);
        }
        j8[] j8VarArr = this.d;
        if (j8VarArr != null && j8VarArr.length > 0) {
            int i = 0;
            while (true) {
                j8[] j8VarArr2 = this.d;
                if (i >= j8VarArr2.length) {
                    break;
                }
                j8 j8Var = j8VarArr2[i];
                if (j8Var != null) {
                    codedOutputByteBufferNano.writeMessage(4, j8Var);
                }
                i++;
            }
        }
        int i2 = this.e;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public i8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        if (!Arrays.equals(this.b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.b);
        }
        m8 m8Var = this.c;
        if (m8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, m8Var);
        }
        j8[] j8VarArr = this.d;
        if (j8VarArr != null && j8VarArr.length > 0) {
            int i = 0;
            while (true) {
                j8[] j8VarArr2 = this.d;
                if (i >= j8VarArr2.length) {
                    break;
                }
                j8 j8Var = j8VarArr2[i];
                if (j8Var != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, j8Var);
                }
                i++;
            }
        }
        int i2 = this.e;
        if (i2 != 0) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(5, i2);
        }
        return iComputeSerializedSize;
    }

    public static i8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new i8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final i8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new m8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                j8[] j8VarArr = this.d;
                int length = j8VarArr == null ? 0 : j8VarArr.length;
                int i = repeatedFieldArrayLength + length;
                j8[] j8VarArr2 = new j8[i];
                if (length != 0) {
                    System.arraycopy(j8VarArr, 0, j8VarArr2, 0, length);
                }
                while (length < i - 1) {
                    j8 j8Var = new j8();
                    j8VarArr2[length] = j8Var;
                    codedInputByteBufferNano.readMessage(j8Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                j8 j8Var2 = new j8();
                j8VarArr2[length] = j8Var2;
                codedInputByteBufferNano.readMessage(j8Var2);
                this.d = j8VarArr2;
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.e = codedInputByteBufferNano.readUInt32();
            }
        }
    }

    public static i8 a(byte[] bArr) {
        return (i8) MessageNano.mergeFrom(new i8(), bArr);
    }
}
