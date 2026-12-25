package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class StringLiteralElement extends GrammarAtom {
    protected String processedAtomText;

    @Override // antlr.GrammarElement
    public void generate() {
        this.grammar.generator.gen(this);
    }

    @Override // antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }

    public StringLiteralElement(Grammar grammar, Token token, int i) {
        int i2;
        super(grammar, token, i);
        boolean z = grammar instanceof LexerGrammar;
        if (!z) {
            TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(this.atomText);
            if (tokenSymbol == null) {
                Tool tool = grammar.antlrTool;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Undefined literal: ");
                stringBuffer.append(this.atomText);
                tool.error(stringBuffer.toString(), this.grammar.getFilename(), token.getLine(), token.getColumn());
            } else {
                this.tokenType = tokenSymbol.getTokenType();
            }
        }
        this.line = token.getLine();
        this.processedAtomText = new String();
        int i3 = 1;
        while (i3 < this.atomText.length() - 1) {
            char cCharAt = this.atomText.charAt(i3);
            if (cCharAt == '\\' && (i2 = i3 + 1) < this.atomText.length() - 1) {
                cCharAt = this.atomText.charAt(i2);
                if (cCharAt != 'n') {
                    if (cCharAt != 'r') {
                        if (cCharAt == 't') {
                            cCharAt = '\t';
                        }
                    } else {
                        cCharAt = '\r';
                    }
                } else {
                    cCharAt = '\n';
                }
                i3 = i2;
            }
            if (z) {
                ((LexerGrammar) grammar).charVocabulary.add(cCharAt);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(this.processedAtomText);
            stringBuffer2.append(cCharAt);
            this.processedAtomText = stringBuffer2.toString();
            i3++;
        }
    }
}
