package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Alternative {
    protected Lookahead[] cache;
    private boolean doAutoGen;
    protected ExceptionSpec exceptionSpec;
    AlternativeElement head;
    protected int lookaheadDepth;
    protected String semPred;
    protected SynPredBlock synPred;
    AlternativeElement tail;
    protected Token treeSpecifier = null;

    public Alternative() {
    }

    public void addElement(AlternativeElement alternativeElement) {
        if (this.head == null) {
            this.tail = alternativeElement;
            this.head = alternativeElement;
        } else {
            this.tail.next = alternativeElement;
            this.tail = alternativeElement;
        }
    }

    public boolean atStart() {
        return this.head == null;
    }

    public boolean getAutoGen() {
        return this.doAutoGen && this.treeSpecifier == null;
    }

    public Token getTreeSpecifier() {
        return this.treeSpecifier;
    }

    public void setAutoGen(boolean z) {
        this.doAutoGen = z;
    }

    public Alternative(AlternativeElement alternativeElement) {
        addElement(alternativeElement);
    }
}
