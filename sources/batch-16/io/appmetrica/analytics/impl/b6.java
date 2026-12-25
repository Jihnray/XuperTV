package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b6 extends MessageNano {
    public static volatile b6[] g;
    public String a;
    public int b;
    public long c;
    public String d;
    public int e;
    public a6[] f;

    public static b6[] b() {
        if (g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (g == null) {
                    g = new b6[0];
                }
            }
        }
        return g;
    }

    public final b6 a() {
        this.a = "";
        this.b = 0;
        this.c = 0L;
        this.d = "";
        this.e = 0;
        this.f = a6.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        codedOutputByteBufferNano.writeString(1, this.a);
        codedOutputByteBufferNano.writeSInt32(2, this.b);
        codedOutputByteBufferNano.writeSInt64(3, this.c);
        if (!this.d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.d);
        }
        int i = this.e;
        if (i != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i);
        }
        a6[] a6VarArr = this.f;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a6[] a6VarArr2 = this.f;
                if (i2 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i2];
                if (a6Var != null) {
                    codedOutputByteBufferNano.writeMessage(6, a6Var);
                }
                i2++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public b6() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSInt64Size = CodedOutputByteBufferNano.computeSInt64Size(3, this.c) + CodedOutputByteBufferNano.computeSInt32Size(2, this.b) + CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
        if (!this.d.equals("")) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.d);
        }
        int i = this.e;
        if (i != 0) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeUInt32Size(5, i);
        }
        a6[] a6VarArr = this.f;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a6[] a6VarArr2 = this.f;
                if (i2 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i2];
                if (a6Var != null) {
                    iComputeSInt64Size += CodedOutputByteBufferNano.computeMessageSize(6, a6Var);
                }
                i2++;
            }
        }
        return iComputeSInt64Size;
    }

    public static b6 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new b6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final b6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.b = codedInputByteBufferNano.readSInt32();
            } else if (tag == 24) {
                this.c = codedInputByteBufferNano.readSInt64();
            } else if (tag == 34) {
                this.d = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                this.e = codedInputByteBufferNano.readUInt32();
            } else if (tag != 50) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                a6[] a6VarArr = this.f;
                int length = a6VarArr == null ? 0 : a6VarArr.length;
                int i = repeatedFieldArrayLength + length;
                a6[] a6VarArr2 = new a6[i];
                if (length != 0) {
                    System.arraycopy(a6VarArr, 0, a6VarArr2, 0, length);
                }
                while (length < i - 1) {
                    a6 a6Var = new a6();
                    a6VarArr2[length] = a6Var;
                    codedInputByteBufferNano.readMessage(a6Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                a6 a6Var2 = new a6();
                a6VarArr2[length] = a6Var2;
                codedInputByteBufferNano.readMessage(a6Var2);
                this.f = a6VarArr2;
            }
        }
    }

    public static b6 a(byte[] bArr) {
        return (b6) MessageNano.mergeFrom(new b6(), bArr);
    }
}
