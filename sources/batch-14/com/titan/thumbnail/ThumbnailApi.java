package com.titan.thumbnail;

import ff.f;
import ff.k;
import ff.y;
import io.reactivex.Observable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ThumbnailApi {
    @f
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    Observable<ThumbnailResult> getThumbnail(@y String str);
}
