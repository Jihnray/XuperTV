package av;

import android.app.Activity;
import android.app.Dialog;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d0 extends Dialog {
    public final /* synthetic */ Runnable[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View[] f219b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Activity activity, Runnable[] runnableArr, View[] viewArr) {
        super(activity);
        this.a = runnableArr;
        this.f219b = viewArr;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Runnable runnable;
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4 && keyCode != 111) {
            if (keyEvent.getAction() == 0 && (keyCode == 19 || keyCode == 20 || keyCode == 21 || keyCode == 22 || keyCode == 61)) {
                View currentFocus = getCurrentFocus();
                View[] viewArr = this.f219b;
                if (currentFocus == null || (currentFocus != viewArr[0] && currentFocus != viewArr[1] && currentFocus != viewArr[2])) {
                    View view = viewArr[0];
                    if (view != null) {
                        view.requestFocus();
                        return true;
                    }
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1 && (runnable = this.a[0]) != null) {
            runnable.run();
        }
        return true;
    }
}
