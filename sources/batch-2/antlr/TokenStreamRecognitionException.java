package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TokenStreamRecognitionException extends TokenStreamException {
    public RecognitionException recog;

    @Override // java.lang.Throwable
    public String toString() {
        return this.recog.toString();
    }

    public TokenStreamRecognitionException(RecognitionException recognitionException) {
        super(recognitionException.getMessage());
        this.recog = recognitionException;
    }
}
