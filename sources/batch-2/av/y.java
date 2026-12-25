package av;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y implements View.OnClickListener {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f288b;

    public /* synthetic */ y(w wVar, int i) {
        this.a = i;
        this.f288b = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        w wVar = this.f288b;
        switch (i) {
            case 0:
                wVar.run();
                break;
            case 1:
                wVar.run();
                break;
            default:
                wVar.run();
                break;
        }
    }
}
