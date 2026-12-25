package t1;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements k1.k<Bitmap> {
    public static final k1.g<Integer> b = k1.g.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final k1.g<Bitmap.CompressFormat> c = k1.g.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    private final n1.b a;

    private Bitmap.CompressFormat d(Bitmap bitmap, k1.h hVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hVar.c(c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    public k1.c b(k1.h hVar) {
        return k1.c.b;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public boolean a(m1.v<Bitmap> vVar, File file, k1.h hVar) {
        Throwable th;
        IOException e;
        boolean z;
        Bitmap bitmap = (Bitmap) vVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, hVar);
        g2.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = f2.g.b();
            int iIntValue = ((Integer) hVar.c(b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar);
                        cVar.close();
                        try {
                            cVar.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException e2) {
                        e = e2;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z = false;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + f2.l.i(bitmap) + " in " + f2.g.a(jB) + ", options format: " + hVar.c(c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                g2.b.e();
                return z;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            g2.b.e();
            throw th4;
        }
    }

    public c(n1.b bVar) {
        this.a = bVar;
    }
}
