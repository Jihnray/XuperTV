package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.annotation.Collate;
import com.raizlabs.android.dbflow.sql.Query;
import com.raizlabs.android.dbflow.sql.language.property.IProperty;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class OrderBy implements Query {
    public static final String ASCENDING = "ASC";
    public static final String DESCENDING = "DESC";
    private Collate collation;
    private NameAlias column;
    private boolean isAscending;
    private String orderByString;

    OrderBy(NameAlias nameAlias) {
        this.column = nameAlias;
    }

    public OrderBy ascending() {
        this.isAscending = true;
        return this;
    }

    public OrderBy descending() {
        this.isAscending = false;
        return this;
    }

    public static OrderBy fromNameAlias(NameAlias nameAlias) {
        return new OrderBy(nameAlias);
    }

    public static OrderBy fromProperty(IProperty iProperty) {
        return new OrderBy(iProperty.getNameAlias());
    }

    public static OrderBy fromString(String str) {
        return new OrderBy(str);
    }

    public OrderBy collate(Collate collate) {
        this.collation = collate;
        return this;
    }

    public String getQuery() {
        String str = this.orderByString;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.column);
        sb.append(" ");
        if (this.collation != null) {
            sb.append("COLLATE");
            sb.append(" ");
            sb.append(this.collation);
            sb.append(" ");
        }
        sb.append(this.isAscending ? ASCENDING : DESCENDING);
        return sb.toString();
    }

    OrderBy(NameAlias nameAlias, boolean z) {
        this(nameAlias);
        this.isAscending = z;
    }

    public String toString() {
        return getQuery();
    }

    OrderBy(String str) {
        this.orderByString = str;
    }
}
