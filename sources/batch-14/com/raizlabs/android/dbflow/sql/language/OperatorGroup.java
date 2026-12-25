package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.sql.Query;
import com.raizlabs.android.dbflow.sql.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class OperatorGroup extends BaseOperator implements Query, Iterable<SQLOperator> {
    private boolean allCommaSeparated;
    private final List<SQLOperator> conditionsList;
    private boolean isChanged;
    private QueryBuilder query;
    private boolean useParenthesis;

    protected OperatorGroup(NameAlias nameAlias) {
        super(nameAlias);
        this.conditionsList = new ArrayList();
        this.useParenthesis = true;
        ((BaseOperator) this).separator = Operator.Operation.AND;
    }

    public static OperatorGroup clause() {
        return new OperatorGroup();
    }

    public static OperatorGroup nonGroupingClause() {
        return new OperatorGroup().setUseParenthesis(false);
    }

    public OperatorGroup andAll(SQLOperator... sQLOperatorArr) {
        for (SQLOperator sQLOperator : sQLOperatorArr) {
            and(sQLOperator);
        }
        return this;
    }

    public OperatorGroup orAll(SQLOperator... sQLOperatorArr) {
        for (SQLOperator sQLOperator : sQLOperatorArr) {
            or(sQLOperator);
        }
        return this;
    }

    public static OperatorGroup clause(SQLOperator... sQLOperatorArr) {
        return new OperatorGroup().andAll(sQLOperatorArr);
    }

    private QueryBuilder getQuerySafe() {
        QueryBuilder queryBuilder = new QueryBuilder();
        appendConditionToQuery(queryBuilder);
        return queryBuilder;
    }

    public static OperatorGroup nonGroupingClause(SQLOperator... sQLOperatorArr) {
        return new OperatorGroup().setUseParenthesis(false).andAll(sQLOperatorArr);
    }

    private OperatorGroup operator(String str, SQLOperator sQLOperator) {
        if (sQLOperator != null) {
            setPreviousSeparator(str);
            this.conditionsList.add(sQLOperator);
            this.isChanged = true;
        }
        return this;
    }

    private void setPreviousSeparator(String str) {
        if (this.conditionsList.size() > 0) {
            List<SQLOperator> list = this.conditionsList;
            list.get(list.size() - 1).separator(str);
        }
    }

    public OperatorGroup and(SQLOperator sQLOperator) {
        return operator(Operator.Operation.AND, sQLOperator);
    }

    public void appendConditionToQuery(QueryBuilder queryBuilder) {
        int size = this.conditionsList.size();
        if (this.useParenthesis && size > 0) {
            queryBuilder.append("(");
        }
        for (int i = 0; i < size; i++) {
            SQLOperator sQLOperator = this.conditionsList.get(i);
            sQLOperator.appendConditionToQuery(queryBuilder);
            if (!this.allCommaSeparated && sQLOperator.hasSeparator() && i < size - 1) {
                queryBuilder.appendSpaceSeparated(sQLOperator.separator());
            } else if (i < size - 1) {
                queryBuilder.append(", ");
            }
        }
        if (!this.useParenthesis || size <= 0) {
            return;
        }
        queryBuilder.append(")");
    }

    public List<SQLOperator> getConditions() {
        return this.conditionsList;
    }

    public String getQuery() {
        if (this.isChanged) {
            this.query = getQuerySafe();
        }
        QueryBuilder queryBuilder = this.query;
        return queryBuilder == null ? "" : queryBuilder.toString();
    }

    @Override // java.lang.Iterable
    public Iterator<SQLOperator> iterator() {
        return this.conditionsList.iterator();
    }

    public OperatorGroup or(SQLOperator sQLOperator) {
        return operator(Operator.Operation.OR, sQLOperator);
    }

    public OperatorGroup setAllCommaSeparated(boolean z) {
        this.allCommaSeparated = z;
        this.isChanged = true;
        return this;
    }

    public OperatorGroup setUseParenthesis(boolean z) {
        this.useParenthesis = z;
        this.isChanged = true;
        return this;
    }

    public int size() {
        return this.conditionsList.size();
    }

    public OperatorGroup andAll(Collection<SQLOperator> collection) {
        Iterator<SQLOperator> it = collection.iterator();
        while (it.hasNext()) {
            and(it.next());
        }
        return this;
    }

    public OperatorGroup orAll(Collection<SQLOperator> collection) {
        Iterator<SQLOperator> it = collection.iterator();
        while (it.hasNext()) {
            or(it.next());
        }
        return this;
    }

    public String toString() {
        return getQuerySafe().toString();
    }

    protected OperatorGroup() {
        this(null);
    }
}
