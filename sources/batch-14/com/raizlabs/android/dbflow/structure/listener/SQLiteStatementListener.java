package com.raizlabs.android.dbflow.structure.listener;

import com.raizlabs.android.dbflow.structure.database.DatabaseStatement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface SQLiteStatementListener {
    void onBindToDeleteStatement(DatabaseStatement databaseStatement);

    void onBindToInsertStatement(DatabaseStatement databaseStatement);

    void onBindToStatement(DatabaseStatement databaseStatement);

    void onBindToUpdateStatement(DatabaseStatement databaseStatement);
}
