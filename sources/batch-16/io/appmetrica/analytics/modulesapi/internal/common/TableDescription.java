package io.appmetrica.analytics.modulesapi.internal.common;

import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface TableDescription {
    List<String> getColumnNames();

    String getCreateTableScript();

    Map<Integer, DatabaseScript> getDatabaseProviderUpgradeScript();

    String getDropTableScript();

    String getTableName();
}
