package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M8 extends MessageNano {
    public static volatile M8[] b;
    public L8[] a;

    public static M8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new M8[0];
                }
            }
        }
        return b;
    }

    public final M8 a() {
        this.a = L8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        L8[] l8Arr = this.a;
        if (l8Arr != null && l8Arr.length > 0) {
            int i = 0;
            while (true) {
                L8[] l8Arr2 = this.a;
                if (i >= l8Arr2.length) {
                    break;
                }
                L8 l8 = l8Arr2[i];
                if (l8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, l8);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public M8() {
        a();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final M8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                L8[] l8Arr = this.a;
                int length = l8Arr == null ? 0 : l8Arr.length;
                int i = repeatedFieldArrayLength + length;
                L8[] l8Arr2 = new L8[i];
                if (length != 0) {
                    System.arraycopy(l8Arr, 0, l8Arr2, 0, length);
                }
                while (length < i - 1) {
                    L8 l8 = new L8();
                    l8Arr2[length] = l8;
                    codedInputByteBufferNano.readMessage(l8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                L8 l9 = new L8();
                l8Arr2[length] = l9;
                codedInputByteBufferNano.readMessage(l9);
                this.a = l8Arr2;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        L8[] l8Arr = this.a;
        if (l8Arr != null && l8Arr.length > 0) {
            int i = 0;
            while (true) {
                L8[] l8Arr2 = this.a;
                if (i >= l8Arr2.length) {
                    break;
                }
                L8 l8 = l8Arr2[i];
                if (l8 != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, l8);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static M8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new M8().mergeFrom(codedInputByteBufferNano);
    }

    public static M8 a(byte[] bArr) {
        return (M8) MessageNano.mergeFrom(new M8(), bArr);
    }
}
