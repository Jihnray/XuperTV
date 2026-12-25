package antlr;

import antlr.collections.impl.BitSet;
import java.io.PrintStream;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class CharScanner implements TokenStream {
    public static final char EOF_CHAR = 65535;
    static final char NO_CHAR = 0;
    protected Token _returnToken;
    protected boolean caseSensitive;
    protected boolean caseSensitiveLiterals;
    protected boolean commitToPath;
    protected ANTLRHashString hashString;
    protected LexerSharedInputState inputState;
    protected Hashtable literals;
    protected boolean saveConsumedInput;
    protected int tabsize;
    protected ANTLRStringBuffer text;
    protected Class tokenObjectClass;
    protected int traceDepth;

    public CharScanner() {
        this.saveConsumedInput = true;
        this.caseSensitive = true;
        this.caseSensitiveLiterals = true;
        this.tabsize = 8;
        this._returnToken = null;
        this.commitToPath = false;
        this.traceDepth = 0;
        this.text = new ANTLRStringBuffer();
        this.hashString = new ANTLRHashString(this);
        setTokenObjectClass("antlr.CommonToken");
    }

    public void append(char c9) {
        if (this.saveConsumedInput) {
            this.text.append(c9);
        }
    }

    public void consumeUntil(int i) {
        while (LA(1) != 65535 && LA(1) != i) {
            consume();
        }
    }

    public void match(char c9) throws MismatchedCharException {
        if (LA(1) != c9) {
            throw new MismatchedCharException(LA(1), c9, false, this);
        }
        consume();
    }

    public void matchNot(char c9) throws MismatchedCharException {
        if (LA(1) == c9) {
            throw new MismatchedCharException(LA(1), c9, true, this);
        }
        consume();
    }

    public void matchRange(char c9, char c10) throws MismatchedCharException {
        if (LA(1) < c9 || LA(1) > c10) {
            throw new MismatchedCharException(LA(1), c9, c10, false, this);
        }
        consume();
    }

    public void panic() {
        System.err.println("CharScanner: panic");
        System.exit(1);
    }

    public void reportError(RecognitionException recognitionException) {
        System.err.println(recognitionException);
    }

    public int testLiteralsTable(int i) {
        this.hashString.setBuffer(this.text.getBuffer(), this.text.length());
        Integer num = (Integer) this.literals.get(this.hashString);
        return num != null ? num.intValue() : i;
    }

    public void traceIndent() {
        for (int i = 0; i < this.traceDepth; i++) {
            System.out.print(" ");
        }
    }

    public void uponEOF() {
    }

    public char LA(int i) {
        return this.caseSensitive ? this.inputState.input.LA(i) : toLower(this.inputState.input.LA(i));
    }

    public void commit() {
        this.inputState.input.commit();
    }

    public void consume() {
        if (this.inputState.guessing == 0) {
            char cLA = LA(1);
            if (this.caseSensitive) {
                append(cLA);
            } else {
                append(this.inputState.input.LA(1));
            }
            if (cLA == '\t') {
                tab();
            } else {
                this.inputState.column++;
            }
        }
        this.inputState.input.consume();
    }

    public boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    public final boolean getCaseSensitiveLiterals() {
        return this.caseSensitiveLiterals;
    }

    public int getColumn() {
        return this.inputState.column;
    }

    public boolean getCommitToPath() {
        return this.commitToPath;
    }

    public String getFilename() {
        return this.inputState.filename;
    }

    public InputBuffer getInputBuffer() {
        return this.inputState.input;
    }

    public LexerSharedInputState getInputState() {
        return this.inputState;
    }

    public int getLine() {
        return this.inputState.line;
    }

    public int getTabSize() {
        return this.tabsize;
    }

    public String getText() {
        return this.text.toString();
    }

    public Token getTokenObject() {
        return this._returnToken;
    }

    protected Token makeToken(int i) {
        try {
            Token token = (Token) this.tokenObjectClass.newInstance();
            token.setType(i);
            token.setColumn(this.inputState.tokenStartColumn);
            token.setLine(this.inputState.tokenStartLine);
            return token;
        } catch (IllegalAccessException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Token class is not accessible");
            stringBuffer.append(this.tokenObjectClass);
            panic(stringBuffer.toString());
            return Token.badToken;
        } catch (InstantiationException unused2) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("can't instantiate token: ");
            stringBuffer2.append(this.tokenObjectClass);
            panic(stringBuffer2.toString());
            return Token.badToken;
        }
    }

    public int mark() {
        return this.inputState.input.mark();
    }

    public void newline() {
        LexerSharedInputState lexerSharedInputState = this.inputState;
        lexerSharedInputState.line++;
        lexerSharedInputState.column = 1;
    }

    public void reportError(String str) {
        if (getFilename() == null) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("error: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
            return;
        }
        PrintStream printStream2 = System.err;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(getFilename());
        stringBuffer2.append(": error: ");
        stringBuffer2.append(str);
        printStream2.println(stringBuffer2.toString());
    }

    public void resetText() {
        this.text.setLength(0);
        LexerSharedInputState lexerSharedInputState = this.inputState;
        lexerSharedInputState.tokenStartColumn = lexerSharedInputState.column;
        lexerSharedInputState.tokenStartLine = lexerSharedInputState.line;
    }

    public void rewind(int i) {
        this.inputState.input.rewind(i);
    }

    public void setCaseSensitive(boolean z) {
        this.caseSensitive = z;
    }

    public void setColumn(int i) {
        this.inputState.column = i;
    }

    public void setCommitToPath(boolean z) {
        this.commitToPath = z;
    }

    public void setFilename(String str) {
        this.inputState.filename = str;
    }

    public void setInputState(LexerSharedInputState lexerSharedInputState) {
        this.inputState = lexerSharedInputState;
    }

    public void setLine(int i) {
        this.inputState.line = i;
    }

    public void setTabSize(int i) {
        this.tabsize = i;
    }

    public void traceIn(String str) {
        this.traceDepth++;
        traceIndent();
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("> lexer ");
        stringBuffer.append(str);
        stringBuffer.append("; c==");
        stringBuffer.append(LA(1));
        printStream.println(stringBuffer.toString());
    }

    public void append(String str) {
        if (this.saveConsumedInput) {
            this.text.append(str);
        }
    }

    public void consumeUntil(BitSet bitSet) {
        while (LA(1) != 65535 && !bitSet.member(LA(1))) {
            consume();
        }
    }

    public void panic(String str) {
        PrintStream printStream = System.err;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CharScanner; panic: ");
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
        System.exit(1);
    }

    public void reportWarning(String str) {
        if (getFilename() == null) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("warning: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
            return;
        }
        PrintStream printStream2 = System.err;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(getFilename());
        stringBuffer2.append(": warning: ");
        stringBuffer2.append(str);
        printStream2.println(stringBuffer2.toString());
    }

    public void setText(String str) {
        resetText();
        this.text.append(str);
    }

    public void setTokenObjectClass(String str) {
        try {
            this.tokenObjectClass = Class.forName(str);
        } catch (ClassNotFoundException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("ClassNotFoundException: ");
            stringBuffer.append(str);
            panic(stringBuffer.toString());
        }
    }

    public void tab() {
        int column = getColumn() - 1;
        int i = this.tabsize;
        setColumn((((column / i) + 1) * i) + 1);
    }

    public char toLower(char c9) {
        return Character.toLowerCase(c9);
    }

    public void traceOut(String str) {
        traceIndent();
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("< lexer ");
        stringBuffer.append(str);
        stringBuffer.append("; c==");
        stringBuffer.append(LA(1));
        printStream.println(stringBuffer.toString());
        this.traceDepth--;
    }

    public void match(BitSet bitSet) throws MismatchedCharException {
        if (bitSet.member(LA(1))) {
            consume();
            return;
        }
        throw new MismatchedCharException(LA(1), bitSet, false, this);
    }

    public int testLiteralsTable(String str, int i) {
        Integer num = (Integer) this.literals.get(new ANTLRHashString(str, this));
        return num != null ? num.intValue() : i;
    }

    public void match(String str) throws MismatchedCharException {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (LA(1) == str.charAt(i)) {
                consume();
            } else {
                throw new MismatchedCharException(LA(1), str.charAt(i), false, this);
            }
        }
    }

    public CharScanner(InputBuffer inputBuffer) {
        this();
        this.inputState = new LexerSharedInputState(inputBuffer);
    }

    public CharScanner(LexerSharedInputState lexerSharedInputState) {
        this();
        this.inputState = lexerSharedInputState;
    }
}
