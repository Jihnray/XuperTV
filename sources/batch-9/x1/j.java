package x1;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j implements k1.j<InputStream, c> {
    private final List<ImageHeaderParser> a;
    private final k1.j<ByteBuffer, c> b;
    private final n1.b c;

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(InputStream inputStream, k1.h hVar) {
        return !((Boolean) hVar.c(i.b)).booleanValue() && com.bumptech.glide.load.a.f(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }

    public j(List<ImageHeaderParser> list, k1.j<ByteBuffer, c> jVar, n1.b bVar) {
        this.a = list;
        this.b = jVar;
        this.c = bVar;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public v<c> b(InputStream inputStream, int i, int i2, k1.h hVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.b.b(ByteBuffer.wrap(bArrE), i, i2, hVar);
    }
}
