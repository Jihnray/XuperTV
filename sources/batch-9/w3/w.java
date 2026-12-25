package w3;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w extends u<Bundle> {
    w(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // w3.u
    final boolean b() {
        return false;
    }

    @Override // w3.u
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }
}
