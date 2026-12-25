package com.raizlabs.android.dbflow.structure;

import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface ReadOnlyModel {
    boolean exists();

    boolean exists(DatabaseWrapper databaseWrapper);

    void load();

    void load(DatabaseWrapper databaseWrapper);
}
