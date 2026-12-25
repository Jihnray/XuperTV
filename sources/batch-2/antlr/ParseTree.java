package antlr;

import antlr.collections.AST;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ParseTree extends BaseAST {
    protected abstract int getLeftmostDerivation(StringBuffer stringBuffer, int i);

    public String getLeftmostDerivation(int i) {
        StringBuffer stringBuffer = new StringBuffer(2000);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("    ");
        stringBuffer2.append(toString());
        stringBuffer.append(stringBuffer2.toString());
        stringBuffer.append("\n");
        for (int i2 = 1; i2 < i; i2++) {
            stringBuffer.append(" =>");
            stringBuffer.append(getLeftmostDerivationStep(i2));
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    @Override // antlr.BaseAST, antlr.collections.AST
    public void initialize(int i, String str) {
    }

    public String getLeftmostDerivationStep(int i) {
        if (i <= 0) {
            return toString();
        }
        StringBuffer stringBuffer = new StringBuffer(2000);
        getLeftmostDerivation(stringBuffer, i);
        return stringBuffer.toString();
    }

    @Override // antlr.BaseAST, antlr.collections.AST
    public void initialize(Token token) {
    }

    @Override // antlr.BaseAST, antlr.collections.AST
    public void initialize(AST ast) {
    }
}
