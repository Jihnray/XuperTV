package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.sql.Query;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface WhereBase<TModel> extends Query, Actionable {
    Query getQueryBuilderBase();

    Class<TModel> getTable();
}
