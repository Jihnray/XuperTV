package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.sql.Query;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import com.raizlabs.android.dbflow.sql.language.property.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Select implements Query {
    public static final int ALL = 1;
    public static final int DISTINCT = 0;
    public static final int NONE = -1;
    private int mSelectQualifier = -1;
    private final List<IProperty> propertyList;

    public Select distinct() {
        return selectQualifier(0);
    }

    private Select selectQualifier(int i) {
        this.mSelectQualifier = i;
        return this;
    }

    public <TModel> From<TModel> from(Class<TModel> cls) {
        return new From<>(this, cls);
    }

    public String getQuery() {
        QueryBuilder queryBuilder = new QueryBuilder("SELECT ");
        int i = this.mSelectQualifier;
        if (i != -1) {
            if (i == 0) {
                queryBuilder.append("DISTINCT");
            } else if (i == 1) {
                queryBuilder.append("ALL");
            }
            queryBuilder.appendSpace();
        }
        queryBuilder.append(QueryBuilder.join(",", this.propertyList));
        queryBuilder.appendSpace();
        return queryBuilder.getQuery();
    }

    public Select(IProperty... iPropertyArr) {
        ArrayList arrayList = new ArrayList();
        this.propertyList = arrayList;
        Collections.addAll(arrayList, iPropertyArr);
        if (arrayList.isEmpty()) {
            arrayList.add(Property.ALL_PROPERTY);
        }
    }

    public String toString() {
        return getQuery();
    }
}
