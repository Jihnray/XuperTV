package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class CharLiteralElement extends GrammarAtom {
    public CharLiteralElement(LexerGrammar lexerGrammar, Token token, boolean z, int i) {
        super(lexerGrammar, token, 1);
        int i2 = ANTLRLexer.tokenTypeForCharLiteral(token.getText());
        this.tokenType = i2;
        lexerGrammar.charVocabulary.add(i2);
        this.line = token.getLine();
        this.not = z;
        this.autoGenType = i;
    }

    @Override // antlr.GrammarElement
    public void generate() {
        this.grammar.generator.gen(this);
    }

    @Override // antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }
}
