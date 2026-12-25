package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class AlternativeElement extends GrammarElement {
    protected int autoGenType;
    protected String enclosingRuleName;
    AlternativeElement next;

    public AlternativeElement(Grammar grammar) {
        super(grammar);
        this.autoGenType = 1;
    }

    public String getLabel() {
        return null;
    }

    public void setLabel(String str) {
    }

    public int getAutoGenType() {
        return this.autoGenType;
    }

    public void setAutoGenType(int i) {
        this.autoGenType = i;
    }

    public AlternativeElement(Grammar grammar, Token token) {
        super(grammar, token);
        this.autoGenType = 1;
    }

    public AlternativeElement(Grammar grammar, Token token, int i) {
        super(grammar, token);
        this.autoGenType = i;
    }
}
