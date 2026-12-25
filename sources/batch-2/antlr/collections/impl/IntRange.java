package antlr.collections.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class IntRange {
    int begin;
    int end;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.begin);
        stringBuffer.append("..");
        stringBuffer.append(this.end);
        return stringBuffer.toString();
    }

    public IntRange(int i, int i2) {
        this.begin = i;
        this.end = i2;
    }
}
