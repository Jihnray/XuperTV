package a5;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e implements y4.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c5.b f211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c5.b f212b;

    e() {
    }

    private static void b(c5.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.h(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f211a : this.f212b, str, bundle);
    }

    public void d(c5.b bVar) {
        this.f212b = bVar;
    }

    public void e(c5.b bVar) {
        this.f211a = bVar;
    }

    @Override // y4.a.b
    public void a(int i, Bundle bundle) {
        String string;
        b5.f.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle != null && (string = bundle.getString("name")) != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            c(string, bundle2);
        }
    }
}
