package w3;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t extends u<Void> {
    t(int i, int i2, Bundle bundle) {
        super(i, 2, bundle);
    }

    @Override // w3.u
    final boolean b() {
        return true;
    }

    @Override // w3.u
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new v(4, "Invalid response to one way request", null));
        }
    }
}
