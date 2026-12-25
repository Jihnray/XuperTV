package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m8 extends MessageNano {
    public static volatile m8[] c;
    public l8[] a;
    public int b;

    public static m8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new m8[0];
                }
            }
        }
        return c;
    }

    public final m8 a() {
        this.a = l8.b();
        this.b = 0;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        l8[] l8VarArr = this.a;
        if (l8VarArr != null && l8VarArr.length > 0) {
            int i = 0;
            while (true) {
                l8[] l8VarArr2 = this.a;
                if (i >= l8VarArr2.length) {
                    break;
                }
                l8 l8Var = l8VarArr2[i];
                if (l8Var != null) {
                    codedOutputByteBufferNano.writeMessage(1, l8Var);
                }
                i++;
            }
        }
        int i2 = this.b;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public m8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        l8[] l8VarArr = this.a;
        if (l8VarArr != null && l8VarArr.length > 0) {
            int i = 0;
            while (true) {
                l8[] l8VarArr2 = this.a;
                if (i >= l8VarArr2.length) {
                    break;
                }
                l8 l8Var = l8VarArr2[i];
                if (l8Var != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, l8Var);
                }
                i++;
            }
        }
        int i2 = this.b;
        if (i2 != 0) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(2, i2);
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final m8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                l8[] l8VarArr = this.a;
                int length = l8VarArr == null ? 0 : l8VarArr.length;
                int i = repeatedFieldArrayLength + length;
                l8[] l8VarArr2 = new l8[i];
                if (length != 0) {
                    System.arraycopy(l8VarArr, 0, l8VarArr2, 0, length);
                }
                while (length < i - 1) {
                    l8 l8Var = new l8();
                    l8VarArr2[length] = l8Var;
                    codedInputByteBufferNano.readMessage(l8Var);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                l8 l8Var2 = new l8();
                l8VarArr2[length] = l8Var2;
                codedInputByteBufferNano.readMessage(l8Var2);
                this.a = l8VarArr2;
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                this.b = codedInputByteBufferNano.readUInt32();
            }
        }
    }

    public static m8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new m8().mergeFrom(codedInputByteBufferNano);
    }

    public static m8 a(byte[] bArr) {
        return (m8) MessageNano.mergeFrom(new m8(), bArr);
    }
}
