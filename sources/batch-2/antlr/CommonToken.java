package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CommonToken extends Token {
    protected int col;
    protected int line;
    protected String text;

    public CommonToken() {
        this.text = null;
    }

    @Override // antlr.Token
    public int getColumn() {
        return this.col;
    }

    @Override // antlr.Token
    public int getLine() {
        return this.line;
    }

    @Override // antlr.Token
    public String getText() {
        return this.text;
    }

    @Override // antlr.Token
    public void setColumn(int i) {
        this.col = i;
    }

    @Override // antlr.Token
    public void setLine(int i) {
        this.line = i;
    }

    @Override // antlr.Token
    public void setText(String str) {
        this.text = str;
    }

    @Override // antlr.Token
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[\"");
        stringBuffer.append(getText());
        stringBuffer.append("\",<");
        stringBuffer.append(this.type);
        stringBuffer.append(">,line=");
        stringBuffer.append(this.line);
        stringBuffer.append(",col=");
        stringBuffer.append(this.col);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public CommonToken(int i, String str) {
        this.text = null;
        this.type = i;
        setText(str);
    }

    public CommonToken(String str) {
        this.text = str;
    }
}
