package av;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c0 implements View.OnFocusChangeListener {
    public final /* synthetic */ Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f216c;
    public final /* synthetic */ i0 d;
    public final /* synthetic */ TextView e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ TextView g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Runnable j;

    public c0(Activity activity, LinearLayout linearLayout, FrameLayout frameLayout, i0 i0Var, TextView textView, TextView textView2, TextView textView3, int i, int i2, Runnable runnable) {
        this.a = activity;
        this.f215b = linearLayout;
        this.f216c = frameLayout;
        this.d = i0Var;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = i;
        this.i = i2;
        this.j = runnable;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        j0.c(this.a, this.f215b, this.f216c, this.d, this.e, this.f, this.g, this.h, this.i, z);
        view.animate().scaleX(z ? 1.02f : 1.0f).scaleY(z ? 1.02f : 1.0f).setDuration(130L).start();
        if (z) {
            this.j.run();
        }
    }
}
