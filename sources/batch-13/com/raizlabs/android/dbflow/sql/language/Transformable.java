package com.raizlabs.android.dbflow.sql.language;

import com.raizlabs.android.dbflow.sql.language.property.IProperty;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Transformable<T> {
    Where<T> groupBy(NameAlias... nameAliasArr);

    Where<T> groupBy(IProperty... iPropertyArr);

    Where<T> having(SQLOperator... sQLOperatorArr);

    Where<T> limit(int i);

    Where<T> offset(int i);

    Where<T> orderBy(NameAlias nameAlias, boolean z);

    Where<T> orderBy(OrderBy orderBy);

    Where<T> orderBy(IProperty iProperty, boolean z);

    Where<T> orderByAll(List<OrderBy> list);
}
