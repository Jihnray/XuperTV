package io.appmetrica.analytics.impl;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CallableC0271za implements Callable {
    public final /* synthetic */ Aa a;

    public CallableC0271za(Aa aa) {
        this.a = aa;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.a.a.getContentResolver();
        Aa aa = this.a;
        aa.b = contentResolver.query(uri, null, null, new String[]{aa.a.getPackageName()}, null);
        Cursor cursor = this.a.b;
        if (cursor != null && cursor.moveToFirst()) {
            String string = this.a.b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new C0031og(string, this.a.b.getLong(1), this.a.b.getLong(2), EnumC0007ng.d);
            }
        }
        return null;
    }
}
