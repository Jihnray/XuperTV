package antlr;

import antlr.collections.impl.BitSet;
import antlr.collections.impl.Vector;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class CodeGenerator {
    protected static final int BITSET_OPTIMIZE_INIT_THRESHOLD = 8;
    protected static final int DEFAULT_BITSET_TEST_THRESHOLD = 4;
    protected static final int DEFAULT_MAKE_SWITCH_THRESHOLD = 2;
    private static boolean OLD_ACTION_TRANSLATOR = true;
    public static String TokenTypesFileExt = ".txt";
    public static String TokenTypesFileSuffix = "TokenTypes";
    protected LLkGrammarAnalyzer analyzer;
    protected Tool antlrTool;
    protected DefineGrammarSymbols behavior;
    protected Vector bitsetsUsed;
    protected CharFormatter charFormatter;
    protected transient PrintWriter currentOutput;
    protected int tabs = 0;
    protected Grammar grammar = null;
    protected boolean DEBUG_CODE_GENERATOR = false;
    protected int makeSwitchThreshold = 2;
    protected int bitsetTestThreshold = 4;

    public static boolean elementsAreRange(int[] iArr) {
        if (iArr.length == 0) {
            return false;
        }
        int i = iArr[0];
        int i2 = iArr[iArr.length - 1];
        if (iArr.length <= 2 || (i2 - i) + 1 > iArr.length) {
            return false;
        }
        int i3 = i + 1;
        for (int i4 = 1; i4 < iArr.length - 1; i4++) {
            if (i3 != iArr[i4]) {
                return false;
            }
            i3++;
        }
        return true;
    }

    private void reset() {
        this.tabs = 0;
        this.bitsetsUsed = new Vector();
        this.currentOutput = null;
        this.grammar = null;
        this.DEBUG_CODE_GENERATOR = false;
        this.makeSwitchThreshold = 2;
        this.bitsetTestThreshold = 4;
    }

    protected String extractIdOfAction(Token token) {
        return extractIdOfAction(token.getText(), token.getLine(), token.getColumn());
    }

    protected String extractTypeOfAction(Token token) {
        return extractTypeOfAction(token.getText(), token.getLine(), token.getColumn());
    }

    public abstract void gen();

    public abstract void gen(ActionElement actionElement);

    public abstract void gen(AlternativeBlock alternativeBlock);

    public abstract void gen(BlockEndElement blockEndElement);

    public abstract void gen(CharLiteralElement charLiteralElement);

    public abstract void gen(CharRangeElement charRangeElement);

    public abstract void gen(LexerGrammar lexerGrammar);

    public abstract void gen(OneOrMoreBlock oneOrMoreBlock);

    public abstract void gen(ParserGrammar parserGrammar);

    public abstract void gen(RuleRefElement ruleRefElement);

    public abstract void gen(StringLiteralElement stringLiteralElement);

    public abstract void gen(TokenRangeElement tokenRangeElement);

    public abstract void gen(TokenRefElement tokenRefElement);

    public abstract void gen(TreeElement treeElement);

    public abstract void gen(TreeWalkerGrammar treeWalkerGrammar);

    public abstract void gen(WildcardElement wildcardElement);

    public abstract void gen(ZeroOrMoreBlock zeroOrMoreBlock);

    public abstract String getASTCreateString(GrammarAtom grammarAtom, String str);

    public abstract String getASTCreateString(Vector vector);

    public abstract String mapTreeId(String str, ActionTransInfo actionTransInfo);

    protected int markBitsetForGen(BitSet bitSet) {
        for (int i = 0; i < this.bitsetsUsed.size(); i++) {
            if (bitSet.equals((BitSet) this.bitsetsUsed.elementAt(i))) {
                return i;
            }
        }
        this.bitsetsUsed.appendElement(bitSet.clone());
        return this.bitsetsUsed.size() - 1;
    }

    protected void printTabs() {
        for (int i = 1; i <= this.tabs; i++) {
            this.currentOutput.print("\t");
        }
    }

    protected abstract String processActionForSpecialSymbols(String str, int i, RuleBlock ruleBlock, ActionTransInfo actionTransInfo);

    public String processStringForASTConstructor(String str) {
        return str;
    }

    public static String decodeLexerRuleName(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(1, str.length());
    }

    public static String encodeLexerRuleName(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("m");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    protected void _print(String str) {
        if (str != null) {
            this.currentOutput.print(str);
        }
    }

    protected void _printAction(String str) {
        boolean z;
        if (str == null) {
            return;
        }
        int i = 0;
        while (i < str.length() && Character.isSpaceChar(str.charAt(i))) {
            i++;
        }
        int length = str.length() - 1;
        while (length > i && Character.isSpaceChar(str.charAt(length))) {
            length--;
        }
        while (i <= length) {
            char cCharAt = str.charAt(i);
            i++;
            if (cCharAt == '\n') {
                z = true;
            } else if (cCharAt != '\r') {
                this.currentOutput.print(cCharAt);
                z = false;
            } else {
                if (i <= length && str.charAt(i) == '\n') {
                    i++;
                }
                z = true;
            }
            if (z) {
                this.currentOutput.println();
                printTabs();
                while (i <= length && Character.isSpaceChar(str.charAt(i))) {
                    i++;
                }
            }
        }
        this.currentOutput.println();
    }

    protected void _println(String str) {
        if (str != null) {
            this.currentOutput.println(str);
        }
    }

    protected String extractIdOfAction(String str, int i, int i2) {
        String strRemoveAssignmentFromDeclaration = removeAssignmentFromDeclaration(str);
        for (int length = strRemoveAssignmentFromDeclaration.length() - 2; length >= 0; length--) {
            if (!Character.isLetterOrDigit(strRemoveAssignmentFromDeclaration.charAt(length)) && strRemoveAssignmentFromDeclaration.charAt(length) != '_') {
                return strRemoveAssignmentFromDeclaration.substring(length + 1);
            }
        }
        this.antlrTool.warning("Ill-formed action", this.grammar.getFilename(), i, i2);
        return "";
    }

    protected String extractTypeOfAction(String str, int i, int i2) {
        String strRemoveAssignmentFromDeclaration = removeAssignmentFromDeclaration(str);
        for (int length = strRemoveAssignmentFromDeclaration.length() - 2; length >= 0; length--) {
            if (!Character.isLetterOrDigit(strRemoveAssignmentFromDeclaration.charAt(length)) && strRemoveAssignmentFromDeclaration.charAt(length) != '_') {
                return strRemoveAssignmentFromDeclaration.substring(0, length + 1);
            }
        }
        this.antlrTool.warning("Ill-formed action", this.grammar.getFilename(), i, i2);
        return "";
    }

    protected void genTokenInterchange(TokenManager tokenManager) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tokenManager.getName());
        stringBuffer.append(TokenTypesFileSuffix);
        stringBuffer.append(TokenTypesFileExt);
        String string = stringBuffer.toString();
        this.currentOutput = this.antlrTool.openOutputFile(string);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("// $ANTLR ");
        stringBuffer2.append(Tool.version);
        stringBuffer2.append(": ");
        Tool tool = this.antlrTool;
        stringBuffer2.append(tool.fileMinusPath(tool.grammarFile));
        stringBuffer2.append(" -> ");
        stringBuffer2.append(string);
        stringBuffer2.append("$");
        println(stringBuffer2.toString());
        this.tabs = 0;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(tokenManager.getName());
        stringBuffer3.append("    // output token vocab name");
        println(stringBuffer3.toString());
        Vector vocabulary = tokenManager.getVocabulary();
        for (int i = 4; i < vocabulary.size(); i++) {
            String str = (String) vocabulary.elementAt(i);
            if (this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("gen persistence file entry for: ");
                stringBuffer4.append(str);
                printStream.println(stringBuffer4.toString());
            }
            if (str != null && !str.startsWith("<")) {
                if (str.startsWith("\"")) {
                    StringLiteralSymbol stringLiteralSymbol = (StringLiteralSymbol) tokenManager.getTokenSymbol(str);
                    if (stringLiteralSymbol != null && stringLiteralSymbol.label != null) {
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append(stringLiteralSymbol.label);
                        stringBuffer5.append("=");
                        print(stringBuffer5.toString());
                    }
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(str);
                    stringBuffer6.append("=");
                    stringBuffer6.append(i);
                    println(stringBuffer6.toString());
                } else {
                    print(str);
                    TokenSymbol tokenSymbol = tokenManager.getTokenSymbol(str);
                    if (tokenSymbol == null) {
                        Tool tool2 = this.antlrTool;
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("undefined token symbol: ");
                        stringBuffer7.append(str);
                        tool2.warning(stringBuffer7.toString());
                    } else if (tokenSymbol.getParaphrase() != null) {
                        StringBuffer stringBuffer8 = new StringBuffer();
                        stringBuffer8.append("(");
                        stringBuffer8.append(tokenSymbol.getParaphrase());
                        stringBuffer8.append(")");
                        print(stringBuffer8.toString());
                    }
                    StringBuffer stringBuffer9 = new StringBuffer();
                    stringBuffer9.append("=");
                    stringBuffer9.append(i);
                    println(stringBuffer9.toString());
                }
            }
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }

    protected String getBitsetName(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("_tokenSet_");
        stringBuffer.append(i);
        return stringBuffer.toString();
    }

    public String getFIRSTBitSet(String str, int i) {
        GrammarSymbol symbol = this.grammar.getSymbol(str);
        if (!(symbol instanceof RuleSymbol)) {
            return null;
        }
        return getBitsetName(markBitsetForGen(this.grammar.theLLkAnalyzer.look(i, ((RuleSymbol) symbol).getBlock()).fset));
    }

    public String getFOLLOWBitSet(String str, int i) {
        GrammarSymbol symbol = this.grammar.getSymbol(str);
        if (!(symbol instanceof RuleSymbol)) {
            return null;
        }
        return getBitsetName(markBitsetForGen(this.grammar.theLLkAnalyzer.FOLLOW(i, ((RuleSymbol) symbol).getBlock().endNode).fset));
    }

    protected void print(String str) {
        if (str != null) {
            printTabs();
            this.currentOutput.print(str);
        }
    }

    protected void printAction(String str) {
        if (str != null) {
            printTabs();
            _printAction(str);
        }
    }

    protected void println(String str) {
        if (str != null) {
            printTabs();
            this.currentOutput.println(str);
        }
    }

    protected String removeAssignmentFromDeclaration(String str) {
        return str.indexOf(61) >= 0 ? str.substring(0, str.indexOf(61)).trim() : str;
    }

    public void setAnalyzer(LLkGrammarAnalyzer lLkGrammarAnalyzer) {
        this.analyzer = lLkGrammarAnalyzer;
    }

    public void setBehavior(DefineGrammarSymbols defineGrammarSymbols) {
        this.behavior = defineGrammarSymbols;
    }

    public void setTool(Tool tool) {
        this.antlrTool = tool;
    }

    public static String reverseLexerRuleName(String str) {
        return str.substring(1, str.length());
    }

    protected void setGrammar(Grammar grammar) {
        reset();
        this.grammar = grammar;
        if (grammar.hasOption("codeGenMakeSwitchThreshold")) {
            try {
                this.makeSwitchThreshold = this.grammar.getIntegerOption("codeGenMakeSwitchThreshold");
            } catch (NumberFormatException unused) {
                Token option = this.grammar.getOption("codeGenMakeSwitchThreshold");
                this.antlrTool.error("option 'codeGenMakeSwitchThreshold' must be an integer", this.grammar.getClassName(), option.getLine(), option.getColumn());
            }
        }
        if (this.grammar.hasOption("codeGenBitsetTestThreshold")) {
            try {
                this.bitsetTestThreshold = this.grammar.getIntegerOption("codeGenBitsetTestThreshold");
            } catch (NumberFormatException unused2) {
                Token option2 = this.grammar.getOption("codeGenBitsetTestThreshold");
                this.antlrTool.error("option 'codeGenBitsetTestThreshold' must be an integer", this.grammar.getClassName(), option2.getLine(), option2.getColumn());
            }
        }
        if (this.grammar.hasOption("codeGenDebug")) {
            Token option3 = this.grammar.getOption("codeGenDebug");
            if (option3.getText().equals("true")) {
                this.DEBUG_CODE_GENERATOR = true;
            } else if (option3.getText().equals("false")) {
                this.DEBUG_CODE_GENERATOR = false;
            } else {
                this.antlrTool.error("option 'codeGenDebug' must be true or false", this.grammar.getClassName(), option3.getLine(), option3.getColumn());
            }
        }
    }
}
