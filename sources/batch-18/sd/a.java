package sd;

import android.app.Activity;
import io.appmetrica.analytics.screenshot.impl.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Activity.ScreenCaptureCallback {
    public final /* synthetic */ d a;

    public /* synthetic */ a(d dVar) {
        this.a = dVar;
    }

    @Override // android.app.Activity.ScreenCaptureCallback
    public final void onScreenCaptured() {
        io.appmetrica.analytics.screenshot.impl.a.a(this.a);
    }
}
