package com.raizlabs.android.dbflow.converter;

import java.math.BigDecimal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BigDecimalConverter extends TypeConverter<String, BigDecimal> {
    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public String getDBValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return null;
        }
        return bigDecimal.toString();
    }

    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public BigDecimal getModelValue(String str) {
        if (str == null) {
            return null;
        }
        return new BigDecimal(str);
    }
}
