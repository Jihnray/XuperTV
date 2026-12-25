package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Y5 extends MessageNano {
    public static final int l = 0;
    public static final int m = 1;
    public static volatile Y5[] n;
    public static byte[] o;
    public static volatile boolean p;
    public c6 a;
    public S5 b;
    public String c;
    public int d;
    public a6[] e;
    public String f;
    public int g;
    public X5 h;
    public byte[] i;
    public byte[] j;
    public U5[] k;

    public static Y5[] b() {
        if (n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (n == null) {
                    n = new Y5[0];
                }
            }
        }
        return n;
    }

    public final Y5 a() {
        this.a = null;
        this.b = null;
        this.c = "";
        this.d = -1;
        this.e = a6.b();
        this.f = "";
        this.g = 0;
        this.h = null;
        this.i = (byte[]) o.clone();
        this.j = WireFormatNano.EMPTY_BYTES;
        this.k = U5.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        c6 c6Var = this.a;
        if (c6Var != null) {
            codedOutputByteBufferNano.writeMessage(1, c6Var);
        }
        S5 s5 = this.b;
        if (s5 != null) {
            codedOutputByteBufferNano.writeMessage(2, s5);
        }
        if (!this.c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.c);
        }
        int i = this.d;
        if (i != -1) {
            codedOutputByteBufferNano.writeInt32(4, i);
        }
        a6[] a6VarArr = this.e;
        int i2 = 0;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a6[] a6VarArr2 = this.e;
                if (i3 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i3];
                if (a6Var != null) {
                    codedOutputByteBufferNano.writeMessage(5, a6Var);
                }
                i3++;
            }
        }
        if (!this.f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f);
        }
        int i4 = this.g;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i4);
        }
        X5 x5 = this.h;
        if (x5 != null) {
            codedOutputByteBufferNano.writeMessage(8, x5);
        }
        if (!Arrays.equals(this.i, o)) {
            codedOutputByteBufferNano.writeBytes(9, this.i);
        }
        if (!Arrays.equals(this.j, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(10, this.j);
        }
        U5[] u5Arr = this.k;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.k;
                if (i2 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i2];
                if (u5 != null) {
                    codedOutputByteBufferNano.writeMessage(11, u5);
                }
                i2++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public Y5() {
        if (!p) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (!p) {
                    o = InternalNano.bytesDefaultValue("JVM");
                    p = true;
                }
            }
        }
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        c6 c6Var = this.a;
        if (c6Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c6Var);
        }
        S5 s5 = this.b;
        if (s5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, s5);
        }
        if (!this.c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.c);
        }
        int i = this.d;
        if (i != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i);
        }
        a6[] a6VarArr = this.e;
        int i2 = 0;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a6[] a6VarArr2 = this.e;
                if (i3 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i3];
                if (a6Var != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, a6Var);
                }
                i3++;
            }
        }
        if (!this.f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f);
        }
        int i4 = this.g;
        if (i4 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i4);
        }
        X5 x5 = this.h;
        if (x5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, x5);
        }
        if (!Arrays.equals(this.i, o)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.i);
        }
        if (!Arrays.equals(this.j, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.j);
        }
        U5[] u5Arr = this.k;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.k;
                if (i2 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i2];
                if (u5 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(11, u5);
                }
                i2++;
            }
        }
        return iComputeSerializedSize;
    }

    public static Y5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Y5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Y5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    if (this.a == null) {
                        this.a = new c6();
                    }
                    codedInputByteBufferNano.readMessage(this.a);
                    break;
                case 18:
                    if (this.b == null) {
                        this.b = new S5();
                    }
                    codedInputByteBufferNano.readMessage(this.b);
                    break;
                case f9.G /* 26 */:
                    this.c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == -1 || int32 == 0 || int32 == 1) {
                        this.d = int32;
                    }
                    break;
                case f9.M /* 42 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    a6[] a6VarArr = this.e;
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
                    this.e = a6VarArr2;
                    break;
                case 50:
                    this.f = codedInputByteBufferNano.readString();
                    break;
                case 56:
                    int int33 = codedInputByteBufferNano.readInt32();
                    if (int33 == 0 || int33 == 1) {
                        this.g = int33;
                    }
                    break;
                case 66:
                    if (this.h == null) {
                        this.h = new X5();
                    }
                    codedInputByteBufferNano.readMessage(this.h);
                    break;
                case 74:
                    this.i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    this.j = codedInputByteBufferNano.readBytes();
                    break;
                case 90:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                    U5[] u5Arr = this.k;
                    int length2 = u5Arr == null ? 0 : u5Arr.length;
                    int i2 = repeatedFieldArrayLength2 + length2;
                    U5[] u5Arr2 = new U5[i2];
                    if (length2 != 0) {
                        System.arraycopy(u5Arr, 0, u5Arr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        U5 u5 = new U5();
                        u5Arr2[length2] = u5;
                        codedInputByteBufferNano.readMessage(u5);
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    U5 u6 = new U5();
                    u5Arr2[length2] = u6;
                    codedInputByteBufferNano.readMessage(u6);
                    this.k = u5Arr2;
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    public static Y5 a(byte[] bArr) {
        return (Y5) MessageNano.mergeFrom(new Y5(), bArr);
    }
}
