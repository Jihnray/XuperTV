package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NoViableAltForCharException extends RecognitionException {
    public char foundChar;

    public NoViableAltForCharException(char c9, CharScanner charScanner) {
        super("NoViableAlt", charScanner.getFilename(), charScanner.getLine(), charScanner.getColumn());
        this.foundChar = c9;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        char c9 = this.foundChar;
        if (c9 < ' ' || c9 > '~') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("unexpected char: ");
            stringBuffer.append("0x");
            stringBuffer.append(Integer.toHexString(this.foundChar).toUpperCase());
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("unexpected char: ");
        stringBuffer2.append('\'');
        String string = stringBuffer2.toString();
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(string);
        stringBuffer3.append(this.foundChar);
        String string2 = stringBuffer3.toString();
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(string2);
        stringBuffer4.append('\'');
        return stringBuffer4.toString();
    }

    public NoViableAltForCharException(char c9, String str, int i) {
        this(c9, str, i, -1);
    }

    public NoViableAltForCharException(char c9, String str, int i, int i2) {
        super("NoViableAlt", str, i, i2);
        this.foundChar = c9;
    }
}
