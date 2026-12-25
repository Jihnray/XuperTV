package antlr;

import antlr.collections.AST;
import antlr.collections.impl.BitSet;
import java.io.PrintStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TreeParser {
    public static ASTNULLType ASTNULL = new ASTNULLType();
    protected AST _retTree;
    protected AST returnAST;
    protected String[] tokenNames;
    protected ASTFactory astFactory = new ASTFactory();
    protected int traceDepth = 0;
    protected TreeParserSharedInputState inputState = new TreeParserSharedInputState();

    protected void match(AST ast, int i) throws MismatchedTokenException {
        if (ast == null || ast == ASTNULL || ast.getType() != i) {
            throw new MismatchedTokenException(getTokenNames(), ast, i, false);
        }
    }

    public void reportError(RecognitionException recognitionException) {
        System.err.println(recognitionException.toString());
    }

    public void traceIndent() {
        for (int i = 0; i < this.traceDepth; i++) {
            System.out.print(" ");
        }
    }

    public static void panic() {
        System.err.println("TreeWalker: panic");
        System.exit(1);
    }

    public AST getAST() {
        return this.returnAST;
    }

    public ASTFactory getASTFactory() {
        return this.astFactory;
    }

    public String getTokenName(int i) {
        return this.tokenNames[i];
    }

    public String[] getTokenNames() {
        return this.tokenNames;
    }

    protected void matchNot(AST ast, int i) throws MismatchedTokenException {
        if (ast == null || ast == ASTNULL || ast.getType() == i) {
            throw new MismatchedTokenException(getTokenNames(), ast, i, true);
        }
    }

    public void reportError(String str) {
        PrintStream printStream = System.err;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
    }

    public void reportWarning(String str) {
        PrintStream printStream = System.err;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("warning: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
    }

    public void setASTFactory(ASTFactory aSTFactory) {
        this.astFactory = aSTFactory;
    }

    public void setASTNodeClass(String str) {
        this.astFactory.setASTNodeType(str);
    }

    public void traceIn(String str, AST ast) {
        this.traceDepth++;
        traceIndent();
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("> ");
        stringBuffer.append(str);
        stringBuffer.append("(");
        stringBuffer.append(ast != null ? ast.toString() : "null");
        stringBuffer.append(")");
        stringBuffer.append(this.inputState.guessing > 0 ? " [guessing]" : "");
        printStream.println(stringBuffer.toString());
    }

    public void match(AST ast, BitSet bitSet) throws MismatchedTokenException {
        if (ast == null || ast == ASTNULL || !bitSet.member(ast.getType())) {
            throw new MismatchedTokenException(getTokenNames(), ast, bitSet, false);
        }
    }

    public void setASTNodeType(String str) {
        setASTNodeClass(str);
    }

    public void traceOut(String str, AST ast) {
        String string;
        String str2;
        traceIndent();
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("< ");
        stringBuffer.append(str);
        stringBuffer.append("(");
        if (ast != null) {
            string = ast.toString();
        } else {
            string = "null";
        }
        stringBuffer.append(string);
        stringBuffer.append(")");
        if (this.inputState.guessing > 0) {
            str2 = " [guessing]";
        } else {
            str2 = "";
        }
        stringBuffer.append(str2);
        printStream.println(stringBuffer.toString());
        this.traceDepth--;
    }
}
