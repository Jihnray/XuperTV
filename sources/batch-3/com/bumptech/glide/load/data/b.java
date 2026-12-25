package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b<T> implements d<T> {
    private final String a;
    private final AssetManager b;
    private T c;

    protected abstract void c(T t);

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }

    protected abstract T e(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t = this.c;
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(com.bumptech.glide.h hVar, d.a<? super T> aVar) {
        try {
            T tE = e(this.b, this.a);
            this.c = tE;
            aVar.e(tE);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public k1.a getDataSource() {
        return k1.a.a;
    }

    public b(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }
}
