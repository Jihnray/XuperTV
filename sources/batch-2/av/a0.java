package av;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f209c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Activity e;

    public a0(LinearLayout linearLayout, String str, int i, Activity activity) {
        this.f208b = linearLayout;
        this.f209c = str;
        this.d = i;
        this.e = activity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a) {
            return;
        }
        LinearLayout linearLayout = this.f208b;
        boolean zIsAttachedToWindow = linearLayout.isAttachedToWindow();
        int width = linearLayout.getWidth();
        int height = linearLayout.getHeight();
        if (!zIsAttachedToWindow || width < 180 || height < 100) {
            return;
        }
        this.a = true;
        try {
            linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        } catch (Throwable unused) {
        }
        int i = this.d;
        boolean zL = b.l();
        String str = this.f209c;
        String str2 = "";
        if (zL) {
            try {
                String strD = b.d(str != null ? str : "", 1, width, height, i);
                if (strD != null) {
                    str2 = strD;
                }
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            this.e.getApplicationContext().getSharedPreferences("x5_remote_config", 0).edit().putString("seen_notice_id", str).apply();
        } catch (Throwable unused3) {
        }
    }
}
