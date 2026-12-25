package av;

import android.app.Activity;
import android.graphics.Bitmap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u implements Runnable {
    public final /* synthetic */ JSONObject a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f276c;
    public final /* synthetic */ a d;

    public u(a aVar, JSONObject jSONObject, Bitmap bitmap, Bitmap bitmap2) {
        this.d = aVar;
        this.a = jSONObject;
        this.f275b = bitmap;
        this.f276c = bitmap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = (Activity) this.d.f207b;
        try {
            if (activity.isFinishing()) {
                return;
            }
            j0.a(activity, this.a, this.f275b, this.f276c);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
