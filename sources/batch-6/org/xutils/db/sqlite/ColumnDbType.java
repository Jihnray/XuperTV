package org.xutils.db.sqlite;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum ColumnDbType {
    INTEGER("INTEGER"),
    REAL("REAL"),
    TEXT("TEXT"),
    BLOB("BLOB");

    private String value;

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    ColumnDbType(String str) {
        this.value = str;
    }
}
