package com.raizlabs.android.dbflow.list;

import android.database.Cursor;
import java.io.Closeable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface IFlowCursorIterator<TModel> extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    Cursor cursor();

    long getCount();

    TModel getItem(long j);

    FlowCursorIterator<TModel> iterator();

    FlowCursorIterator<TModel> iterator(int i, long j);
}
