package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0244y3 extends MessageNano {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static volatile C0244y3[] g;
    public C0173v3 a;
    public C0173v3[] b;

    public static C0244y3[] b() {
        if (g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (g == null) {
                    g = new C0244y3[0];
                }
            }
        }
        return g;
    }

    public final C0244y3 a() {
        this.a = null;
        this.b = C0173v3.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        C0173v3 c0173v3 = this.a;
        if (c0173v3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0173v3);
        }
        C0173v3[] c0173v3Arr = this.b;
        if (c0173v3Arr != null && c0173v3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0173v3[] c0173v3Arr2 = this.b;
                if (i >= c0173v3Arr2.length) {
                    break;
                }
                C0173v3 c0173v4 = c0173v3Arr2[i];
                if (c0173v4 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0173v4);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0244y3() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C0173v3 c0173v3 = this.a;
        if (c0173v3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0173v3);
        }
        C0173v3[] c0173v3Arr = this.b;
        if (c0173v3Arr != null && c0173v3Arr.length > 0) {
            int i = 0;
            while (true) {
                C0173v3[] c0173v3Arr2 = this.b;
                if (i >= c0173v3Arr2.length) {
                    break;
                }
                C0173v3 c0173v4 = c0173v3Arr2[i];
                if (c0173v4 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0173v4);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0244y3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new C0173v3();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0173v3[] c0173v3Arr = this.b;
                int length = c0173v3Arr == null ? 0 : c0173v3Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0173v3[] c0173v3Arr2 = new C0173v3[i];
                if (length != 0) {
                    System.arraycopy(c0173v3Arr, 0, c0173v3Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0173v3 c0173v3 = new C0173v3();
                    c0173v3Arr2[length] = c0173v3;
                    codedInputByteBufferNano.readMessage(c0173v3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0173v3 c0173v4 = new C0173v3();
                c0173v3Arr2[length] = c0173v4;
                codedInputByteBufferNano.readMessage(c0173v4);
                this.b = c0173v3Arr2;
            }
        }
    }

    public static C0244y3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0244y3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0244y3 a(byte[] bArr) {
        return (C0244y3) MessageNano.mergeFrom(new C0244y3(), bArr);
    }
}
