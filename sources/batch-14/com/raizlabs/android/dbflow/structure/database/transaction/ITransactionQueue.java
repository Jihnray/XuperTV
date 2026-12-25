package com.raizlabs.android.dbflow.structure.database.transaction;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ITransactionQueue {
    void add(Transaction transaction);

    void cancel(Transaction transaction);

    void cancel(String str);

    void quit();

    void startIfNotAlive();
}
