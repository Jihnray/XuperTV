package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c6 extends MessageNano {
    public static volatile c6[] f;
    public String a;
    public String b;
    public a6[] c;
    public c6 d;
    public c6[] e;

    public static c6[] b() {
        if (f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (f == null) {
                    f = new c6[0];
                }
            }
        }
        return f;
    }

    public final c6 a() {
        this.a = "";
        this.b = "";
        this.c = a6.b();
        this.d = null;
        this.e = b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        codedOutputByteBufferNano.writeString(1, this.a);
        if (!this.b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.b);
        }
        a6[] a6VarArr = this.c;
        int i = 0;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a6[] a6VarArr2 = this.c;
                if (i2 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i2];
                if (a6Var != null) {
                    codedOutputByteBufferNano.writeMessage(3, a6Var);
                }
                i2++;
            }
        }
        c6 c6Var = this.d;
        if (c6Var != null) {
            codedOutputByteBufferNano.writeMessage(4, c6Var);
        }
        c6[] c6VarArr = this.e;
        if (c6VarArr != null && c6VarArr.length > 0) {
            while (true) {
                c6[] c6VarArr2 = this.e;
                if (i >= c6VarArr2.length) {
                    break;
                }
                c6 c6Var2 = c6VarArr2[i];
                if (c6Var2 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c6Var2);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public c6() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeStringSize = CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
        if (!this.b.equals("")) {
            iComputeStringSize += CodedOutputByteBufferNano.computeStringSize(2, this.b);
        }
        a6[] a6VarArr = this.c;
        int i = 0;
        if (a6VarArr != null && a6VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a6[] a6VarArr2 = this.c;
                if (i2 >= a6VarArr2.length) {
                    break;
                }
                a6 a6Var = a6VarArr2[i2];
                if (a6Var != null) {
                    iComputeStringSize += CodedOutputByteBufferNano.computeMessageSize(3, a6Var);
                }
                i2++;
            }
        }
        c6 c6Var = this.d;
        if (c6Var != null) {
            iComputeStringSize += CodedOutputByteBufferNano.computeMessageSize(4, c6Var);
        }
        c6[] c6VarArr = this.e;
        if (c6VarArr != null && c6VarArr.length > 0) {
            while (true) {
                c6[] c6VarArr2 = this.e;
                if (i >= c6VarArr2.length) {
                    break;
                }
                c6 c6Var2 = c6VarArr2[i];
                if (c6Var2 != null) {
                    iComputeStringSize += CodedOutputByteBufferNano.computeMessageSize(5, c6Var2);
                }
                i++;
            }
        }
        return iComputeStringSize;
    }

    public static c6 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new c6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final c6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.b = codedInputByteBufferNano.readString();
            } else if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                a6[] a6VarArr = this.c;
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
                this.c = a6VarArr2;
            } else if (tag == 34) {
                if (this.d == null) {
                    this.d = new c6();
                }
                codedInputByteBufferNano.readMessage(this.d);
            } else if (tag != 42) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                c6[] c6VarArr = this.e;
                int length2 = c6VarArr == null ? 0 : c6VarArr.length;
                int i2 = repeatedFieldArrayLength2 + length2;
                c6[] c6VarArr2 = new c6[i2];
                if (length2 != 0) {
                    System.arraycopy(c6VarArr, 0, c6VarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    c6 c6Var = new c6();
                    c6VarArr2[length2] = c6Var;
                    codedInputByteBufferNano.readMessage(c6Var);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                c6 c6Var2 = new c6();
                c6VarArr2[length2] = c6Var2;
                codedInputByteBufferNano.readMessage(c6Var2);
                this.e = c6VarArr2;
            }
        }
    }

    public static c6 a(byte[] bArr) {
        return (c6) MessageNano.mergeFrom(new c6(), bArr);
    }
}
