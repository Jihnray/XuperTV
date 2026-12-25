package k4;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e extends b implements f {
    @Override // k4.b
    protected final boolean b(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 != 1) {
            return false;
        }
        b0((Status) c.a(parcel, Status.CREATOR), (u3.e) c.a(parcel, u3.e.CREATOR));
        return true;
    }

    public e() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }
}
