package antlr;

import antlr.collections.impl.BitSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MismatchedCharException extends RecognitionException {
    public static final int CHAR = 1;
    public static final int NOT_CHAR = 2;
    public static final int NOT_RANGE = 4;
    public static final int NOT_SET = 6;
    public static final int RANGE = 3;
    public static final int SET = 5;
    public int expecting;
    public int foundChar;
    public int mismatchType;
    public CharScanner scanner;
    public BitSet set;
    public int upper;

    public MismatchedCharException() {
        super("Mismatched char");
    }

    public MismatchedCharException(char c9, char c10, char c11, boolean z, CharScanner charScanner) {
        super("Mismatched char", charScanner.getFilename(), charScanner.getLine(), charScanner.getColumn());
        this.mismatchType = z ? 4 : 3;
        this.foundChar = c9;
        this.expecting = c10;
        this.upper = c11;
        this.scanner = charScanner;
    }

    private void appendCharName(StringBuffer stringBuffer, int i) {
        if (i == 9) {
            stringBuffer.append("'\\t'");
            return;
        }
        if (i == 10) {
            stringBuffer.append("'\\n'");
            return;
        }
        if (i == 13) {
            stringBuffer.append("'\\r'");
        } else {
            if (i == 65535) {
                stringBuffer.append("'<EOF>'");
                return;
            }
            stringBuffer.append('\'');
            stringBuffer.append((char) i);
            stringBuffer.append('\'');
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuffer stringBuffer = new StringBuffer();
        switch (this.mismatchType) {
            case 1:
                stringBuffer.append("expecting ");
                appendCharName(stringBuffer, this.expecting);
                stringBuffer.append(", found ");
                appendCharName(stringBuffer, this.foundChar);
                break;
            case 2:
                stringBuffer.append("expecting anything but '");
                appendCharName(stringBuffer, this.expecting);
                stringBuffer.append("'; got it anyway");
                break;
            case 3:
            case 4:
                stringBuffer.append("expecting token ");
                if (this.mismatchType == 4) {
                    stringBuffer.append("NOT ");
                }
                stringBuffer.append("in range: ");
                appendCharName(stringBuffer, this.expecting);
                stringBuffer.append("..");
                appendCharName(stringBuffer, this.upper);
                stringBuffer.append(", found ");
                appendCharName(stringBuffer, this.foundChar);
                break;
            case 5:
            case 6:
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("expecting ");
                stringBuffer2.append(this.mismatchType != 6 ? "" : "NOT ");
                stringBuffer2.append("one of (");
                stringBuffer.append(stringBuffer2.toString());
                for (int i : this.set.toArray()) {
                    appendCharName(stringBuffer, i);
                }
                stringBuffer.append("), found ");
                appendCharName(stringBuffer, this.foundChar);
                break;
            default:
                stringBuffer.append(super.getMessage());
                break;
        }
        return stringBuffer.toString();
    }

    public MismatchedCharException(char c9, char c10, boolean z, CharScanner charScanner) {
        super("Mismatched char", charScanner.getFilename(), charScanner.getLine(), charScanner.getColumn());
        this.mismatchType = z ? 2 : 1;
        this.foundChar = c9;
        this.expecting = c10;
        this.scanner = charScanner;
    }

    public MismatchedCharException(char c9, BitSet bitSet, boolean z, CharScanner charScanner) {
        super("Mismatched char", charScanner.getFilename(), charScanner.getLine(), charScanner.getColumn());
        this.mismatchType = z ? 6 : 5;
        this.foundChar = c9;
        this.set = bitSet;
        this.scanner = charScanner;
    }
}
