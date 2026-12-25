package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0220x3 extends MessageNano {
    public static volatile C0220x3[] b;
    public C0196w3[] a;

    public static C0220x3[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0220x3[0];
                }
            }
        }
        return b;
    }

    public final C0220x3 a() {
        this.a = C0196w3.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0196w3[] c0196w3Arr = this.a;
        if (c0196w3Arr != null && c0196w3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0196w3[] c0196w3Arr2 = this.a;
                if (i >= c0196w3Arr2.length) {
                    break;
                }
                C0196w3 c0196w3 = c0196w3Arr2[i];
                if (c0196w3 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0196w3);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0220x3() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0220x3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
                C0196w3[] c0196w3Arr = this.a;
                int length = c0196w3Arr == null ? 0 : c0196w3Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0196w3[] c0196w3Arr2 = new C0196w3[i];
                if (length != 0) {
                    System.arraycopy(c0196w3Arr, 0, c0196w3Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0196w3 c0196w3 = new C0196w3();
                    c0196w3Arr2[length] = c0196w3;
                    codedInputByteBufferNano.readMessage(c0196w3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0196w3 c0196w4 = new C0196w3();
                c0196w3Arr2[length] = c0196w4;
                codedInputByteBufferNano.readMessage(c0196w4);
                this.a = c0196w3Arr2;
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0196w3[] c0196w3Arr = this.a;
        if (c0196w3Arr != null && c0196w3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0196w3[] c0196w3Arr2 = this.a;
                if (i >= c0196w3Arr2.length) {
                    break;
                }
                C0196w3 c0196w3 = c0196w3Arr2[i];
                if (c0196w3 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0196w3);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static C0220x3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0220x3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0220x3 a(byte[] bArr) {
        return (C0220x3) MessageNano.mergeFrom(new C0220x3(), bArr);
    }
}
