package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.sql.Query;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class TriggerMethod<TModel> implements Query {
    public static final String DELETE = "DELETE";
    public static final String INSERT = "INSERT";
    public static final String UPDATE = "UPDATE";
    boolean forEachRow = false;
    private final String methodName;
    Class<TModel> onTable;
    private IProperty[] properties;
    final Trigger trigger;
    private SQLOperator whenCondition;

    public TriggerMethod<TModel> forEachRow() {
        this.forEachRow = true;
        return this;
    }

    public CompletedTrigger<TModel> begin(Query query) {
        return new CompletedTrigger<>(this, query);
    }

    public String getQuery() {
        QueryBuilder queryBuilderAppend = new QueryBuilder(this.trigger.getQuery()).append(this.methodName);
        IProperty[] iPropertyArr = this.properties;
        if (iPropertyArr != null && iPropertyArr.length > 0) {
            queryBuilderAppend.appendSpaceSeparated("OF").appendArray(this.properties);
        }
        queryBuilderAppend.appendSpaceSeparated("ON").append(FlowManager.getTableName(this.onTable));
        if (this.forEachRow) {
            queryBuilderAppend.appendSpaceSeparated("FOR EACH ROW");
        }
        if (this.whenCondition != null) {
            queryBuilderAppend.append(" WHEN ");
            this.whenCondition.appendConditionToQuery(queryBuilderAppend);
            queryBuilderAppend.appendSpace();
        }
        queryBuilderAppend.appendSpace();
        return queryBuilderAppend.getQuery();
    }

    public TriggerMethod<TModel> when(SQLOperator sQLOperator) {
        this.whenCondition = sQLOperator;
        return this;
    }

    TriggerMethod(Trigger trigger, String str, Class<TModel> cls, IProperty... iPropertyArr) {
        this.trigger = trigger;
        this.methodName = str;
        this.onTable = cls;
        if (iPropertyArr != null && iPropertyArr.length > 0 && iPropertyArr[0] != null) {
            if (str.equals(UPDATE)) {
                this.properties = iPropertyArr;
                return;
            }
            throw new IllegalArgumentException("An Trigger OF can only be used with an UPDATE method");
        }
    }
}
