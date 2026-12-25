package com.raizlabs.android.dbflow.structure.database;

import android.database.Cursor;
import android.database.CursorWrapper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FlowCursor extends CursorWrapper {
    private Cursor cursor;

    public byte[] getBlobOrDefault(String str) {
        return getBlobOrDefault(this.cursor.getColumnIndex(str));
    }

    public boolean getBooleanOrDefault(int i, boolean z) {
        return (i == -1 || this.cursor.isNull(i)) ? z : getBoolean(i);
    }

    public double getDoubleOrDefault(int i, double d) {
        return (i == -1 || this.cursor.isNull(i)) ? d : this.cursor.getDouble(i);
    }

    public float getFloatOrDefault(int i, float f) {
        return (i == -1 || this.cursor.isNull(i)) ? f : this.cursor.getFloat(i);
    }

    public int getIntOrDefault(String str) {
        return getIntOrDefault(this.cursor.getColumnIndex(str));
    }

    public long getLongOrDefault(int i, long j) {
        return (i == -1 || this.cursor.isNull(i)) ? j : this.cursor.getLong(i);
    }

    public short getShortOrDefault(int i, short s) {
        return (i == -1 || this.cursor.isNull(i)) ? s : this.cursor.getShort(i);
    }

    public String getStringOrDefault(int i, String str) {
        return (i == -1 || this.cursor.isNull(i)) ? str : this.cursor.getString(i);
    }

    public static FlowCursor from(Cursor cursor) {
        return cursor instanceof FlowCursor ? (FlowCursor) cursor : new FlowCursor(cursor);
    }

    public byte[] getBlobOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return null;
        }
        return this.cursor.getBlob(i);
    }

    public boolean getBoolean(int i) {
        return this.cursor.getInt(i) == 1;
    }

    public int getIntOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return 0;
        }
        return this.cursor.getInt(i);
    }

    @Override // android.database.CursorWrapper
    public Cursor getWrappedCursor() {
        return this.cursor;
    }

    private FlowCursor(Cursor cursor) {
        super(cursor);
        this.cursor = cursor;
    }

    public boolean getBooleanOrDefault(String str) {
        return getBooleanOrDefault(this.cursor.getColumnIndex(str));
    }

    public double getDoubleOrDefault(String str) {
        return getDoubleOrDefault(this.cursor.getColumnIndex(str));
    }

    public float getFloatOrDefault(String str) {
        return getFloatOrDefault(this.cursor.getColumnIndex(str));
    }

    public long getLongOrDefault(String str) {
        return getLongOrDefault(this.cursor.getColumnIndex(str));
    }

    public short getShortOrDefault(String str) {
        return getShortOrDefault(this.cursor.getColumnIndex(str));
    }

    public String getStringOrDefault(String str) {
        return getStringOrDefault(this.cursor.getColumnIndex(str));
    }

    public byte[] getBlobOrDefault(int i, byte[] bArr) {
        return (i == -1 || this.cursor.isNull(i)) ? bArr : this.cursor.getBlob(i);
    }

    public boolean getBooleanOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return false;
        }
        return getBoolean(i);
    }

    public double getDoubleOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return 0.0d;
        }
        return this.cursor.getDouble(i);
    }

    public float getFloatOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return 0.0f;
        }
        return this.cursor.getFloat(i);
    }

    public int getIntOrDefault(int i, int i2) {
        return (i == -1 || this.cursor.isNull(i)) ? i2 : this.cursor.getInt(i);
    }

    public long getLongOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return 0L;
        }
        return this.cursor.getLong(i);
    }

    public short getShortOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return (short) 0;
        }
        return this.cursor.getShort(i);
    }

    public String getStringOrDefault(int i) {
        if (i == -1 || this.cursor.isNull(i)) {
            return null;
        }
        return this.cursor.getString(i);
    }

    public byte[] getBlobOrDefault(String str, byte[] bArr) {
        return getBlobOrDefault(this.cursor.getColumnIndex(str), bArr);
    }

    public boolean getBooleanOrDefault(String str, boolean z) {
        return getBooleanOrDefault(this.cursor.getColumnIndex(str), z);
    }

    public double getDoubleOrDefault(String str, double d) {
        return getDoubleOrDefault(this.cursor.getColumnIndex(str), d);
    }

    public float getFloatOrDefault(String str, float f) {
        return getFloatOrDefault(this.cursor.getColumnIndex(str), f);
    }

    public int getIntOrDefault(String str, int i) {
        return getIntOrDefault(this.cursor.getColumnIndex(str), i);
    }

    public long getLongOrDefault(String str, long j) {
        return getLongOrDefault(this.cursor.getColumnIndex(str), j);
    }

    public short getShortOrDefault(String str, short s) {
        return getShortOrDefault(this.cursor.getColumnIndex(str), s);
    }

    public String getStringOrDefault(String str, String str2) {
        return getStringOrDefault(this.cursor.getColumnIndex(str), str2);
    }

    public Double getDoubleOrDefault(int i, Double d) {
        return (i == -1 || this.cursor.isNull(i)) ? d : Double.valueOf(this.cursor.getDouble(i));
    }

    public Float getFloatOrDefault(int i, Float f) {
        return (i == -1 || this.cursor.isNull(i)) ? f : Float.valueOf(this.cursor.getFloat(i));
    }

    public Integer getIntOrDefault(int i, Integer num) {
        return (i == -1 || this.cursor.isNull(i)) ? num : Integer.valueOf(this.cursor.getInt(i));
    }

    public Long getLongOrDefault(int i, Long l) {
        return (i == -1 || this.cursor.isNull(i)) ? l : Long.valueOf(this.cursor.getLong(i));
    }

    public Short getShortOrDefault(int i, Short sh) {
        return (i == -1 || this.cursor.isNull(i)) ? sh : Short.valueOf(this.cursor.getShort(i));
    }

    public Double getDoubleOrDefault(String str, Double d) {
        return getDoubleOrDefault(this.cursor.getColumnIndex(str), d);
    }

    public Float getFloatOrDefault(String str, Float f) {
        return getFloatOrDefault(this.cursor.getColumnIndex(str), f);
    }

    public Integer getIntOrDefault(String str, Integer num) {
        return getIntOrDefault(this.cursor.getColumnIndex(str), num);
    }

    public Long getLongOrDefault(String str, Long l) {
        return getLongOrDefault(this.cursor.getColumnIndex(str), l);
    }

    public Short getShortOrDefault(String str, Short sh) {
        return getShortOrDefault(this.cursor.getColumnIndex(str), sh);
    }
}
