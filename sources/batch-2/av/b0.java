package av;

import android.content.DialogInterface;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 implements DialogInterface.OnShowListener {
    public final /* synthetic */ LinearLayout a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f212c;
    public final /* synthetic */ d0 d;

    public b0(LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, d0 d0Var) {
        this.a = linearLayout;
        this.f211b = frameLayout;
        this.f212c = linearLayout2;
        this.d = d0Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.a.requestFocus();
        this.f211b.animate().alpha(1.0f).setDuration(190L).start();
        this.f212c.animate().alpha(1.0f).translationY(0.0f).setDuration(220L).withEndAction(new a(this, 3)).start();
    }
}
