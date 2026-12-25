package org.xutils.db.sqlite;

import android.text.TextUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.jessyan.autosize.BuildConfig;
import org.xutils.db.table.ColumnUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class WhereBuilder {
    private final List<String> whereItems = new ArrayList();

    public static WhereBuilder b() {
        return new WhereBuilder();
    }

    public WhereBuilder and(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "AND", str, str2, obj);
        return this;
    }

    public WhereBuilder or(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "OR", str, str2, obj);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Iterable] */
    private void appendCondition(String str, String str2, String str3, Object obj) {
        StringBuilder sb = new StringBuilder();
        if (this.whereItems.size() > 0) {
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" ");
        }
        sb.append("\"");
        sb.append(str2);
        sb.append("\"");
        if ("!=".equals(str3)) {
            str3 = "<>";
        } else if ("==".equals(str3)) {
            str3 = "=";
        }
        if (obj != null) {
            sb.append(" ");
            sb.append(str3);
            sb.append(" ");
            int i = 0;
            ?? arrayList = 0;
            ?? arrayList2 = 0;
            if ("IN".equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    arrayList2 = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    arrayList2 = new ArrayList(length);
                    while (i < length) {
                        arrayList2.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (arrayList2 == 0) {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
                StringBuilder sb2 = new StringBuilder("(");
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object objConvert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(it.next());
                    if (ColumnUtils.isTextColumnDbType(objConvert2DbValueIfNeeded)) {
                        String strConvert2SafeExpr = ColumnUtils.convert2SafeExpr(objConvert2DbValueIfNeeded);
                        sb2.append("'");
                        sb2.append(strConvert2SafeExpr);
                        sb2.append("'");
                    } else {
                        sb2.append(objConvert2DbValueIfNeeded);
                    }
                    sb2.append(",");
                }
                if (sb2.length() > 1) {
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                sb2.append(")");
                sb.append(sb2.toString());
            } else if ("BETWEEN".equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    arrayList = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length2 = Array.getLength(obj);
                    arrayList = new ArrayList(length2);
                    while (i < length2) {
                        arrayList.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (arrayList == 0) {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
                Iterator it2 = arrayList.iterator();
                if (!it2.hasNext()) {
                    throw new IllegalArgumentException("value must contains tow items.");
                }
                Object next = it2.next();
                if (!it2.hasNext()) {
                    throw new IllegalArgumentException("value must contains tow items.");
                }
                Object next2 = it2.next();
                Object objConvert2DbValueIfNeeded2 = ColumnUtils.convert2DbValueIfNeeded(next);
                Object objConvert2DbValueIfNeeded3 = ColumnUtils.convert2DbValueIfNeeded(next2);
                if (ColumnUtils.isTextColumnDbType(objConvert2DbValueIfNeeded2)) {
                    String strConvert2SafeExpr2 = ColumnUtils.convert2SafeExpr(objConvert2DbValueIfNeeded2);
                    String strConvert2SafeExpr3 = ColumnUtils.convert2SafeExpr(objConvert2DbValueIfNeeded3);
                    sb.append("'");
                    sb.append(strConvert2SafeExpr2);
                    sb.append("'");
                    sb.append(" AND ");
                    sb.append("'");
                    sb.append(strConvert2SafeExpr3);
                    sb.append("'");
                } else {
                    sb.append(objConvert2DbValueIfNeeded2);
                    sb.append(" AND ");
                    sb.append(objConvert2DbValueIfNeeded3);
                }
            } else {
                Object objConvert2DbValueIfNeeded4 = ColumnUtils.convert2DbValueIfNeeded(obj);
                if (ColumnUtils.isTextColumnDbType(objConvert2DbValueIfNeeded4)) {
                    String strConvert2SafeExpr4 = ColumnUtils.convert2SafeExpr(objConvert2DbValueIfNeeded4);
                    sb.append("'");
                    sb.append(strConvert2SafeExpr4);
                    sb.append("'");
                } else {
                    sb.append(objConvert2DbValueIfNeeded4);
                }
            }
        } else if ("=".equals(str3)) {
            sb.append(" IS NULL");
        } else if ("<>".equals(str3)) {
            sb.append(" IS NOT NULL");
        } else {
            sb.append(" ");
            sb.append(str3);
            sb.append(" NULL");
        }
        this.whereItems.add(sb.toString());
    }

    public static WhereBuilder b(String str, String str2, Object obj) {
        WhereBuilder whereBuilder = new WhereBuilder();
        whereBuilder.appendCondition(null, str, str2, obj);
        return whereBuilder;
    }

    public WhereBuilder and(WhereBuilder whereBuilder) {
        return expr((this.whereItems.size() == 0 ? " " : "AND ") + "(" + whereBuilder.toString() + ")");
    }

    public WhereBuilder expr(String str) {
        this.whereItems.add(" " + str);
        return this;
    }

    public int getWhereItemSize() {
        return this.whereItems.size();
    }

    public WhereBuilder or(WhereBuilder whereBuilder) {
        return expr((this.whereItems.size() == 0 ? " " : "OR ") + "(" + whereBuilder.toString() + ")");
    }

    public String toString() {
        if (this.whereItems.size() == 0) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.whereItems.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    private WhereBuilder() {
    }
}
