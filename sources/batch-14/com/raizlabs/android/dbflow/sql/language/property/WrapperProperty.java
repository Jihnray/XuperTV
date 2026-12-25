package com.raizlabs.android.dbflow.sql.language.property;

import com.raizlabs.android.dbflow.sql.language.NameAlias;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class WrapperProperty<T, V> extends Property<V> {
    private WrapperProperty<V, T> databaseProperty;

    public WrapperProperty(Class<?> cls, NameAlias nameAlias) {
        super(cls, nameAlias);
    }

    public WrapperProperty(Class<?> cls, String str) {
        super(cls, str);
    }

    public Property<T> invertProperty() {
        if (this.databaseProperty == null) {
            this.databaseProperty = new WrapperProperty<>(this.table, this.nameAlias);
        }
        return this.databaseProperty;
    }
}
