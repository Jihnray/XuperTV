package com.raizlabs.android.dbflow.structure.database;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface DatabaseStatement {
    void bindBlob(int i, byte[] bArr);

    void bindBlobOrNull(int i, byte[] bArr);

    void bindDouble(int i, double d);

    void bindDoubleOrNull(int i, Double d);

    void bindFloatOrNull(int i, Float f);

    void bindLong(int i, long j);

    void bindNull(int i);

    void bindNumber(int i, Number number);

    void bindNumberOrNull(int i, Number number);

    void bindString(int i, String str);

    void bindStringOrNull(int i, String str);

    void close();

    void execute();

    long executeInsert();

    long executeUpdateDelete();

    long simpleQueryForLong();

    String simpleQueryForString();
}
