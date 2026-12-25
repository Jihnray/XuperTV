package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface e extends s, ReadableByteChannel {
    long B();

    String D(long j);

    boolean H(long j, f fVar);

    String I(Charset charset);

    String Q();

    int R();

    byte[] S(long j);

    short W();

    long X(r rVar);

    void c0(long j);

    c e();

    long e0(byte b);

    void f(long j);

    long f0();

    InputStream g0();

    f k(long j);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j);

    byte[] s();

    boolean t();

    void z(c cVar, long j);
}
