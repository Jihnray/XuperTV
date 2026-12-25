package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class RuleEndElement extends BlockEndElement {
    protected Lookahead[] cache;
    protected boolean noFOLLOW;

    @Override // antlr.BlockEndElement, antlr.GrammarElement
    public String toString() {
        return "";
    }

    @Override // antlr.BlockEndElement, antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }

    public RuleEndElement(Grammar grammar) {
        super(grammar);
        this.cache = new Lookahead[grammar.maxk + 1];
    }
}
