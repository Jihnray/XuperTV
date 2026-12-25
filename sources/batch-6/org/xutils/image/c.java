package org.xutils.image;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c extends BitmapDrawable implements d {
    private b a;

    @Override // org.xutils.image.d
    public b getMemCacheKey() {
        return this.a;
    }

    @Override // org.xutils.image.d
    public void setMemCacheKey(b bVar) {
        this.a = bVar;
    }

    public c(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }
}
