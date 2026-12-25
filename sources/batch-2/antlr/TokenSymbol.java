package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class TokenSymbol extends GrammarSymbol {
    protected String ASTNodeType;
    protected String paraphrase;
    protected int ttype;

    public String getASTNodeType() {
        return this.ASTNodeType;
    }

    public String getParaphrase() {
        return this.paraphrase;
    }

    public int getTokenType() {
        return this.ttype;
    }

    public void setASTNodeType(String str) {
        this.ASTNodeType = str;
    }

    public void setParaphrase(String str) {
        this.paraphrase = str;
    }

    public void setTokenType(int i) {
        this.ttype = i;
    }

    public TokenSymbol(String str) {
        super(str);
        this.paraphrase = null;
        this.ttype = 0;
    }
}
