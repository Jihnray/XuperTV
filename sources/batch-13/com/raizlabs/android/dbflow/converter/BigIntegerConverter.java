package com.raizlabs.android.dbflow.converter;

import java.math.BigInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BigIntegerConverter extends TypeConverter<String, BigInteger> {
    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public String getDBValue(BigInteger bigInteger) {
        if (bigInteger == null) {
            return null;
        }
        return bigInteger.toString();
    }

    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public BigInteger getModelValue(String str) {
        if (str == null) {
            return null;
        }
        return new BigInteger(str);
    }
}
