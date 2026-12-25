package com.youth.banner.loader;

import android.content.Context;
import android.view.View;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ImageLoaderInterface<T extends View> extends Serializable {
    T createImageView(Context context, Object obj);

    void displayImage(Context context, Object obj, T t);
}
