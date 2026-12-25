package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jo extends MessageNano {
    public static volatile jo[] b;
    public go[] a;

    public static jo[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new jo[0];
                }
            }
        }
        return b;
    }

    public final jo a() {
        this.a = go.b();
        ((MessageNano) this).cachedSize = -1;
        return this;
    }

    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        go[] goVarArr = this.a;
        if (goVarArr != null && goVarArr.length > 0) {
            int i = 0;
            while (true) {
                go[] goVarArr2 = this.a;
                if (i >= goVarArr2.length) {
                    break;
                }
                go goVar = goVarArr2[i];
                if (goVar != null) {
                    codedOutputByteBufferNano.writeMessage(1, goVar);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    public jo() {
        a();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final jo mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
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
                go[] goVarArr = this.a;
                int length = goVarArr == null ? 0 : goVarArr.length;
                int i = repeatedFieldArrayLength + length;
                go[] goVarArr2 = new go[i];
                if (length != 0) {
                    System.arraycopy(goVarArr, 0, goVarArr2, 0, length);
                }
                while (length < i - 1) {
                    go goVar = new go();
                    goVarArr2[length] = goVar;
                    codedInputByteBufferNano.readMessage(goVar);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                go goVar2 = new go();
                goVarArr2[length] = goVar2;
                codedInputByteBufferNano.readMessage(goVar2);
                this.a = goVarArr2;
            }
        }
    }

    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        go[] goVarArr = this.a;
        if (goVarArr != null && goVarArr.length > 0) {
            int i = 0;
            while (true) {
                go[] goVarArr2 = this.a;
                if (i >= goVarArr2.length) {
                    break;
                }
                go goVar = goVarArr2[i];
                if (goVar != null) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, goVar);
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    public static jo b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new jo().mergeFrom(codedInputByteBufferNano);
    }

    public static jo a(byte[] bArr) {
        return (jo) MessageNano.mergeFrom(new jo(), bArr);
    }
}
