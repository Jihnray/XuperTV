package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.config.FlowManager;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.database.DatabaseWrapper;
import com.raizlabs.android.dbflow.structure.database.FlowCursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Where<TModel> extends BaseModelQueriable<TModel> implements Transformable<TModel> {
    private static final int VALUE_UNSET = -1;
    private final List<NameAlias> groupByList;
    private OperatorGroup havingGroup;
    private int limit;
    private int offset;
    private OperatorGroup operatorGroup;
    private final List<OrderBy> orderByList;
    private final WhereBase<TModel> whereBase;

    public Where<TModel> andAll(List<SQLOperator> list) {
        this.operatorGroup.andAll(list);
        return this;
    }

    public Where<TModel> groupBy(NameAlias... nameAliasArr) {
        Collections.addAll(this.groupByList, nameAliasArr);
        return this;
    }

    public Where<TModel> orderBy(NameAlias nameAlias, boolean z) {
        this.orderByList.add(new OrderBy(nameAlias, z));
        return this;
    }

    public FlowCursor query(DatabaseWrapper databaseWrapper) {
        return this.whereBase.getQueryBuilderBase() instanceof Select ? databaseWrapper.rawQuery(getQuery(), null) : super.query(databaseWrapper);
    }

    private void checkSelect(String str) {
        if (this.whereBase.getQueryBuilderBase() instanceof Select) {
            return;
        }
        throw new IllegalArgumentException("Please use " + str + "(). The beginning is not a ISelect");
    }

    public Where<TModel> and(SQLOperator sQLOperator) {
        this.operatorGroup.and(sQLOperator);
        return this;
    }

    public Where<TModel> andAll(SQLOperator... sQLOperatorArr) {
        this.operatorGroup.andAll(sQLOperatorArr);
        return this;
    }

    public Where<TModel> exists(Where where) {
        this.operatorGroup.and(new ExistenceOperator().where(where));
        return this;
    }

    public BaseModel.Action getPrimaryAction() {
        return this.whereBase.getPrimaryAction();
    }

    public String getQuery() {
        QueryBuilder queryBuilderAppendQualifier = new QueryBuilder().append(this.whereBase.getQuery().trim()).appendSpace().appendQualifier("WHERE", this.operatorGroup.getQuery()).appendQualifier("GROUP BY", QueryBuilder.join(",", this.groupByList)).appendQualifier("HAVING", this.havingGroup.getQuery()).appendQualifier("ORDER BY", QueryBuilder.join(",", this.orderByList));
        int i = this.limit;
        if (i > -1) {
            queryBuilderAppendQualifier.appendQualifier("LIMIT", String.valueOf(i));
        }
        int i2 = this.offset;
        if (i2 > -1) {
            queryBuilderAppendQualifier.appendQualifier("OFFSET", String.valueOf(i2));
        }
        return queryBuilderAppendQualifier.getQuery();
    }

    public WhereBase<TModel> getWhereBase() {
        return this.whereBase;
    }

    public Where<TModel> groupBy(IProperty... iPropertyArr) {
        for (IProperty iProperty : iPropertyArr) {
            this.groupByList.add(iProperty.getNameAlias());
        }
        return this;
    }

    public Where<TModel> having(SQLOperator... sQLOperatorArr) {
        this.havingGroup.andAll(sQLOperatorArr);
        return this;
    }

    public Where<TModel> limit(int i) {
        this.limit = i;
        return this;
    }

    public Where<TModel> offset(int i) {
        this.offset = i;
        return this;
    }

    public Where<TModel> or(SQLOperator sQLOperator) {
        this.operatorGroup.or(sQLOperator);
        return this;
    }

    public Where<TModel> orderBy(IProperty iProperty, boolean z) {
        this.orderByList.add(new OrderBy(iProperty.getNameAlias(), z));
        return this;
    }

    public Where<TModel> orderByAll(List<OrderBy> list) {
        this.orderByList.addAll(list);
        return this;
    }

    public List<TModel> queryList() {
        checkSelect("query");
        return super.queryList();
    }

    public TModel querySingle() {
        checkSelect("query");
        limit(1);
        return (TModel) super.querySingle();
    }

    public Where(WhereBase<TModel> whereBase, SQLOperator... sQLOperatorArr) {
        super(whereBase.getTable());
        this.groupByList = new ArrayList();
        this.orderByList = new ArrayList();
        this.limit = -1;
        this.offset = -1;
        this.whereBase = whereBase;
        this.operatorGroup = OperatorGroup.nonGroupingClause();
        this.havingGroup = OperatorGroup.nonGroupingClause();
        this.operatorGroup.andAll(sQLOperatorArr);
    }

    public Where<TModel> orderBy(OrderBy orderBy) {
        this.orderByList.add(orderBy);
        return this;
    }

    public FlowCursor query() {
        return query(FlowManager.getDatabaseForTable(getTable()).getWritableDatabase());
    }
}
