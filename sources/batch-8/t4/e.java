package t4;

import android.os.Parcel;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e extends l4.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    protected final boolean g0(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 3:
                l4.c.b(parcel);
                break;
            case 4:
                l4.c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case IjkMediaPlayer.IJK_LOG_ERROR /* 6 */:
                l4.c.b(parcel);
                break;
            case IjkMediaPlayer.IJK_LOG_FATAL /* 7 */:
                l4.c.b(parcel);
                break;
            case IjkMediaPlayer.IJK_LOG_SILENT /* 8 */:
                l lVar = (l) l4.c.a(parcel, l.CREATOR);
                l4.c.b(parcel);
                G(lVar);
                break;
            case 9:
                l4.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
