package com.raizlabs.android.dbflow.sql;

import com.raizlabs.android.dbflow.sql.QueryBuilder;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class QueryBuilder<QueryClass extends QueryBuilder> implements Query {
    private static final char QUOTE = '`';
    private static final Pattern QUOTE_PATTERN = Pattern.compile("`.*`");
    protected StringBuilder query = new StringBuilder();

    public QueryBuilder() {
    }

    public static String join(CharSequence charSequence, Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : objArr) {
            if (z) {
                z = false;
            } else {
                sb.append(charSequence);
            }
            sb.append(obj);
        }
        return sb.toString();
    }

    protected QueryClass castThis() {
        return this;
    }

    public static boolean isQuoted(String str) {
        return QUOTE_PATTERN.matcher(str).find();
    }

    public static String quote(String str) {
        return QUOTE + str.replace(".", "`.`") + QUOTE;
    }

    public static String quoteIfNeeded(String str) {
        return (str == null || isQuoted(str)) ? str : quote(str);
    }

    public static String stripQuotes(String str) {
        return (str == null || !isQuoted(str)) ? str : str.replace("`", "");
    }

    public QueryClass append(Object obj) {
        this.query.append(obj);
        return (QueryClass) castThis();
    }

    public QueryClass appendArray(Object... objArr) {
        return (QueryClass) append(join(", ", objArr));
    }

    public QueryClass appendList(List<?> list) {
        return (QueryClass) append(join(", ", list));
    }

    public QueryClass appendNotEmpty(String str) {
        if (str != null && !str.isEmpty()) {
            append(str);
        }
        return (QueryClass) castThis();
    }

    public QueryClass appendOptional(Object obj) {
        if (obj != null) {
            append(obj);
        }
        return (QueryClass) castThis();
    }

    public QueryClass appendParenthesisEnclosed(Object obj) {
        return (QueryClass) append("(").append(obj).append(")");
    }

    public QueryClass appendQualifier(String str, String str2) {
        if (str2 != null && str2.length() > 0) {
            if (str != null) {
                append(str);
            }
            appendSpaceSeparated(str2);
        }
        return (QueryClass) castThis();
    }

    public QueryClass appendQuoted(String str) {
        if (str.equals("*")) {
            return (QueryClass) append(str);
        }
        append(quote(str));
        return (QueryClass) castThis();
    }

    public QueryClass appendQuotedArray(Object... objArr) {
        return (QueryClass) appendQuoted(join("`, `", objArr));
    }

    public QueryClass appendQuotedIfNeeded(String str) {
        if (str.equals("*")) {
            return (QueryClass) append(str);
        }
        append(quoteIfNeeded(str));
        return (QueryClass) castThis();
    }

    public QueryClass appendQuotedList(List<?> list) {
        return (QueryClass) appendQuoted(join("`, `", list));
    }

    public QueryClass appendSpace() {
        return (QueryClass) append(" ");
    }

    @Override // com.raizlabs.android.dbflow.sql.Query
    public String getQuery() {
        return this.query.toString();
    }

    public QueryBuilder(Object obj) {
        append(obj);
    }

    public QueryClass appendSQLiteType(SQLiteType sQLiteType) {
        return (QueryClass) append(sQLiteType.name());
    }

    public QueryClass appendSpaceSeparated(Object obj) {
        return (QueryClass) appendSpace().append(obj).appendSpace();
    }

    public QueryClass appendType(String str) {
        return (QueryClass) appendSQLiteType(SQLiteType.get(str));
    }

    public String toString() {
        return getQuery();
    }

    public static String join(CharSequence charSequence, Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : iterable) {
            if (z) {
                z = false;
            } else {
                sb.append(charSequence);
            }
            sb.append(obj);
        }
        return sb.toString();
    }
}
