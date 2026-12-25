package x1;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import f2.l;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import s1.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements k1.j<ByteBuffer, c> {
    private static final C0015a f = new C0015a();
    private static final b g = new b();
    private final Context a;
    private final List<ImageHeaderParser> b;
    private final b c;
    private final C0015a d;
    private final x1.b e;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    static class C0015a {
        C0015a() {
        }

        i1.a a(i1.a.a aVar, i1.c cVar, ByteBuffer byteBuffer, int i) {
            return new i1.e(aVar, cVar, byteBuffer, i);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, n1.d dVar, n1.b bVar) {
        this(context, list, dVar, bVar, g, f);
    }

    static class b {
        private final Queue<i1.d> a = l.g(0);

        synchronized i1.d a(ByteBuffer byteBuffer) {
            i1.d dVarPoll;
            dVarPoll = this.a.poll();
            if (dVarPoll == null) {
                dVarPoll = new i1.d();
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(i1.d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }

        b() {
        }
    }

    a(Context context, List<ImageHeaderParser> list, n1.d dVar, n1.b bVar, b bVar2, C0015a c0015a) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = c0015a;
        this.e = new x1.b(dVar, bVar);
        this.c = bVar2;
    }

    private e c(ByteBuffer byteBuffer, int i, int i2, i1.d dVar, k1.h hVar) {
        long jB = f2.g.b();
        try {
            i1.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.a) == k1.b.b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                i1.a aVarA = this.d.a(this.e, cVarC, byteBuffer, e(cVarC, i, i2));
                aVarA.e(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    return null;
                }
                return new e(new c(this.a, aVarA, p.c(), i, i2, bitmapA));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f2.g.a(jB));
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public e b(ByteBuffer byteBuffer, int i, int i2, k1.h hVar) {
        i1.d dVarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, dVarA, hVar);
        } finally {
            this.c.b(dVarA);
        }
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public boolean a(ByteBuffer byteBuffer, k1.h hVar) {
        return !((Boolean) hVar.c(i.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    private static int e(i1.c cVar, int i, int i2) {
        int iHighestOneBit;
        int iMin = Math.min(cVar.a() / i2, cVar.d() / i);
        if (iMin == 0) {
            iHighestOneBit = 0;
        } else {
            iHighestOneBit = Integer.highestOneBit(iMin);
        }
        int iMax = Math.max(1, iHighestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }
}
