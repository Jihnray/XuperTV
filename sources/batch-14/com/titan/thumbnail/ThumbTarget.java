package com.titan.thumbnail;

import android.view.View;
import b2.e;
import c2.h;
import com.bumptech.glide.R;
import java.io.File;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ThumbTarget extends h<File> {
    private final int tagId;
    private final String url;
    private final View view;

    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, d2.b bVar) {
        onResourceReady((File) obj, (d2.b<? super File>) bVar);
    }

    public abstract void onResourceReadyUrl(File file, String str);

    public ThumbTarget(View view, String str) {
        k.f(view, "view");
        k.f(str, "url");
        this.view = view;
        this.url = str;
        this.tagId = R.id.glide_custom_view_target_tag;
    }

    public e getRequest() {
        Object tag = this.view.getTag(this.tagId);
        if (tag instanceof e) {
            return (e) tag;
        }
        return null;
    }

    public final String getUrl() {
        return this.url;
    }

    public final View getView() {
        return this.view;
    }

    public void onResourceReady(File file, d2.b<? super File> bVar) {
        k.f(file, "resource");
        onResourceReadyUrl(file, this.url);
    }

    public void setRequest(e eVar) {
        this.view.setTag(this.tagId, eVar);
    }
}
