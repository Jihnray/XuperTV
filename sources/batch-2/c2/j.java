package c2;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface j<R> extends com.bumptech.glide.manager.k {
    b2.e getRequest();

    void getSize(i iVar);

    void onLoadCleared(Drawable drawable);

    void onLoadFailed(Drawable drawable);

    void onLoadStarted(Drawable drawable);

    void onResourceReady(R r, d2.b<? super R> bVar);

    void removeCallback(i iVar);

    void setRequest(b2.e eVar);
}
