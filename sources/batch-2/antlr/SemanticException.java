package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SemanticException extends RecognitionException {
    public SemanticException(String str) {
        super(str);
    }

    public SemanticException(String str, String str2, int i) {
        this(str, str2, i, -1);
    }

    public SemanticException(String str, String str2, int i, int i2) {
        super(str, str2, i, i2);
    }
}
