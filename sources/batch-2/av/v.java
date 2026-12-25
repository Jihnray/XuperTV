package av;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements View.OnClickListener {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f279b;

    public /* synthetic */ v(Runnable runnable, int i) {
        this.a = i;
        this.f279b = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        Runnable runnable = this.f279b;
        switch (i) {
            case 0:
                ((g0) runnable).run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                ((g0) runnable).run();
                break;
        }
    }
}
