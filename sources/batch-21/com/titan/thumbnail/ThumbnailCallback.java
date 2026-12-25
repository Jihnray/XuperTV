package com.titan.thumbnail;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface ThumbnailCallback {
    void onBitmapPrepared(boolean z, Bitmap bitmap);

    void onGetThumbnail(boolean z);
}
