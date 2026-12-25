package ia;

import com.module.view.MFInfoBar;
import core.request.result.AssetData;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e0 implements ObservableOnSubscribe {
    public final /* synthetic */ MFInfoBar a;
    public final /* synthetic */ AssetData b;
    public final /* synthetic */ int c;

    public /* synthetic */ e0(MFInfoBar mFInfoBar, AssetData assetData, int i) {
        this.a = mFInfoBar;
        this.b = assetData;
        this.c = i;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        MFInfoBar.y(this.a, this.b, this.c, observableEmitter);
    }
}
