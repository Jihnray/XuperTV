package com.raizlabs.android.dbflow.sql.migration;

import com.raizlabs.android.dbflow.sql.language.Index;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class IndexMigration<TModel> extends BaseMigration {
    private Index<TModel> index;
    private Class<TModel> onTable;

    public abstract String getName();

    @Override // com.raizlabs.android.dbflow.sql.migration.BaseMigration, com.raizlabs.android.dbflow.sql.migration.Migration
    public void onPostMigrate() {
        this.onTable = null;
        this.index = null;
    }

    public Index<TModel> getIndex() {
        if (this.index == null) {
            this.index = new Index(getName()).on(this.onTable, new IProperty[0]);
        }
        return this.index;
    }

    public IndexMigration(Class<TModel> cls) {
        this.onTable = cls;
    }

    public IndexMigration<TModel> addColumn(IProperty iProperty) {
        getIndex().and(iProperty);
        return this;
    }

    public String getIndexQuery() {
        return getIndex().getQuery();
    }

    @Override // com.raizlabs.android.dbflow.sql.migration.BaseMigration, com.raizlabs.android.dbflow.sql.migration.Migration
    public final void migrate(DatabaseWrapper databaseWrapper) {
        databaseWrapper.execSQL(getIndex().getQuery());
    }

    @Override // com.raizlabs.android.dbflow.sql.migration.BaseMigration, com.raizlabs.android.dbflow.sql.migration.Migration
    public void onPreMigrate() {
        this.index = getIndex();
    }

    public IndexMigration<TModel> unique() {
        getIndex().unique(true);
        return this;
    }
}
