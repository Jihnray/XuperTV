package com.raizlabs.android.dbflow.structure.database;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface OpenHelper {
    void backupDB();

    void closeDB();

    DatabaseWrapper getDatabase();

    DatabaseHelperDelegate getDelegate();

    boolean isDatabaseIntegrityOk();

    void performRestoreFromBackup();

    void setDatabaseListener(DatabaseHelperListener databaseHelperListener);
}
