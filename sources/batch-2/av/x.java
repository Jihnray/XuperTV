package av;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x implements View.OnFocusChangeListener {
    public final /* synthetic */ Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f285b;

    public x(Activity activity, TextView textView) {
        this.a = activity;
        this.f285b = textView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        j0.d(this.a, this.f285b, z);
        view.animate().scaleX(z ? 1.02f : 1.0f).scaleY(z ? 1.02f : 1.0f).setDuration(130L).start();
    }
}
