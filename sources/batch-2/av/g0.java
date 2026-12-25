package av;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g0 implements Runnable {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f230c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ TextView e;
    public final /* synthetic */ Bitmap f;
    public final /* synthetic */ ImageView g;
    public final /* synthetic */ TextView h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ TextView k;
    public final /* synthetic */ String l;

    public /* synthetic */ g0(int[] iArr, Activity activity, TextView textView, TextView textView2, Bitmap bitmap, ImageView imageView, TextView textView3, String str, String str2, TextView textView4, String str3, int i) {
        this.a = i;
        this.f229b = iArr;
        this.f230c = activity;
        this.d = textView;
        this.e = textView2;
        this.f = bitmap;
        this.g = imageView;
        this.h = textView3;
        this.i = str;
        this.j = str2;
        this.k = textView4;
        this.l = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.l;
        String str2 = this.j;
        String str3 = this.i;
        TextView textView = this.h;
        ImageView imageView = this.g;
        Bitmap bitmap = this.f;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        int[] iArr = this.f229b;
        Activity activity = this.f230c;
        TextView textView4 = this.k;
        switch (i) {
            case 0:
                if (iArr[0] != 0) {
                    iArr[0] = 0;
                    j0.h(activity, textView3, true, -16612153);
                    j0.h(activity, textView2, false, -10787726);
                    if (bitmap != null) {
                        imageView.animate().alpha(0.35f).setDuration(70L).withEndAction(new a(this, 6)).start();
                    }
                    textView.setText(j0.g(str3, str2));
                    textView4.setTextColor(-10787726);
                    textView4.setText(str);
                    break;
                }
                break;
            default:
                if (iArr[0] != 1) {
                    iArr[0] = 1;
                    j0.h(activity, textView3, false, -10787726);
                    j0.h(activity, textView2, true, -16411031);
                    if (bitmap != null) {
                        imageView.animate().alpha(0.35f).setDuration(70L).withEndAction(new a(this, 7)).start();
                    }
                    textView.setText(j0.g(str3, str2));
                    textView4.setTextColor(-10787726);
                    textView4.setText(str);
                    break;
                }
                break;
        }
    }
}
