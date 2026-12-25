package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0037om extends MessageNano {
    public static volatile C0037om[] b;
    public C0013nm[] a;

    public static C0037om[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0037om[0];
                }
            }
        }
        return b;
    }

    public final C0037om a() {
        this.a = C0013nm.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0013nm[] c0013nmArr = this.a;
        if (c0013nmArr != null && c0013nmArr.length > 0) {
            int i = 0;
            while (true) {
                C0013nm[] c0013nmArr2 = this.a;
                if (i >= c0013nmArr2.length) {
                    break;
                }
                C0013nm c0013nm = c0013nmArr2[i];
                if (c0013nm != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0013nm);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0037om() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0037om mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0013nm[] c0013nmArr = this.a;
                int length = c0013nmArr == null ? 0 : c0013nmArr.length;
                int i = repeatedFieldArrayLength + length;
                C0013nm[] c0013nmArr2 = new C0013nm[i];
                if (length != 0) {
                    System.arraycopy(c0013nmArr, 0, c0013nmArr2, 0, length);
                }
                while (length < i - 1) {
                    C0013nm c0013nm = new C0013nm();
                    c0013nmArr2[length] = c0013nm;
                    codedInputByteBufferNano.readMessage(c0013nm);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0013nm c0013nm2 = new C0013nm();
                c0013nmArr2[length] = c0013nm2;
                codedInputByteBufferNano.readMessage(c0013nm2);
                this.a = c0013nmArr2;
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0013nm[] c0013nmArr = this.a;
        if (c0013nmArr != null && c0013nmArr.length > 0) {
            int i = 0;
            while (true) {
                C0013nm[] c0013nmArr2 = this.a;
                if (i >= c0013nmArr2.length) {
                    break;
                }
                C0013nm c0013nm = c0013nmArr2[i];
                if (c0013nm != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0013nm);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static C0037om b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0037om().mergeFrom(codedInputByteBufferNano);
    }

    public static C0037om a(byte[] bArr) {
        return (C0037om) MessageNano.mergeFrom(new C0037om(), bArr);
    }
}
