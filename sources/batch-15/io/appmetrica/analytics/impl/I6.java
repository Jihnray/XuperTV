package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.os.ResultReceiver;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class I6 {
    public final CounterConfigurationReporterType a;

    /* JADX WARN: Code duplicated, block: B:14:0x0058 */
    /* JADX WARN: Code duplicated, block: B:61:0x0196 */
    public final G6 a(SQLiteDatabase sQLiteDatabase, String str, int i, String str2, boolean z) {
        Throwable th;
        Cursor cursorRawQuery;
        ArrayList<ContentValues> arrayList;
        lj ljVar;
        N3 n3;
        Integer num;
        int iDelete = 0;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(String.format("SELECT %s, %s, %s FROM %s WHERE %s", "global_number", "type", "event_description", "events", str), null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList(cursorRawQuery.getCount());
                        while (cursorRawQuery.moveToNext()) {
                            ContentValues contentValues = new ContentValues();
                            DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                            arrayList.add(contentValues);
                        }
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Rj rj = pj.a;
                        rj.getClass();
                        rj.a(new qj("select_rows_to_delete_exception", th));
                        mo.a(cursorRawQuery);
                        arrayList = null;
                    } catch (Throwable th3) {
                        mo.a(cursorRawQuery);
                        throw th3;
                    }
                }
            } else {
                arrayList = null;
            }
            mo.a(cursorRawQuery);
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
        }
        try {
            iDelete = sQLiteDatabase.delete("events", str, null);
        } catch (Throwable unused) {
        }
        if (arrayList != null && arrayList.size() != 0 && iDelete == arrayList.size() && z) {
            nj njVar = oa.I.f;
            if (str2 != null && njVar != null) {
                CounterConfigurationReporterType counterConfigurationReporterType = this.a;
                synchronized (njVar) {
                    ljVar = (lj) njVar.c.get(str2);
                    if (ljVar == null) {
                        ljVar = new lj(str2, njVar.b, counterConfigurationReporterType, njVar.a);
                        njVar.c.put(str2, ljVar);
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    for (ContentValues contentValues2 : arrayList) {
                        Integer asInteger = contentValues2.getAsInteger("global_number");
                        Integer asInteger2 = contentValues2.getAsInteger("type");
                        if (asInteger != null && asInteger2 != null) {
                            jSONArray.put(asInteger);
                            cb cbVarA = cb.a(asInteger2.intValue());
                            if (cbVarA == null) {
                                Map map = Qf.a;
                                num = null;
                            } else {
                                num = (Integer) Qf.c.get(cbVarA);
                            }
                            jSONArray2.put(num);
                        }
                    }
                    jSONObject.put("global_number", jSONArray).put("event_type", jSONArray2);
                    JSONObject jSONObjectPut = new JSONObject().put("details", new JSONObject().put("reason", H6.a(i)).put("cleared", jSONObject).put("actual_deleted_number", iDelete));
                    PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str2);
                    String string = jSONObjectPut.toString();
                    Set set = x9.a;
                    cb cbVar = cb.c;
                    n3 = new N3(string, "", 12290, 0, orCreatePublicLogger);
                } catch (Throwable unused2) {
                    n3 = null;
                }
                if (n3 != null && ljVar.c != null) {
                    try {
                        CounterConfiguration counterConfiguration = new CounterConfiguration(ljVar.a);
                        counterConfiguration.setReporterType(ljVar.c);
                        ((C1) ljVar.d.a).reportData(1, n3.d(new Gh(new Cf(ljVar.b, (ResultReceiver) null), counterConfiguration, new E8(new sl(LoggerStorage.getOrCreatePublicLogger(ljVar.a), "Crash Environment")), null).c()));
                    } catch (Throwable unused3) {
                    }
                }
            }
        }
        return new G6(arrayList, iDelete);
    }

    public I6(CounterConfigurationReporterType counterConfigurationReporterType) {
        this.a = counterConfigurationReporterType;
    }
}
