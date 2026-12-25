package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ParseTreeToken extends ParseTree {
    protected Token token;

    @Override // antlr.ParseTree
    protected int getLeftmostDerivation(StringBuffer stringBuffer, int i) {
        stringBuffer.append(' ');
        stringBuffer.append(toString());
        return i;
    }

    @Override // antlr.BaseAST, antlr.collections.AST
    public String toString() {
        Token token = this.token;
        return token != null ? token.getText() : "<missing token>";
    }

    public ParseTreeToken(Token token) {
        this.token = token;
    }
}
