package t6;

import com.interactive.brasiliptv.ui.activity.WelcomeActivity;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e implements ObservableOnSubscribe {
    public final /* synthetic */ WelcomeActivity a;

    public /* synthetic */ e(WelcomeActivity welcomeActivity) {
        this.a = welcomeActivity;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        WelcomeActivity.U5(this.a, observableEmitter);
    }
}
