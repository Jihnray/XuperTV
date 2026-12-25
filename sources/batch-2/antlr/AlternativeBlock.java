package antlr;

import antlr.collections.impl.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class AlternativeBlock extends AlternativeElement {
    protected static int nblks;
    protected int ID;
    protected Vector alternatives;
    protected int alti;
    protected int altj;
    protected int analysisAlt;
    protected boolean doAutoGen;
    protected boolean generateAmbigWarnings;
    boolean greedy;
    boolean greedySet;
    protected boolean hasASynPred;
    protected boolean hasAnAction;
    protected String initAction;
    protected String label;
    boolean not;
    protected boolean warnWhenFollowAmbig;

    public AlternativeBlock(Grammar grammar) {
        super(grammar);
        this.initAction = null;
        this.hasAnAction = false;
        this.hasASynPred = false;
        this.ID = 0;
        this.not = false;
        this.greedy = true;
        this.greedySet = false;
        this.doAutoGen = true;
        this.warnWhenFollowAmbig = true;
        this.generateAmbigWarnings = true;
        this.alternatives = new Vector(5);
        this.not = false;
        int i = nblks + 1;
        nblks = i;
        this.ID = i;
    }

    public void prepareForAnalysis() {
        for (int i = 0; i < this.alternatives.size(); i++) {
            Alternative alternative = (Alternative) this.alternatives.elementAt(i);
            alternative.cache = new Lookahead[this.grammar.maxk + 1];
            alternative.lookaheadDepth = -1;
        }
    }

    public void removeTrackingOfRuleRefs(Grammar grammar) {
        for (int i = 0; i < this.alternatives.size(); i++) {
            for (AlternativeElement alternativeElement = getAlternativeAt(i).head; alternativeElement != null; alternativeElement = alternativeElement.next) {
                if (alternativeElement instanceof RuleRefElement) {
                    RuleRefElement ruleRefElement = (RuleRefElement) alternativeElement;
                    RuleSymbol ruleSymbol = (RuleSymbol) grammar.getSymbol(ruleRefElement.targetRule);
                    if (ruleSymbol == null) {
                        Tool tool = this.grammar.antlrTool;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("rule ");
                        stringBuffer.append(ruleRefElement.targetRule);
                        stringBuffer.append(" referenced in (...)=>, but not defined");
                        tool.error(stringBuffer.toString());
                    } else {
                        ruleSymbol.references.removeElement(ruleRefElement);
                    }
                } else if (alternativeElement instanceof AlternativeBlock) {
                    ((AlternativeBlock) alternativeElement).removeTrackingOfRuleRefs(grammar);
                }
            }
        }
    }

    public void addAlternative(Alternative alternative) {
        this.alternatives.appendElement(alternative);
    }

    @Override // antlr.GrammarElement
    public void generate() {
        this.grammar.generator.gen(this);
    }

    public Alternative getAlternativeAt(int i) {
        return (Alternative) this.alternatives.elementAt(i);
    }

    public Vector getAlternatives() {
        return this.alternatives;
    }

    public boolean getAutoGen() {
        return this.doAutoGen;
    }

    public String getInitAction() {
        return this.initAction;
    }

    @Override // antlr.AlternativeElement
    public String getLabel() {
        return this.label;
    }

    @Override // antlr.GrammarElement
    public Lookahead look(int i) {
        return this.grammar.theLLkAnalyzer.look(i, this);
    }

    public void setAlternatives(Vector vector) {
        this.alternatives = vector;
    }

    public void setAutoGen(boolean z) {
        this.doAutoGen = z;
    }

    public void setInitAction(String str) {
        this.initAction = str;
    }

    @Override // antlr.AlternativeElement
    public void setLabel(String str) {
        this.label = str;
    }

    @Override // antlr.GrammarElement
    public String toString() {
        String string = " (";
        if (this.initAction != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(" (");
            stringBuffer.append(this.initAction);
            string = stringBuffer.toString();
        }
        for (int i = 0; i < this.alternatives.size(); i++) {
            Alternative alternativeAt = getAlternativeAt(i);
            Lookahead[] lookaheadArr = alternativeAt.cache;
            int i2 = alternativeAt.lookaheadDepth;
            if (i2 != -1) {
                if (i2 == Integer.MAX_VALUE) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(string);
                    stringBuffer2.append("{?}:");
                    string = stringBuffer2.toString();
                } else {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append(string);
                    stringBuffer3.append(" {");
                    String string2 = stringBuffer3.toString();
                    for (int i3 = 1; i3 <= i2; i3++) {
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append(string2);
                        stringBuffer4.append(lookaheadArr[i3].toString(",", this.grammar.tokenManager.getVocabulary()));
                        string2 = stringBuffer4.toString();
                        if (i3 < i2 && lookaheadArr[i3 + 1] != null) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append(string2);
                            stringBuffer5.append(";");
                            string2 = stringBuffer5.toString();
                        }
                    }
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(string2);
                    stringBuffer6.append("}:");
                    string = stringBuffer6.toString();
                }
            }
            String str = alternativeAt.semPred;
            if (str != null) {
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append(string);
                stringBuffer7.append(str);
                string = stringBuffer7.toString();
            }
            for (AlternativeElement alternativeElement = alternativeAt.head; alternativeElement != null; alternativeElement = alternativeElement.next) {
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append(string);
                stringBuffer8.append(alternativeElement);
                string = stringBuffer8.toString();
            }
            if (i < this.alternatives.size() - 1) {
                StringBuffer stringBuffer9 = new StringBuffer();
                stringBuffer9.append(string);
                stringBuffer9.append(" |");
                string = stringBuffer9.toString();
            }
        }
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(string);
        stringBuffer10.append(" )");
        return stringBuffer10.toString();
    }

    public void setOption(Token token, Token token2) {
        if (token.getText().equals("warnWhenFollowAmbig")) {
            if (token2.getText().equals("true")) {
                this.warnWhenFollowAmbig = true;
                return;
            } else if (token2.getText().equals("false")) {
                this.warnWhenFollowAmbig = false;
                return;
            } else {
                Grammar grammar = this.grammar;
                grammar.antlrTool.error("Value for warnWhenFollowAmbig must be true or false", grammar.getFilename(), token.getLine(), token.getColumn());
                return;
            }
        }
        if (token.getText().equals("generateAmbigWarnings")) {
            if (token2.getText().equals("true")) {
                this.generateAmbigWarnings = true;
                return;
            } else if (token2.getText().equals("false")) {
                this.generateAmbigWarnings = false;
                return;
            } else {
                Grammar grammar2 = this.grammar;
                grammar2.antlrTool.error("Value for generateAmbigWarnings must be true or false", grammar2.getFilename(), token.getLine(), token.getColumn());
                return;
            }
        }
        if (token.getText().equals("greedy")) {
            if (token2.getText().equals("true")) {
                this.greedy = true;
                this.greedySet = true;
                return;
            } else if (token2.getText().equals("false")) {
                this.greedy = false;
                this.greedySet = true;
                return;
            } else {
                Grammar grammar3 = this.grammar;
                grammar3.antlrTool.error("Value for greedy must be true or false", grammar3.getFilename(), token.getLine(), token.getColumn());
                return;
            }
        }
        Tool tool = this.grammar.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid subrule option: ");
        stringBuffer.append(token.getText());
        tool.error(stringBuffer.toString(), this.grammar.getFilename(), token.getLine(), token.getColumn());
    }

    public AlternativeBlock(Grammar grammar, Token token, boolean z) {
        super(grammar, token);
        this.initAction = null;
        this.hasAnAction = false;
        this.hasASynPred = false;
        this.ID = 0;
        this.not = false;
        this.greedy = true;
        this.greedySet = false;
        this.doAutoGen = true;
        this.warnWhenFollowAmbig = true;
        this.generateAmbigWarnings = true;
        this.alternatives = new Vector(5);
        this.not = z;
        int i = nblks + 1;
        nblks = i;
        this.ID = i;
    }
}
