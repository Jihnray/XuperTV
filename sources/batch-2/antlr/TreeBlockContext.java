package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class TreeBlockContext extends BlockContext {
    protected boolean nextElementIsRoot = true;

    @Override // antlr.BlockContext
    public void addAlternativeElement(AlternativeElement alternativeElement) {
        TreeElement treeElement = (TreeElement) this.block;
        if (!this.nextElementIsRoot) {
            super.addAlternativeElement(alternativeElement);
        } else {
            treeElement.root = (GrammarAtom) alternativeElement;
            this.nextElementIsRoot = false;
        }
    }

    TreeBlockContext() {
    }
}
