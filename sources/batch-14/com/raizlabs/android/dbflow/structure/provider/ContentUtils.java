package com.raizlabs.android.dbflow.structure.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.raizlabs.android.dbflow.config.FlowLog;
import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.sql.language.OperatorGroup;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ContentUtils {
    public static final String BASE_CONTENT_URI = "content://";

    public static <TableClass> int bulkInsert(ContentResolver contentResolver, Uri uri, Class<TableClass> cls, List<TableClass> list) {
        int size = list == null ? 0 : list.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        ModelAdapter modelAdapter = FlowManager.getModelAdapter(cls);
        if (list != null) {
            for (int i = 0; i < size; i++) {
                ContentValues contentValues = new ContentValues();
                contentValuesArr[i] = contentValues;
                modelAdapter.bindToInsertValues(contentValues, list.get(i));
            }
        }
        return contentResolver.bulkInsert(uri, contentValuesArr);
    }

    public static <TableClass> int delete(Uri uri, TableClass tableclass) {
        return delete(FlowManager.getContext().getContentResolver(), uri, tableclass);
    }

    public static <TableClass> Uri insert(Uri uri, TableClass tableclass) {
        return insert(FlowManager.getContext().getContentResolver(), uri, tableclass);
    }

    public static <TableClass> List<TableClass> queryList(Uri uri, Class<TableClass> cls, OperatorGroup operatorGroup, String str, String... strArr) {
        return queryList(FlowManager.getContext().getContentResolver(), uri, cls, operatorGroup, str, strArr);
    }

    public static <TableClass> TableClass querySingle(Uri uri, Class<TableClass> cls, OperatorGroup operatorGroup, String str, String... strArr) {
        return (TableClass) querySingle(FlowManager.getContext().getContentResolver(), uri, cls, operatorGroup, str, strArr);
    }

    public static <TableClass> int update(Uri uri, TableClass tableclass) {
        return update(FlowManager.getContext().getContentResolver(), uri, tableclass);
    }

    public static Uri buildUri(String str, String str2, String... strArr) {
        Uri.Builder builderBuildUpon = Uri.parse(str + str2).buildUpon();
        for (String str3 : strArr) {
            builderBuildUpon.appendPath(str3);
        }
        return builderBuildUpon.build();
    }

    public static Uri buildUriWithAuthority(String str, String... strArr) {
        return buildUri(BASE_CONTENT_URI, str, strArr);
    }

    public static <TableClass> int delete(ContentResolver contentResolver, Uri uri, TableClass tableclass) {
        ModelAdapter modelAdapter = FlowManager.getModelAdapter(tableclass.getClass());
        int iDelete = contentResolver.delete(uri, modelAdapter.getPrimaryConditionClause(tableclass).getQuery(), null);
        if (iDelete > 0) {
            modelAdapter.updateAutoIncrement(tableclass, 0);
        } else {
            FlowLog.log(FlowLog.Level.W, "A delete on " + tableclass.getClass() + " within the ContentResolver appeared to fail.");
        }
        return iDelete;
    }

    public static <TableClass> Uri insert(ContentResolver contentResolver, Uri uri, TableClass tableclass) {
        ModelAdapter modelAdapter = FlowManager.getModelAdapter(tableclass.getClass());
        ContentValues contentValues = new ContentValues();
        modelAdapter.bindToInsertValues(contentValues, tableclass);
        Uri uriInsert = contentResolver.insert(uri, contentValues);
        modelAdapter.updateAutoIncrement(tableclass, Long.valueOf(uriInsert.getPathSegments().get(uriInsert.getPathSegments().size() - 1)));
        return uriInsert;
    }

    public static <TableClass> List<TableClass> queryList(ContentResolver contentResolver, Uri uri, Class<TableClass> cls, OperatorGroup operatorGroup, String str, String... strArr) {
        FlowCursor flowCursorFrom = FlowCursor.from(contentResolver.query(uri, strArr, operatorGroup.getQuery(), null, str));
        return flowCursorFrom != null ? FlowManager.getModelAdapter(cls).getListModelLoader().load(flowCursorFrom) : new ArrayList();
    }

    public static <TableClass> TableClass querySingle(ContentResolver contentResolver, Uri uri, Class<TableClass> cls, OperatorGroup operatorGroup, String str, String... strArr) {
        List listQueryList = queryList(contentResolver, uri, cls, operatorGroup, str, strArr);
        if (listQueryList.size() > 0) {
            return (TableClass) listQueryList.get(0);
        }
        return null;
    }

    public static <TableClass> int update(ContentResolver contentResolver, Uri uri, TableClass tableclass) {
        ModelAdapter modelAdapter = FlowManager.getModelAdapter(tableclass.getClass());
        ContentValues contentValues = new ContentValues();
        modelAdapter.bindToContentValues(contentValues, tableclass);
        int iUpdate = contentResolver.update(uri, contentValues, modelAdapter.getPrimaryConditionClause(tableclass).getQuery(), null);
        if (iUpdate == 0) {
            FlowLog.log(FlowLog.Level.W, "Updated failed of: " + tableclass.getClass());
        }
        return iUpdate;
    }

    public static Cursor query(ContentResolver contentResolver, Uri uri, OperatorGroup operatorGroup, String str, String... strArr) {
        return contentResolver.query(uri, strArr, operatorGroup.getQuery(), null, str);
    }

    public static <TableClass> int bulkInsert(Uri uri, Class<TableClass> cls, List<TableClass> list) {
        return bulkInsert(FlowManager.getContext().getContentResolver(), uri, cls, list);
    }
}
