package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ANTLRHashString {
    private static final int prime = 151;
    private char[] buf;
    private int len;
    private CharScanner lexer;
    private String s;

    public ANTLRHashString(char[] cArr, int i, CharScanner charScanner) {
        this.lexer = charScanner;
        setBuffer(cArr, i);
    }

    private final char charAt(int i) {
        String str = this.s;
        return str != null ? str.charAt(i) : this.buf[i];
    }

    private final int length() {
        String str = this.s;
        return str != null ? str.length() : this.len;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ANTLRHashString) && !(obj instanceof String)) {
            return false;
        }
        ANTLRHashString aNTLRHashString = obj instanceof String ? new ANTLRHashString((String) obj, this.lexer) : (ANTLRHashString) obj;
        int length = length();
        if (aNTLRHashString.length() != length) {
            return false;
        }
        if (this.lexer.getCaseSensitiveLiterals()) {
            for (int i = 0; i < length; i++) {
                if (charAt(i) != aNTLRHashString.charAt(i)) {
                    return false;
                }
            }
            return true;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (this.lexer.toLower(charAt(i2)) != this.lexer.toLower(aNTLRHashString.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public void setBuffer(char[] cArr, int i) {
        this.buf = cArr;
        this.len = i;
        this.s = null;
    }

    public void setString(String str) {
        this.s = str;
        this.buf = null;
    }

    public int hashCode() {
        int lower;
        int length = length();
        int i = 0;
        if (this.lexer.getCaseSensitiveLiterals()) {
            lower = 0;
            while (i < length) {
                lower = (lower * prime) + charAt(i);
                i++;
            }
        } else {
            lower = 0;
            while (i < length) {
                lower = (lower * prime) + this.lexer.toLower(charAt(i));
                i++;
            }
        }
        return lower;
    }

    public ANTLRHashString(CharScanner charScanner) {
        this.lexer = charScanner;
    }

    public ANTLRHashString(String str, CharScanner charScanner) {
        this.lexer = charScanner;
        setString(str);
    }
}
