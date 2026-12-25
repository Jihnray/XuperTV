package antlr;

import java.io.PrintStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LLkParser extends Parser {
    int k;

    public LLkParser(int i) {
        this.k = i;
    }

    @Override // antlr.Parser
    public int LA(int i) {
        return this.inputState.input.LA(i);
    }

    @Override // antlr.Parser
    public Token LT(int i) {
        return this.inputState.input.LT(i);
    }

    @Override // antlr.Parser
    public void consume() {
        this.inputState.input.consume();
    }

    @Override // antlr.Parser
    public void traceIn(String str) {
        this.traceDepth++;
        trace("> ", str);
    }

    @Override // antlr.Parser
    public void traceOut(String str) {
        trace("< ", str);
        this.traceDepth--;
    }

    public LLkParser(ParserSharedInputState parserSharedInputState, int i) {
        super(parserSharedInputState);
        this.k = i;
    }

    private void trace(String str, String str2) {
        String str3;
        traceIndent();
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        if (this.inputState.guessing > 0) {
            str3 = "; [guessing]";
        } else {
            str3 = "; ";
        }
        stringBuffer.append(str3);
        printStream.print(stringBuffer.toString());
        for (int i = 1; i <= this.k; i++) {
            if (i != 1) {
                System.out.print(", ");
            }
            if (LT(i) != null) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("LA(");
                stringBuffer2.append(i);
                stringBuffer2.append(")==");
                stringBuffer2.append(LT(i).getText());
                printStream2.print(stringBuffer2.toString());
            } else {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("LA(");
                stringBuffer3.append(i);
                stringBuffer3.append(")==null");
                printStream3.print(stringBuffer3.toString());
            }
        }
        System.out.println("");
    }

    public LLkParser(TokenBuffer tokenBuffer, int i) {
        this.k = i;
        setTokenBuffer(tokenBuffer);
    }

    public LLkParser(TokenStream tokenStream, int i) {
        this.k = i;
        setTokenBuffer(new TokenBuffer(tokenStream));
    }
}
