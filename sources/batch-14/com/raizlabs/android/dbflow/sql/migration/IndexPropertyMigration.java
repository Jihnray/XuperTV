package com.raizlabs.android.dbflow.sql.migration;

import com.raizlabs.android.dbflow.sql.language.property.IndexProperty;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class IndexPropertyMigration extends BaseMigration {
    public abstract IndexProperty getIndexProperty();

    public boolean shouldCreate() {
        return true;
    }

    @Override // com.raizlabs.android.dbflow.sql.migration.BaseMigration, com.raizlabs.android.dbflow.sql.migration.Migration
    public void migrate(DatabaseWrapper databaseWrapper) {
        if (shouldCreate()) {
            getIndexProperty().createIfNotExists(databaseWrapper);
        } else {
            getIndexProperty().drop(databaseWrapper);
        }
    }
}
