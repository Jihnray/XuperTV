package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0178v8 extends MessageNano {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 5;
    public static final int m = 6;
    public static final int n = 7;
    public static volatile C0178v8[] o;
    public int a;
    public C0154u8 b;
    public C0110s8 c;
    public C0130t8 d;
    public e8 e;
    public k8 f;

    public static C0178v8[] b() {
        if (o == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (o == null) {
                    o = new C0178v8[0];
                }
            }
        }
        return o;
    }

    public final C0178v8 a() {
        this.a = 0;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        int i2 = this.a;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i2);
        }
        C0154u8 c0154u8 = this.b;
        if (c0154u8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0154u8);
        }
        C0110s8 c0110s8 = this.c;
        if (c0110s8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0110s8);
        }
        C0130t8 c0130t8 = this.d;
        if (c0130t8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0130t8);
        }
        e8 e8Var = this.e;
        if (e8Var != null) {
            codedOutputByteBufferNano.writeMessage(5, e8Var);
        }
        k8 k8Var = this.f;
        if (k8Var != null) {
            codedOutputByteBufferNano.writeMessage(6, k8Var);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public C0178v8() {
        a();
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i2 = this.a;
        if (i2 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i2);
        }
        C0154u8 c0154u8 = this.b;
        if (c0154u8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0154u8);
        }
        C0110s8 c0110s8 = this.c;
        if (c0110s8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0110s8);
        }
        C0130t8 c0130t8 = this.d;
        if (c0130t8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0130t8);
        }
        e8 e8Var = this.e;
        if (e8Var != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, e8Var);
        }
        k8 k8Var = this.f;
        if (k8Var != null) {
            return iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, k8Var);
        }
        return iComputeSerializedSize;
    }

    public static C0178v8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0178v8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0178v8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                switch (int32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.a = int32;
                        break;
                }
            } else if (tag == 18) {
                if (this.b == null) {
                    this.b = new C0154u8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (tag == 26) {
                if (this.c == null) {
                    this.c = new C0110s8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (tag == 34) {
                if (this.d == null) {
                    this.d = new C0130t8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            } else if (tag == 42) {
                if (this.e == null) {
                    this.e = new e8();
                }
                codedInputByteBufferNano.readMessage(this.e);
            } else if (tag != 50) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    return this;
                }
            } else {
                if (this.f == null) {
                    this.f = new k8();
                }
                codedInputByteBufferNano.readMessage(this.f);
            }
        }
    }

    public static C0178v8 a(byte[] bArr) {
        return (C0178v8) MessageNano.mergeFrom(new C0178v8(), bArr);
    }
}
