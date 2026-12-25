package av;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u0 implements Runnable {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f278c;

    public /* synthetic */ u0(Context context, ArrayList arrayList, int i) {
        this.a = i;
        this.f277b = context;
        this.f278c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ArrayList arrayList = this.f278c;
        Context context = this.f277b;
        switch (i) {
            case 0:
                try {
                    x0.a(context, arrayList);
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                try {
                    x0.a(context, arrayList);
                } catch (Throwable unused2) {
                    return;
                }
                break;
            default:
                try {
                    x0.a(context, arrayList);
                } catch (Throwable unused3) {
                    return;
                }
                break;
        }
    }
}
