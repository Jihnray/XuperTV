package com.raizlabs.android.dbflow.structure;

import com.raizlabs.android.dbflow.config.DatabaseDefinition;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class InstanceAdapter<TModel> extends RetrievalAdapter<TModel> {
    public abstract TModel newInstance();

    public InstanceAdapter(DatabaseDefinition databaseDefinition) {
        super(databaseDefinition);
    }
}
