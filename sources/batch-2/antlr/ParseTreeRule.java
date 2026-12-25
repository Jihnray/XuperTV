package antlr;

import antlr.collections.AST;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ParseTreeRule extends ParseTree {
    public static final int INVALID_ALT = -1;
    protected int altNumber;
    protected String ruleName;

    public ParseTreeRule(String str) {
        this(str, -1);
    }

    public ParseTreeRule(String str, int i) {
        this.ruleName = str;
        this.altNumber = i;
    }

    @Override // antlr.ParseTree
    protected int getLeftmostDerivation(StringBuffer stringBuffer, int i) {
        if (i <= 0) {
            stringBuffer.append(' ');
            stringBuffer.append(toString());
            return 0;
        }
        int leftmostDerivation = 1;
        for (AST firstChild = getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (leftmostDerivation >= i || (firstChild instanceof ParseTreeToken)) {
                stringBuffer.append(' ');
                stringBuffer.append(firstChild.toString());
            } else {
                leftmostDerivation += ((ParseTree) firstChild).getLeftmostDerivation(stringBuffer, i - leftmostDerivation);
            }
        }
        return leftmostDerivation;
    }

    public String getRuleName() {
        return this.ruleName;
    }

    @Override // antlr.BaseAST, antlr.collections.AST
    public String toString() {
        if (this.altNumber == -1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append('<');
            stringBuffer.append(this.ruleName);
            stringBuffer.append('>');
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append('<');
        stringBuffer2.append(this.ruleName);
        stringBuffer2.append("[");
        stringBuffer2.append(this.altNumber);
        stringBuffer2.append("]>");
        return stringBuffer2.toString();
    }
}
