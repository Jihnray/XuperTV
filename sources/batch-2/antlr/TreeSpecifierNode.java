package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class TreeSpecifierNode {
    private Token tok;
    private TreeSpecifierNode parent = null;
    private TreeSpecifierNode firstChild = null;
    private TreeSpecifierNode nextSibling = null;

    public TreeSpecifierNode getFirstChild() {
        return this.firstChild;
    }

    public TreeSpecifierNode getNextSibling() {
        return this.nextSibling;
    }

    public TreeSpecifierNode getParent() {
        return this.parent;
    }

    public Token getToken() {
        return this.tok;
    }

    public void setFirstChild(TreeSpecifierNode treeSpecifierNode) {
        this.firstChild = treeSpecifierNode;
        treeSpecifierNode.parent = this;
    }

    public void setNextSibling(TreeSpecifierNode treeSpecifierNode) {
        this.nextSibling = treeSpecifierNode;
        treeSpecifierNode.parent = this.parent;
    }

    TreeSpecifierNode(Token token) {
        this.tok = token;
    }
}
