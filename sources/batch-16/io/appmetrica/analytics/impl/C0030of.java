package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0030of extends MessageNano {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static volatile C0030of[] g;
    public mf a;
    public C0006nf[] b;

    public static C0030of[] b() {
        if (g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (g == null) {
                    g = new C0030of[0];
                }
            }
        }
        return g;
    }

    public final C0030of a() {
        this.a = null;
        this.b = C0006nf.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        mf mfVar = this.a;
        if (mfVar != null) {
            codedOutputByteBufferNano.writeMessage(1, mfVar);
        }
        C0006nf[] c0006nfArr = this.b;
        if (c0006nfArr != null && c0006nfArr.length > 0) {
            int i = 0;
            while (true) {
                C0006nf[] c0006nfArr2 = this.b;
                if (i >= c0006nfArr2.length) {
                    break;
                }
                C0006nf c0006nf = c0006nfArr2[i];
                if (c0006nf != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0006nf);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0030of() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        mf mfVar = this.a;
        if (mfVar != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, mfVar);
        }
        C0006nf[] c0006nfArr = this.b;
        if (c0006nfArr != null && c0006nfArr.length > 0) {
            int i = 0;
            while (true) {
                C0006nf[] c0006nfArr2 = this.b;
                if (i >= c0006nfArr2.length) {
                    break;
                }
                C0006nf c0006nf = c0006nfArr2[i];
                if (c0006nf != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0006nf);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0030of mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.a == null) {
                    this.a = new mf();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0006nf[] c0006nfArr = this.b;
                int length = c0006nfArr == null ? 0 : c0006nfArr.length;
                int i = repeatedFieldArrayLength + length;
                C0006nf[] c0006nfArr2 = new C0006nf[i];
                if (length != 0) {
                    System.arraycopy(c0006nfArr, 0, c0006nfArr2, 0, length);
                }
                while (length < i - 1) {
                    C0006nf c0006nf = new C0006nf();
                    c0006nfArr2[length] = c0006nf;
                    codedInputByteBufferNano.readMessage(c0006nf);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0006nf c0006nf2 = new C0006nf();
                c0006nfArr2[length] = c0006nf2;
                codedInputByteBufferNano.readMessage(c0006nf2);
                this.b = c0006nfArr2;
            }
        }
    }

    public static C0030of b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0030of().mergeFrom(codedInputByteBufferNano);
    }

    public static C0030of a(byte[] bArr) {
        return (C0030of) MessageNano.mergeFrom(new C0030of(), bArr);
    }
}
