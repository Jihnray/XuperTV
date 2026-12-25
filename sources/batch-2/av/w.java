package av;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w implements Runnable {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f283c;
    public final /* synthetic */ View d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public w(boolean[] zArr, LinearLayout linearLayout, Activity activity, FrameLayout frameLayout, d0 d0Var) {
        this.a = 2;
        this.f = zArr;
        this.f283c = linearLayout;
        this.f282b = activity;
        this.d = frameLayout;
        this.e = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.e;
        View view = this.d;
        Activity activity = this.f282b;
        Object obj2 = this.f283c;
        Object obj3 = this.f;
        switch (i) {
            case 0:
                ((g0) obj3).run();
                j0.b(activity, (String) obj2, (TextView) view, (w) obj);
                break;
            case 1:
                ((g0) obj3).run();
                j0.b(activity, (String) obj2, (TextView) view, (w) obj);
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ((LinearLayout) obj2).animate().translationY(j0.f(activity, 8.0f)).alpha(0.0f).setDuration(150L).start();
                    ((FrameLayout) view).animate().alpha(0.0f).setDuration(150L).withEndAction(new a(this, 5)).start();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w(Runnable runnable, Activity activity, String str, TextView textView, w wVar, int i) {
        this.a = i;
        this.f = runnable;
        this.f282b = activity;
        this.f283c = str;
        this.d = textView;
        this.e = wVar;
    }
}
