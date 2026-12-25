package h4;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: h4.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0029a extends n4.b implements a {
        public AbstractC0029a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new c(iBinder);
        }
    }
}
