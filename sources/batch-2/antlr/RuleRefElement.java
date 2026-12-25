package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class RuleRefElement extends AlternativeElement {
    protected String args;
    protected String idAssign;
    protected String label;
    protected String targetRule;

    @Override // antlr.GrammarElement
    public void generate() {
        this.grammar.generator.gen(this);
    }

    public String getArgs() {
        return this.args;
    }

    public String getIdAssign() {
        return this.idAssign;
    }

    @Override // antlr.AlternativeElement
    public String getLabel() {
        return this.label;
    }

    @Override // antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }

    public void setArgs(String str) {
        this.args = str;
    }

    public void setIdAssign(String str) {
        this.idAssign = str;
    }

    @Override // antlr.AlternativeElement
    public void setLabel(String str) {
        this.label = str;
    }

    @Override // antlr.GrammarElement
    public String toString() {
        if (this.args == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(" ");
            stringBuffer.append(this.targetRule);
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(" ");
        stringBuffer2.append(this.targetRule);
        stringBuffer2.append(this.args);
        return stringBuffer2.toString();
    }

    public RuleRefElement(Grammar grammar, Token token, int i) {
        super(grammar, token, i);
        this.args = null;
        this.idAssign = null;
        String text = token.getText();
        this.targetRule = text;
        if (token.type == 24) {
            this.targetRule = CodeGenerator.encodeLexerRuleName(text);
        }
    }
}
