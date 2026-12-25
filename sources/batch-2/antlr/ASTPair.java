package antlr;

import antlr.collections.AST;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ASTPair {
    public AST child;
    public AST root;

    public final void advanceChildToEnd() {
        if (this.child != null) {
            while (this.child.getNextSibling() != null) {
                this.child = this.child.getNextSibling();
            }
        }
    }

    public ASTPair copy() {
        ASTPair aSTPair = new ASTPair();
        aSTPair.root = this.root;
        aSTPair.child = this.child;
        return aSTPair;
    }

    public String toString() {
        AST ast = this.root;
        String text = ast == null ? "null" : ast.getText();
        AST ast2 = this.child;
        String text2 = ast2 != null ? ast2.getText() : "null";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(text);
        stringBuffer.append(",");
        stringBuffer.append(text2);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
