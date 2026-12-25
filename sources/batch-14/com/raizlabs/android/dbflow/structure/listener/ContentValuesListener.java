package com.raizlabs.android.dbflow.structure.listener;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Deprecated
public interface ContentValuesListener {
    void onBindToContentValues(ContentValues contentValues);

    void onBindToInsertValues(ContentValues contentValues);
}
