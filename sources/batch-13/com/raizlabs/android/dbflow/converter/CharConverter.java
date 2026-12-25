package com.raizlabs.android.dbflow.converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class CharConverter extends TypeConverter<String, Character> {
    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public String getDBValue(Character ch) {
        if (ch != null) {
            return new String(new char[]{ch.charValue()});
        }
        return null;
    }

    @Override // com.raizlabs.android.dbflow.converter.TypeConverter
    public Character getModelValue(String str) {
        if (str != null) {
            return Character.valueOf(str.charAt(0));
        }
        return null;
    }
}
