package antlr;

import antlr.actions.cpp.ActionLexer;
import antlr.collections.impl.BitSet;
import antlr.collections.impl.Vector;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CppCodeGenerator extends CodeGenerator {
    public static final int caseSizeThreshold = 127;
    private static final String postIncludeCpp = "post_include_cpp";
    private static final String postIncludeHpp = "post_include_hpp";
    private static final String preIncludeCpp = "pre_include_cpp";
    private static final String preIncludeHpp = "pre_include_hpp";
    private Vector astTypes;
    String commonExtraArgs;
    String commonExtraParams;
    String commonLocalVars;
    String currentASTResult;
    RuleBlock currentRule;
    String exceptionThrown;
    String labeledElementASTInit;
    String labeledElementASTType;
    String labeledElementInit;
    String labeledElementType;
    String lt1Value;
    protected String outputFile;
    protected int outputLine;
    private Vector semPreds;
    String throwNoViable;
    protected static final String NONUNIQUE = new String();
    private static String namespaceStd = "ANTLR_USE_NAMESPACE(std)";
    private static String namespaceAntlr = "ANTLR_USE_NAMESPACE(antlr)";
    private static NameSpace nameSpace = null;
    boolean DEBUG_CPP_CODE_GENERATOR = false;
    protected int syntacticPredLevel = 0;
    protected boolean genAST = false;
    protected boolean saveText = false;
    protected boolean genHashLines = true;
    protected boolean noConstructors = false;
    boolean usingCustomAST = false;
    Hashtable treeVariableMap = new Hashtable();
    Hashtable declaredASTVariables = new Hashtable();
    int astVarNumber = 1;

    private void genErrorHandler(ExceptionSpec exceptionSpec) {
        for (int i = 0; i < exceptionSpec.handlers.size(); i++) {
            ExceptionHandler exceptionHandler = (ExceptionHandler) exceptionSpec.handlers.elementAt(i);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("catch (");
            stringBuffer.append(exceptionHandler.exceptionTypeAndName.getText());
            stringBuffer.append(") {");
            println(stringBuffer.toString());
            this.tabs++;
            if (this.grammar.hasSyntacticPredicate) {
                println("if (inputState->guessing==0) {");
                this.tabs++;
            }
            ActionTransInfo actionTransInfo = new ActionTransInfo();
            genLineNo(exceptionHandler.action);
            printAction(processActionForSpecialSymbols(exceptionHandler.action.getText(), exceptionHandler.action.getLine(), this.currentRule, actionTransInfo));
            genLineNo2();
            if (this.grammar.hasSyntacticPredicate) {
                this.tabs--;
                println("} else {");
                this.tabs++;
                println("throw;");
                this.tabs--;
                println("}");
            }
            this.tabs--;
            println("}");
        }
    }

    protected int countLines(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '\n') {
                i++;
            }
        }
        return i;
    }

    @Override // antlr.CodeGenerator
    public void gen() {
        try {
            Enumeration enumerationElements = this.behavior.grammars.elements();
            while (enumerationElements.hasMoreElements()) {
                Grammar grammar = (Grammar) enumerationElements.nextElement();
                if (grammar.debuggingOutput) {
                    Tool tool = this.antlrTool;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(grammar.getFilename());
                    stringBuffer.append(": C++ mode does not support -debug");
                    tool.error(stringBuffer.toString());
                }
                grammar.setGrammarAnalyzer(this.analyzer);
                grammar.setCodeGenerator(this);
                this.analyzer.setGrammar(grammar);
                setupGrammarParameters(grammar);
                grammar.generate();
                exitIfError();
            }
            Enumeration enumerationElements2 = this.behavior.tokenManagers.elements();
            while (enumerationElements2.hasMoreElements()) {
                TokenManager tokenManager = (TokenManager) enumerationElements2.nextElement();
                if (!tokenManager.isReadOnly()) {
                    genTokenTypes(tokenManager);
                    genTokenInterchange(tokenManager);
                }
                exitIfError();
            }
        } catch (IOException e) {
            this.antlrTool.reportException(e, null);
        }
    }

    protected void genASTDeclaration(AlternativeElement alternativeElement) {
        genASTDeclaration(alternativeElement, this.labeledElementASTType);
    }

    public void genBody(LexerGrammar lexerGrammar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".cpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = false;
        this.saveText = true;
        this.tabs = 0;
        genHeader(this.outputFile);
        printHeaderAction(preIncludeCpp);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#include \"");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(".hpp\"");
        println(stringBuffer2.toString());
        println("#include <antlr/CharBuffer.hpp>");
        println("#include <antlr/TokenStreamException.hpp>");
        println("#include <antlr/TokenStreamIOException.hpp>");
        println("#include <antlr/TokenStreamRecognitionException.hpp>");
        println("#include <antlr/CharStreamException.hpp>");
        println("#include <antlr/CharStreamIOException.hpp>");
        println("#include <antlr/NoViableAltForCharException.hpp>");
        if (this.grammar.debuggingOutput) {
            println("#include <antlr/DebuggingInputBuffer.hpp>");
        }
        println("");
        printHeaderAction(postIncludeCpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printAction(this.grammar.preambleAction);
        Grammar grammar = this.grammar;
        String string2 = grammar.superClass;
        if (string2 == null) {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(namespaceAntlr);
            stringBuffer3.append(superClass);
            string2 = stringBuffer3.toString();
        }
        if (this.noConstructors) {
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append("::");
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append("(");
        stringBuffer4.append(namespaceStd);
        stringBuffer4.append("istream& in)");
        println(stringBuffer4.toString());
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(": ");
            stringBuffer5.append(string2);
            stringBuffer5.append("(new ");
            stringBuffer5.append(namespaceAntlr);
            stringBuffer5.append("DebuggingInputBuffer(new ");
            stringBuffer5.append(namespaceAntlr);
            stringBuffer5.append("CharBuffer(in)),");
            stringBuffer5.append(lexerGrammar.caseSensitive);
            stringBuffer5.append(")");
            println(stringBuffer5.toString());
        } else {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(": ");
            stringBuffer6.append(string2);
            stringBuffer6.append("(new ");
            stringBuffer6.append(namespaceAntlr);
            stringBuffer6.append("CharBuffer(in),");
            stringBuffer6.append(lexerGrammar.caseSensitive);
            stringBuffer6.append(")");
            println(stringBuffer6.toString());
        }
        this.tabs--;
        println("{");
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            println("setRuleNames(_ruleNames);");
            println("setSemPredNames(_semPredNames);");
            println("setupDebugging();");
        }
        println("initLiterals();");
        this.tabs--;
        println("}");
        println("");
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append(this.grammar.getClassName());
        stringBuffer7.append("::");
        stringBuffer7.append(this.grammar.getClassName());
        stringBuffer7.append("(");
        stringBuffer7.append(namespaceAntlr);
        stringBuffer7.append("InputBuffer& ib)");
        println(stringBuffer7.toString());
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(": ");
            stringBuffer8.append(string2);
            stringBuffer8.append("(new ");
            stringBuffer8.append(namespaceAntlr);
            stringBuffer8.append("DebuggingInputBuffer(ib),");
            stringBuffer8.append(lexerGrammar.caseSensitive);
            stringBuffer8.append(")");
            println(stringBuffer8.toString());
        } else {
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(": ");
            stringBuffer9.append(string2);
            stringBuffer9.append("(ib,");
            stringBuffer9.append(lexerGrammar.caseSensitive);
            stringBuffer9.append(")");
            println(stringBuffer9.toString());
        }
        this.tabs--;
        println("{");
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            println("setRuleNames(_ruleNames);");
            println("setSemPredNames(_semPredNames);");
            println("setupDebugging();");
        }
        println("initLiterals();");
        this.tabs--;
        println("}");
        println("");
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(this.grammar.getClassName());
        stringBuffer10.append("::");
        stringBuffer10.append(this.grammar.getClassName());
        stringBuffer10.append("(const ");
        stringBuffer10.append(namespaceAntlr);
        stringBuffer10.append("LexerSharedInputState& state)");
        println(stringBuffer10.toString());
        this.tabs++;
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append(": ");
        stringBuffer11.append(string2);
        stringBuffer11.append("(state,");
        stringBuffer11.append(lexerGrammar.caseSensitive);
        stringBuffer11.append(")");
        println(stringBuffer11.toString());
        this.tabs--;
        println("{");
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            println("setRuleNames(_ruleNames);");
            println("setSemPredNames(_semPredNames);");
            println("setupDebugging();");
        }
        println("initLiterals();");
        this.tabs--;
        println("}");
        println("");
        if (this.noConstructors) {
            println("// constructor creation turned of with 'noConstructor' option");
            println("#endif");
        }
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append("void ");
        stringBuffer12.append(this.grammar.getClassName());
        stringBuffer12.append("::initLiterals()");
        println(stringBuffer12.toString());
        println("{");
        this.tabs++;
        Enumeration tokenSymbolKeys = this.grammar.tokenManager.getTokenSymbolKeys();
        while (tokenSymbolKeys.hasMoreElements()) {
            String str = (String) tokenSymbolKeys.nextElement();
            if (str.charAt(0) == '\"') {
                TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(str);
                if (tokenSymbol instanceof StringLiteralSymbol) {
                    StringLiteralSymbol stringLiteralSymbol = (StringLiteralSymbol) tokenSymbol;
                    StringBuffer stringBuffer13 = new StringBuffer();
                    stringBuffer13.append("literals[");
                    stringBuffer13.append(stringLiteralSymbol.getId());
                    stringBuffer13.append("] = ");
                    stringBuffer13.append(stringLiteralSymbol.getTokenType());
                    stringBuffer13.append(";");
                    println(stringBuffer13.toString());
                }
            }
        }
        this.tabs--;
        println("}");
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer14 = new StringBuffer();
            stringBuffer14.append("const char* ");
            stringBuffer14.append(this.grammar.getClassName());
            stringBuffer14.append("::_ruleNames[] = {");
            println(stringBuffer14.toString());
            this.tabs++;
            Enumeration enumerationElements = this.grammar.rules.elements();
            while (enumerationElements.hasMoreElements()) {
                GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
                if (grammarSymbol instanceof RuleSymbol) {
                    StringBuffer stringBuffer15 = new StringBuffer();
                    stringBuffer15.append("\"");
                    stringBuffer15.append(((RuleSymbol) grammarSymbol).getId());
                    stringBuffer15.append("\",");
                    println(stringBuffer15.toString());
                }
            }
            println("0");
            this.tabs--;
            println("};");
        }
        genNextToken();
        Enumeration enumerationElements2 = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements2.hasMoreElements()) {
            RuleSymbol ruleSymbol = (RuleSymbol) enumerationElements2.nextElement();
            if (!ruleSymbol.getId().equals("mnextToken")) {
                StringBuffer stringBuffer16 = new StringBuffer();
                stringBuffer16.append(this.grammar.getClassName());
                stringBuffer16.append("::");
                genRule(ruleSymbol, false, i, stringBuffer16.toString());
                i++;
            }
            exitIfError();
        }
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer17 = new StringBuffer();
            stringBuffer17.append(this.grammar.getClassName());
            stringBuffer17.append("::");
            genSemPredMap(stringBuffer17.toString());
        }
        Vector vector = this.bitsetsUsed;
        int size = ((LexerGrammar) this.grammar).charVocabulary.size();
        StringBuffer stringBuffer18 = new StringBuffer();
        stringBuffer18.append(this.grammar.getClassName());
        stringBuffer18.append("::");
        genBitsets(vector, size, stringBuffer18.toString());
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }

    public void genInclude(LexerGrammar lexerGrammar) {
        String strStripFrontBack;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".hpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = false;
        this.saveText = true;
        this.tabs = 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#ifndef INC_");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append("_hpp_");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("#define INC_");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append("_hpp_");
        println(stringBuffer3.toString());
        println("");
        printHeaderAction(preIncludeHpp);
        println("#include <antlr/config.hpp>");
        genHeader(this.outputFile);
        println("#include <antlr/CommonToken.hpp>");
        println("#include <antlr/InputBuffer.hpp>");
        println("#include <antlr/BitSet.hpp>");
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("#include \"");
        stringBuffer4.append(this.grammar.tokenManager.getName());
        stringBuffer4.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer4.append(".hpp\"");
        println(stringBuffer4.toString());
        Grammar grammar = this.grammar;
        String string2 = grammar.superClass;
        if (string2 != null) {
            println("\n// Include correct superclass header with a header statement for example:");
            println("// header \"post_include_hpp\" {");
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("// #include \"");
            stringBuffer5.append(string2);
            stringBuffer5.append(".hpp\"");
            println(stringBuffer5.toString());
            println("// }");
            println("// Or....");
            println("// header {");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("// #include \"");
            stringBuffer6.append(string2);
            stringBuffer6.append(".hpp\"");
            println(stringBuffer6.toString());
            println("// }\n");
        } else {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("#include <antlr/");
            stringBuffer7.append(superClass);
            stringBuffer7.append(".hpp>");
            println(stringBuffer7.toString());
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(namespaceAntlr);
            stringBuffer8.append(superClass);
            string2 = stringBuffer8.toString();
        }
        printHeaderAction(postIncludeHpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printHeaderAction("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("class CUSTOM_API ");
        stringBuffer9.append(this.grammar.getClassName());
        stringBuffer9.append(" : public ");
        stringBuffer9.append(string2);
        print(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(", public ");
        stringBuffer10.append(this.grammar.tokenManager.getName());
        stringBuffer10.append(CodeGenerator.TokenTypesFileSuffix);
        println(stringBuffer10.toString());
        Token token = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token != null && (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(", ");
            stringBuffer11.append(strStripFrontBack);
            print(stringBuffer11.toString());
        }
        println("{");
        Token token2 = this.grammar.classMemberAction;
        if (token2 != null) {
            genLineNo(token2);
            print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
            genLineNo2();
        }
        this.tabs = 0;
        println("private:");
        this.tabs = 1;
        println("void initLiterals();");
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        println("bool getCaseSensitiveLiterals() const");
        println("{");
        this.tabs++;
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append("return ");
        stringBuffer12.append(lexerGrammar.caseSensitiveLiterals);
        stringBuffer12.append(";");
        println(stringBuffer12.toString());
        this.tabs--;
        println("}");
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        if (this.noConstructors) {
            this.tabs = 0;
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
            this.tabs = 1;
        }
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append(this.grammar.getClassName());
        stringBuffer13.append("(");
        stringBuffer13.append(namespaceStd);
        stringBuffer13.append("istream& in);");
        println(stringBuffer13.toString());
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append(this.grammar.getClassName());
        stringBuffer14.append("(");
        stringBuffer14.append(namespaceAntlr);
        stringBuffer14.append("InputBuffer& ib);");
        println(stringBuffer14.toString());
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(this.grammar.getClassName());
        stringBuffer15.append("(const ");
        stringBuffer15.append(namespaceAntlr);
        stringBuffer15.append("LexerSharedInputState& state);");
        println(stringBuffer15.toString());
        if (this.noConstructors) {
            this.tabs = 0;
            println("// constructor creation turned of with 'noConstructor' option");
            println("#endif");
            this.tabs = 1;
        }
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append(namespaceAntlr);
        stringBuffer16.append("RefToken nextToken();");
        println(stringBuffer16.toString());
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            RuleSymbol ruleSymbol = (RuleSymbol) enumerationElements.nextElement();
            if (!ruleSymbol.getId().equals("mnextToken")) {
                genRuleHeader(ruleSymbol, false);
            }
            exitIfError();
        }
        this.tabs = 0;
        println("private:");
        this.tabs = 1;
        if (this.grammar.debuggingOutput) {
            println("static const char* _ruleNames[];");
        }
        if (this.grammar.debuggingOutput) {
            println("static const char* _semPredNames[];");
        }
        genBitsetsHeader(this.bitsetsUsed, ((LexerGrammar) this.grammar).charVocabulary.size());
        this.tabs = 0;
        println("};");
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        StringBuffer stringBuffer17 = new StringBuffer();
        stringBuffer17.append("#endif /*INC_");
        stringBuffer17.append(this.grammar.getClassName());
        stringBuffer17.append("_hpp_*/");
        println(stringBuffer17.toString());
        this.currentOutput.close();
        this.currentOutput = null;
    }

    public void genLineNo(int i) {
        if (i == 0) {
            i++;
        }
        if (this.genHashLines) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("#line ");
            stringBuffer.append(i);
            stringBuffer.append(" \"");
            Tool tool = this.antlrTool;
            stringBuffer.append(tool.fileMinusPath(tool.grammarFile));
            stringBuffer.append("\"");
            _println(stringBuffer.toString());
        }
    }

    protected void genMatch(BitSet bitSet) {
    }

    public void genNextToken() {
        boolean z;
        String string;
        int i = 0;
        while (true) {
            if (i >= this.grammar.rules.size()) {
                z = false;
                break;
            }
            RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.rules.elementAt(i);
            if (ruleSymbol.isDefined() && ruleSymbol.access.equals("public")) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            println("");
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("RefToken ");
            stringBuffer.append(this.grammar.getClassName());
            stringBuffer.append("::nextToken() { return ");
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("RefToken(new ");
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("CommonToken(");
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("Token::EOF_TYPE, \"\")); }");
            println(stringBuffer.toString());
            println("");
            return;
        }
        Grammar grammar = this.grammar;
        RuleBlock ruleBlockCreateNextTokenRule = MakeGrammar.createNextTokenRule(grammar, grammar.rules, "nextToken");
        RuleSymbol ruleSymbol2 = new RuleSymbol("mnextToken");
        ruleSymbol2.setDefined();
        ruleSymbol2.setBlock(ruleBlockCreateNextTokenRule);
        ruleSymbol2.access = "private";
        this.grammar.define(ruleSymbol2);
        this.grammar.theLLkAnalyzer.deterministic(ruleBlockCreateNextTokenRule);
        Grammar grammar2 = this.grammar;
        String str = ((LexerGrammar) grammar2).filterMode ? ((LexerGrammar) grammar2).filterRule : null;
        println("");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(namespaceAntlr);
        stringBuffer2.append("RefToken ");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append("::nextToken()");
        println(stringBuffer2.toString());
        println("{");
        this.tabs++;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(namespaceAntlr);
        stringBuffer3.append("RefToken theRetToken;");
        println(stringBuffer3.toString());
        println("for (;;) {");
        this.tabs++;
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(namespaceAntlr);
        stringBuffer4.append("RefToken theRetToken;");
        println(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("int _ttype = ");
        stringBuffer5.append(namespaceAntlr);
        stringBuffer5.append("Token::INVALID_TYPE;");
        println(stringBuffer5.toString());
        if (((LexerGrammar) this.grammar).filterMode) {
            println("setCommitToPath(false);");
            if (str != null) {
                if (this.grammar.isDefined(CodeGenerator.encodeLexerRuleName(str))) {
                    RuleSymbol ruleSymbol3 = (RuleSymbol) this.grammar.getSymbol(CodeGenerator.encodeLexerRuleName(str));
                    if (!ruleSymbol3.isDefined()) {
                        Tool tool = this.grammar.antlrTool;
                        StringBuffer stringBuffer6 = new StringBuffer();
                        stringBuffer6.append("Filter rule ");
                        stringBuffer6.append(str);
                        stringBuffer6.append(" does not exist in this lexer");
                        tool.error(stringBuffer6.toString());
                    } else if (ruleSymbol3.access.equals("public")) {
                        Tool tool2 = this.grammar.antlrTool;
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("Filter rule ");
                        stringBuffer7.append(str);
                        stringBuffer7.append(" must be protected");
                        tool2.error(stringBuffer7.toString());
                    }
                } else {
                    Tool tool3 = this.grammar.antlrTool;
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append("Filter rule ");
                    stringBuffer8.append(str);
                    stringBuffer8.append(" does not exist in this lexer");
                    tool3.error(stringBuffer8.toString());
                }
                println("int _m;");
                println("_m = mark();");
            }
        }
        println("resetText();");
        println("try {   // for lexical and char stream error handling");
        this.tabs++;
        for (int i2 = 0; i2 < ruleBlockCreateNextTokenRule.getAlternatives().size(); i2++) {
            if (ruleBlockCreateNextTokenRule.getAlternativeAt(i2).cache[1].containsEpsilon()) {
                this.antlrTool.warning("found optional path in nextToken()");
            }
        }
        String property = System.getProperty("line.separator");
        CppBlockFinishingInfo cppBlockFinishingInfoGenCommonBlock = genCommonBlock(ruleBlockCreateNextTokenRule, false);
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("if (LA(1)==EOF_CHAR)");
        stringBuffer9.append(property);
        stringBuffer9.append("\t\t\t\t{");
        stringBuffer9.append(property);
        stringBuffer9.append("\t\t\t\t\tuponEOF();");
        stringBuffer9.append(property);
        stringBuffer9.append("\t\t\t\t\t_returnToken = makeToken(");
        stringBuffer9.append(namespaceAntlr);
        stringBuffer9.append("Token::EOF_TYPE);");
        stringBuffer9.append(property);
        stringBuffer9.append("\t\t\t\t}");
        String string2 = stringBuffer9.toString();
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(string2);
        stringBuffer10.append(property);
        stringBuffer10.append("\t\t\t\t");
        String string3 = stringBuffer10.toString();
        if (!((LexerGrammar) this.grammar).filterMode) {
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(string3);
            stringBuffer11.append("else {");
            stringBuffer11.append(this.throwNoViable);
            stringBuffer11.append("}");
            string = stringBuffer11.toString();
        } else if (str == null) {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append(string3);
            stringBuffer12.append("else {consume(); goto tryAgain;}");
            string = stringBuffer12.toString();
        } else {
            StringBuffer stringBuffer13 = new StringBuffer();
            stringBuffer13.append(string3);
            stringBuffer13.append("else {");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\tcommit();");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\ttry {m");
            stringBuffer13.append(str);
            stringBuffer13.append("(false);}");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\tcatch(");
            stringBuffer13.append(namespaceAntlr);
            stringBuffer13.append("RecognitionException& e) {");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\t\t// catastrophic failure");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\t\treportError(e);");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\t\tconsume();");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\t}");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t\tgoto tryAgain;");
            stringBuffer13.append(property);
            stringBuffer13.append("\t\t\t\t}");
            string = stringBuffer13.toString();
        }
        genBlockFinish(cppBlockFinishingInfoGenCommonBlock, string);
        if (((LexerGrammar) this.grammar).filterMode && str != null) {
            println("commit();");
        }
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append("if ( !_returnToken )");
        stringBuffer14.append(property);
        stringBuffer14.append("\t\t\t\tgoto tryAgain; // found SKIP token");
        stringBuffer14.append(property);
        println(stringBuffer14.toString());
        println("_ttype = _returnToken->getType();");
        if (((LexerGrammar) this.grammar).getTestLiterals()) {
            genLiteralsTest();
        }
        println("_returnToken->setType(_ttype);");
        println("return _returnToken;");
        this.tabs--;
        println("}");
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append("catch (");
        stringBuffer15.append(namespaceAntlr);
        stringBuffer15.append("RecognitionException& e) {");
        println(stringBuffer15.toString());
        this.tabs++;
        if (((LexerGrammar) this.grammar).filterMode) {
            if (str == null) {
                println("if ( !getCommitToPath() ) {");
                this.tabs++;
                println("consume();");
                println("goto tryAgain;");
                this.tabs--;
                println("}");
            } else {
                println("if ( !getCommitToPath() ) {");
                this.tabs++;
                println("rewind(_m);");
                println("resetText();");
                StringBuffer stringBuffer16 = new StringBuffer();
                stringBuffer16.append("try {m");
                stringBuffer16.append(str);
                stringBuffer16.append("(false);}");
                println(stringBuffer16.toString());
                StringBuffer stringBuffer17 = new StringBuffer();
                stringBuffer17.append("catch(");
                stringBuffer17.append(namespaceAntlr);
                stringBuffer17.append("RecognitionException& ee) {");
                println(stringBuffer17.toString());
                println("\t// horrendous failure: error in filter rule");
                println("\treportError(ee);");
                println("\tconsume();");
                println("}");
                this.tabs--;
                println("}");
                println("else");
            }
        }
        if (ruleBlockCreateNextTokenRule.getDefaultErrorHandler()) {
            println("{");
            this.tabs++;
            println("reportError(e);");
            println("consume();");
            this.tabs--;
            println("}");
        } else {
            this.tabs++;
            StringBuffer stringBuffer18 = new StringBuffer();
            stringBuffer18.append("throw ");
            stringBuffer18.append(namespaceAntlr);
            stringBuffer18.append("TokenStreamRecognitionException(e);");
            println(stringBuffer18.toString());
            this.tabs--;
        }
        this.tabs--;
        println("}");
        StringBuffer stringBuffer19 = new StringBuffer();
        stringBuffer19.append("catch (");
        stringBuffer19.append(namespaceAntlr);
        stringBuffer19.append("CharStreamIOException& csie) {");
        println(stringBuffer19.toString());
        StringBuffer stringBuffer20 = new StringBuffer();
        stringBuffer20.append("\tthrow ");
        stringBuffer20.append(namespaceAntlr);
        stringBuffer20.append("TokenStreamIOException(csie.io);");
        println(stringBuffer20.toString());
        println("}");
        StringBuffer stringBuffer21 = new StringBuffer();
        stringBuffer21.append("catch (");
        stringBuffer21.append(namespaceAntlr);
        stringBuffer21.append("CharStreamException& cse) {");
        println(stringBuffer21.toString());
        StringBuffer stringBuffer22 = new StringBuffer();
        stringBuffer22.append("\tthrow ");
        stringBuffer22.append(namespaceAntlr);
        stringBuffer22.append("TokenStreamException(cse.getMessage());");
        println(stringBuffer22.toString());
        println("}");
        _println("tryAgain:;");
        this.tabs--;
        println("}");
        this.tabs--;
        println("}");
        println("");
    }

    public void genRuleHeader(RuleSymbol ruleSymbol, boolean z) {
        this.tabs = 1;
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genRuleHeader(");
            stringBuffer.append(ruleSymbol.getId());
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (!ruleSymbol.isDefined()) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("undefined rule: ");
            stringBuffer2.append(ruleSymbol.getId());
            tool.error(stringBuffer2.toString());
            return;
        }
        RuleBlock block = ruleSymbol.getBlock();
        this.currentRule = block;
        this.currentASTResult = ruleSymbol.getId();
        boolean z2 = this.genAST;
        this.genAST = z2 && block.getAutoGen();
        this.saveText = block.getAutoGen();
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(ruleSymbol.access);
        stringBuffer3.append(": ");
        print(stringBuffer3.toString());
        if (block.returnAction != null) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(extractTypeOfAction(block.returnAction, block.getLine(), block.getColumn()));
            stringBuffer4.append(" ");
            _print(stringBuffer4.toString());
        } else {
            _print("void ");
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(ruleSymbol.getId());
        stringBuffer5.append("(");
        _print(stringBuffer5.toString());
        _print(this.commonExtraParams);
        if (this.commonExtraParams.length() != 0 && block.argAction != null) {
            _print(",");
        }
        if (block.argAction != null) {
            _println("");
            this.tabs++;
            println(block.argAction);
            this.tabs--;
            print(")");
        } else {
            _print(")");
        }
        _println(";");
        this.tabs--;
        this.genAST = z2;
    }

    @Override // antlr.CodeGenerator
    public String getASTCreateString(Vector vector) {
        if (vector.size() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.labeledElementASTType);
        stringBuffer2.append("(astFactory->make((new ");
        stringBuffer2.append(namespaceAntlr);
        stringBuffer2.append("ASTArray(");
        stringBuffer2.append(vector.size());
        stringBuffer2.append("))");
        stringBuffer.append(stringBuffer2.toString());
        for (int i = 0; i < vector.size(); i++) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("->add(");
            stringBuffer3.append(vector.elementAt(i));
            stringBuffer3.append(")");
            stringBuffer.append(stringBuffer3.toString());
        }
        stringBuffer.append("))");
        return stringBuffer.toString();
    }

    protected String getLookaheadTestExpression(Lookahead[] lookaheadArr, int i) {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append("(");
        int i2 = 1;
        boolean z = true;
        while (i2 <= i) {
            BitSet bitSet = lookaheadArr[i2].fset;
            if (!z) {
                stringBuffer.append(") && (");
            }
            if (lookaheadArr[i2].containsEpsilon()) {
                stringBuffer.append("true");
            } else {
                stringBuffer.append(getLookaheadTestTerm(i2, bitSet));
            }
            i2++;
            z = false;
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    private void GenRuleInvocation(RuleRefElement ruleRefElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(ruleRefElement.targetRule);
        stringBuffer.append("(");
        _print(stringBuffer.toString());
        if (this.grammar instanceof LexerGrammar) {
            if (ruleRefElement.getLabel() != null) {
                _print("true");
            } else {
                _print("false");
            }
            if (this.commonExtraArgs.length() != 0 || ruleRefElement.args != null) {
                _print(",");
            }
        }
        _print(this.commonExtraArgs);
        if (this.commonExtraArgs.length() != 0 && ruleRefElement.args != null) {
            _print(",");
        }
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(ruleRefElement.targetRule);
        if (ruleRefElement.args != null) {
            ActionTransInfo actionTransInfo = new ActionTransInfo();
            String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(ruleRefElement.args, ruleRefElement.line, this.currentRule, actionTransInfo);
            if (actionTransInfo.assignToRoot || actionTransInfo.refRuleRoot != null) {
                Tool tool = this.antlrTool;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Arguments of rule reference '");
                stringBuffer2.append(ruleRefElement.targetRule);
                stringBuffer2.append("' cannot set or ref #");
                stringBuffer2.append(this.currentRule.getRuleName());
                stringBuffer2.append(" on line ");
                stringBuffer2.append(ruleRefElement.getLine());
                tool.error(stringBuffer2.toString());
            }
            _print(strProcessActionForSpecialSymbols);
            if (ruleSymbol.block.argAction == null) {
                Tool tool2 = this.antlrTool;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Rule '");
                stringBuffer3.append(ruleRefElement.targetRule);
                stringBuffer3.append("' accepts no arguments");
                tool2.warning(stringBuffer3.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
            }
        }
        _println(");");
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = _retTree;");
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:85:0x022a */
    /* JADX WARN: Code duplicated, block: B:86:0x0209 */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed */
    /* JADX WARN: Code duplicated, block: B:88:0x0210 */
    /* JADX WARN: Code duplicated, block: B:89:0x020b */
    /* JADX WARN: Code duplicated, block: B:90:0x01cb */
    /* JADX WARN: Code duplicated, block: B:94:0x0262 */
    /* JADX WARN: Code duplicated, block: B:95:0x0246 */
    private String convertJavaToCppString(String str, boolean z) {
        String strSubstring;
        int i;
        int iCharAt;
        String str2 = new String();
        if (z) {
            if (!str.startsWith("'") || !str.endsWith("'")) {
                Tool tool = this.antlrTool;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid character literal: '");
                stringBuffer.append(str);
                stringBuffer.append("'");
                tool.error(stringBuffer.toString());
            }
            strSubstring = str.substring(1, str.length() - 1);
        } else {
            strSubstring = str;
        }
        int i2 = 0;
        int iCharAt2 = 0;
        while (i2 < strSubstring.length()) {
            if (strSubstring.charAt(i2) == '\\') {
                int i3 = i2 + 1;
                if (strSubstring.length() == i3) {
                    Tool tool2 = this.antlrTool;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Invalid escape in char literal: '");
                    stringBuffer2.append(str);
                    stringBuffer2.append("' looking at '");
                    stringBuffer2.append(strSubstring.substring(i2));
                    stringBuffer2.append("'");
                    tool2.error(stringBuffer2.toString());
                }
                char cCharAt = strSubstring.charAt(i3);
                if (cCharAt == '\"' || cCharAt == '\'' || cCharAt == '\\') {
                    iCharAt2 = strSubstring.charAt(i3);
                    i2 += 2;
                } else if (cCharAt == 'f') {
                    i2 += 2;
                    iCharAt2 = 12;
                } else if (cCharAt == 'n') {
                    i2 += 2;
                    iCharAt2 = 10;
                } else if (cCharAt == 'r') {
                    i2 += 2;
                    iCharAt2 = 13;
                } else if (cCharAt == 'a') {
                    i2 += 2;
                    iCharAt2 = 7;
                } else if (cCharAt == 'b') {
                    i2 += 2;
                    iCharAt2 = 8;
                } else if (cCharAt == 't') {
                    i2 += 2;
                    iCharAt2 = 9;
                } else if (cCharAt != 'u') {
                    switch (cCharAt) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                            i = i2 + 2;
                            if (!charIsDigit(strSubstring, i)) {
                                iCharAt = strSubstring.charAt(i3) - '0';
                            } else {
                                int i4 = i2 + 3;
                                if (!charIsDigit(strSubstring, i4)) {
                                    iCharAt2 = (strSubstring.charAt(i) - '0') + ((strSubstring.charAt(i3) - '0') * 8);
                                    i2 = i4;
                                } else {
                                    iCharAt2 = (strSubstring.charAt(i4) - '0') + ((strSubstring.charAt(i3) - '0') * 8 * 8) + ((strSubstring.charAt(i) - '0') * 8);
                                    i2 += 4;
                                }
                            }
                            break;
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                            int i5 = i2 + 2;
                            if (charIsDigit(strSubstring, i5)) {
                                strSubstring.charAt(i3);
                                strSubstring.charAt(i5);
                                i2 += 3;
                                break;
                            } else {
                                strSubstring.charAt(i3);
                                i2 = i5;
                                break;
                            }
                        default:
                            Tool tool3 = this.antlrTool;
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("Unhandled escape in char literal: '");
                            stringBuffer3.append(str);
                            stringBuffer3.append("' looking at '");
                            stringBuffer3.append(strSubstring.substring(i2));
                            stringBuffer3.append("'");
                            tool3.error(stringBuffer3.toString());
                            iCharAt2 = 0;
                            break;
                    }
                } else {
                    int i6 = i2 + 5;
                    if (i6 < strSubstring.length()) {
                        iCharAt2 = (Character.digit(strSubstring.charAt(i2 + 2), 16) * 16 * 16 * 16) + (Character.digit(strSubstring.charAt(i2 + 3), 16) * 16 * 16) + (Character.digit(strSubstring.charAt(i2 + 4), 16) * 16) + Character.digit(strSubstring.charAt(i6), 16);
                        i2 += 6;
                    } else {
                        Tool tool4 = this.antlrTool;
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("Invalid escape in char literal: '");
                        stringBuffer4.append(str);
                        stringBuffer4.append("' looking at '");
                        stringBuffer4.append(strSubstring.substring(i2));
                        stringBuffer4.append("'");
                        tool4.error(stringBuffer4.toString());
                    }
                }
                if (z) {
                    if (i2 != strSubstring.length()) {
                        Tool tool5 = this.antlrTool;
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append("Invalid char literal: '");
                        stringBuffer5.append(str);
                        stringBuffer5.append("'");
                        tool5.error(stringBuffer5.toString());
                    }
                    if (iCharAt2 > 255) {
                        Tool tool6 = this.antlrTool;
                        StringBuffer stringBuffer6 = new StringBuffer();
                        stringBuffer6.append("Multibyte character found in char literal: '");
                        stringBuffer6.append(str);
                        stringBuffer6.append("'");
                        tool6.error(stringBuffer6.toString());
                    } else if (iCharAt2 == 255) {
                        str2 = "static_cast<unsigned char>(255)";
                    } else {
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("'");
                        stringBuffer7.append(this.charFormatter.escapeChar(iCharAt2, true));
                        stringBuffer7.append("'");
                        str2 = stringBuffer7.toString();
                    }
                } else if (iCharAt2 < 32 && iCharAt2 <= 126) {
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append(str2);
                    stringBuffer8.append((char) iCharAt2);
                    str2 = stringBuffer8.toString();
                } else if (iCharAt2 > 255) {
                    Tool tool7 = this.antlrTool;
                    StringBuffer stringBuffer9 = new StringBuffer();
                    stringBuffer9.append("Multibyte character found in string constant: '");
                    stringBuffer9.append(strSubstring);
                    stringBuffer9.append("'");
                    tool7.error(stringBuffer9.toString());
                } else {
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append(str2);
                    stringBuffer10.append(this.charFormatter.escapeChar(iCharAt2, true));
                    str2 = stringBuffer10.toString();
                }
            } else {
                i = i2 + 1;
                iCharAt = strSubstring.charAt(i2);
            }
            int i7 = i;
            iCharAt2 = iCharAt;
            i2 = i7;
            if (z) {
                if (i2 != strSubstring.length()) {
                    Tool tool8 = this.antlrTool;
                    StringBuffer stringBuffer11 = new StringBuffer();
                    stringBuffer11.append("Invalid char literal: '");
                    stringBuffer11.append(str);
                    stringBuffer11.append("'");
                    tool8.error(stringBuffer11.toString());
                }
                if (iCharAt2 > 255) {
                    Tool tool9 = this.antlrTool;
                    StringBuffer stringBuffer12 = new StringBuffer();
                    stringBuffer12.append("Multibyte character found in char literal: '");
                    stringBuffer12.append(str);
                    stringBuffer12.append("'");
                    tool9.error(stringBuffer12.toString());
                } else if (iCharAt2 == 255) {
                    str2 = "static_cast<unsigned char>(255)";
                } else {
                    StringBuffer stringBuffer13 = new StringBuffer();
                    stringBuffer13.append("'");
                    stringBuffer13.append(this.charFormatter.escapeChar(iCharAt2, true));
                    stringBuffer13.append("'");
                    str2 = stringBuffer13.toString();
                }
            } else {
                if (iCharAt2 < 32) {
                }
                if (iCharAt2 > 255) {
                    Tool tool10 = this.antlrTool;
                    StringBuffer stringBuffer14 = new StringBuffer();
                    stringBuffer14.append("Multibyte character found in string constant: '");
                    stringBuffer14.append(strSubstring);
                    stringBuffer14.append("'");
                    tool10.error(stringBuffer14.toString());
                } else {
                    StringBuffer stringBuffer15 = new StringBuffer();
                    stringBuffer15.append(str2);
                    stringBuffer15.append(this.charFormatter.escapeChar(iCharAt2, true));
                    str2 = stringBuffer15.toString();
                }
            }
        }
        return str2;
    }

    private String fixNameSpaceOption(String str) {
        String strStripFrontBack = StringUtils.stripFrontBack(str, "\"", "\"");
        if (strStripFrontBack.length() <= 2 || strStripFrontBack.substring(strStripFrontBack.length() - 2, strStripFrontBack.length()).equals("::")) {
            return strStripFrontBack;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strStripFrontBack);
        stringBuffer.append("::");
        return stringBuffer.toString();
    }

    private void genBlockFinish(CppBlockFinishingInfo cppBlockFinishingInfo, String str) {
        boolean z;
        if (cppBlockFinishingInfo.needAnErrorClause && ((z = cppBlockFinishingInfo.generatedAnIf) || cppBlockFinishingInfo.generatedSwitch)) {
            if (z) {
                println("else {");
            } else {
                println("{");
            }
            this.tabs++;
            println(str);
            this.tabs--;
            println("}");
        }
        String str2 = cppBlockFinishingInfo.postscript;
        if (str2 != null) {
            println(str2);
        }
    }

    private void genElementAST(AlternativeElement alternativeElement) {
        String label;
        String string;
        Grammar grammar = this.grammar;
        if ((grammar instanceof TreeWalkerGrammar) && !grammar.buildAST) {
            if (alternativeElement.getLabel() == null) {
                String str = this.lt1Value;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("tmp");
                stringBuffer.append(this.astVarNumber);
                stringBuffer.append("_AST");
                String string2 = stringBuffer.toString();
                this.astVarNumber++;
                mapTreeVariable(alternativeElement, string2);
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(this.labeledElementASTType);
                stringBuffer2.append(" ");
                stringBuffer2.append(string2);
                stringBuffer2.append("_in = ");
                stringBuffer2.append(str);
                stringBuffer2.append(";");
                println(stringBuffer2.toString());
                return;
            }
            return;
        }
        if (grammar.buildAST && this.syntacticPredLevel == 0) {
            boolean z = false;
            boolean z2 = this.genAST && !(alternativeElement.getLabel() == null && alternativeElement.getAutoGenType() == 3);
            if (alternativeElement.getAutoGenType() != 3 && (alternativeElement instanceof TokenRefElement)) {
                z2 = true;
            }
            if (this.grammar.hasSyntacticPredicate && z2) {
                z = true;
            }
            if (alternativeElement.getLabel() != null) {
                label = alternativeElement.getLabel();
                string = alternativeElement.getLabel();
            } else {
                label = this.lt1Value;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("tmp");
                stringBuffer3.append(this.astVarNumber);
                string = stringBuffer3.toString();
                this.astVarNumber++;
            }
            if (z2) {
                if (alternativeElement instanceof GrammarAtom) {
                    GrammarAtom grammarAtom = (GrammarAtom) alternativeElement;
                    if (grammarAtom.getASTNodeType() != null) {
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("Ref");
                        stringBuffer4.append(grammarAtom.getASTNodeType());
                        genASTDeclaration(alternativeElement, string, stringBuffer4.toString());
                    } else {
                        genASTDeclaration(alternativeElement, string, this.labeledElementASTType);
                    }
                } else {
                    genASTDeclaration(alternativeElement, string, this.labeledElementASTType);
                }
            }
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(string);
            stringBuffer5.append("_AST");
            String string3 = stringBuffer5.toString();
            mapTreeVariable(alternativeElement, string3);
            if (this.grammar instanceof TreeWalkerGrammar) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(this.labeledElementASTType);
                stringBuffer6.append(" ");
                stringBuffer6.append(string3);
                stringBuffer6.append("_in = ");
                stringBuffer6.append(this.labeledElementASTInit);
                stringBuffer6.append(";");
                println(stringBuffer6.toString());
            }
            if (z) {
                println("if ( inputState->guessing == 0 ) {");
                this.tabs++;
            }
            if (alternativeElement.getLabel() != null) {
                if (alternativeElement instanceof GrammarAtom) {
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append(string3);
                    stringBuffer7.append(" = ");
                    stringBuffer7.append(getASTCreateString((GrammarAtom) alternativeElement, label));
                    stringBuffer7.append(";");
                    println(stringBuffer7.toString());
                } else {
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append(string3);
                    stringBuffer8.append(" = ");
                    stringBuffer8.append(getASTCreateString(label));
                    stringBuffer8.append(";");
                    println(stringBuffer8.toString());
                }
            }
            if (alternativeElement.getLabel() == null && z2) {
                String str2 = this.lt1Value;
                if (alternativeElement instanceof GrammarAtom) {
                    StringBuffer stringBuffer9 = new StringBuffer();
                    stringBuffer9.append(string3);
                    stringBuffer9.append(" = ");
                    stringBuffer9.append(getASTCreateString((GrammarAtom) alternativeElement, str2));
                    stringBuffer9.append(";");
                    println(stringBuffer9.toString());
                } else {
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append(string3);
                    stringBuffer10.append(" = ");
                    stringBuffer10.append(getASTCreateString(str2));
                    stringBuffer10.append(";");
                    println(stringBuffer10.toString());
                }
                if (this.grammar instanceof TreeWalkerGrammar) {
                    StringBuffer stringBuffer11 = new StringBuffer();
                    stringBuffer11.append(string3);
                    stringBuffer11.append("_in = ");
                    stringBuffer11.append(str2);
                    stringBuffer11.append(";");
                    println(stringBuffer11.toString());
                }
            }
            if (this.genAST) {
                int autoGenType = alternativeElement.getAutoGenType();
                if (autoGenType != 1) {
                    if (autoGenType == 2) {
                        if (this.usingCustomAST || ((alternativeElement instanceof GrammarAtom) && ((GrammarAtom) alternativeElement).getASTNodeType() != null)) {
                            StringBuffer stringBuffer12 = new StringBuffer();
                            stringBuffer12.append("astFactory->makeASTRoot(currentAST, ");
                            stringBuffer12.append(namespaceAntlr);
                            stringBuffer12.append("RefAST(");
                            stringBuffer12.append(string3);
                            stringBuffer12.append("));");
                            println(stringBuffer12.toString());
                        } else {
                            StringBuffer stringBuffer13 = new StringBuffer();
                            stringBuffer13.append("astFactory->makeASTRoot(currentAST, ");
                            stringBuffer13.append(string3);
                            stringBuffer13.append(");");
                            println(stringBuffer13.toString());
                        }
                    }
                } else if (this.usingCustomAST || ((alternativeElement instanceof GrammarAtom) && ((GrammarAtom) alternativeElement).getASTNodeType() != null)) {
                    StringBuffer stringBuffer14 = new StringBuffer();
                    stringBuffer14.append("astFactory->addASTChild(currentAST, ");
                    stringBuffer14.append(namespaceAntlr);
                    stringBuffer14.append("RefAST(");
                    stringBuffer14.append(string3);
                    stringBuffer14.append("));");
                    println(stringBuffer14.toString());
                } else {
                    StringBuffer stringBuffer15 = new StringBuffer();
                    stringBuffer15.append("astFactory->addASTChild(currentAST, ");
                    stringBuffer15.append(string3);
                    stringBuffer15.append(");");
                    println(stringBuffer15.toString());
                }
            }
            if (z) {
                this.tabs--;
                println("}");
            }
        }
    }

    private void genLiteralsTest() {
        println("_ttype = testLiteralsTable(_ttype);");
    }

    private void genLiteralsTestForPartialToken() {
        println("_ttype = testLiteralsTable(text.substr(_begin, text.length()-_begin),_ttype);");
    }

    private String getValueString(int i) {
        Grammar grammar = this.grammar;
        if (grammar instanceof LexerGrammar) {
            return this.charFormatter.literalChar(i);
        }
        TokenSymbol tokenSymbolAt = grammar.tokenManager.getTokenSymbolAt(i);
        if (tokenSymbolAt == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("");
            stringBuffer.append(i);
            return stringBuffer.toString();
        }
        String id = tokenSymbolAt.getId();
        if (tokenSymbolAt instanceof StringLiteralSymbol) {
            String label = ((StringLiteralSymbol) tokenSymbolAt).getLabel();
            return (label == null && (label = mangleLiteral(id)) == null) ? String.valueOf(i) : label;
        }
        if (!id.equals("EOF")) {
            return id;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(namespaceAntlr);
        stringBuffer2.append("Token::EOF_TYPE");
        return stringBuffer2.toString();
    }

    private String lookaheadString(int i) {
        if (this.grammar instanceof TreeWalkerGrammar) {
            return "_t->getType()";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("LA(");
        stringBuffer.append(i);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    private String mangleLiteral(String str) {
        String string = Tool.literalsPrefix;
        for (int i = 1; i < str.length() - 1; i++) {
            if (!Character.isLetter(str.charAt(i)) && str.charAt(i) != '_') {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string);
            stringBuffer.append(str.charAt(i));
            string = stringBuffer.toString();
        }
        return Tool.upperCaseMangledLiterals ? string.toUpperCase() : string;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 */
    private void mapTreeVariable(AlternativeElement alternativeElement, String str) {
        String str2;
        if (alternativeElement instanceof TreeElement) {
            mapTreeVariable(((TreeElement) alternativeElement).root, str);
            return;
        }
        if (alternativeElement.getLabel() != null) {
            str2 = null;
        } else if (alternativeElement instanceof TokenRefElement) {
            str2 = ((TokenRefElement) alternativeElement).atomText;
        } else if (alternativeElement instanceof RuleRefElement) {
            str2 = ((RuleRefElement) alternativeElement).targetRule;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            if (this.treeVariableMap.get(str2) == null) {
                this.treeVariableMap.put(str2, str);
            } else {
                this.treeVariableMap.remove(str2);
                this.treeVariableMap.put(str2, NONUNIQUE);
            }
        }
    }

    private void setupGrammarParameters(Grammar grammar) {
        Token option;
        Token option2;
        String strStripFrontBack;
        Token option3;
        String strStripFrontBack2;
        Token option4;
        Token option5;
        String strStripFrontBack3;
        Token option6;
        String strStripFrontBack4;
        boolean z = grammar instanceof ParserGrammar;
        if (z || (grammar instanceof LexerGrammar) || (grammar instanceof TreeWalkerGrammar)) {
            Tool tool = this.antlrTool;
            NameSpace nameSpace2 = tool.nameSpace;
            if (nameSpace2 != null) {
                nameSpace = nameSpace2;
            }
            String str = tool.namespaceStd;
            if (str != null) {
                namespaceStd = fixNameSpaceOption(str);
            }
            String str2 = this.antlrTool.namespaceAntlr;
            if (str2 != null) {
                namespaceAntlr = fixNameSpaceOption(str2);
            }
            this.genHashLines = this.antlrTool.genHashLines;
            if (grammar.hasOption("namespace") && (option4 = grammar.getOption("namespace")) != null) {
                nameSpace = new NameSpace(option4.getText());
            }
            if (grammar.hasOption("namespaceAntlr") && (option3 = grammar.getOption("namespaceAntlr")) != null && (strStripFrontBack2 = StringUtils.stripFrontBack(option3.getText(), "\"", "\"")) != null) {
                if (strStripFrontBack2.length() > 2 && !strStripFrontBack2.substring(strStripFrontBack2.length() - 2, strStripFrontBack2.length()).equals("::")) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(strStripFrontBack2);
                    stringBuffer.append("::");
                    strStripFrontBack2 = stringBuffer.toString();
                }
                namespaceAntlr = strStripFrontBack2;
            }
            if (grammar.hasOption("namespaceStd") && (option2 = grammar.getOption("namespaceStd")) != null && (strStripFrontBack = StringUtils.stripFrontBack(option2.getText(), "\"", "\"")) != null) {
                if (strStripFrontBack.length() > 2 && !strStripFrontBack.substring(strStripFrontBack.length() - 2, strStripFrontBack.length()).equals("::")) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(strStripFrontBack);
                    stringBuffer2.append("::");
                    strStripFrontBack = stringBuffer2.toString();
                }
                namespaceStd = strStripFrontBack;
            }
            if (grammar.hasOption("genHashLines") && (option = grammar.getOption("genHashLines")) != null) {
                this.genHashLines = StringUtils.stripFrontBack(option.getText(), "\"", "\"").equals("true");
            }
            this.noConstructors = this.antlrTool.noConstructors;
            if (grammar.hasOption("noConstructors")) {
                Token option7 = grammar.getOption("noConstructors");
                if (option7 != null && !option7.getText().equals("true") && !option7.getText().equals("false")) {
                    Tool tool2 = this.antlrTool;
                    tool2.error("noConstructors option must be true or false", tool2.getGrammarFile(), option7.getLine(), option7.getColumn());
                }
                this.noConstructors = option7.getText().equals("true");
            }
        }
        if (z) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(namespaceAntlr);
            stringBuffer3.append("RefAST");
            this.labeledElementASTType = stringBuffer3.toString();
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(namespaceAntlr);
            stringBuffer4.append("nullAST");
            this.labeledElementASTInit = stringBuffer4.toString();
            if (grammar.hasOption("ASTLabelType") && (option6 = grammar.getOption("ASTLabelType")) != null && (strStripFrontBack4 = StringUtils.stripFrontBack(option6.getText(), "\"", "\"")) != null) {
                this.usingCustomAST = true;
                this.labeledElementASTType = strStripFrontBack4;
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(strStripFrontBack4);
                stringBuffer5.append("(");
                stringBuffer5.append(namespaceAntlr);
                stringBuffer5.append("nullAST)");
                this.labeledElementASTInit = stringBuffer5.toString();
            }
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(namespaceAntlr);
            stringBuffer6.append("RefToken ");
            this.labeledElementType = stringBuffer6.toString();
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(namespaceAntlr);
            stringBuffer7.append("nullToken");
            this.labeledElementInit = stringBuffer7.toString();
            this.commonExtraArgs = "";
            this.commonExtraParams = "";
            this.commonLocalVars = "";
            this.lt1Value = "LT(1)";
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(namespaceAntlr);
            stringBuffer8.append("RecognitionException");
            this.exceptionThrown = stringBuffer8.toString();
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append("throw ");
            stringBuffer9.append(namespaceAntlr);
            stringBuffer9.append("NoViableAltException(LT(1), getFilename());");
            this.throwNoViable = stringBuffer9.toString();
            return;
        }
        if (grammar instanceof LexerGrammar) {
            this.labeledElementType = "char ";
            this.labeledElementInit = "'\\0'";
            this.commonExtraArgs = "";
            this.commonExtraParams = "bool _createToken";
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append("int _ttype; ");
            stringBuffer10.append(namespaceAntlr);
            stringBuffer10.append("RefToken _token; int _begin=text.length();");
            this.commonLocalVars = stringBuffer10.toString();
            this.lt1Value = "LA(1)";
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(namespaceAntlr);
            stringBuffer11.append("RecognitionException");
            this.exceptionThrown = stringBuffer11.toString();
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append("throw ");
            stringBuffer12.append(namespaceAntlr);
            stringBuffer12.append("NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());");
            this.throwNoViable = stringBuffer12.toString();
            return;
        }
        if (!(grammar instanceof TreeWalkerGrammar)) {
            this.antlrTool.panic("Unknown grammar type");
            return;
        }
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append(namespaceAntlr);
        stringBuffer13.append("nullAST");
        this.labeledElementInit = stringBuffer13.toString();
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append(namespaceAntlr);
        stringBuffer14.append("nullAST");
        this.labeledElementASTInit = stringBuffer14.toString();
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(namespaceAntlr);
        stringBuffer15.append("RefAST");
        this.labeledElementASTType = stringBuffer15.toString();
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append(namespaceAntlr);
        stringBuffer16.append("RefAST");
        this.labeledElementType = stringBuffer16.toString();
        StringBuffer stringBuffer17 = new StringBuffer();
        stringBuffer17.append(namespaceAntlr);
        stringBuffer17.append("RefAST _t");
        this.commonExtraParams = stringBuffer17.toString();
        StringBuffer stringBuffer18 = new StringBuffer();
        stringBuffer18.append("throw ");
        stringBuffer18.append(namespaceAntlr);
        stringBuffer18.append("NoViableAltException(_t);");
        this.throwNoViable = stringBuffer18.toString();
        this.lt1Value = "_t";
        if (grammar.hasOption("ASTLabelType") && (option5 = grammar.getOption("ASTLabelType")) != null && (strStripFrontBack3 = StringUtils.stripFrontBack(option5.getText(), "\"", "\"")) != null) {
            this.usingCustomAST = true;
            this.labeledElementASTType = strStripFrontBack3;
            this.labeledElementType = strStripFrontBack3;
            StringBuffer stringBuffer19 = new StringBuffer();
            stringBuffer19.append(strStripFrontBack3);
            stringBuffer19.append("(");
            stringBuffer19.append(namespaceAntlr);
            stringBuffer19.append("nullAST)");
            String string = stringBuffer19.toString();
            this.labeledElementInit = string;
            this.labeledElementASTInit = string;
            StringBuffer stringBuffer20 = new StringBuffer();
            stringBuffer20.append(strStripFrontBack3);
            stringBuffer20.append(" _t");
            this.commonExtraParams = stringBuffer20.toString();
            StringBuffer stringBuffer21 = new StringBuffer();
            stringBuffer21.append("throw ");
            stringBuffer21.append(namespaceAntlr);
            stringBuffer21.append("NoViableAltException(");
            stringBuffer21.append(namespaceAntlr);
            stringBuffer21.append("RefAST(_t));");
            this.throwNoViable = stringBuffer21.toString();
            this.lt1Value = "_t";
        }
        if (!grammar.hasOption("ASTLabelType")) {
            StringBuffer stringBuffer22 = new StringBuffer();
            stringBuffer22.append(namespaceAntlr);
            stringBuffer22.append("RefAST");
            grammar.setOption("ASTLabelType", new Token(6, stringBuffer22.toString()));
        }
        this.commonExtraArgs = "_t";
        this.commonLocalVars = "";
        StringBuffer stringBuffer23 = new StringBuffer();
        stringBuffer23.append(namespaceAntlr);
        stringBuffer23.append("RecognitionException");
        this.exceptionThrown = stringBuffer23.toString();
    }

    private static boolean suitableForCaseExpression(Alternative alternative) {
        return alternative.lookaheadDepth == 1 && alternative.semPred == null && !alternative.cache[1].containsEpsilon() && alternative.cache[1].fset.degree() <= 127;
    }

    @Override // antlr.CodeGenerator
    protected void _print(String str) {
        if (str != null) {
            this.outputLine += countLines(str);
            this.currentOutput.print(str);
        }
    }

    @Override // antlr.CodeGenerator
    protected void _printAction(String str) {
        if (str != null) {
            this.outputLine += countLines(str) + 1;
            super._printAction(str);
        }
    }

    @Override // antlr.CodeGenerator
    protected void _println(String str) {
        if (str != null) {
            this.outputLine += countLines(str) + 1;
            this.currentOutput.println(str);
        }
    }

    protected int addSemPred(String str) {
        this.semPreds.appendElement(str);
        return this.semPreds.size() - 1;
    }

    public void exitIfError() {
        if (this.antlrTool.hasError()) {
            this.antlrTool.fatalError("Exiting due to errors.");
        }
    }

    protected void genASTDeclaration(AlternativeElement alternativeElement, String str) {
        genASTDeclaration(alternativeElement, alternativeElement.getLabel(), str);
    }

    protected void genAlt(Alternative alternative, AlternativeBlock alternativeBlock) {
        boolean z = this.genAST;
        boolean z2 = false;
        this.genAST = z && alternative.getAutoGen();
        boolean z4 = this.saveText;
        if (z4 && alternative.getAutoGen()) {
            z2 = true;
        }
        this.saveText = z2;
        Hashtable hashtable = this.treeVariableMap;
        this.treeVariableMap = new Hashtable();
        if (alternative.exceptionSpec != null) {
            println("try {      // for error handling");
            this.tabs++;
        }
        for (AlternativeElement alternativeElement = alternative.head; !(alternativeElement instanceof BlockEndElement); alternativeElement = alternativeElement.next) {
            alternativeElement.generate();
        }
        if (this.genAST) {
            if (alternativeBlock instanceof RuleBlock) {
                RuleBlock ruleBlock = (RuleBlock) alternativeBlock;
                if (this.usingCustomAST) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(ruleBlock.getRuleName());
                    stringBuffer.append("_AST = ");
                    stringBuffer.append(this.labeledElementASTType);
                    stringBuffer.append("(currentAST.root);");
                    println(stringBuffer.toString());
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(ruleBlock.getRuleName());
                    stringBuffer2.append("_AST = currentAST.root;");
                    println(stringBuffer2.toString());
                }
            } else if (alternativeBlock.getLabel() != null) {
                this.antlrTool.warning("Labeled subrules are not implemented", this.grammar.getFilename(), alternativeBlock.getLine(), alternativeBlock.getColumn());
            }
        }
        if (alternative.exceptionSpec != null) {
            this.tabs--;
            println("}");
            genErrorHandler(alternative.exceptionSpec);
        }
        this.genAST = z;
        this.saveText = z4;
        this.treeVariableMap = hashtable;
    }

    protected void genBitsets(Vector vector, int i, String str) {
        TokenManager tokenManager = this.grammar.tokenManager;
        println("");
        for (int i2 = 0; i2 < vector.size(); i2++) {
            BitSet bitSet = (BitSet) vector.elementAt(i2);
            bitSet.growToInclude(i);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("const unsigned long ");
            stringBuffer.append(str);
            stringBuffer.append(getBitsetName(i2));
            stringBuffer.append("_data_");
            stringBuffer.append("[] = { ");
            stringBuffer.append(bitSet.toStringOfHalfWords());
            stringBuffer.append(" };");
            println(stringBuffer.toString());
            String string = "// ";
            for (int i3 = 0; i3 < tokenManager.getVocabulary().size(); i3++) {
                if (bitSet.member(i3)) {
                    if (!(this.grammar instanceof LexerGrammar)) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append(string);
                        stringBuffer2.append(tokenManager.getTokenStringAt(i3));
                        stringBuffer2.append(" ");
                        string = stringBuffer2.toString();
                    } else if (32 > i3 || i3 >= 127) {
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append(string);
                        stringBuffer3.append("0x");
                        stringBuffer3.append(Integer.toString(i3, 16));
                        stringBuffer3.append(" ");
                        string = stringBuffer3.toString();
                    } else {
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append(string);
                        stringBuffer4.append(this.charFormatter.escapeChar(i3, true));
                        stringBuffer4.append(" ");
                        string = stringBuffer4.toString();
                    }
                    if (string.length() > 70) {
                        println(string);
                        string = "// ";
                    }
                }
            }
            if (string != "// ") {
                println(string);
            }
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("const ");
            stringBuffer5.append(namespaceAntlr);
            stringBuffer5.append("BitSet ");
            stringBuffer5.append(str);
            stringBuffer5.append(getBitsetName(i2));
            stringBuffer5.append("(");
            stringBuffer5.append(getBitsetName(i2));
            stringBuffer5.append("_data_,");
            stringBuffer5.append(bitSet.size() / 32);
            stringBuffer5.append(");");
            println(stringBuffer5.toString());
        }
    }

    protected void genBitsetsHeader(Vector vector, int i) {
        println("");
        for (int i2 = 0; i2 < vector.size(); i2++) {
            ((BitSet) vector.elementAt(i2)).growToInclude(i);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("static const unsigned long ");
            stringBuffer.append(getBitsetName(i2));
            stringBuffer.append("_data_");
            stringBuffer.append("[];");
            println(stringBuffer.toString());
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("static const ");
            stringBuffer2.append(namespaceAntlr);
            stringBuffer2.append("BitSet ");
            stringBuffer2.append(getBitsetName(i2));
            stringBuffer2.append(";");
            println(stringBuffer2.toString());
        }
    }

    protected void genBlockInitAction(AlternativeBlock alternativeBlock) {
        if (alternativeBlock.initAction != null) {
            genLineNo(alternativeBlock);
            printAction(processActionForSpecialSymbols(alternativeBlock.initAction, alternativeBlock.line, this.currentRule, null));
            genLineNo2();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0089 */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:42:0x0109 */
    /* JADX WARN: Code duplicated, block: B:52:0x012f */
    protected void genBlockPreamble(AlternativeBlock alternativeBlock) {
        if (alternativeBlock instanceof RuleBlock) {
            RuleBlock ruleBlock = (RuleBlock) alternativeBlock;
            if (ruleBlock.labeledElements != null) {
                for (int i = 0; i < ruleBlock.labeledElements.size(); i++) {
                    AlternativeElement alternativeElement = (AlternativeElement) ruleBlock.labeledElements.elementAt(i);
                    boolean z = alternativeElement instanceof RuleRefElement;
                    if (!z && (!(alternativeElement instanceof AlternativeBlock) || (alternativeElement instanceof RuleBlock) || (alternativeElement instanceof SynPredBlock))) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append(this.labeledElementType);
                        stringBuffer.append(" ");
                        stringBuffer.append(alternativeElement.getLabel());
                        stringBuffer.append(" = ");
                        stringBuffer.append(this.labeledElementInit);
                        stringBuffer.append(";");
                        println(stringBuffer.toString());
                        if (this.grammar.buildAST) {
                            if (alternativeElement instanceof GrammarAtom) {
                                GrammarAtom grammarAtom = (GrammarAtom) alternativeElement;
                                if (grammarAtom.getASTNodeType() != null) {
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    stringBuffer2.append("Ref");
                                    stringBuffer2.append(grammarAtom.getASTNodeType());
                                    genASTDeclaration(alternativeElement, stringBuffer2.toString());
                                } else {
                                    genASTDeclaration(alternativeElement);
                                }
                            } else {
                                genASTDeclaration(alternativeElement);
                            }
                        }
                    } else if (z) {
                        if (this.grammar.buildAST) {
                            genASTDeclaration(alternativeElement);
                        }
                        if (this.grammar instanceof LexerGrammar) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append(namespaceAntlr);
                            stringBuffer3.append("RefToken ");
                            stringBuffer3.append(alternativeElement.getLabel());
                            stringBuffer3.append(";");
                            println(stringBuffer3.toString());
                        }
                        if (this.grammar instanceof TreeWalkerGrammar) {
                            StringBuffer stringBuffer4 = new StringBuffer();
                            stringBuffer4.append(this.labeledElementType);
                            stringBuffer4.append(" ");
                            stringBuffer4.append(alternativeElement.getLabel());
                            stringBuffer4.append(" = ");
                            stringBuffer4.append(this.labeledElementInit);
                            stringBuffer4.append(";");
                            println(stringBuffer4.toString());
                        }
                    } else {
                        AlternativeBlock alternativeBlock2 = (AlternativeBlock) alternativeElement;
                        if (alternativeBlock2.not && this.analyzer.subruleCanBeInverted(alternativeBlock2, this.grammar instanceof LexerGrammar)) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append(this.labeledElementType);
                            stringBuffer5.append(" ");
                            stringBuffer5.append(alternativeElement.getLabel());
                            stringBuffer5.append(" = ");
                            stringBuffer5.append(this.labeledElementInit);
                            stringBuffer5.append(";");
                            println(stringBuffer5.toString());
                            if (this.grammar.buildAST) {
                                genASTDeclaration(alternativeElement);
                            }
                        } else {
                            if (this.grammar.buildAST) {
                                genASTDeclaration(alternativeElement);
                            }
                            if (this.grammar instanceof LexerGrammar) {
                                StringBuffer stringBuffer6 = new StringBuffer();
                                stringBuffer6.append(namespaceAntlr);
                                stringBuffer6.append("RefToken ");
                                stringBuffer6.append(alternativeElement.getLabel());
                                stringBuffer6.append(";");
                                println(stringBuffer6.toString());
                            }
                            if (this.grammar instanceof TreeWalkerGrammar) {
                                StringBuffer stringBuffer7 = new StringBuffer();
                                stringBuffer7.append(this.labeledElementType);
                                stringBuffer7.append(" ");
                                stringBuffer7.append(alternativeElement.getLabel());
                                stringBuffer7.append(" = ");
                                stringBuffer7.append(this.labeledElementInit);
                                stringBuffer7.append(";");
                                println(stringBuffer7.toString());
                            }
                        }
                    }
                }
            }
        }
    }

    protected void genCases(BitSet bitSet) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genCases(");
            stringBuffer.append(bitSet);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        for (int i : bitSet.toArray()) {
            print("");
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("case ");
            stringBuffer2.append(getValueString(i));
            stringBuffer2.append(":");
            _print(stringBuffer2.toString());
            _println("");
        }
    }

    public CppBlockFinishingInfo genCommonBlock(AlternativeBlock alternativeBlock, boolean z) {
        String str;
        boolean z2;
        CppBlockFinishingInfo cppBlockFinishingInfo;
        boolean zLookaheadIsEmpty;
        String lookaheadTestExpression;
        CppBlockFinishingInfo cppBlockFinishingInfo2;
        String str2;
        String str3;
        AlternativeBlock alternativeBlock2 = alternativeBlock;
        CppBlockFinishingInfo cppBlockFinishingInfo3 = new CppBlockFinishingInfo();
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genCommonBlk(");
            stringBuffer.append(alternativeBlock2);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        boolean z4 = this.genAST;
        char c9 = 1;
        this.genAST = z4 && alternativeBlock.getAutoGen();
        boolean z5 = this.saveText;
        this.saveText = z5 && alternativeBlock.getAutoGen();
        String string = "";
        if (alternativeBlock2.not && this.analyzer.subruleCanBeInverted(alternativeBlock2, this.grammar instanceof LexerGrammar)) {
            Lookahead lookaheadLook = this.analyzer.look(1, alternativeBlock2);
            if (alternativeBlock.getLabel() != null && this.syntacticPredLevel == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(alternativeBlock.getLabel());
                stringBuffer2.append(" = ");
                stringBuffer2.append(this.lt1Value);
                stringBuffer2.append(";");
                println(stringBuffer2.toString());
            }
            genElementAST(alternativeBlock);
            if (this.grammar instanceof TreeWalkerGrammar) {
                if (this.usingCustomAST) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append(namespaceAntlr);
                    stringBuffer3.append("RefAST");
                    stringBuffer3.append("(_t),");
                    string = stringBuffer3.toString();
                } else {
                    string = "_t,";
                }
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("match(");
            stringBuffer4.append(string);
            stringBuffer4.append(getBitsetName(markBitsetForGen(lookaheadLook.fset)));
            stringBuffer4.append(");");
            println(stringBuffer4.toString());
            if (this.grammar instanceof TreeWalkerGrammar) {
                println("_t = _t->getNextSibling();");
            }
            return cppBlockFinishingInfo3;
        }
        if (alternativeBlock.getAlternatives().size() == 1) {
            Alternative alternativeAt = alternativeBlock2.getAlternativeAt(0);
            if (alternativeAt.synPred != null) {
                this.antlrTool.warning("Syntactic predicate superfluous for single alternative", this.grammar.getFilename(), alternativeBlock2.getAlternativeAt(0).synPred.getLine(), alternativeBlock2.getAlternativeAt(0).synPred.getColumn());
            }
            if (z) {
                String str4 = alternativeAt.semPred;
                if (str4 != null) {
                    genSemPred(str4, alternativeBlock2.line);
                }
                genAlt(alternativeAt, alternativeBlock2);
                return cppBlockFinishingInfo3;
            }
        }
        int i = 0;
        for (int i2 = 0; i2 < alternativeBlock.getAlternatives().size(); i2++) {
            if (suitableForCaseExpression(alternativeBlock2.getAlternativeAt(i2))) {
                i++;
            }
        }
        String str5 = "{";
        String str6 = "}";
        if (i >= this.makeSwitchThreshold) {
            String strLookaheadString = lookaheadString(1);
            if (this.grammar instanceof TreeWalkerGrammar) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("if (_t == ");
                stringBuffer5.append(this.labeledElementASTInit);
                stringBuffer5.append(" )");
                println(stringBuffer5.toString());
                this.tabs++;
                println("_t = ASTNULL;");
                this.tabs--;
            }
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("switch ( ");
            stringBuffer6.append(strLookaheadString);
            stringBuffer6.append(") {");
            println(stringBuffer6.toString());
            int i3 = 0;
            while (i3 < alternativeBlock2.alternatives.size()) {
                Alternative alternativeAt2 = alternativeBlock2.getAlternativeAt(i3);
                if (suitableForCaseExpression(alternativeAt2)) {
                    Lookahead lookahead = alternativeAt2.cache[c9];
                    if (lookahead.fset.degree() != 0 || lookahead.containsEpsilon()) {
                        string = string;
                        genCases(lookahead.fset);
                        println("{");
                        this.tabs++;
                        genAlt(alternativeAt2, alternativeBlock2);
                        println("break;");
                        this.tabs--;
                        println("}");
                    } else {
                        this.antlrTool.warning("Alternate omitted due to empty prediction set", this.grammar.getFilename(), alternativeAt2.head.getLine(), alternativeAt2.head.getColumn());
                    }
                    i3++;
                    string = string;
                    c9 = 1;
                }
                i3++;
                string = string;
                c9 = 1;
            }
            str = string;
            println("default:");
            this.tabs++;
            z2 = true;
        } else {
            str = "";
            z2 = false;
        }
        Grammar grammar = this.grammar;
        int i4 = grammar instanceof LexerGrammar ? grammar.maxk : 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 >= 0) {
            if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("checking depth ");
                stringBuffer7.append(i4);
                printStream2.println(stringBuffer7.toString());
            }
            i6 = i6;
            int i7 = 0;
            while (i7 < alternativeBlock2.alternatives.size()) {
                Alternative alternativeAt3 = alternativeBlock2.getAlternativeAt(i7);
                boolean z6 = z5;
                if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append("genAlt: ");
                    stringBuffer8.append(i7);
                    printStream3.println(stringBuffer8.toString());
                }
                if (!z2 || !suitableForCaseExpression(alternativeAt3)) {
                    Grammar grammar2 = this.grammar;
                    if (grammar2 instanceof LexerGrammar) {
                        int i8 = alternativeAt3.lookaheadDepth;
                        if (i8 == Integer.MAX_VALUE) {
                            i8 = grammar2.maxk;
                        }
                        while (i8 >= 1 && alternativeAt3.cache[i8].containsEpsilon()) {
                            i8--;
                        }
                        if (i8 == i4) {
                            zLookaheadIsEmpty = lookaheadIsEmpty(alternativeAt3, i8);
                            lookaheadTestExpression = getLookaheadTestExpression(alternativeAt3, i8);
                        } else if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                            PrintStream printStream4 = System.out;
                            StringBuffer stringBuffer9 = new StringBuffer();
                            stringBuffer9.append("ignoring alt because effectiveDepth!=altDepth;");
                            stringBuffer9.append(i8);
                            stringBuffer9.append("!=");
                            stringBuffer9.append(i4);
                            printStream4.println(stringBuffer9.toString());
                        }
                    } else {
                        zLookaheadIsEmpty = lookaheadIsEmpty(alternativeAt3, grammar2.maxk);
                        lookaheadTestExpression = getLookaheadTestExpression(alternativeAt3, this.grammar.maxk);
                    }
                    int i9 = i5;
                    if (alternativeAt3.cache[1].fset.degree() <= 127 || !suitableForCaseExpression(alternativeAt3)) {
                        if (zLookaheadIsEmpty && alternativeAt3.semPred == null && alternativeAt3.synPred == null) {
                            if (i6 == 0) {
                                println(str5);
                            } else {
                                println("else {");
                            }
                            cppBlockFinishingInfo3.needAnErrorClause = false;
                        } else {
                            if (alternativeAt3.semPred != null) {
                                str2 = str5;
                                cppBlockFinishingInfo2 = cppBlockFinishingInfo3;
                                String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(alternativeAt3.semPred, alternativeBlock2.line, this.currentRule, new ActionTransInfo());
                                Grammar grammar3 = this.grammar;
                                if (grammar3.debuggingOutput && ((grammar3 instanceof ParserGrammar) || (grammar3 instanceof LexerGrammar))) {
                                    StringBuffer stringBuffer10 = new StringBuffer();
                                    stringBuffer10.append("(");
                                    stringBuffer10.append(lookaheadTestExpression);
                                    stringBuffer10.append("&& fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.PREDICTING,");
                                    stringBuffer10.append(addSemPred(this.charFormatter.escapeString(strProcessActionForSpecialSymbols)));
                                    stringBuffer10.append(",");
                                    stringBuffer10.append(strProcessActionForSpecialSymbols);
                                    stringBuffer10.append("))");
                                    lookaheadTestExpression = stringBuffer10.toString();
                                } else {
                                    StringBuffer stringBuffer11 = new StringBuffer();
                                    stringBuffer11.append("(");
                                    stringBuffer11.append(lookaheadTestExpression);
                                    stringBuffer11.append("&&(");
                                    stringBuffer11.append(strProcessActionForSpecialSymbols);
                                    stringBuffer11.append("))");
                                    lookaheadTestExpression = stringBuffer11.toString();
                                }
                            } else {
                                cppBlockFinishingInfo2 = cppBlockFinishingInfo3;
                                str2 = str5;
                            }
                            if (i6 <= 0) {
                                SynPredBlock synPredBlock = alternativeAt3.synPred;
                                if (synPredBlock != null) {
                                    genSynPred(synPredBlock, lookaheadTestExpression);
                                } else {
                                    if (this.grammar instanceof TreeWalkerGrammar) {
                                        StringBuffer stringBuffer12 = new StringBuffer();
                                        stringBuffer12.append("if (_t == ");
                                        stringBuffer12.append(this.labeledElementASTInit);
                                        stringBuffer12.append(" )");
                                        println(stringBuffer12.toString());
                                        this.tabs++;
                                        println("_t = ASTNULL;");
                                        this.tabs--;
                                    }
                                    StringBuffer stringBuffer13 = new StringBuffer();
                                    stringBuffer13.append("if ");
                                    stringBuffer13.append(lookaheadTestExpression);
                                    stringBuffer13.append(" {");
                                    println(stringBuffer13.toString());
                                }
                            } else if (alternativeAt3.synPred != null) {
                                println("else {");
                                this.tabs++;
                                genSynPred(alternativeAt3.synPred, lookaheadTestExpression);
                                i5 = i9 + 1;
                            } else {
                                StringBuffer stringBuffer14 = new StringBuffer();
                                stringBuffer14.append("else if ");
                                stringBuffer14.append(lookaheadTestExpression);
                                stringBuffer14.append(" {");
                                println(stringBuffer14.toString());
                            }
                            i5 = i9;
                        }
                        i6++;
                        this.tabs++;
                        alternativeBlock2 = alternativeBlock;
                        genAlt(alternativeAt3, alternativeBlock2);
                        this.tabs--;
                        str3 = str6;
                        println(str3);
                        i7++;
                        str6 = str3;
                        z5 = z6;
                        z4 = z4;
                        z2 = z2;
                        i4 = i4;
                        str5 = str2;
                        cppBlockFinishingInfo3 = cppBlockFinishingInfo2;
                    } else if (i6 == 0) {
                        if (this.grammar instanceof TreeWalkerGrammar) {
                            StringBuffer stringBuffer15 = new StringBuffer();
                            stringBuffer15.append("if (_t == ");
                            stringBuffer15.append(this.labeledElementASTInit);
                            stringBuffer15.append(" )");
                            println(stringBuffer15.toString());
                            this.tabs++;
                            println("_t = ASTNULL;");
                            this.tabs--;
                        }
                        StringBuffer stringBuffer16 = new StringBuffer();
                        stringBuffer16.append("if ");
                        stringBuffer16.append(lookaheadTestExpression);
                        stringBuffer16.append(" {");
                        println(stringBuffer16.toString());
                    } else {
                        StringBuffer stringBuffer17 = new StringBuffer();
                        stringBuffer17.append("else if ");
                        stringBuffer17.append(lookaheadTestExpression);
                        stringBuffer17.append(" {");
                        println(stringBuffer17.toString());
                    }
                    cppBlockFinishingInfo2 = cppBlockFinishingInfo3;
                    str2 = str5;
                    i5 = i9;
                    i6++;
                    this.tabs++;
                    alternativeBlock2 = alternativeBlock;
                    genAlt(alternativeAt3, alternativeBlock2);
                    this.tabs--;
                    str3 = str6;
                    println(str3);
                    i7++;
                    str6 = str3;
                    z5 = z6;
                    z4 = z4;
                    z2 = z2;
                    i4 = i4;
                    str5 = str2;
                    cppBlockFinishingInfo3 = cppBlockFinishingInfo2;
                } else if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                    System.out.println("ignoring alt because it was in the switch");
                }
                cppBlockFinishingInfo2 = cppBlockFinishingInfo3;
                str2 = str5;
                str3 = str6;
                i7++;
                str6 = str3;
                z5 = z6;
                z4 = z4;
                z2 = z2;
                i4 = i4;
                str5 = str2;
                cppBlockFinishingInfo3 = cppBlockFinishingInfo2;
            }
            i4--;
            cppBlockFinishingInfo3 = cppBlockFinishingInfo3;
        }
        CppBlockFinishingInfo cppBlockFinishingInfo4 = cppBlockFinishingInfo3;
        boolean z7 = z4;
        boolean z8 = z2;
        boolean z9 = z5;
        int i10 = i6;
        String str7 = str6;
        String string2 = str;
        for (int i11 = 1; i11 <= i5; i11++) {
            this.tabs--;
            StringBuffer stringBuffer18 = new StringBuffer();
            stringBuffer18.append(string2);
            stringBuffer18.append(str7);
            string2 = stringBuffer18.toString();
        }
        this.genAST = z7;
        this.saveText = z9;
        if (z8) {
            this.tabs--;
            StringBuffer stringBuffer19 = new StringBuffer();
            stringBuffer19.append(string2);
            stringBuffer19.append(str7);
            cppBlockFinishingInfo = cppBlockFinishingInfo4;
            cppBlockFinishingInfo.postscript = stringBuffer19.toString();
            cppBlockFinishingInfo.generatedSwitch = true;
            cppBlockFinishingInfo.generatedAnIf = i10 > 0;
        } else {
            cppBlockFinishingInfo = cppBlockFinishingInfo4;
            cppBlockFinishingInfo.postscript = string2;
            cppBlockFinishingInfo.generatedSwitch = false;
            cppBlockFinishingInfo.generatedAnIf = i10 > 0;
        }
        return cppBlockFinishingInfo;
    }

    protected void genHeader(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("/* $ANTLR ");
        stringBuffer.append(Tool.version);
        stringBuffer.append(": ");
        stringBuffer.append("\"");
        Tool tool = this.antlrTool;
        stringBuffer.append(tool.fileMinusPath(tool.grammarFile));
        stringBuffer.append("\"");
        stringBuffer.append(" -> ");
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\"$ */");
        println(stringBuffer.toString());
    }

    public void genInitFactory(Grammar grammar) {
        String str = !grammar.buildAST ? "" : "factory ";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("void ");
        stringBuffer.append(grammar.getClassName());
        stringBuffer.append("::initializeASTFactory( ");
        stringBuffer.append(namespaceAntlr);
        stringBuffer.append("ASTFactory& ");
        stringBuffer.append(str);
        stringBuffer.append(")");
        println(stringBuffer.toString());
        println("{");
        this.tabs++;
        if (grammar.buildAST) {
            TokenManager tokenManager = this.grammar.tokenManager;
            Enumeration tokenSymbolKeys = tokenManager.getTokenSymbolKeys();
            while (tokenSymbolKeys.hasMoreElements()) {
                String str2 = (String) tokenSymbolKeys.nextElement();
                TokenSymbol tokenSymbol = tokenManager.getTokenSymbol(str2);
                if (tokenSymbol.getASTNodeType() != null) {
                    this.astTypes.ensureCapacity(tokenSymbol.getTokenType());
                    String str3 = (String) this.astTypes.elementAt(tokenSymbol.getTokenType());
                    if (str3 == null) {
                        this.astTypes.setElementAt(tokenSymbol.getASTNodeType(), tokenSymbol.getTokenType());
                    } else if (!tokenSymbol.getASTNodeType().equals(str3)) {
                        Tool tool = this.antlrTool;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Token ");
                        stringBuffer2.append(str2);
                        stringBuffer2.append(" taking most specific AST type");
                        tool.warning(stringBuffer2.toString(), this.grammar.getFilename(), 1, 1);
                        Tool tool2 = this.antlrTool;
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("  using ");
                        stringBuffer3.append(str3);
                        stringBuffer3.append(" ignoring ");
                        stringBuffer3.append(tokenSymbol.getASTNodeType());
                        tool2.warning(stringBuffer3.toString(), this.grammar.getFilename(), 1, 1);
                    }
                }
            }
            for (int i = 0; i < this.astTypes.size(); i++) {
                String str4 = (String) this.astTypes.elementAt(i);
                if (str4 != null) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("factory.registerFactory(");
                    stringBuffer4.append(i);
                    stringBuffer4.append(", \"");
                    stringBuffer4.append(str4);
                    stringBuffer4.append("\", ");
                    stringBuffer4.append(str4);
                    stringBuffer4.append("::factory);");
                    println(stringBuffer4.toString());
                }
            }
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("factory.setMaxNodeType(");
            stringBuffer5.append(this.grammar.tokenManager.maxTokenType());
            stringBuffer5.append(");");
            println(stringBuffer5.toString());
        }
        this.tabs--;
        println("}");
    }

    public void genLineNo2() {
        if (this.genHashLines) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("#line ");
            stringBuffer.append(this.outputLine + 1);
            stringBuffer.append(" \"");
            stringBuffer.append(this.outputFile);
            stringBuffer.append("\"");
            _println(stringBuffer.toString());
        }
    }

    protected void genMatch(GrammarAtom grammarAtom) {
        if (grammarAtom instanceof StringLiteralElement) {
            if (this.grammar instanceof LexerGrammar) {
                genMatchUsingAtomText(grammarAtom);
                return;
            } else {
                genMatchUsingAtomTokenType(grammarAtom);
                return;
            }
        }
        if (grammarAtom instanceof CharLiteralElement) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("cannot ref character literals in grammar: ");
            stringBuffer.append(grammarAtom);
            tool.error(stringBuffer.toString());
            return;
        }
        if (grammarAtom instanceof TokenRefElement) {
            genMatchUsingAtomTokenType(grammarAtom);
        } else if (grammarAtom instanceof WildcardElement) {
            gen((WildcardElement) grammarAtom);
        }
    }

    protected void genMatchUsingAtomText(GrammarAtom grammarAtom) {
        String string;
        if (!(this.grammar instanceof TreeWalkerGrammar)) {
            string = "";
        } else if (this.usingCustomAST) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("RefAST");
            stringBuffer.append("(_t),");
            string = stringBuffer.toString();
        } else {
            string = "_t,";
        }
        if ((this.grammar instanceof LexerGrammar) && (!this.saveText || grammarAtom.getAutoGenType() == 3)) {
            println("_saveIndex = text.length();");
        }
        print(grammarAtom.not ? "matchNot(" : "match(");
        _print(string);
        if (grammarAtom.atomText.equals("EOF")) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(namespaceAntlr);
            stringBuffer2.append("Token::EOF_TYPE");
            _print(stringBuffer2.toString());
        } else if (this.grammar instanceof LexerGrammar) {
            _print(convertJavaToCppString(grammarAtom.atomText, false));
        } else {
            _print(grammarAtom.atomText);
        }
        _println(");");
        if (this.grammar instanceof LexerGrammar) {
            if (!this.saveText || grammarAtom.getAutoGenType() == 3) {
                println("text.erase(_saveIndex);");
            }
        }
    }

    protected void genMatchUsingAtomTokenType(GrammarAtom grammarAtom) {
        String string;
        if (!(this.grammar instanceof TreeWalkerGrammar)) {
            string = "";
        } else if (this.usingCustomAST) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("RefAST");
            stringBuffer.append("(_t),");
            string = stringBuffer.toString();
        } else {
            string = "_t,";
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(string);
        stringBuffer2.append(getValueString(grammarAtom.getType()));
        String string2 = stringBuffer2.toString();
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(grammarAtom.not ? "matchNot(" : "match(");
        stringBuffer3.append(string2);
        stringBuffer3.append(");");
        println(stringBuffer3.toString());
    }

    public void genRule(RuleSymbol ruleSymbol, boolean z, int i, String str) {
        int i2;
        int i3;
        int i4;
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genRule(");
            stringBuffer.append(ruleSymbol.getId());
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (!ruleSymbol.isDefined()) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("undefined rule: ");
            stringBuffer2.append(ruleSymbol.getId());
            tool.error(stringBuffer2.toString());
            return;
        }
        RuleBlock block = ruleSymbol.getBlock();
        this.currentRule = block;
        this.currentASTResult = ruleSymbol.getId();
        this.declaredASTVariables.clear();
        boolean z2 = this.genAST;
        this.genAST = z2 && block.getAutoGen();
        this.saveText = block.getAutoGen();
        String str2 = ruleSymbol.comment;
        if (str2 != null) {
            _println(str2);
        }
        if (block.returnAction != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(extractTypeOfAction(block.returnAction, block.getLine(), block.getColumn()));
            stringBuffer3.append(" ");
            _print(stringBuffer3.toString());
        } else {
            _print("void ");
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(str);
        stringBuffer4.append(ruleSymbol.getId());
        stringBuffer4.append("(");
        _print(stringBuffer4.toString());
        _print(this.commonExtraParams);
        if (this.commonExtraParams.length() != 0 && block.argAction != null) {
            _print(",");
        }
        if (block.argAction != null) {
            _println("");
            this.tabs++;
            String string = block.argAction;
            int iIndexOf = string.indexOf(61);
            if (iIndexOf != -1) {
                String str3 = "";
                int iIndexOf2 = iIndexOf;
                int iIndexOf3 = 0;
                String strTrim = string;
                string = str3;
                while (iIndexOf3 != -1) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(string);
                    stringBuffer5.append(str3);
                    stringBuffer5.append(strTrim.substring(0, iIndexOf2).trim());
                    string = stringBuffer5.toString();
                    iIndexOf3 = strTrim.indexOf(44, iIndexOf2);
                    str3 = ", ";
                    if (iIndexOf3 != -1) {
                        strTrim = strTrim.substring(iIndexOf3 + 1).trim();
                        iIndexOf2 = strTrim.indexOf(61);
                    }
                }
            }
            println(string);
            i2 = 1;
            this.tabs--;
            print(") ");
        } else {
            i2 = 1;
            _print(") ");
        }
        _println("{");
        this.tabs += i2;
        Grammar grammar = this.grammar;
        if (grammar.traceRules) {
            if (!(grammar instanceof TreeWalkerGrammar)) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("Tracer traceInOut(this, \"");
                stringBuffer6.append(ruleSymbol.getId());
                stringBuffer6.append("\");");
                println(stringBuffer6.toString());
            } else if (this.usingCustomAST) {
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("Tracer traceInOut(this,\"");
                stringBuffer7.append(ruleSymbol.getId());
                stringBuffer7.append("\",");
                stringBuffer7.append(namespaceAntlr);
                stringBuffer7.append("RefAST");
                stringBuffer7.append("(_t));");
                println(stringBuffer7.toString());
            } else {
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append("Tracer traceInOut(this,\"");
                stringBuffer8.append(ruleSymbol.getId());
                stringBuffer8.append("\",_t);");
                println(stringBuffer8.toString());
            }
        }
        if (block.returnAction != null) {
            genLineNo(block);
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(block.returnAction);
            stringBuffer9.append(";");
            println(stringBuffer9.toString());
            genLineNo2();
        }
        if (!this.commonLocalVars.equals("")) {
            println(this.commonLocalVars);
        }
        if (this.grammar instanceof LexerGrammar) {
            if (ruleSymbol.getId().equals("mEOF")) {
                StringBuffer stringBuffer10 = new StringBuffer();
                stringBuffer10.append("_ttype = ");
                stringBuffer10.append(namespaceAntlr);
                stringBuffer10.append("Token::EOF_TYPE;");
                println(stringBuffer10.toString());
            } else {
                StringBuffer stringBuffer11 = new StringBuffer();
                stringBuffer11.append("_ttype = ");
                stringBuffer11.append(ruleSymbol.getId().substring(1));
                stringBuffer11.append(";");
                println(stringBuffer11.toString());
            }
            println("int _saveIndex;");
        }
        Grammar grammar2 = this.grammar;
        if (grammar2.debuggingOutput) {
            if (grammar2 instanceof ParserGrammar) {
                StringBuffer stringBuffer12 = new StringBuffer();
                stringBuffer12.append("fireEnterRule(");
                stringBuffer12.append(i);
                stringBuffer12.append(",0);");
                println(stringBuffer12.toString());
            } else if (grammar2 instanceof LexerGrammar) {
                StringBuffer stringBuffer13 = new StringBuffer();
                stringBuffer13.append("fireEnterRule(");
                stringBuffer13.append(i);
                stringBuffer13.append(",_ttype);");
                println(stringBuffer13.toString());
            }
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer14 = new StringBuffer();
            stringBuffer14.append(this.labeledElementASTType);
            stringBuffer14.append(" ");
            stringBuffer14.append(ruleSymbol.getId());
            stringBuffer14.append("_AST_in = (_t == ASTNULL) ? ");
            stringBuffer14.append(this.labeledElementASTInit);
            stringBuffer14.append(" : _t;");
            println(stringBuffer14.toString());
        }
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer15 = new StringBuffer();
            stringBuffer15.append("returnAST = ");
            stringBuffer15.append(this.labeledElementASTInit);
            stringBuffer15.append(";");
            println(stringBuffer15.toString());
            StringBuffer stringBuffer16 = new StringBuffer();
            stringBuffer16.append(namespaceAntlr);
            stringBuffer16.append("ASTPair currentAST;");
            println(stringBuffer16.toString());
            StringBuffer stringBuffer17 = new StringBuffer();
            stringBuffer17.append(this.labeledElementASTType);
            stringBuffer17.append(" ");
            stringBuffer17.append(ruleSymbol.getId());
            stringBuffer17.append("_AST = ");
            stringBuffer17.append(this.labeledElementASTInit);
            stringBuffer17.append(";");
            println(stringBuffer17.toString());
        }
        genBlockPreamble(block);
        genBlockInitAction(block);
        println("");
        ExceptionSpec exceptionSpecFindExceptionSpec = block.findExceptionSpec("");
        if (exceptionSpecFindExceptionSpec != null || block.getDefaultErrorHandler()) {
            println("try {      // for error handling");
            i3 = 1;
            this.tabs++;
        } else {
            i3 = 1;
        }
        if (block.alternatives.size() == i3) {
            Alternative alternativeAt = block.getAlternativeAt(0);
            String str4 = alternativeAt.semPred;
            if (str4 != null) {
                genSemPred(str4, this.currentRule.line);
            }
            if (alternativeAt.synPred != null) {
                this.antlrTool.warning("Syntactic predicate ignored for single alternative", this.grammar.getFilename(), alternativeAt.synPred.getLine(), alternativeAt.synPred.getColumn());
            }
            genAlt(alternativeAt, block);
        } else {
            this.grammar.theLLkAnalyzer.deterministic(block);
            genBlockFinish(genCommonBlock(block, false), this.throwNoViable);
        }
        if (exceptionSpecFindExceptionSpec != null || block.getDefaultErrorHandler()) {
            this.tabs--;
            println("}");
        }
        if (exceptionSpecFindExceptionSpec != null) {
            genErrorHandler(exceptionSpecFindExceptionSpec);
        } else if (block.getDefaultErrorHandler()) {
            StringBuffer stringBuffer18 = new StringBuffer();
            stringBuffer18.append("catch (");
            stringBuffer18.append(this.exceptionThrown);
            stringBuffer18.append("& ex) {");
            println(stringBuffer18.toString());
            this.tabs++;
            if (this.grammar.hasSyntacticPredicate) {
                println("if( inputState->guessing == 0 ) {");
                this.tabs++;
            }
            println("reportError(ex);");
            Grammar grammar3 = this.grammar;
            if (grammar3 instanceof TreeWalkerGrammar) {
                StringBuffer stringBuffer19 = new StringBuffer();
                stringBuffer19.append("if ( _t != ");
                stringBuffer19.append(this.labeledElementASTInit);
                stringBuffer19.append(" )");
                println(stringBuffer19.toString());
                i4 = 1;
                this.tabs++;
                println("_t = _t->getNextSibling();");
                this.tabs--;
            } else {
                String bitsetName = getBitsetName(markBitsetForGen(grammar3.theLLkAnalyzer.FOLLOW(1, block.endNode).fset));
                println("consume();");
                StringBuffer stringBuffer20 = new StringBuffer();
                stringBuffer20.append("consumeUntil(");
                stringBuffer20.append(bitsetName);
                stringBuffer20.append(");");
                println(stringBuffer20.toString());
                i4 = 1;
            }
            if (this.grammar.hasSyntacticPredicate) {
                this.tabs -= i4;
                println("} else {");
                this.tabs += i4;
                println("throw;");
                this.tabs -= i4;
                println("}");
            }
            this.tabs -= i4;
            println("}");
        }
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer21 = new StringBuffer();
            stringBuffer21.append("returnAST = ");
            stringBuffer21.append(ruleSymbol.getId());
            stringBuffer21.append("_AST;");
            println(stringBuffer21.toString());
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_retTree = _t;");
        }
        if (block.getTestLiterals()) {
            if (ruleSymbol.access.equals("protected")) {
                genLiteralsTestForPartialToken();
            } else {
                genLiteralsTest();
            }
        }
        if (this.grammar instanceof LexerGrammar) {
            StringBuffer stringBuffer22 = new StringBuffer();
            stringBuffer22.append("if ( _createToken && _token==");
            stringBuffer22.append(namespaceAntlr);
            stringBuffer22.append("nullToken && _ttype!=");
            stringBuffer22.append(namespaceAntlr);
            stringBuffer22.append("Token::SKIP ) {");
            println(stringBuffer22.toString());
            println("   _token = makeToken(_ttype);");
            println("   _token->setText(text.substr(_begin, text.length()-_begin));");
            println("}");
            println("_returnToken = _token;");
            println("_saveIndex=0;");
        }
        if (block.returnAction != null) {
            StringBuffer stringBuffer23 = new StringBuffer();
            stringBuffer23.append("return ");
            stringBuffer23.append(extractIdOfAction(block.returnAction, block.getLine(), block.getColumn()));
            stringBuffer23.append(";");
            println(stringBuffer23.toString());
        }
        this.tabs--;
        println("}");
        println("");
        this.genAST = z2;
    }

    protected void genSemPred(String str, int i) {
        String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(str, i, this.currentRule, new ActionTransInfo());
        String strEscapeString = this.charFormatter.escapeString(strProcessActionForSpecialSymbols);
        Grammar grammar = this.grammar;
        if (grammar.debuggingOutput && ((grammar instanceof ParserGrammar) || (grammar instanceof LexerGrammar))) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.VALIDATING,");
            stringBuffer.append(addSemPred(strEscapeString));
            stringBuffer.append(",");
            stringBuffer.append(strProcessActionForSpecialSymbols);
            stringBuffer.append(")");
            strProcessActionForSpecialSymbols = stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("if (!(");
        stringBuffer2.append(strProcessActionForSpecialSymbols);
        stringBuffer2.append("))");
        println(stringBuffer2.toString());
        this.tabs++;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("throw ");
        stringBuffer3.append(namespaceAntlr);
        stringBuffer3.append("SemanticException(\"");
        stringBuffer3.append(strEscapeString);
        stringBuffer3.append("\");");
        println(stringBuffer3.toString());
        this.tabs--;
    }

    protected void genSemPredMap(String str) {
        Enumeration enumerationElements = this.semPreds.elements();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("const char* ");
        stringBuffer.append(str);
        stringBuffer.append("_semPredNames[] = {");
        println(stringBuffer.toString());
        this.tabs++;
        while (enumerationElements.hasMoreElements()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("\"");
            stringBuffer2.append(enumerationElements.nextElement());
            stringBuffer2.append("\",");
            println(stringBuffer2.toString());
        }
        println("0");
        this.tabs--;
        println("};");
    }

    protected void genSynPred(SynPredBlock synPredBlock, String str) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen=>(");
            stringBuffer.append(synPredBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("bool synPredMatched");
        stringBuffer2.append(synPredBlock.ID);
        stringBuffer2.append(" = false;");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("if (");
        stringBuffer3.append(str);
        stringBuffer3.append(") {");
        println(stringBuffer3.toString());
        this.tabs++;
        if (this.grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(this.labeledElementType);
            stringBuffer4.append(" __t");
            stringBuffer4.append(synPredBlock.ID);
            stringBuffer4.append(" = _t;");
            println(stringBuffer4.toString());
        } else {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("int _m");
            stringBuffer5.append(synPredBlock.ID);
            stringBuffer5.append(" = mark();");
            println(stringBuffer5.toString());
        }
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append("synPredMatched");
        stringBuffer6.append(synPredBlock.ID);
        stringBuffer6.append(" = true;");
        println(stringBuffer6.toString());
        println("inputState->guessing++;");
        Grammar grammar = this.grammar;
        if (grammar.debuggingOutput && ((grammar instanceof ParserGrammar) || (grammar instanceof LexerGrammar))) {
            println("fireSyntacticPredicateStarted();");
        }
        this.syntacticPredLevel++;
        println("try {");
        this.tabs++;
        gen(synPredBlock);
        this.tabs--;
        println("}");
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append("catch (");
        stringBuffer7.append(this.exceptionThrown);
        stringBuffer7.append("& pe) {");
        println(stringBuffer7.toString());
        this.tabs++;
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append("synPredMatched");
        stringBuffer8.append(synPredBlock.ID);
        stringBuffer8.append(" = false;");
        println(stringBuffer8.toString());
        this.tabs--;
        println("}");
        if (this.grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append("_t = __t");
            stringBuffer9.append(synPredBlock.ID);
            stringBuffer9.append(";");
            println(stringBuffer9.toString());
        } else {
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append("rewind(_m");
            stringBuffer10.append(synPredBlock.ID);
            stringBuffer10.append(");");
            println(stringBuffer10.toString());
        }
        println("inputState->guessing--;");
        Grammar grammar2 = this.grammar;
        if (grammar2.debuggingOutput && ((grammar2 instanceof ParserGrammar) || (grammar2 instanceof LexerGrammar))) {
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append("if (synPredMatched");
            stringBuffer11.append(synPredBlock.ID);
            stringBuffer11.append(")");
            println(stringBuffer11.toString());
            println("  fireSyntacticPredicateSucceeded();");
            println("else");
            println("  fireSyntacticPredicateFailed();");
        }
        this.syntacticPredLevel--;
        this.tabs--;
        println("}");
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append("if ( synPredMatched");
        stringBuffer12.append(synPredBlock.ID);
        stringBuffer12.append(" ) {");
        println(stringBuffer12.toString());
    }

    public void genTokenStrings(String str) {
        TokenSymbol tokenSymbol;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("const char* ");
        stringBuffer.append(str);
        stringBuffer.append("tokenNames[] = {");
        println(stringBuffer.toString());
        this.tabs++;
        Vector vocabulary = this.grammar.tokenManager.getVocabulary();
        for (int i = 0; i < vocabulary.size(); i++) {
            String strStripFrontBack = (String) vocabulary.elementAt(i);
            if (strStripFrontBack == null) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("<");
                stringBuffer2.append(String.valueOf(i));
                stringBuffer2.append(">");
                strStripFrontBack = stringBuffer2.toString();
            }
            if (!strStripFrontBack.startsWith("\"") && !strStripFrontBack.startsWith("<") && (tokenSymbol = this.grammar.tokenManager.getTokenSymbol(strStripFrontBack)) != null && tokenSymbol.getParaphrase() != null) {
                strStripFrontBack = StringUtils.stripFrontBack(tokenSymbol.getParaphrase(), "\"", "\"");
            }
            print(this.charFormatter.literalString(strStripFrontBack));
            _println(",");
        }
        println("0");
        this.tabs--;
        println("};");
    }

    protected void genTokenTypes(TokenManager tokenManager) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tokenManager.getName());
        stringBuffer.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer.append(".hpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.tabs = 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#ifndef INC_");
        stringBuffer2.append(tokenManager.getName());
        stringBuffer2.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer2.append("_hpp_");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("#define INC_");
        stringBuffer3.append(tokenManager.getName());
        stringBuffer3.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer3.append("_hpp_");
        println(stringBuffer3.toString());
        println("");
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        genHeader(this.outputFile);
        println("");
        println("#ifndef CUSTOM_API");
        println("# define CUSTOM_API");
        println("#endif");
        println("");
        println("#ifdef __cplusplus");
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("struct CUSTOM_API ");
        stringBuffer4.append(tokenManager.getName());
        stringBuffer4.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer4.append(" {");
        println(stringBuffer4.toString());
        println("#endif");
        this.tabs++;
        println("enum {");
        this.tabs++;
        Vector vocabulary = tokenManager.getVocabulary();
        println("EOF_ = 1,");
        for (int i = 4; i < vocabulary.size(); i++) {
            String str = (String) vocabulary.elementAt(i);
            if (str != null) {
                if (str.startsWith("\"")) {
                    StringLiteralSymbol stringLiteralSymbol = (StringLiteralSymbol) tokenManager.getTokenSymbol(str);
                    if (stringLiteralSymbol == null) {
                        Tool tool = this.antlrTool;
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append("String literal ");
                        stringBuffer5.append(str);
                        stringBuffer5.append(" not in symbol table");
                        tool.panic(stringBuffer5.toString());
                    } else if (stringLiteralSymbol.label != null) {
                        StringBuffer stringBuffer6 = new StringBuffer();
                        stringBuffer6.append(stringLiteralSymbol.label);
                        stringBuffer6.append(" = ");
                        stringBuffer6.append(i);
                        stringBuffer6.append(",");
                        println(stringBuffer6.toString());
                    } else {
                        String strMangleLiteral = mangleLiteral(str);
                        if (strMangleLiteral != null) {
                            StringBuffer stringBuffer7 = new StringBuffer();
                            stringBuffer7.append(strMangleLiteral);
                            stringBuffer7.append(" = ");
                            stringBuffer7.append(i);
                            stringBuffer7.append(",");
                            println(stringBuffer7.toString());
                            stringLiteralSymbol.label = strMangleLiteral;
                        } else {
                            StringBuffer stringBuffer8 = new StringBuffer();
                            stringBuffer8.append("// ");
                            stringBuffer8.append(str);
                            stringBuffer8.append(" = ");
                            stringBuffer8.append(i);
                            println(stringBuffer8.toString());
                        }
                    }
                } else if (!str.startsWith("<")) {
                    StringBuffer stringBuffer9 = new StringBuffer();
                    stringBuffer9.append(str);
                    stringBuffer9.append(" = ");
                    stringBuffer9.append(i);
                    stringBuffer9.append(",");
                    println(stringBuffer9.toString());
                }
            }
        }
        println("NULL_TREE_LOOKAHEAD = 3");
        this.tabs--;
        println("};");
        this.tabs--;
        println("#ifdef __cplusplus");
        println("};");
        println("#endif");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append("#endif /*INC_");
        stringBuffer10.append(tokenManager.getName());
        stringBuffer10.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer10.append("_hpp_*/");
        println(stringBuffer10.toString());
        this.currentOutput.close();
        this.currentOutput = null;
        exitIfError();
    }

    protected boolean lookaheadIsEmpty(Alternative alternative, int i) {
        int i2 = alternative.lookaheadDepth;
        if (i2 == Integer.MAX_VALUE) {
            i2 = this.grammar.maxk;
        }
        for (int i3 = 1; i3 <= i2 && i3 <= i; i3++) {
            if (alternative.cache[i3].fset.degree() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // antlr.CodeGenerator
    public String mapTreeId(String str, ActionTransInfo actionTransInfo) {
        boolean z;
        StringBuffer stringBuffer;
        if (this.currentRule == null) {
            return str;
        }
        Grammar grammar = this.grammar;
        if (grammar instanceof TreeWalkerGrammar) {
            z = true;
            boolean z2 = !grammar.buildAST;
            if (str.length() <= 3 || str.lastIndexOf("_in") != str.length() - 3) {
                z = z2;
            } else {
                str = str.substring(0, str.length() - 3);
            }
        } else {
            z = false;
        }
        for (int i = 0; i < this.currentRule.labeledElements.size(); i++) {
            if (((AlternativeElement) this.currentRule.labeledElements.elementAt(i)).getLabel().equals(str)) {
                if (z) {
                    return str;
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(str);
                stringBuffer2.append("_AST");
                return stringBuffer2.toString();
            }
        }
        String str2 = (String) this.treeVariableMap.get(str);
        if (str2 == null) {
            if (str.equals(this.currentRule.getRuleName())) {
                if (z) {
                    stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    stringBuffer.append("_AST_in");
                } else {
                    stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    stringBuffer.append("_AST");
                }
                str = stringBuffer.toString();
                if (actionTransInfo != null && !z) {
                    actionTransInfo.refRuleRoot = str;
                }
            }
            return str;
        }
        if (str2 == NONUNIQUE) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Ambiguous reference to AST element ");
            stringBuffer3.append(str);
            stringBuffer3.append(" in rule ");
            stringBuffer3.append(this.currentRule.getRuleName());
            tool.error(stringBuffer3.toString());
            return null;
        }
        if (!str2.equals(this.currentRule.getRuleName())) {
            if (!z) {
                return str2;
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(str2);
            stringBuffer4.append("_in");
            return stringBuffer4.toString();
        }
        Tool tool2 = this.antlrTool;
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("Ambiguous reference to AST element ");
        stringBuffer5.append(str);
        stringBuffer5.append(" in rule ");
        stringBuffer5.append(this.currentRule.getRuleName());
        tool2.error(stringBuffer5.toString());
        return null;
    }

    public void printAction(Token token) {
        if (token != null) {
            genLineNo(token.getLine());
            printTabs();
            _printAction(processActionForSpecialSymbols(token.getText(), token.getLine(), null, null));
            genLineNo2();
        }
    }

    public void printHeaderAction(String str) {
        Token token = (Token) this.behavior.headerActions.get(str);
        if (token != null) {
            genLineNo(token.getLine());
            println(processActionForSpecialSymbols(token.getText(), token.getLine(), null, null));
            genLineNo2();
        }
    }

    @Override // antlr.CodeGenerator
    protected void println(String str) {
        if (str != null) {
            printTabs();
            this.outputLine += countLines(str) + 1;
            this.currentOutput.println(str);
        }
    }

    @Override // antlr.CodeGenerator
    protected String processActionForSpecialSymbols(String str, int i, RuleBlock ruleBlock, ActionTransInfo actionTransInfo) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Grammar grammar = this.grammar;
        if (grammar == null) {
            return str;
        }
        if (!grammar.buildAST || str.indexOf(35) == -1) {
            Grammar grammar2 = this.grammar;
            if (!(grammar2 instanceof TreeWalkerGrammar) && ((!(grammar2 instanceof LexerGrammar) && !(grammar2 instanceof ParserGrammar)) || str.indexOf(36) == -1)) {
                return str;
            }
        }
        ActionLexer actionLexer = new ActionLexer(str, ruleBlock, this, actionTransInfo);
        actionLexer.setLineOffset(i);
        actionLexer.setFilename(this.grammar.getFilename());
        actionLexer.setTool(this.antlrTool);
        try {
            actionLexer.mACTION(true);
            return actionLexer.getTokenObject().getText();
        } catch (CharStreamException unused) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Error reading action:");
            stringBuffer.append(str);
            tool.panic(stringBuffer.toString());
            return str;
        } catch (RecognitionException e) {
            actionLexer.reportError(e);
            return str;
        } catch (TokenStreamException unused2) {
            Tool tool2 = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Error reading action:");
            stringBuffer2.append(str);
            tool2.panic(stringBuffer2.toString());
            return str;
        }
    }

    @Override // antlr.CodeGenerator
    public String processStringForASTConstructor(String str) {
        if (!this.usingCustomAST) {
            return str;
        }
        Grammar grammar = this.grammar;
        if ((!(grammar instanceof TreeWalkerGrammar) && !(grammar instanceof ParserGrammar)) || grammar.tokenManager.tokenDefined(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(namespaceAntlr);
        stringBuffer.append("RefAST(");
        stringBuffer.append(str);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public CppCodeGenerator() {
        this.charFormatter = new CppCharFormatter();
    }

    private boolean charIsDigit(String str, int i) {
        if (i < str.length() && Character.isDigit(str.charAt(i))) {
            return true;
        }
        return false;
    }

    private void genErrorCatchForElement(AlternativeElement alternativeElement) {
        if (alternativeElement.getLabel() == null) {
            return;
        }
        String strEncodeLexerRuleName = alternativeElement.enclosingRuleName;
        if (this.grammar instanceof LexerGrammar) {
            strEncodeLexerRuleName = CodeGenerator.encodeLexerRuleName(strEncodeLexerRuleName);
        }
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(strEncodeLexerRuleName);
        if (ruleSymbol == null) {
            this.antlrTool.panic("Enclosing rule not found!");
        }
        ExceptionSpec exceptionSpecFindExceptionSpec = ruleSymbol.block.findExceptionSpec(alternativeElement.getLabel());
        if (exceptionSpecFindExceptionSpec != null) {
            this.tabs--;
            println("}");
            genErrorHandler(exceptionSpecFindExceptionSpec);
        }
    }

    private void genErrorTryForElement(AlternativeElement alternativeElement) {
        if (alternativeElement.getLabel() == null) {
            return;
        }
        String strEncodeLexerRuleName = alternativeElement.enclosingRuleName;
        if (this.grammar instanceof LexerGrammar) {
            strEncodeLexerRuleName = CodeGenerator.encodeLexerRuleName(strEncodeLexerRuleName);
        }
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(strEncodeLexerRuleName);
        if (ruleSymbol == null) {
            this.antlrTool.panic("Enclosing rule not found!");
        }
        if (ruleSymbol.block.findExceptionSpec(alternativeElement.getLabel()) != null) {
            println("try { // for error handling");
            this.tabs++;
        }
    }

    protected void genASTDeclaration(AlternativeElement alternativeElement, String str, String str2) {
        if (this.declaredASTVariables.contains(alternativeElement)) {
            return;
        }
        String string = this.labeledElementASTInit;
        if (alternativeElement instanceof GrammarAtom) {
            GrammarAtom grammarAtom = (GrammarAtom) alternativeElement;
            if (grammarAtom.getASTNodeType() != null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Ref");
                stringBuffer.append(grammarAtom.getASTNodeType());
                stringBuffer.append("(");
                stringBuffer.append(this.labeledElementASTInit);
                stringBuffer.append(")");
                string = stringBuffer.toString();
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(str2);
        stringBuffer2.append(" ");
        stringBuffer2.append(str);
        stringBuffer2.append("_AST = ");
        stringBuffer2.append(string);
        stringBuffer2.append(";");
        println(stringBuffer2.toString());
        this.declaredASTVariables.put(alternativeElement, alternativeElement);
    }

    public void genLineNo(GrammarElement grammarElement) {
        if (grammarElement != null) {
            genLineNo(grammarElement.getLine());
        }
    }

    protected String getLookaheadTestTerm(int i, BitSet bitSet) {
        String strLookaheadString = lookaheadString(i);
        int[] array = bitSet.toArray();
        if (CodeGenerator.elementsAreRange(array)) {
            return getRangeExpression(i, array);
        }
        int iDegree = bitSet.degree();
        if (iDegree == 0) {
            return "true";
        }
        if (iDegree >= this.bitsetTestThreshold) {
            int iMarkBitsetForGen = markBitsetForGen(bitSet);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getBitsetName(iMarkBitsetForGen));
            stringBuffer.append(".member(");
            stringBuffer.append(strLookaheadString);
            stringBuffer.append(")");
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < array.length; i2++) {
            String valueString = getValueString(array[i2]);
            if (i2 > 0) {
                stringBuffer2.append(" || ");
            }
            stringBuffer2.append(strLookaheadString);
            stringBuffer2.append(" == ");
            stringBuffer2.append(valueString);
        }
        return stringBuffer2.toString();
    }

    public String getRangeExpression(int i, int[] iArr) {
        if (!CodeGenerator.elementsAreRange(iArr)) {
            this.antlrTool.panic("getRangeExpression called with non-range");
        }
        int i2 = iArr[0];
        int i3 = iArr[iArr.length - 1];
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("(");
        stringBuffer.append(lookaheadString(i));
        stringBuffer.append(" >= ");
        stringBuffer.append(getValueString(i2));
        stringBuffer.append(" && ");
        stringBuffer.append(lookaheadString(i));
        stringBuffer.append(" <= ");
        stringBuffer.append(getValueString(i3));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public void genLineNo(Token token) {
        if (token != null) {
            genLineNo(token.getLine());
        }
    }

    @Override // antlr.CodeGenerator
    public String getASTCreateString(GrammarAtom grammarAtom, String str) {
        if (grammarAtom != null && grammarAtom.getASTNodeType() != null) {
            this.astTypes.ensureCapacity(grammarAtom.getType());
            this.astTypes.setElementAt(grammarAtom.getASTNodeType(), grammarAtom.getType());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("astFactory->create(");
            stringBuffer.append(str);
            stringBuffer.append(")");
            return stringBuffer.toString();
        }
        boolean z = str.indexOf(44) != -1 ? this.grammar.tokenManager.tokenDefined(str.substring(0, str.indexOf(44))) : false;
        if (this.usingCustomAST) {
            Grammar grammar = this.grammar;
            if ((grammar instanceof TreeWalkerGrammar) && !grammar.tokenManager.tokenDefined(str) && !z) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("astFactory->create(");
                stringBuffer2.append(namespaceAntlr);
                stringBuffer2.append("RefAST(");
                stringBuffer2.append(str);
                stringBuffer2.append("))");
                return stringBuffer2.toString();
            }
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("astFactory->create(");
        stringBuffer3.append(str);
        stringBuffer3.append(")");
        return stringBuffer3.toString();
    }

    protected String getLookaheadTestExpression(Alternative alternative, int i) {
        int i2 = alternative.lookaheadDepth;
        if (i2 == Integer.MAX_VALUE) {
            i2 = this.grammar.maxk;
        }
        if (i == 0) {
            return "true";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("(");
        stringBuffer.append(getLookaheadTestExpression(alternative.cache, i2));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public String getASTCreateString(String str) {
        if (this.usingCustomAST) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.labeledElementASTType);
            stringBuffer.append("(astFactory->create(");
            stringBuffer.append(namespaceAntlr);
            stringBuffer.append("RefAST(");
            stringBuffer.append(str);
            stringBuffer.append(")))");
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("astFactory->create(");
        stringBuffer2.append(str);
        stringBuffer2.append(")");
        return stringBuffer2.toString();
    }

    @Override // antlr.CodeGenerator
    public void gen(ActionElement actionElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genAction(");
            stringBuffer.append(actionElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (actionElement.isSemPred) {
            genSemPred(actionElement.actionText, actionElement.line);
            return;
        }
        if (this.grammar.hasSyntacticPredicate) {
            println("if ( inputState->guessing==0 ) {");
            this.tabs++;
        }
        ActionTransInfo actionTransInfo = new ActionTransInfo();
        String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(actionElement.actionText, actionElement.getLine(), this.currentRule, actionTransInfo);
        if (actionTransInfo.refRuleRoot != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(actionTransInfo.refRuleRoot);
            stringBuffer2.append(" = ");
            stringBuffer2.append(this.labeledElementASTType);
            stringBuffer2.append("(currentAST.root);");
            println(stringBuffer2.toString());
        }
        genLineNo(actionElement);
        printAction(strProcessActionForSpecialSymbols);
        genLineNo2();
        if (actionTransInfo.assignToRoot) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("currentAST.root = ");
            stringBuffer3.append(actionTransInfo.refRuleRoot);
            stringBuffer3.append(";");
            println(stringBuffer3.toString());
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("if ( ");
            stringBuffer4.append(actionTransInfo.refRuleRoot);
            stringBuffer4.append("!=");
            stringBuffer4.append(this.labeledElementASTInit);
            stringBuffer4.append(" &&");
            println(stringBuffer4.toString());
            this.tabs++;
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(actionTransInfo.refRuleRoot);
            stringBuffer5.append("->getFirstChild() != ");
            stringBuffer5.append(this.labeledElementASTInit);
            stringBuffer5.append(" )");
            println(stringBuffer5.toString());
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("  currentAST.child = ");
            stringBuffer6.append(actionTransInfo.refRuleRoot);
            stringBuffer6.append("->getFirstChild();");
            println(stringBuffer6.toString());
            this.tabs--;
            println("else");
            this.tabs++;
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("currentAST.child = ");
            stringBuffer7.append(actionTransInfo.refRuleRoot);
            stringBuffer7.append(";");
            println(stringBuffer7.toString());
            this.tabs--;
            println("currentAST.advanceChildToEnd();");
        }
        if (this.grammar.hasSyntacticPredicate) {
            this.tabs--;
            println("}");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(AlternativeBlock alternativeBlock) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen(");
            stringBuffer.append(alternativeBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        println("{");
        genBlockPreamble(alternativeBlock);
        genBlockInitAction(alternativeBlock);
        String str = this.currentASTResult;
        if (alternativeBlock.getLabel() != null) {
            this.currentASTResult = alternativeBlock.getLabel();
        }
        this.grammar.theLLkAnalyzer.deterministic(alternativeBlock);
        genBlockFinish(genCommonBlock(alternativeBlock, true), this.throwNoViable);
        println("}");
        this.currentASTResult = str;
    }

    @Override // antlr.CodeGenerator
    public void gen(BlockEndElement blockEndElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genRuleEnd(");
            stringBuffer.append(blockEndElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(CharLiteralElement charLiteralElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genChar(");
            stringBuffer.append(charLiteralElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (!(this.grammar instanceof LexerGrammar)) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("cannot ref character literals in grammar: ");
            stringBuffer2.append(charLiteralElement);
            tool.error(stringBuffer2.toString());
        }
        if (charLiteralElement.getLabel() != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(charLiteralElement.getLabel());
            stringBuffer3.append(" = ");
            stringBuffer3.append(this.lt1Value);
            stringBuffer3.append(";");
            println(stringBuffer3.toString());
        }
        boolean z = this.saveText;
        boolean z2 = z && charLiteralElement.getAutoGenType() == 1;
        this.saveText = z2;
        if (!z2 || charLiteralElement.getAutoGenType() == 3) {
            println("_saveIndex = text.length();");
        }
        print(charLiteralElement.not ? "matchNot(" : "match(");
        _print(convertJavaToCppString(charLiteralElement.atomText, true));
        _println(");");
        if (!this.saveText || charLiteralElement.getAutoGenType() == 3) {
            println("text.erase(_saveIndex);");
        }
        this.saveText = z;
    }

    @Override // antlr.CodeGenerator
    public void gen(CharRangeElement charRangeElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genCharRangeElement(");
            stringBuffer.append(charRangeElement.beginText);
            stringBuffer.append("..");
            stringBuffer.append(charRangeElement.endText);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (!(this.grammar instanceof LexerGrammar)) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("cannot ref character range in grammar: ");
            stringBuffer2.append(charRangeElement);
            tool.error(stringBuffer2.toString());
        }
        if (charRangeElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(charRangeElement.getLabel());
            stringBuffer3.append(" = ");
            stringBuffer3.append(this.lt1Value);
            stringBuffer3.append(";");
            println(stringBuffer3.toString());
        }
        boolean z = (this.grammar instanceof LexerGrammar) && (!this.saveText || charRangeElement.getAutoGenType() == 3);
        if (z) {
            println("_saveIndex=text.length();");
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("matchRange(");
        stringBuffer4.append(convertJavaToCppString(charRangeElement.beginText, true));
        stringBuffer4.append(",");
        stringBuffer4.append(convertJavaToCppString(charRangeElement.endText, true));
        stringBuffer4.append(");");
        println(stringBuffer4.toString());
        if (z) {
            println("text.setLength(_saveIndex);");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(LexerGrammar lexerGrammar) {
        if (lexerGrammar.debuggingOutput) {
            this.semPreds = new Vector();
        }
        if (lexerGrammar.charVocabulary.size() > 256) {
            Tool tool = this.antlrTool;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(lexerGrammar.getFilename());
            stringBuffer.append(": C++ mode does not support more than 8 bit characters (vocabulary size now: ");
            stringBuffer.append(lexerGrammar.charVocabulary.size());
            stringBuffer.append(")");
            tool.warning(stringBuffer.toString());
        }
        setGrammar(lexerGrammar);
        if (!(this.grammar instanceof LexerGrammar)) {
            this.antlrTool.panic("Internal error generating lexer");
        }
        genBody(lexerGrammar);
        genInclude(lexerGrammar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ea */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2 */
    @Override // antlr.CodeGenerator
    public void gen(OneOrMoreBlock oneOrMoreBlock) {
        String string;
        String string2;
        boolean z;
        int i;
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen+(");
            stringBuffer.append(oneOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        println("{ // ( ... )+");
        genBlockPreamble(oneOrMoreBlock);
        if (oneOrMoreBlock.getLabel() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("_cnt_");
            stringBuffer2.append(oneOrMoreBlock.getLabel());
            string = stringBuffer2.toString();
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("_cnt");
            stringBuffer3.append(oneOrMoreBlock.ID);
            string = stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("int ");
        stringBuffer4.append(string);
        stringBuffer4.append("=0;");
        println(stringBuffer4.toString());
        if (oneOrMoreBlock.getLabel() != null) {
            string2 = oneOrMoreBlock.getLabel();
        } else {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("_loop");
            stringBuffer5.append(oneOrMoreBlock.ID);
            string2 = stringBuffer5.toString();
        }
        println("for (;;) {");
        this.tabs++;
        genBlockInitAction(oneOrMoreBlock);
        String str = this.currentASTResult;
        if (oneOrMoreBlock.getLabel() != null) {
            this.currentASTResult = oneOrMoreBlock.getLabel();
        }
        this.grammar.theLLkAnalyzer.deterministic(oneOrMoreBlock);
        int i2 = this.grammar.maxk;
        if (!oneOrMoreBlock.greedy && (i = oneOrMoreBlock.exitLookaheadDepth) <= i2 && oneOrMoreBlock.exitCache[i].containsEpsilon()) {
            i2 = oneOrMoreBlock.exitLookaheadDepth;
        } else {
            z = !oneOrMoreBlock.greedy && oneOrMoreBlock.exitLookaheadDepth == Integer.MAX_VALUE;
            if (z) {
                if (!this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("nongreedy (...)+ loop; exit depth is ");
                    stringBuffer6.append(oneOrMoreBlock.exitLookaheadDepth);
                    printStream2.println(stringBuffer6.toString());
                }
                String lookaheadTestExpression = getLookaheadTestExpression(oneOrMoreBlock.exitCache, i2);
                println("// nongreedy exit test");
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("if ( ");
                stringBuffer7.append(string);
                stringBuffer7.append(">=1 && ");
                stringBuffer7.append(lookaheadTestExpression);
                stringBuffer7.append(") goto ");
                stringBuffer7.append(string2);
                stringBuffer7.append(";");
                println(stringBuffer7.toString());
            }
            CppBlockFinishingInfo cppBlockFinishingInfoGenCommonBlock = genCommonBlock(oneOrMoreBlock, false);
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("if ( ");
            stringBuffer8.append(string);
            stringBuffer8.append(">=1 ) { goto ");
            stringBuffer8.append(string2);
            stringBuffer8.append("; } else {");
            stringBuffer8.append(this.throwNoViable);
            stringBuffer8.append("}");
            genBlockFinish(cppBlockFinishingInfoGenCommonBlock, stringBuffer8.toString());
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(string);
            stringBuffer9.append("++;");
            println(stringBuffer9.toString());
            this.tabs--;
            println("}");
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append(string2);
            stringBuffer10.append(":;");
            println(stringBuffer10.toString());
            println("}  // ( ... )+");
            this.currentASTResult = str;
        }
        if (z) {
            if (!this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer11 = new StringBuffer();
                stringBuffer11.append("nongreedy (...)+ loop; exit depth is ");
                stringBuffer11.append(oneOrMoreBlock.exitLookaheadDepth);
                printStream3.println(stringBuffer11.toString());
            } else {
                PrintStream printStream4 = System.out;
                StringBuffer stringBuffer12 = new StringBuffer();
                stringBuffer12.append("nongreedy (...)+ loop; exit depth is ");
                stringBuffer12.append(oneOrMoreBlock.exitLookaheadDepth);
                printStream4.println(stringBuffer12.toString());
            }
            String lookaheadTestExpression2 = getLookaheadTestExpression(oneOrMoreBlock.exitCache, i2);
            println("// nongreedy exit test");
            StringBuffer stringBuffer13 = new StringBuffer();
            stringBuffer13.append("if ( ");
            stringBuffer13.append(string);
            stringBuffer13.append(">=1 && ");
            stringBuffer13.append(lookaheadTestExpression2);
            stringBuffer13.append(") goto ");
            stringBuffer13.append(string2);
            stringBuffer13.append(";");
            println(stringBuffer13.toString());
        }
        CppBlockFinishingInfo cppBlockFinishingInfoGenCommonBlock2 = genCommonBlock(oneOrMoreBlock, false);
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append("if ( ");
        stringBuffer14.append(string);
        stringBuffer14.append(">=1 ) { goto ");
        stringBuffer14.append(string2);
        stringBuffer14.append("; } else {");
        stringBuffer14.append(this.throwNoViable);
        stringBuffer14.append("}");
        genBlockFinish(cppBlockFinishingInfoGenCommonBlock2, stringBuffer14.toString());
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(string);
        stringBuffer15.append("++;");
        println(stringBuffer15.toString());
        this.tabs--;
        println("}");
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append(string2);
        stringBuffer16.append(":;");
        println(stringBuffer16.toString());
        println("}  // ( ... )+");
        this.currentASTResult = str;
    }

    public void genInclude(ParserGrammar parserGrammar) {
        String strStripFrontBack;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".hpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#ifndef INC_");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append("_hpp_");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("#define INC_");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append("_hpp_");
        println(stringBuffer3.toString());
        println("");
        printHeaderAction(preIncludeHpp);
        println("#include <antlr/config.hpp>");
        genHeader(this.outputFile);
        println("#include <antlr/TokenStream.hpp>");
        println("#include <antlr/TokenBuffer.hpp>");
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("#include \"");
        stringBuffer4.append(this.grammar.tokenManager.getName());
        stringBuffer4.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer4.append(".hpp\"");
        println(stringBuffer4.toString());
        Grammar grammar = this.grammar;
        String string2 = grammar.superClass;
        if (string2 != null) {
            println("\n// Include correct superclass header with a header statement for example:");
            println("// header \"post_include_hpp\" {");
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("// #include \"");
            stringBuffer5.append(string2);
            stringBuffer5.append(".hpp\"");
            println(stringBuffer5.toString());
            println("// }");
            println("// Or....");
            println("// header {");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("// #include \"");
            stringBuffer6.append(string2);
            stringBuffer6.append(".hpp\"");
            println(stringBuffer6.toString());
            println("// }\n");
        } else {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("#include <antlr/");
            stringBuffer7.append(superClass);
            stringBuffer7.append(".hpp>");
            println(stringBuffer7.toString());
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(namespaceAntlr);
            stringBuffer8.append(superClass);
            string2 = stringBuffer8.toString();
        }
        println("");
        printHeaderAction(postIncludeHpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printHeaderAction("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("class CUSTOM_API ");
        stringBuffer9.append(this.grammar.getClassName());
        stringBuffer9.append(" : public ");
        stringBuffer9.append(string2);
        print(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(", public ");
        stringBuffer10.append(this.grammar.tokenManager.getName());
        stringBuffer10.append(CodeGenerator.TokenTypesFileSuffix);
        println(stringBuffer10.toString());
        Token token = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token != null && (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(", ");
            stringBuffer11.append(strStripFrontBack);
            print(stringBuffer11.toString());
        }
        println("{");
        if (this.grammar.debuggingOutput) {
            println("public: static const char* _ruleNames[];");
        }
        Token token2 = this.grammar.classMemberAction;
        if (token2 != null) {
            genLineNo(token2.getLine());
            print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
            genLineNo2();
        }
        println("public:");
        this.tabs = 1;
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append("void initializeASTFactory( ");
        stringBuffer12.append(namespaceAntlr);
        stringBuffer12.append("ASTFactory& factory );");
        println(stringBuffer12.toString());
        this.tabs = 0;
        if (this.noConstructors) {
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
        }
        println("protected:");
        this.tabs = 1;
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append(this.grammar.getClassName());
        stringBuffer13.append("(");
        stringBuffer13.append(namespaceAntlr);
        stringBuffer13.append("TokenBuffer& tokenBuf, int k);");
        println(stringBuffer13.toString());
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append(this.grammar.getClassName());
        stringBuffer14.append("(");
        stringBuffer14.append(namespaceAntlr);
        stringBuffer14.append("TokenBuffer& tokenBuf);");
        println(stringBuffer14.toString());
        this.tabs = 0;
        println("protected:");
        this.tabs = 1;
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(this.grammar.getClassName());
        stringBuffer15.append("(");
        stringBuffer15.append(namespaceAntlr);
        stringBuffer15.append("TokenStream& lexer, int k);");
        println(stringBuffer15.toString());
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append(this.grammar.getClassName());
        stringBuffer16.append("(");
        stringBuffer16.append(namespaceAntlr);
        stringBuffer16.append("TokenStream& lexer);");
        println(stringBuffer16.toString());
        StringBuffer stringBuffer17 = new StringBuffer();
        stringBuffer17.append(this.grammar.getClassName());
        stringBuffer17.append("(const ");
        stringBuffer17.append(namespaceAntlr);
        stringBuffer17.append("ParserSharedInputState& state);");
        println(stringBuffer17.toString());
        if (this.noConstructors) {
            this.tabs = 0;
            println("// constructor creation turned of with 'noConstructor' option");
            println("#endif");
            this.tabs = 1;
        }
        println("int getNumTokens() const");
        println("{");
        this.tabs++;
        StringBuffer stringBuffer18 = new StringBuffer();
        stringBuffer18.append("return ");
        stringBuffer18.append(this.grammar.getClassName());
        stringBuffer18.append("::NUM_TOKENS;");
        println(stringBuffer18.toString());
        this.tabs--;
        println("}");
        println("const char* getTokenName( int type ) const");
        println("{");
        this.tabs++;
        println("if( type > getNumTokens() ) return 0;");
        StringBuffer stringBuffer19 = new StringBuffer();
        stringBuffer19.append("return ");
        stringBuffer19.append(this.grammar.getClassName());
        stringBuffer19.append("::tokenNames[type];");
        println(stringBuffer19.toString());
        this.tabs--;
        println("}");
        println("const char* const* getTokenNames() const");
        println("{");
        this.tabs++;
        StringBuffer stringBuffer20 = new StringBuffer();
        stringBuffer20.append("return ");
        stringBuffer20.append(this.grammar.getClassName());
        stringBuffer20.append("::tokenNames;");
        println(stringBuffer20.toString());
        this.tabs--;
        println("}");
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol;
                genRuleHeader(ruleSymbol, ruleSymbol.references.size() == 0);
            }
            exitIfError();
        }
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        StringBuffer stringBuffer21 = new StringBuffer();
        stringBuffer21.append(namespaceAntlr);
        stringBuffer21.append("RefAST getAST()");
        println(stringBuffer21.toString());
        println("{");
        if (this.usingCustomAST) {
            this.tabs++;
            StringBuffer stringBuffer22 = new StringBuffer();
            stringBuffer22.append("return ");
            stringBuffer22.append(namespaceAntlr);
            stringBuffer22.append("RefAST(returnAST);");
            println(stringBuffer22.toString());
            this.tabs--;
        } else {
            this.tabs++;
            println("return returnAST;");
            this.tabs--;
        }
        println("}");
        println("");
        this.tabs = 0;
        println("protected:");
        this.tabs = 1;
        StringBuffer stringBuffer23 = new StringBuffer();
        stringBuffer23.append(this.labeledElementASTType);
        stringBuffer23.append(" returnAST;");
        println(stringBuffer23.toString());
        this.tabs = 0;
        println("private:");
        this.tabs = 1;
        println("static const char* tokenNames[];");
        _println("#ifndef NO_STATIC_CONSTS");
        StringBuffer stringBuffer24 = new StringBuffer();
        stringBuffer24.append("static const int NUM_TOKENS = ");
        stringBuffer24.append(this.grammar.tokenManager.getVocabulary().size());
        stringBuffer24.append(";");
        println(stringBuffer24.toString());
        _println("#else");
        println("enum {");
        StringBuffer stringBuffer25 = new StringBuffer();
        stringBuffer25.append("\tNUM_TOKENS = ");
        stringBuffer25.append(this.grammar.tokenManager.getVocabulary().size());
        println(stringBuffer25.toString());
        println("};");
        _println("#endif");
        genBitsetsHeader(this.bitsetsUsed, this.grammar.tokenManager.maxTokenType());
        if (this.grammar.debuggingOutput) {
            println("static const char* _semPredNames[];");
        }
        this.tabs = 0;
        println("};");
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        StringBuffer stringBuffer26 = new StringBuffer();
        stringBuffer26.append("#endif /*INC_");
        stringBuffer26.append(this.grammar.getClassName());
        stringBuffer26.append("_hpp_*/");
        println(stringBuffer26.toString());
        this.currentOutput.close();
        this.currentOutput = null;
    }

    public void genBody(ParserGrammar parserGrammar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".cpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        genHeader(this.outputFile);
        printHeaderAction(preIncludeCpp);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#include \"");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(".hpp\"");
        println(stringBuffer2.toString());
        println("#include <antlr/NoViableAltException.hpp>");
        println("#include <antlr/SemanticException.hpp>");
        println("#include <antlr/ASTFactory.hpp>");
        printHeaderAction(postIncludeCpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printAction(this.grammar.preambleAction);
        Grammar grammar = this.grammar;
        String string2 = grammar.superClass;
        if (string2 == null) {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(namespaceAntlr);
            stringBuffer3.append(superClass);
            string2 = stringBuffer3.toString();
        }
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("const char* ");
            stringBuffer4.append(this.grammar.getClassName());
            stringBuffer4.append("::_ruleNames[] = {");
            println(stringBuffer4.toString());
            this.tabs++;
            Enumeration enumerationElements = this.grammar.rules.elements();
            while (enumerationElements.hasMoreElements()) {
                GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
                if (grammarSymbol instanceof RuleSymbol) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append("\"");
                    stringBuffer5.append(((RuleSymbol) grammarSymbol).getId());
                    stringBuffer5.append("\",");
                    println(stringBuffer5.toString());
                }
            }
            println("0");
            this.tabs--;
            println("};");
        }
        if (this.noConstructors) {
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
        }
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append(this.grammar.getClassName());
        stringBuffer6.append("::");
        stringBuffer6.append(this.grammar.getClassName());
        print(stringBuffer6.toString());
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append("(");
        stringBuffer7.append(namespaceAntlr);
        stringBuffer7.append("TokenBuffer& tokenBuf, int k)");
        println(stringBuffer7.toString());
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append(": ");
        stringBuffer8.append(string2);
        stringBuffer8.append("(tokenBuf,k)");
        println(stringBuffer8.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append(this.grammar.getClassName());
        stringBuffer9.append("::");
        stringBuffer9.append(this.grammar.getClassName());
        print(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append("(");
        stringBuffer10.append(namespaceAntlr);
        stringBuffer10.append("TokenBuffer& tokenBuf)");
        println(stringBuffer10.toString());
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append(": ");
        stringBuffer11.append(string2);
        stringBuffer11.append("(tokenBuf,");
        stringBuffer11.append(this.grammar.maxk);
        stringBuffer11.append(")");
        println(stringBuffer11.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append(this.grammar.getClassName());
        stringBuffer12.append("::");
        stringBuffer12.append(this.grammar.getClassName());
        print(stringBuffer12.toString());
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append("(");
        stringBuffer13.append(namespaceAntlr);
        stringBuffer13.append("TokenStream& lexer, int k)");
        println(stringBuffer13.toString());
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append(": ");
        stringBuffer14.append(string2);
        stringBuffer14.append("(lexer,k)");
        println(stringBuffer14.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(this.grammar.getClassName());
        stringBuffer15.append("::");
        stringBuffer15.append(this.grammar.getClassName());
        print(stringBuffer15.toString());
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append("(");
        stringBuffer16.append(namespaceAntlr);
        stringBuffer16.append("TokenStream& lexer)");
        println(stringBuffer16.toString());
        StringBuffer stringBuffer17 = new StringBuffer();
        stringBuffer17.append(": ");
        stringBuffer17.append(string2);
        stringBuffer17.append("(lexer,");
        stringBuffer17.append(this.grammar.maxk);
        stringBuffer17.append(")");
        println(stringBuffer17.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer18 = new StringBuffer();
        stringBuffer18.append(this.grammar.getClassName());
        stringBuffer18.append("::");
        stringBuffer18.append(this.grammar.getClassName());
        print(stringBuffer18.toString());
        StringBuffer stringBuffer19 = new StringBuffer();
        stringBuffer19.append("(const ");
        stringBuffer19.append(namespaceAntlr);
        stringBuffer19.append("ParserSharedInputState& state)");
        println(stringBuffer19.toString());
        StringBuffer stringBuffer20 = new StringBuffer();
        stringBuffer20.append(": ");
        stringBuffer20.append(string2);
        stringBuffer20.append("(state,");
        stringBuffer20.append(this.grammar.maxk);
        stringBuffer20.append(")");
        println(stringBuffer20.toString());
        println("{");
        println("}");
        println("");
        if (this.noConstructors) {
            println("// constructor creation turned of with 'noConstructor' option");
            println("#endif");
        }
        this.astTypes = new Vector();
        Enumeration enumerationElements2 = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements2.hasMoreElements()) {
            GrammarSymbol grammarSymbol2 = (GrammarSymbol) enumerationElements2.nextElement();
            if (grammarSymbol2 instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol2;
                boolean z = ruleSymbol.references.size() == 0;
                StringBuffer stringBuffer21 = new StringBuffer();
                stringBuffer21.append(this.grammar.getClassName());
                stringBuffer21.append("::");
                genRule(ruleSymbol, z, i, stringBuffer21.toString());
                i++;
            }
            exitIfError();
        }
        genInitFactory(parserGrammar);
        StringBuffer stringBuffer22 = new StringBuffer();
        stringBuffer22.append(this.grammar.getClassName());
        stringBuffer22.append("::");
        genTokenStrings(stringBuffer22.toString());
        Vector vector = this.bitsetsUsed;
        int iMaxTokenType = this.grammar.tokenManager.maxTokenType();
        StringBuffer stringBuffer23 = new StringBuffer();
        stringBuffer23.append(this.grammar.getClassName());
        stringBuffer23.append("::");
        genBitsets(vector, iMaxTokenType, stringBuffer23.toString());
        if (this.grammar.debuggingOutput) {
            StringBuffer stringBuffer24 = new StringBuffer();
            stringBuffer24.append(this.grammar.getClassName());
            stringBuffer24.append("::");
            genSemPredMap(stringBuffer24.toString());
        }
        println("");
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public void gen(ParserGrammar parserGrammar) {
        if (parserGrammar.debuggingOutput) {
            this.semPreds = new Vector();
        }
        setGrammar(parserGrammar);
        if (!(this.grammar instanceof ParserGrammar)) {
            this.antlrTool.panic("Internal error generating parser");
        }
        genBody(parserGrammar);
        genInclude(parserGrammar);
    }

    @Override // antlr.CodeGenerator
    public void gen(RuleRefElement ruleRefElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genRR(");
            stringBuffer.append(ruleRefElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        RuleSymbol ruleSymbol = (RuleSymbol) this.grammar.getSymbol(ruleRefElement.targetRule);
        if (ruleSymbol != null && ruleSymbol.isDefined()) {
            genErrorTryForElement(ruleRefElement);
            if ((this.grammar instanceof TreeWalkerGrammar) && ruleRefElement.getLabel() != null && this.syntacticPredLevel == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(ruleRefElement.getLabel());
                stringBuffer2.append(" = (_t == ASTNULL) ? ");
                stringBuffer2.append(this.labeledElementASTInit);
                stringBuffer2.append(" : ");
                stringBuffer2.append(this.lt1Value);
                stringBuffer2.append(";");
                println(stringBuffer2.toString());
            }
            if ((this.grammar instanceof LexerGrammar) && (!this.saveText || ruleRefElement.getAutoGenType() == 3)) {
                println("_saveIndex = text.length();");
            }
            printTabs();
            if (ruleRefElement.idAssign != null) {
                if (ruleSymbol.block.returnAction == null) {
                    Tool tool = this.antlrTool;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Rule '");
                    stringBuffer3.append(ruleRefElement.targetRule);
                    stringBuffer3.append("' has no return type");
                    tool.warning(stringBuffer3.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
                }
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(ruleRefElement.idAssign);
                stringBuffer4.append("=");
                _print(stringBuffer4.toString());
            } else if (!(this.grammar instanceof LexerGrammar) && this.syntacticPredLevel == 0 && ruleSymbol.block.returnAction != null) {
                Tool tool2 = this.antlrTool;
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("Rule '");
                stringBuffer5.append(ruleRefElement.targetRule);
                stringBuffer5.append("' returns a value");
                tool2.warning(stringBuffer5.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
            }
            GenRuleInvocation(ruleRefElement);
            if ((this.grammar instanceof LexerGrammar) && (!this.saveText || ruleRefElement.getAutoGenType() == 3)) {
                println("text.erase(_saveIndex);");
            }
            if (this.syntacticPredLevel == 0) {
                Grammar grammar = this.grammar;
                boolean z = grammar.hasSyntacticPredicate && ((grammar.buildAST && ruleRefElement.getLabel() != null) || (this.genAST && ruleRefElement.getAutoGenType() == 1));
                if (z) {
                    println("if (inputState->guessing==0) {");
                    this.tabs++;
                }
                if (this.grammar.buildAST && ruleRefElement.getLabel() != null) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(ruleRefElement.getLabel());
                    stringBuffer6.append("_AST = returnAST;");
                    println(stringBuffer6.toString());
                }
                if (this.genAST) {
                    int autoGenType = ruleRefElement.getAutoGenType();
                    if (autoGenType != 1) {
                        if (autoGenType == 2) {
                            this.antlrTool.error("Internal: encountered ^ after rule reference");
                        }
                    } else if (this.usingCustomAST) {
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("astFactory->addASTChild(currentAST, ");
                        stringBuffer7.append(namespaceAntlr);
                        stringBuffer7.append("RefAST(returnAST));");
                        println(stringBuffer7.toString());
                    } else {
                        println("astFactory->addASTChild( currentAST, returnAST );");
                    }
                }
                if ((this.grammar instanceof LexerGrammar) && ruleRefElement.getLabel() != null) {
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append(ruleRefElement.getLabel());
                    stringBuffer8.append("=_returnToken;");
                    println(stringBuffer8.toString());
                }
                if (z) {
                    this.tabs--;
                    println("}");
                }
            }
            genErrorCatchForElement(ruleRefElement);
            return;
        }
        Tool tool3 = this.antlrTool;
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("Rule '");
        stringBuffer9.append(ruleRefElement.targetRule);
        stringBuffer9.append("' is not defined");
        tool3.error(stringBuffer9.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062 */
    @Override // antlr.CodeGenerator
    public void gen(StringLiteralElement stringLiteralElement) {
        boolean z;
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genString(");
            stringBuffer.append(stringLiteralElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (stringLiteralElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(stringLiteralElement.getLabel());
            stringBuffer2.append(" = ");
            stringBuffer2.append(this.lt1Value);
            stringBuffer2.append(";");
            println(stringBuffer2.toString());
        }
        genElementAST(stringLiteralElement);
        boolean z2 = this.saveText;
        if (z2) {
            z = stringLiteralElement.getAutoGenType() == 1;
        }
        this.saveText = z;
        genMatch(stringLiteralElement);
        this.saveText = z2;
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = _t->getNextSibling();");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(TokenRangeElement tokenRangeElement) {
        genErrorTryForElement(tokenRangeElement);
        if (tokenRangeElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(tokenRangeElement.getLabel());
            stringBuffer.append(" = ");
            stringBuffer.append(this.lt1Value);
            stringBuffer.append(";");
            println(stringBuffer.toString());
        }
        genElementAST(tokenRangeElement);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("matchRange(");
        stringBuffer2.append(tokenRangeElement.beginText);
        stringBuffer2.append(",");
        stringBuffer2.append(tokenRangeElement.endText);
        stringBuffer2.append(");");
        println(stringBuffer2.toString());
        genErrorCatchForElement(tokenRangeElement);
    }

    @Override // antlr.CodeGenerator
    public void gen(TokenRefElement tokenRefElement) {
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genTokenRef(");
            stringBuffer.append(tokenRefElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (this.grammar instanceof LexerGrammar) {
            this.antlrTool.panic("Token reference found in lexer");
        }
        genErrorTryForElement(tokenRefElement);
        if (tokenRefElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(tokenRefElement.getLabel());
            stringBuffer2.append(" = ");
            stringBuffer2.append(this.lt1Value);
            stringBuffer2.append(";");
            println(stringBuffer2.toString());
        }
        genElementAST(tokenRefElement);
        genMatch(tokenRefElement);
        genErrorCatchForElement(tokenRefElement);
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = _t->getNextSibling();");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeElement treeElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.labeledElementType);
        stringBuffer.append(" __t");
        stringBuffer.append(treeElement.ID);
        stringBuffer.append(" = _t;");
        println(stringBuffer.toString());
        if (treeElement.root.getLabel() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(treeElement.root.getLabel());
            stringBuffer2.append(" = (_t == ASTNULL) ? ");
            stringBuffer2.append(this.labeledElementASTInit);
            stringBuffer2.append(" : _t;");
            println(stringBuffer2.toString());
        }
        if (treeElement.root.getAutoGenType() == 3) {
            this.antlrTool.error("Suffixing a root node with '!' is not implemented", this.grammar.getFilename(), treeElement.getLine(), treeElement.getColumn());
            treeElement.root.setAutoGenType(1);
        }
        if (treeElement.root.getAutoGenType() == 2) {
            this.antlrTool.warning("Suffixing a root node with '^' is redundant; already a root", this.grammar.getFilename(), treeElement.getLine(), treeElement.getColumn());
            treeElement.root.setAutoGenType(1);
        }
        genElementAST(treeElement.root);
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(namespaceAntlr);
            stringBuffer3.append("ASTPair __currentAST");
            stringBuffer3.append(treeElement.ID);
            stringBuffer3.append(" = currentAST;");
            println(stringBuffer3.toString());
            println("currentAST.root = currentAST.child;");
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("currentAST.child = ");
            stringBuffer4.append(this.labeledElementASTInit);
            stringBuffer4.append(";");
            println(stringBuffer4.toString());
        }
        GrammarAtom grammarAtom = treeElement.root;
        if (grammarAtom instanceof WildcardElement) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("if ( _t == ASTNULL ) throw ");
            stringBuffer5.append(namespaceAntlr);
            stringBuffer5.append("MismatchedTokenException();");
            println(stringBuffer5.toString());
        } else {
            genMatch(grammarAtom);
        }
        println("_t = _t->getFirstChild();");
        for (int i = 0; i < treeElement.getAlternatives().size(); i++) {
            for (AlternativeElement alternativeElement = treeElement.getAlternativeAt(i).head; alternativeElement != null; alternativeElement = alternativeElement.next) {
                alternativeElement.generate();
            }
        }
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("currentAST = __currentAST");
            stringBuffer6.append(treeElement.ID);
            stringBuffer6.append(";");
            println(stringBuffer6.toString());
        }
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append("_t = __t");
        stringBuffer7.append(treeElement.ID);
        stringBuffer7.append(";");
        println(stringBuffer7.toString());
        println("_t = _t->getNextSibling();");
    }

    public void genBody(TreeWalkerGrammar treeWalkerGrammar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".cpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        genHeader(this.outputFile);
        printHeaderAction(preIncludeCpp);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#include \"");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(".hpp\"");
        println(stringBuffer2.toString());
        println("#include <antlr/Token.hpp>");
        println("#include <antlr/AST.hpp>");
        println("#include <antlr/NoViableAltException.hpp>");
        println("#include <antlr/MismatchedTokenException.hpp>");
        println("#include <antlr/SemanticException.hpp>");
        println("#include <antlr/BitSet.hpp>");
        printHeaderAction(postIncludeCpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printAction(this.grammar.preambleAction);
        Grammar grammar = this.grammar;
        if (grammar.superClass == null) {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(namespaceAntlr);
            stringBuffer3.append(superClass);
        }
        if (this.noConstructors) {
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append("::");
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append("()");
        println(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("\t: ");
        stringBuffer5.append(namespaceAntlr);
        stringBuffer5.append("TreeParser() {");
        println(stringBuffer5.toString());
        this.tabs = (this.tabs + 1) - 1;
        println("}");
        if (this.noConstructors) {
            println("// constructor creation turned of with 'noConstructor' option");
            println("#endif");
        }
        println("");
        this.astTypes = new Vector();
        Enumeration enumerationElements = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements.hasMoreElements()) {
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol;
                boolean z = ruleSymbol.references.size() == 0;
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(this.grammar.getClassName());
                stringBuffer6.append("::");
                genRule(ruleSymbol, z, i, stringBuffer6.toString());
                i++;
            }
            exitIfError();
        }
        genInitFactory(this.grammar);
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append(this.grammar.getClassName());
        stringBuffer7.append("::");
        genTokenStrings(stringBuffer7.toString());
        Vector vector = this.bitsetsUsed;
        int iMaxTokenType = this.grammar.tokenManager.maxTokenType();
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append(this.grammar.getClassName());
        stringBuffer8.append("::");
        genBitsets(vector, iMaxTokenType, stringBuffer8.toString());
        println("");
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeWalkerGrammar treeWalkerGrammar) {
        setGrammar(treeWalkerGrammar);
        if (!(this.grammar instanceof TreeWalkerGrammar)) {
            this.antlrTool.panic("Internal error generating tree-walker");
        }
        genBody(treeWalkerGrammar);
        genInclude(treeWalkerGrammar);
    }

    public void genInclude(TreeWalkerGrammar treeWalkerGrammar) {
        String strStripFrontBack;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".hpp");
        String string = stringBuffer.toString();
        this.outputFile = string;
        this.outputLine = 1;
        this.currentOutput = this.antlrTool.openOutputFile(string);
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("#ifndef INC_");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append("_hpp_");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("#define INC_");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append("_hpp_");
        println(stringBuffer3.toString());
        println("");
        printHeaderAction(preIncludeHpp);
        println("#include <antlr/config.hpp>");
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("#include \"");
        stringBuffer4.append(this.grammar.tokenManager.getName());
        stringBuffer4.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer4.append(".hpp\"");
        println(stringBuffer4.toString());
        genHeader(this.outputFile);
        Grammar grammar = this.grammar;
        String string2 = grammar.superClass;
        if (string2 != null) {
            println("\n// Include correct superclass header with a header statement for example:");
            println("// header \"post_include_hpp\" {");
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("// #include \"");
            stringBuffer5.append(string2);
            stringBuffer5.append(".hpp\"");
            println(stringBuffer5.toString());
            println("// }");
            println("// Or....");
            println("// header {");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("// #include \"");
            stringBuffer6.append(string2);
            stringBuffer6.append(".hpp\"");
            println(stringBuffer6.toString());
            println("// }\n");
        } else {
            String superClass = grammar.getSuperClass();
            if (superClass.lastIndexOf(46) != -1) {
                superClass = superClass.substring(superClass.lastIndexOf(46) + 1);
            }
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("#include <antlr/");
            stringBuffer7.append(superClass);
            stringBuffer7.append(".hpp>");
            println(stringBuffer7.toString());
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(namespaceAntlr);
            stringBuffer8.append(superClass);
            string2 = stringBuffer8.toString();
        }
        println("");
        printHeaderAction(postIncludeHpp);
        NameSpace nameSpace2 = nameSpace;
        if (nameSpace2 != null) {
            nameSpace2.emitDeclarations(this.currentOutput);
        }
        printHeaderAction("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("class CUSTOM_API ");
        stringBuffer9.append(this.grammar.getClassName());
        stringBuffer9.append(" : public ");
        stringBuffer9.append(string2);
        print(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(", public ");
        stringBuffer10.append(this.grammar.tokenManager.getName());
        stringBuffer10.append(CodeGenerator.TokenTypesFileSuffix);
        println(stringBuffer10.toString());
        Token token = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token != null && (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(", ");
            stringBuffer11.append(strStripFrontBack);
            print(stringBuffer11.toString());
        }
        println("{");
        Token token2 = this.grammar.classMemberAction;
        if (token2 != null) {
            genLineNo(token2.getLine());
            print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
            genLineNo2();
        }
        this.tabs = 0;
        println("public:");
        if (this.noConstructors) {
            println("#if 0");
            println("// constructor creation turned of with 'noConstructor' option");
        }
        this.tabs = 1;
        StringBuffer stringBuffer12 = new StringBuffer();
        stringBuffer12.append(this.grammar.getClassName());
        stringBuffer12.append("();");
        println(stringBuffer12.toString());
        if (this.noConstructors) {
            this.tabs = 0;
            println("#endif");
            this.tabs = 1;
        }
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append("static void initializeASTFactory( ");
        stringBuffer13.append(namespaceAntlr);
        stringBuffer13.append("ASTFactory& factory );");
        println(stringBuffer13.toString());
        println("int getNumTokens() const");
        println("{");
        this.tabs++;
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append("return ");
        stringBuffer14.append(this.grammar.getClassName());
        stringBuffer14.append("::NUM_TOKENS;");
        println(stringBuffer14.toString());
        this.tabs--;
        println("}");
        println("const char* getTokenName( int type ) const");
        println("{");
        this.tabs++;
        println("if( type > getNumTokens() ) return 0;");
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append("return ");
        stringBuffer15.append(this.grammar.getClassName());
        stringBuffer15.append("::tokenNames[type];");
        println(stringBuffer15.toString());
        this.tabs--;
        println("}");
        println("const char* const* getTokenNames() const");
        println("{");
        this.tabs++;
        StringBuffer stringBuffer16 = new StringBuffer();
        stringBuffer16.append("return ");
        stringBuffer16.append(this.grammar.getClassName());
        stringBuffer16.append("::tokenNames;");
        println(stringBuffer16.toString());
        this.tabs--;
        println("}");
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol;
                genRuleHeader(ruleSymbol, ruleSymbol.references.size() == 0);
            }
            exitIfError();
        }
        this.tabs = 0;
        println("public:");
        this.tabs = 1;
        StringBuffer stringBuffer17 = new StringBuffer();
        stringBuffer17.append(namespaceAntlr);
        stringBuffer17.append("RefAST getAST()");
        println(stringBuffer17.toString());
        println("{");
        if (this.usingCustomAST) {
            this.tabs++;
            StringBuffer stringBuffer18 = new StringBuffer();
            stringBuffer18.append("return ");
            stringBuffer18.append(namespaceAntlr);
            stringBuffer18.append("RefAST(returnAST);");
            println(stringBuffer18.toString());
            this.tabs--;
        } else {
            this.tabs++;
            println("return returnAST;");
            this.tabs--;
        }
        println("}");
        println("");
        this.tabs = 0;
        println("protected:");
        this.tabs = 1;
        StringBuffer stringBuffer19 = new StringBuffer();
        stringBuffer19.append(this.labeledElementASTType);
        stringBuffer19.append(" returnAST;");
        println(stringBuffer19.toString());
        StringBuffer stringBuffer20 = new StringBuffer();
        stringBuffer20.append(this.labeledElementASTType);
        stringBuffer20.append(" _retTree;");
        println(stringBuffer20.toString());
        this.tabs = 0;
        println("private:");
        this.tabs = 1;
        println("static const char* tokenNames[];");
        _println("#ifndef NO_STATIC_CONSTS");
        StringBuffer stringBuffer21 = new StringBuffer();
        stringBuffer21.append("static const int NUM_TOKENS = ");
        stringBuffer21.append(this.grammar.tokenManager.getVocabulary().size());
        stringBuffer21.append(";");
        println(stringBuffer21.toString());
        _println("#else");
        println("enum {");
        StringBuffer stringBuffer22 = new StringBuffer();
        stringBuffer22.append("\tNUM_TOKENS = ");
        stringBuffer22.append(this.grammar.tokenManager.getVocabulary().size());
        println(stringBuffer22.toString());
        println("};");
        _println("#endif");
        genBitsetsHeader(this.bitsetsUsed, this.grammar.tokenManager.maxTokenType());
        this.tabs = 0;
        println("};");
        println("");
        NameSpace nameSpace3 = nameSpace;
        if (nameSpace3 != null) {
            nameSpace3.emitClosures(this.currentOutput);
        }
        StringBuffer stringBuffer23 = new StringBuffer();
        stringBuffer23.append("#endif /*INC_");
        stringBuffer23.append(this.grammar.getClassName());
        stringBuffer23.append("_hpp_*/");
        println(stringBuffer23.toString());
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public void gen(WildcardElement wildcardElement) {
        if (wildcardElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(wildcardElement.getLabel());
            stringBuffer.append(" = ");
            stringBuffer.append(this.lt1Value);
            stringBuffer.append(";");
            println(stringBuffer.toString());
        }
        genElementAST(wildcardElement);
        Grammar grammar = this.grammar;
        if (grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("if ( _t == ");
            stringBuffer2.append(this.labeledElementASTInit);
            stringBuffer2.append(" ) throw ");
            stringBuffer2.append(namespaceAntlr);
            stringBuffer2.append("MismatchedTokenException();");
            println(stringBuffer2.toString());
        } else if (grammar instanceof LexerGrammar) {
            if ((grammar instanceof LexerGrammar) && (!this.saveText || wildcardElement.getAutoGenType() == 3)) {
                println("_saveIndex = text.length();");
            }
            println("matchNot(EOF/*_CHAR*/);");
            if ((this.grammar instanceof LexerGrammar) && (!this.saveText || wildcardElement.getAutoGenType() == 3)) {
                println("text.erase(_saveIndex);");
            }
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("matchNot(");
            stringBuffer3.append(getValueString(1));
            stringBuffer3.append(");");
            println(stringBuffer3.toString());
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = _t->getNextSibling();");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6 */
    @Override // antlr.CodeGenerator
    public void gen(ZeroOrMoreBlock zeroOrMoreBlock) {
        String string;
        boolean z;
        int i;
        if (this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen*(");
            stringBuffer.append(zeroOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        println("{ // ( ... )*");
        genBlockPreamble(zeroOrMoreBlock);
        if (zeroOrMoreBlock.getLabel() != null) {
            string = zeroOrMoreBlock.getLabel();
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("_loop");
            stringBuffer2.append(zeroOrMoreBlock.ID);
            string = stringBuffer2.toString();
        }
        println("for (;;) {");
        this.tabs++;
        genBlockInitAction(zeroOrMoreBlock);
        String str = this.currentASTResult;
        if (zeroOrMoreBlock.getLabel() != null) {
            this.currentASTResult = zeroOrMoreBlock.getLabel();
        }
        this.grammar.theLLkAnalyzer.deterministic(zeroOrMoreBlock);
        int i2 = this.grammar.maxk;
        if (!zeroOrMoreBlock.greedy && (i = zeroOrMoreBlock.exitLookaheadDepth) <= i2 && zeroOrMoreBlock.exitCache[i].containsEpsilon()) {
            i2 = zeroOrMoreBlock.exitLookaheadDepth;
        } else {
            z = !zeroOrMoreBlock.greedy && zeroOrMoreBlock.exitLookaheadDepth == Integer.MAX_VALUE;
            if (z) {
                if (!this.DEBUG_CODE_GENERATOR || this.DEBUG_CPP_CODE_GENERATOR) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("nongreedy (...)* loop; exit depth is ");
                    stringBuffer3.append(zeroOrMoreBlock.exitLookaheadDepth);
                    printStream2.println(stringBuffer3.toString());
                }
                String lookaheadTestExpression = getLookaheadTestExpression(zeroOrMoreBlock.exitCache, i2);
                println("// nongreedy exit test");
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("if (");
                stringBuffer4.append(lookaheadTestExpression);
                stringBuffer4.append(") goto ");
                stringBuffer4.append(string);
                stringBuffer4.append(";");
                println(stringBuffer4.toString());
            }
            CppBlockFinishingInfo cppBlockFinishingInfoGenCommonBlock = genCommonBlock(zeroOrMoreBlock, false);
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("goto ");
            stringBuffer5.append(string);
            stringBuffer5.append(";");
            genBlockFinish(cppBlockFinishingInfoGenCommonBlock, stringBuffer5.toString());
            this.tabs--;
            println("}");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(string);
            stringBuffer6.append(":;");
            println(stringBuffer6.toString());
            println("} // ( ... )*");
            this.currentASTResult = str;
        }
        if (z) {
            if (!this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("nongreedy (...)* loop; exit depth is ");
                stringBuffer7.append(zeroOrMoreBlock.exitLookaheadDepth);
                printStream3.println(stringBuffer7.toString());
            } else {
                PrintStream printStream4 = System.out;
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append("nongreedy (...)* loop; exit depth is ");
                stringBuffer8.append(zeroOrMoreBlock.exitLookaheadDepth);
                printStream4.println(stringBuffer8.toString());
            }
            String lookaheadTestExpression2 = getLookaheadTestExpression(zeroOrMoreBlock.exitCache, i2);
            println("// nongreedy exit test");
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append("if (");
            stringBuffer9.append(lookaheadTestExpression2);
            stringBuffer9.append(") goto ");
            stringBuffer9.append(string);
            stringBuffer9.append(";");
            println(stringBuffer9.toString());
        }
        CppBlockFinishingInfo cppBlockFinishingInfoGenCommonBlock2 = genCommonBlock(zeroOrMoreBlock, false);
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append("goto ");
        stringBuffer10.append(string);
        stringBuffer10.append(";");
        genBlockFinish(cppBlockFinishingInfoGenCommonBlock2, stringBuffer10.toString());
        this.tabs--;
        println("}");
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append(string);
        stringBuffer11.append(":;");
        println(stringBuffer11.toString());
        println("} // ( ... )*");
        this.currentASTResult = str;
    }
}
