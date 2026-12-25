package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0024o8 extends MessageNano {
    public static volatile C0024o8[] h;
    public byte[] a;
    public byte[] b;
    public g8 c;
    public m8 d;
    public n8 e;
    public n8 f;
    public C0046p8[] g;

    public static C0024o8[] b() {
        if (h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (h == null) {
                    h = new C0024o8[0];
                }
            }
        }
        return h;
    }

    public final C0024o8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.b = bArr;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = C0046p8.b();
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
        g8 g8Var = this.c;
        if (g8Var != null) {
            codedOutputByteBufferNano.writeMessage(3, g8Var);
        }
        m8 m8Var = this.d;
        if (m8Var != null) {
            codedOutputByteBufferNano.writeMessage(4, m8Var);
        }
        n8 n8Var = this.e;
        if (n8Var != null) {
            codedOutputByteBufferNano.writeMessage(5, n8Var);
        }
        n8 n8Var2 = this.f;
        if (n8Var2 != null) {
            codedOutputByteBufferNano.writeMessage(6, n8Var2);
        }
        C0046p8[] c0046p8Arr = this.g;
        if (c0046p8Arr != null && c0046p8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0046p8[] c0046p8Arr2 = this.g;
                if (i >= c0046p8Arr2.length) {
                    break;
                }
                C0046p8 c0046p8 = c0046p8Arr2[i];
                if (c0046p8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c0046p8);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0024o8() {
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
        g8 g8Var = this.c;
        if (g8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, g8Var);
        }
        m8 m8Var = this.d;
        if (m8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, m8Var);
        }
        n8 n8Var = this.e;
        if (n8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, n8Var);
        }
        n8 n8Var2 = this.f;
        if (n8Var2 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, n8Var2);
        }
        C0046p8[] c0046p8Arr = this.g;
        if (c0046p8Arr != null && c0046p8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0046p8[] c0046p8Arr2 = this.g;
                if (i >= c0046p8Arr2.length) {
                    break;
                }
                C0046p8 c0046p8 = c0046p8Arr2[i];
                if (c0046p8 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, c0046p8);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static C0024o8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0024o8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0024o8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
                    this.c = new g8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                if (this.d == null) {
                    this.d = new m8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            } else if (tag == 42) {
                if (this.e == null) {
                    this.e = new n8();
                }
                codedInputByteBufferNano.readMessage(this.e);
            } else if (tag == 50) {
                if (this.f == null) {
                    this.f = new n8();
                }
                codedInputByteBufferNano.readMessage(this.f);
            } else if (tag != 58) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C0046p8[] c0046p8Arr = this.g;
                int length = c0046p8Arr == null ? 0 : c0046p8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0046p8[] c0046p8Arr2 = new C0046p8[i];
                if (length != 0) {
                    System.arraycopy(c0046p8Arr, 0, c0046p8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0046p8 c0046p8 = new C0046p8();
                    c0046p8Arr2[length] = c0046p8;
                    codedInputByteBufferNano.readMessage(c0046p8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0046p8 c0046p9 = new C0046p8();
                c0046p8Arr2[length] = c0046p9;
                codedInputByteBufferNano.readMessage(c0046p9);
                this.g = c0046p8Arr2;
            }
        }
    }

    public static C0024o8 a(byte[] bArr) {
        return (C0024o8) MessageNano.mergeFrom(new C0024o8(), bArr);
    }
}
