package t1;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d0 implements k1.j<ParcelFileDescriptor, Bitmap> {
    private final u a;

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= IjkMediaMeta.AV_CH_STEREO_LEFT;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public m1.v<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, k1.h hVar) {
        return this.a.d(parcelFileDescriptor, i, i2, hVar);
    }

    public d0(u uVar) {
        this.a = uVar;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, k1.h hVar) {
        if (e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
