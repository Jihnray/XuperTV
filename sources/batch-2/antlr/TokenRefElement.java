package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class TokenRefElement extends GrammarAtom {
    @Override // antlr.GrammarElement
    public void generate() {
        this.grammar.generator.gen(this);
    }

    @Override // antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }

    public TokenRefElement(Grammar grammar, Token token, boolean z, int i) {
        super(grammar, token, i);
        this.not = z;
        TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(this.atomText);
        if (tokenSymbol == null) {
            Tool tool = grammar.antlrTool;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Undefined token symbol: ");
            stringBuffer.append(this.atomText);
            tool.error(stringBuffer.toString(), this.grammar.getFilename(), token.getLine(), token.getColumn());
        } else {
            this.tokenType = tokenSymbol.getTokenType();
            setASTNodeType(tokenSymbol.getASTNodeType());
        }
        this.line = token.getLine();
    }
}
