package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface d extends r, WritableByteChannel {
    d A();

    d G(String str);

    d K(byte[] bArr, int i, int i2);

    long M(s sVar);

    d N(long j);

    d T(byte[] bArr);

    d U(f fVar);

    d d0(long j);

    c e();

    @Override // okio.r, java.io.Flushable
    void flush();

    d l();

    d m(int i);

    d o(int i);

    d u(int i);
}
