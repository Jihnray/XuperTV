package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ANTLRStringBuffer {
    protected char[] buffer;
    protected int length;

    public ANTLRStringBuffer() {
        this.length = 0;
        this.buffer = new char[50];
    }

    public final void append(char c9) {
        int i = this.length;
        char[] cArr = this.buffer;
        if (i >= cArr.length) {
            int length = cArr.length;
            while (this.length >= length) {
                length *= 2;
            }
            char[] cArr2 = new char[length];
            for (int i2 = 0; i2 < this.length; i2++) {
                cArr2[i2] = this.buffer[i2];
            }
            this.buffer = cArr2;
        }
        char[] cArr3 = this.buffer;
        int i3 = this.length;
        cArr3[i3] = c9;
        this.length = i3 + 1;
    }

    public final char charAt(int i) {
        return this.buffer[i];
    }

    public final char[] getBuffer() {
        return this.buffer;
    }

    public final int length() {
        return this.length;
    }

    public final void setCharAt(int i, char c9) {
        this.buffer[i] = c9;
    }

    public final void setLength(int i) {
        if (i < this.length) {
            this.length = i;
        } else {
            while (i > this.length) {
                append((char) 0);
            }
        }
    }

    public final String toString() {
        return new String(this.buffer, 0, this.length);
    }

    public ANTLRStringBuffer(int i) {
        this.buffer = null;
        this.length = 0;
        this.buffer = new char[i];
    }

    public final void append(String str) {
        for (int i = 0; i < str.length(); i++) {
            append(str.charAt(i));
        }
    }
}
