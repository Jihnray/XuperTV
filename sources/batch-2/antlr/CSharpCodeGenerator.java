package antlr;

import antlr.actions.csharp.ActionLexer;
import antlr.collections.impl.BitSet;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CSharpCodeGenerator extends CodeGenerator {
    public static final int caseSizeThreshold = 127;
    private Vector astTypes;
    String commonExtraArgs;
    String commonExtraParams;
    String commonLocalVars;
    String currentASTResult;
    RuleBlock currentRule;
    String exceptionThrown;
    String labeledElementASTType;
    String labeledElementInit;
    String labeledElementType;
    String lt1Value;
    private antlr.collections.impl.Vector semPreds;
    String throwNoViable;
    protected static final String NONUNIQUE = new String();
    private static CSharpNameSpace nameSpace = null;
    protected int syntacticPredLevel = 0;
    protected boolean genAST = false;
    protected boolean saveText = false;
    boolean usingCustomAST = false;
    Hashtable treeVariableMap = new Hashtable();
    Hashtable declaredASTVariables = new Hashtable();
    int astVarNumber = 1;
    boolean bSaveIndexCreated = false;

    private void genErrorHandler(ExceptionSpec exceptionSpec) {
        for (int i = 0; i < exceptionSpec.handlers.size(); i++) {
            ExceptionHandler exceptionHandler = (ExceptionHandler) exceptionSpec.handlers.elementAt(i);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("catch (");
            stringBuffer.append(exceptionHandler.exceptionTypeAndName.getText());
            stringBuffer.append(")");
            println(stringBuffer.toString());
            println("{");
            this.tabs++;
            if (this.grammar.hasSyntacticPredicate) {
                println("if (0 == inputState.guessing)");
                println("{");
                this.tabs++;
            }
            printAction(processActionForSpecialSymbols(exceptionHandler.action.getText(), exceptionHandler.action.getLine(), this.currentRule, new ActionTransInfo()));
            if (this.grammar.hasSyntacticPredicate) {
                this.tabs--;
                println("}");
                println("else");
                println("{");
                this.tabs++;
                println("throw;");
                this.tabs--;
                println("}");
            }
            this.tabs--;
            println("}");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen() {
        try {
            Enumeration enumerationElements = this.behavior.grammars.elements();
            while (enumerationElements.hasMoreElements()) {
                Grammar grammar = (Grammar) enumerationElements.nextElement();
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
        String strStripFrontBack;
        String strStripFrontBack2;
        setupOutput(this.grammar.getClassName());
        this.genAST = false;
        this.saveText = true;
        this.tabs = 0;
        genHeader();
        println(this.behavior.getHeaderAction(""));
        CSharpNameSpace cSharpNameSpace = nameSpace;
        if (cSharpNameSpace != null) {
            cSharpNameSpace.emitDeclarations(this.currentOutput);
        }
        this.tabs++;
        println("// Generate header specific to lexer CSharp file");
        println("using System;");
        println("using Stream                          = System.IO.Stream;");
        println("using TextReader                      = System.IO.TextReader;");
        println("using Hashtable                       = System.Collections.Hashtable;");
        println("using Comparer                        = System.Collections.Comparer;");
        if (!lexerGrammar.caseSensitiveLiterals) {
            println("using CaseInsensitiveHashCodeProvider = System.Collections.CaseInsensitiveHashCodeProvider;");
            println("using CaseInsensitiveComparer         = System.Collections.CaseInsensitiveComparer;");
        }
        println("");
        println("using TokenStreamException            = antlr.TokenStreamException;");
        println("using TokenStreamIOException          = antlr.TokenStreamIOException;");
        println("using TokenStreamRecognitionException = antlr.TokenStreamRecognitionException;");
        println("using CharStreamException             = antlr.CharStreamException;");
        println("using CharStreamIOException           = antlr.CharStreamIOException;");
        println("using ANTLRException                  = antlr.ANTLRException;");
        println("using CharScanner                     = antlr.CharScanner;");
        println("using InputBuffer                     = antlr.InputBuffer;");
        println("using ByteBuffer                      = antlr.ByteBuffer;");
        println("using CharBuffer                      = antlr.CharBuffer;");
        println("using Token                           = antlr.Token;");
        println("using CommonToken                     = antlr.CommonToken;");
        println("using SemanticException               = antlr.SemanticException;");
        println("using RecognitionException            = antlr.RecognitionException;");
        println("using NoViableAltForCharException     = antlr.NoViableAltForCharException;");
        println("using MismatchedCharException         = antlr.MismatchedCharException;");
        println("using TokenStream                     = antlr.TokenStream;");
        println("using LexerSharedInputState           = antlr.LexerSharedInputState;");
        println("using BitSet                          = antlr.collections.impl.BitSet;");
        println(this.grammar.preambleAction.getText());
        String string = this.grammar.superClass;
        if (string == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("antlr.");
            stringBuffer.append(this.grammar.getSuperClass());
            string = stringBuffer.toString();
        }
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        Token token = (Token) this.grammar.options.get("classHeaderPrefix");
        if (token == null || (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) == null) {
            print("public ");
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(strStripFrontBack);
            stringBuffer2.append(" ");
            print(stringBuffer2.toString());
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("class ");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append(" : ");
        stringBuffer3.append(string);
        print(stringBuffer3.toString());
        println(", TokenStream");
        Token token2 = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token2 != null && (strStripFrontBack2 = StringUtils.stripFrontBack(token2.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(", ");
            stringBuffer4.append(strStripFrontBack2);
            print(stringBuffer4.toString());
        }
        println(" {");
        this.tabs++;
        genTokenDefinitions(this.grammar.tokenManager);
        print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("public ");
        stringBuffer5.append(this.grammar.getClassName());
        stringBuffer5.append("(Stream ins) : this(new ByteBuffer(ins))");
        println(stringBuffer5.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append("public ");
        stringBuffer6.append(this.grammar.getClassName());
        stringBuffer6.append("(TextReader r) : this(new CharBuffer(r))");
        println(stringBuffer6.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append("public ");
        stringBuffer7.append(this.grammar.getClassName());
        stringBuffer7.append("(InputBuffer ib)");
        print(stringBuffer7.toString());
        if (this.grammar.debuggingOutput) {
            println(" : this(new LexerSharedInputState(new antlr.debug.DebuggingInputBuffer(ib)))");
        } else {
            println(" : this(new LexerSharedInputState(ib))");
        }
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append("public ");
        stringBuffer8.append(this.grammar.getClassName());
        stringBuffer8.append("(LexerSharedInputState state) : base(state)");
        println(stringBuffer8.toString());
        println("{");
        this.tabs++;
        println("initialize();");
        this.tabs--;
        println("}");
        println("private void initialize()");
        println("{");
        this.tabs++;
        if (this.grammar.debuggingOutput) {
            println("ruleNames  = _ruleNames;");
            println("semPredNames = _semPredNames;");
            println("setupDebugging();");
        }
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("caseSensitiveLiterals = ");
        stringBuffer9.append(lexerGrammar.caseSensitiveLiterals);
        stringBuffer9.append(";");
        println(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append("setCaseSensitive(");
        stringBuffer10.append(lexerGrammar.caseSensitive);
        stringBuffer10.append(");");
        println(stringBuffer10.toString());
        if (lexerGrammar.caseSensitiveLiterals) {
            println("literals = new Hashtable(100, (float) 0.4, null, Comparer.Default);");
        } else {
            println("literals = new Hashtable(100, (float) 0.4, CaseInsensitiveHashCodeProvider.Default, CaseInsensitiveComparer.Default);");
        }
        Enumeration tokenSymbolKeys = this.grammar.tokenManager.getTokenSymbolKeys();
        while (tokenSymbolKeys.hasMoreElements()) {
            String str2 = (String) tokenSymbolKeys.nextElement();
            if (str2.charAt(0) == '\"') {
                TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(str2);
                if (tokenSymbol instanceof StringLiteralSymbol) {
                    StringLiteralSymbol stringLiteralSymbol = (StringLiteralSymbol) tokenSymbol;
                    StringBuffer stringBuffer11 = new StringBuffer();
                    stringBuffer11.append("literals.Add(");
                    stringBuffer11.append(stringLiteralSymbol.getId());
                    stringBuffer11.append(", ");
                    stringBuffer11.append(stringLiteralSymbol.getTokenType());
                    stringBuffer11.append(");");
                    println(stringBuffer11.toString());
                }
            }
        }
        this.tabs--;
        println("}");
        if (this.grammar.debuggingOutput) {
            println("private const string[] _ruleNames = {");
            Enumeration enumerationElements = this.grammar.rules.elements();
            while (enumerationElements.hasMoreElements()) {
                GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
                if (grammarSymbol instanceof RuleSymbol) {
                    StringBuffer stringBuffer12 = new StringBuffer();
                    stringBuffer12.append("  \"");
                    stringBuffer12.append(((RuleSymbol) grammarSymbol).getId());
                    stringBuffer12.append("\",");
                    println(stringBuffer12.toString());
                }
            }
            println("};");
        }
        genNextToken();
        Enumeration enumerationElements2 = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements2.hasMoreElements()) {
            RuleSymbol ruleSymbol = (RuleSymbol) enumerationElements2.nextElement();
            if (!ruleSymbol.getId().equals("mnextToken")) {
                genRule(ruleSymbol, false, i, this.grammar.tokenManager);
                i++;
            }
            exitIfError();
        }
        if (this.grammar.debuggingOutput) {
            genSemPredMap();
        }
        genBitsets(this.bitsetsUsed, ((LexerGrammar) this.grammar).charVocabulary.size());
        println("");
        this.tabs--;
        println("}");
        this.tabs--;
        CSharpNameSpace cSharpNameSpace2 = nameSpace;
        if (cSharpNameSpace2 != null) {
            cSharpNameSpace2.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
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
            println("override public Token nextToken()\t\t\t//throws TokenStreamException");
            println("{");
            this.tabs++;
            println("try");
            println("{");
            this.tabs++;
            println("uponEOF();");
            this.tabs--;
            println("}");
            println("catch(CharStreamIOException csioe)");
            println("{");
            this.tabs++;
            println("throw new TokenStreamIOException(csioe.io);");
            this.tabs--;
            println("}");
            println("catch(CharStreamException cse)");
            println("{");
            this.tabs++;
            println("throw new TokenStreamException(cse.Message);");
            this.tabs--;
            println("}");
            println("return new CommonToken(Token.EOF_TYPE, \"\");");
            this.tabs--;
            println("}");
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
        println("override public Token nextToken()\t\t\t//throws TokenStreamException");
        println("{");
        this.tabs++;
        println("Token theRetToken = null;");
        _println("tryAgain:");
        println("for (;;)");
        println("{");
        this.tabs++;
        println("Token _token = null;");
        println("int _ttype = Token.INVALID_TYPE;");
        if (((LexerGrammar) this.grammar).filterMode) {
            println("setCommitToPath(false);");
            if (str != null) {
                if (this.grammar.isDefined(CodeGenerator.encodeLexerRuleName(str))) {
                    RuleSymbol ruleSymbol3 = (RuleSymbol) this.grammar.getSymbol(CodeGenerator.encodeLexerRuleName(str));
                    if (!ruleSymbol3.isDefined()) {
                        Tool tool = this.grammar.antlrTool;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Filter rule ");
                        stringBuffer.append(str);
                        stringBuffer.append(" does not exist in this lexer");
                        tool.error(stringBuffer.toString());
                    } else if (ruleSymbol3.access.equals("public")) {
                        Tool tool2 = this.grammar.antlrTool;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Filter rule ");
                        stringBuffer2.append(str);
                        stringBuffer2.append(" must be protected");
                        tool2.error(stringBuffer2.toString());
                    }
                } else {
                    Tool tool3 = this.grammar.antlrTool;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Filter rule ");
                    stringBuffer3.append(str);
                    stringBuffer3.append(" does not exist in this lexer");
                    tool3.error(stringBuffer3.toString());
                }
                println("int _m;");
                println("_m = mark();");
            }
        }
        println("resetText();");
        println("try     // for char stream error handling");
        println("{");
        this.tabs++;
        println("try     // for lexical error handling");
        println("{");
        this.tabs++;
        for (int i2 = 0; i2 < ruleBlockCreateNextTokenRule.getAlternatives().size(); i2++) {
            Alternative alternativeAt = ruleBlockCreateNextTokenRule.getAlternativeAt(i2);
            if (alternativeAt.cache[1].containsEpsilon()) {
                String strDecodeLexerRuleName = CodeGenerator.decodeLexerRuleName(((RuleRefElement) alternativeAt.head).targetRule);
                Tool tool4 = this.antlrTool;
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("public lexical rule ");
                stringBuffer4.append(strDecodeLexerRuleName);
                stringBuffer4.append(" is optional (can match \"nothing\")");
                tool4.warning(stringBuffer4.toString());
            }
        }
        String property = System.getProperty("line.separator");
        CSharpBlockFinishingInfo cSharpBlockFinishingInfoGenCommonBlock = genCommonBlock(ruleBlockCreateNextTokenRule, false);
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("if (LA(1)==EOF_CHAR) { uponEOF(); returnToken_ = makeToken(Token.EOF_TYPE); }");
        stringBuffer5.append(property);
        stringBuffer5.append("\t\t\t\t");
        String string2 = stringBuffer5.toString();
        if (!((LexerGrammar) this.grammar).filterMode) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(string2);
            stringBuffer6.append("else {");
            stringBuffer6.append(this.throwNoViable);
            stringBuffer6.append("}");
            string = stringBuffer6.toString();
        } else if (str == null) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(string2);
            stringBuffer7.append("\t\t\t\telse");
            String string3 = stringBuffer7.toString();
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(string3);
            stringBuffer8.append("\t\t\t\t{");
            String string4 = stringBuffer8.toString();
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(string4);
            stringBuffer9.append("\t\t\t\t\tconsume();");
            String string5 = stringBuffer9.toString();
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append(string5);
            stringBuffer10.append("\t\t\t\t\tgoto tryAgain;");
            String string6 = stringBuffer10.toString();
            StringBuffer stringBuffer11 = new StringBuffer();
            stringBuffer11.append(string6);
            stringBuffer11.append("\t\t\t\t}");
            string = stringBuffer11.toString();
        } else {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append(string2);
            stringBuffer12.append("\t\t\t\t\telse");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t{");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\tcommit();");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\ttry {m");
            stringBuffer12.append(str);
            stringBuffer12.append("(false);}");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\tcatch(RecognitionException e)");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t{");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t\t// catastrophic failure");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t\treportError(e);");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t\tconsume();");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\t}");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t\tgoto tryAgain;");
            stringBuffer12.append(property);
            stringBuffer12.append("\t\t\t\t}");
            string = stringBuffer12.toString();
        }
        genBlockFinish(cSharpBlockFinishingInfoGenCommonBlock, string);
        if (((LexerGrammar) this.grammar).filterMode && str != null) {
            println("commit();");
        }
        println("if ( null==returnToken_ ) goto tryAgain; // found SKIP token");
        println("_ttype = returnToken_.Type;");
        if (((LexerGrammar) this.grammar).getTestLiterals()) {
            genLiteralsTest();
        }
        println("returnToken_.Type = _ttype;");
        println("return returnToken_;");
        this.tabs--;
        println("}");
        println("catch (RecognitionException e) {");
        this.tabs++;
        if (((LexerGrammar) this.grammar).filterMode) {
            if (str == null) {
                println("if (!getCommitToPath())");
                println("{");
                this.tabs++;
                println("consume();");
                println("goto tryAgain;");
                this.tabs--;
                println("}");
            } else {
                println("if (!getCommitToPath())");
                println("{");
                this.tabs++;
                println("rewind(_m);");
                println("resetText();");
                StringBuffer stringBuffer13 = new StringBuffer();
                stringBuffer13.append("try {m");
                stringBuffer13.append(str);
                stringBuffer13.append("(false);}");
                println(stringBuffer13.toString());
                println("catch(RecognitionException ee) {");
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
            println("throw new TokenStreamRecognitionException(e);");
            this.tabs--;
        }
        this.tabs--;
        println("}");
        this.tabs--;
        println("}");
        println("catch (CharStreamException cse) {");
        println("\tif ( cse is CharStreamIOException ) {");
        println("\t\tthrow new TokenStreamIOException(((CharStreamIOException)cse).io);");
        println("\t}");
        println("\telse {");
        println("\t\tthrow new TokenStreamException(cse.Message);");
        println("\t}");
        println("}");
        this.tabs--;
        println("}");
        this.tabs--;
        println("}");
        println("");
    }

    @Override // antlr.CodeGenerator
    public String getASTCreateString(antlr.collections.impl.Vector vector) {
        if (vector.size() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("(");
        stringBuffer2.append(this.labeledElementASTType);
        stringBuffer2.append(")astFactory.make( (new ASTArray(");
        stringBuffer2.append(vector.size());
        stringBuffer2.append("))");
        stringBuffer.append(stringBuffer2.toString());
        for (int i = 0; i < vector.size(); i++) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(".add(");
            stringBuffer3.append(vector.elementAt(i));
            stringBuffer3.append(")");
            stringBuffer.append(stringBuffer3.toString());
        }
        stringBuffer.append(")");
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
            String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(ruleRefElement.args, 0, this.currentRule, actionTransInfo);
            if (actionTransInfo.assignToRoot || actionTransInfo.refRuleRoot != null) {
                Tool tool = this.antlrTool;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Arguments of rule reference '");
                stringBuffer2.append(ruleRefElement.targetRule);
                stringBuffer2.append("' cannot set or ref #");
                stringBuffer2.append(this.currentRule.getRuleName());
                tool.error(stringBuffer2.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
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
        } else if (ruleSymbol.block.argAction != null) {
            Tool tool3 = this.antlrTool;
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Missing parameters on reference to rule ");
            stringBuffer4.append(ruleRefElement.targetRule);
            tool3.warning(stringBuffer4.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
        }
        _println(");");
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = retTree_;");
        }
    }

    private void declareSaveIndexVariableIfNeeded() {
        if (this.bSaveIndexCreated) {
            return;
        }
        println("int _saveIndex = 0;");
        this.bSaveIndexCreated = true;
    }

    private void genBitSet(BitSet bitSet, int i) {
        int i2;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("private static long[] mk_");
        stringBuffer.append(getBitsetName(i));
        stringBuffer.append("()");
        println(stringBuffer.toString());
        println("{");
        this.tabs++;
        int iLengthInLongWords = bitSet.lengthInLongWords();
        if (iLengthInLongWords < 8) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("long[] data = { ");
            stringBuffer2.append(bitSet.toStringOfWords());
            stringBuffer2.append("};");
            println(stringBuffer2.toString());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("long[] data = new long[");
            stringBuffer3.append(iLengthInLongWords);
            stringBuffer3.append("];");
            println(stringBuffer3.toString());
            long[] packedArray = bitSet.toPackedArray();
            for (int i3 = 0; i3 < packedArray.length; i3 = i2) {
                i2 = i3 + 1;
                if (i2 == packedArray.length || packedArray[i3] != packedArray[i2]) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("data[");
                    stringBuffer4.append(i3);
                    stringBuffer4.append("]=");
                    stringBuffer4.append(packedArray[i3]);
                    stringBuffer4.append("L;");
                    println(stringBuffer4.toString());
                } else {
                    while (i2 < packedArray.length && packedArray[i2] == packedArray[i3]) {
                        i2++;
                    }
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append("for (int i = ");
                    stringBuffer5.append(i3);
                    stringBuffer5.append("; i<=");
                    stringBuffer5.append(i2 - 1);
                    stringBuffer5.append("; i++) { data[i]=");
                    stringBuffer5.append(packedArray[i3]);
                    stringBuffer5.append("L; }");
                    println(stringBuffer5.toString());
                }
            }
        }
        println("return data;");
        this.tabs--;
        println("}");
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append("public static readonly BitSet ");
        stringBuffer6.append(getBitsetName(i));
        stringBuffer6.append(" = new BitSet(");
        stringBuffer6.append("mk_");
        stringBuffer6.append(getBitsetName(i));
        stringBuffer6.append("()");
        stringBuffer6.append(");");
        println(stringBuffer6.toString());
    }

    private void genBlockFinish(CSharpBlockFinishingInfo cSharpBlockFinishingInfo, String str) {
        boolean z;
        if (cSharpBlockFinishingInfo.needAnErrorClause && ((z = cSharpBlockFinishingInfo.generatedAnIf) || cSharpBlockFinishingInfo.generatedSwitch)) {
            if (z) {
                println("else");
                println("{");
            } else {
                println("{");
            }
            this.tabs++;
            println(str);
            this.tabs--;
            println("}");
        }
        String str2 = cSharpBlockFinishingInfo.postscript;
        if (str2 != null) {
            if (!cSharpBlockFinishingInfo.needAnErrorClause || !cSharpBlockFinishingInfo.generatedSwitch || cSharpBlockFinishingInfo.generatedAnIf || str == null) {
                println(str2);
            } else if (str.indexOf("throw") == 0 || str.indexOf("goto") == 0) {
                println(cSharpBlockFinishingInfo.postscript.substring(cSharpBlockFinishingInfo.postscript.indexOf("break;") + 6));
            } else {
                println(cSharpBlockFinishingInfo.postscript);
            }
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
            boolean z = this.genAST && !(alternativeElement.getLabel() == null && alternativeElement.getAutoGenType() == 3);
            if (alternativeElement.getAutoGenType() != 3 && (alternativeElement instanceof TokenRefElement)) {
                z = true;
            }
            boolean z2 = this.grammar.hasSyntacticPredicate;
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
            if (z) {
                if (alternativeElement instanceof GrammarAtom) {
                    GrammarAtom grammarAtom = (GrammarAtom) alternativeElement;
                    if (grammarAtom.getASTNodeType() != null) {
                        genASTDeclaration(alternativeElement, string, grammarAtom.getASTNodeType());
                    } else {
                        genASTDeclaration(alternativeElement, string, this.labeledElementASTType);
                    }
                } else {
                    genASTDeclaration(alternativeElement, string, this.labeledElementASTType);
                }
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(string);
            stringBuffer4.append("_AST");
            String string3 = stringBuffer4.toString();
            mapTreeVariable(alternativeElement, string3);
            if (this.grammar instanceof TreeWalkerGrammar) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(this.labeledElementASTType);
                stringBuffer5.append(" ");
                stringBuffer5.append(string3);
                stringBuffer5.append("_in = null;");
                println(stringBuffer5.toString());
            }
            if (alternativeElement.getLabel() != null) {
                if (alternativeElement instanceof GrammarAtom) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(string3);
                    stringBuffer6.append(" = ");
                    stringBuffer6.append(getASTCreateString((GrammarAtom) alternativeElement, label));
                    stringBuffer6.append(";");
                    println(stringBuffer6.toString());
                } else {
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append(string3);
                    stringBuffer7.append(" = ");
                    stringBuffer7.append(getASTCreateString(label));
                    stringBuffer7.append(";");
                    println(stringBuffer7.toString());
                }
            }
            if (alternativeElement.getLabel() == null && z) {
                String str2 = this.lt1Value;
                if (alternativeElement instanceof GrammarAtom) {
                    StringBuffer stringBuffer8 = new StringBuffer();
                    stringBuffer8.append(string3);
                    stringBuffer8.append(" = ");
                    stringBuffer8.append(getASTCreateString((GrammarAtom) alternativeElement, str2));
                    stringBuffer8.append(";");
                    println(stringBuffer8.toString());
                } else {
                    StringBuffer stringBuffer9 = new StringBuffer();
                    stringBuffer9.append(string3);
                    stringBuffer9.append(" = ");
                    stringBuffer9.append(getASTCreateString(str2));
                    stringBuffer9.append(";");
                    println(stringBuffer9.toString());
                }
                if (this.grammar instanceof TreeWalkerGrammar) {
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append(string3);
                    stringBuffer10.append("_in = ");
                    stringBuffer10.append(str2);
                    stringBuffer10.append(";");
                    println(stringBuffer10.toString());
                }
            }
            if (this.genAST) {
                int autoGenType = alternativeElement.getAutoGenType();
                if (autoGenType == 1) {
                    if (this.usingCustomAST || ((alternativeElement instanceof GrammarAtom) && ((GrammarAtom) alternativeElement).getASTNodeType() != null)) {
                        StringBuffer stringBuffer11 = new StringBuffer();
                        stringBuffer11.append("astFactory.addASTChild(currentAST, (AST)");
                        stringBuffer11.append(string3);
                        stringBuffer11.append(");");
                        println(stringBuffer11.toString());
                        return;
                    }
                    StringBuffer stringBuffer12 = new StringBuffer();
                    stringBuffer12.append("astFactory.addASTChild(currentAST, ");
                    stringBuffer12.append(string3);
                    stringBuffer12.append(");");
                    println(stringBuffer12.toString());
                    return;
                }
                if (autoGenType != 2) {
                    return;
                }
                if (this.usingCustomAST || ((alternativeElement instanceof GrammarAtom) && ((GrammarAtom) alternativeElement).getASTNodeType() != null)) {
                    StringBuffer stringBuffer13 = new StringBuffer();
                    stringBuffer13.append("astFactory.makeASTRoot(currentAST, (AST)");
                    stringBuffer13.append(string3);
                    stringBuffer13.append(");");
                    println(stringBuffer13.toString());
                    return;
                }
                StringBuffer stringBuffer14 = new StringBuffer();
                stringBuffer14.append("astFactory.makeASTRoot(currentAST, ");
                stringBuffer14.append(string3);
                stringBuffer14.append(");");
                println(stringBuffer14.toString());
            }
        }
    }

    private void genLiteralsTest() {
        println("_ttype = testLiteralsTable(_ttype);");
    }

    private void genLiteralsTestForPartialToken() {
        println("_ttype = testLiteralsTable(text.ToString(_begin, text.Length-_begin), _ttype);");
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
        if (!(tokenSymbolAt instanceof StringLiteralSymbol)) {
            return id;
        }
        String label = ((StringLiteralSymbol) tokenSymbolAt).getLabel();
        return (label == null && (label = mangleLiteral(id)) == null) ? String.valueOf(i) : label;
    }

    private String lookaheadString(int i) {
        if (this.grammar instanceof TreeWalkerGrammar) {
            return "_t.Type";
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
        boolean z = grammar instanceof ParserGrammar;
        if (z || (grammar instanceof LexerGrammar) || (grammar instanceof TreeWalkerGrammar)) {
            NameSpace nameSpace2 = this.antlrTool.nameSpace;
            if (nameSpace2 != null) {
                nameSpace = new CSharpNameSpace(nameSpace2.getName());
            }
            if (grammar.hasOption("namespace") && (option = grammar.getOption("namespace")) != null) {
                nameSpace = new CSharpNameSpace(option.getText());
            }
        }
        if (z) {
            this.labeledElementASTType = "AST";
            if (grammar.hasOption("ASTLabelType") && (option3 = grammar.getOption("ASTLabelType")) != null && (strStripFrontBack2 = StringUtils.stripFrontBack(option3.getText(), "\"", "\"")) != null) {
                this.usingCustomAST = true;
                this.labeledElementASTType = strStripFrontBack2;
            }
            this.labeledElementType = "Token ";
            this.labeledElementInit = "null";
            this.commonExtraArgs = "";
            this.commonExtraParams = "";
            this.commonLocalVars = "";
            this.lt1Value = "LT(1)";
            this.exceptionThrown = "RecognitionException";
            this.throwNoViable = "throw new NoViableAltException(LT(1), getFilename());";
            return;
        }
        if (grammar instanceof LexerGrammar) {
            this.labeledElementType = "char ";
            this.labeledElementInit = "'\\0'";
            this.commonExtraArgs = "";
            this.commonExtraParams = "bool _createToken";
            this.commonLocalVars = "int _ttype; Token _token=null; int _begin=text.Length;";
            this.lt1Value = "LA(1)";
            this.exceptionThrown = "RecognitionException";
            this.throwNoViable = "throw new NoViableAltForCharException((char)LA(1), getFilename(), getLine(), getColumn());";
            return;
        }
        if (!(grammar instanceof TreeWalkerGrammar)) {
            this.antlrTool.panic("Unknown grammar type");
            return;
        }
        this.labeledElementASTType = "AST";
        this.labeledElementType = "AST";
        if (grammar.hasOption("ASTLabelType") && (option2 = grammar.getOption("ASTLabelType")) != null && (strStripFrontBack = StringUtils.stripFrontBack(option2.getText(), "\"", "\"")) != null) {
            this.usingCustomAST = true;
            this.labeledElementASTType = strStripFrontBack;
            this.labeledElementType = strStripFrontBack;
        }
        if (!grammar.hasOption("ASTLabelType")) {
            grammar.setOption("ASTLabelType", new Token(6, "AST"));
        }
        this.labeledElementInit = "null";
        this.commonExtraArgs = "_t";
        this.commonExtraParams = "AST _t";
        this.commonLocalVars = "";
        if (this.usingCustomAST) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("(_t==ASTNULL) ? null : (");
            stringBuffer.append(this.labeledElementASTType);
            stringBuffer.append(")_t");
            this.lt1Value = stringBuffer.toString();
        } else {
            this.lt1Value = "_t";
        }
        this.exceptionThrown = "RecognitionException";
        this.throwNoViable = "throw new NoViableAltException(_t);";
    }

    private static boolean suitableForCaseExpression(Alternative alternative) {
        return alternative.lookaheadDepth == 1 && alternative.semPred == null && !alternative.cache[1].containsEpsilon() && alternative.cache[1].fset.degree() <= 127;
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
            println("try        // for error handling");
            println("{");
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
                    stringBuffer.append("_AST = (");
                    stringBuffer.append(this.labeledElementASTType);
                    stringBuffer.append(")currentAST.root;");
                    println(stringBuffer.toString());
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(ruleBlock.getRuleName());
                    stringBuffer2.append("_AST = currentAST.root;");
                    println(stringBuffer2.toString());
                }
            } else if (alternativeBlock.getLabel() != null) {
                this.antlrTool.warning("Labeled subrules not yet supported", this.grammar.getFilename(), alternativeBlock.getLine(), alternativeBlock.getColumn());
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

    protected void genBitsets(antlr.collections.impl.Vector vector, int i) {
        println("");
        for (int i2 = 0; i2 < vector.size(); i2++) {
            BitSet bitSet = (BitSet) vector.elementAt(i2);
            bitSet.growToInclude(i);
            genBitSet(bitSet, i2);
        }
    }

    protected void genBlockInitAction(AlternativeBlock alternativeBlock) {
        String str = alternativeBlock.initAction;
        if (str != null) {
            printAction(processActionForSpecialSymbols(str, alternativeBlock.getLine(), this.currentRule, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077 */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:52:0x011b */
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
                                    genASTDeclaration(alternativeElement, grammarAtom.getASTNodeType());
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
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("Token ");
                            stringBuffer2.append(alternativeElement.getLabel());
                            stringBuffer2.append(" = null;");
                            println(stringBuffer2.toString());
                        }
                        if (this.grammar instanceof TreeWalkerGrammar) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append(this.labeledElementType);
                            stringBuffer3.append(" ");
                            stringBuffer3.append(alternativeElement.getLabel());
                            stringBuffer3.append(" = ");
                            stringBuffer3.append(this.labeledElementInit);
                            stringBuffer3.append(";");
                            println(stringBuffer3.toString());
                        }
                    } else {
                        AlternativeBlock alternativeBlock2 = (AlternativeBlock) alternativeElement;
                        if (alternativeBlock2.not && this.analyzer.subruleCanBeInverted(alternativeBlock2, this.grammar instanceof LexerGrammar)) {
                            StringBuffer stringBuffer4 = new StringBuffer();
                            stringBuffer4.append(this.labeledElementType);
                            stringBuffer4.append(" ");
                            stringBuffer4.append(alternativeElement.getLabel());
                            stringBuffer4.append(" = ");
                            stringBuffer4.append(this.labeledElementInit);
                            stringBuffer4.append(";");
                            println(stringBuffer4.toString());
                            if (this.grammar.buildAST) {
                                genASTDeclaration(alternativeElement);
                            }
                        } else {
                            if (this.grammar.buildAST) {
                                genASTDeclaration(alternativeElement);
                            }
                            if (this.grammar instanceof LexerGrammar) {
                                StringBuffer stringBuffer5 = new StringBuffer();
                                stringBuffer5.append("Token ");
                                stringBuffer5.append(alternativeElement.getLabel());
                                stringBuffer5.append(" = null;");
                                println(stringBuffer5.toString());
                            }
                            if (this.grammar instanceof TreeWalkerGrammar) {
                                StringBuffer stringBuffer6 = new StringBuffer();
                                stringBuffer6.append(this.labeledElementType);
                                stringBuffer6.append(" ");
                                stringBuffer6.append(alternativeElement.getLabel());
                                stringBuffer6.append(" = ");
                                stringBuffer6.append(this.labeledElementInit);
                                stringBuffer6.append(";");
                                println(stringBuffer6.toString());
                            }
                        }
                    }
                }
            }
        }
    }

    protected void genCases(BitSet bitSet) {
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genCases(");
            stringBuffer.append(bitSet);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        int[] array = bitSet.toArray();
        int i = this.grammar instanceof LexerGrammar ? 4 : 1;
        boolean z = true;
        int i2 = 1;
        for (int i3 : array) {
            if (i2 == 1) {
                print("");
            } else {
                _print("  ");
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("case ");
            stringBuffer2.append(getValueString(i3));
            stringBuffer2.append(":");
            _print(stringBuffer2.toString());
            if (i2 == i) {
                _println("");
                z = true;
                i2 = 1;
            } else {
                i2++;
                z = false;
            }
        }
        if (z) {
            return;
        }
        _println("");
    }

    public CSharpBlockFinishingInfo genCommonBlock(AlternativeBlock alternativeBlock, boolean z) {
        boolean z2;
        CSharpBlockFinishingInfo cSharpBlockFinishingInfo;
        boolean zLookaheadIsEmpty;
        String lookaheadTestExpression;
        CSharpBlockFinishingInfo cSharpBlockFinishingInfo2;
        int i;
        String str;
        String str2;
        CSharpBlockFinishingInfo cSharpBlockFinishingInfo3 = new CSharpBlockFinishingInfo();
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genCommonBlock(");
            stringBuffer.append(alternativeBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        boolean z4 = this.genAST;
        boolean z5 = false;
        this.genAST = z4 && alternativeBlock.getAutoGen();
        boolean z6 = this.saveText;
        this.saveText = z6 && alternativeBlock.getAutoGen();
        String string = "";
        if (alternativeBlock.not && this.analyzer.subruleCanBeInverted(alternativeBlock, this.grammar instanceof LexerGrammar)) {
            if (this.DEBUG_CODE_GENERATOR) {
                System.out.println("special case: ~(subrule)");
            }
            Lookahead lookaheadLook = this.analyzer.look(1, alternativeBlock);
            if (alternativeBlock.getLabel() != null && this.syntacticPredLevel == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(alternativeBlock.getLabel());
                stringBuffer2.append(" = ");
                stringBuffer2.append(this.lt1Value);
                stringBuffer2.append(";");
                println(stringBuffer2.toString());
            }
            genElementAST(alternativeBlock);
            string = this.grammar instanceof TreeWalkerGrammar ? this.usingCustomAST ? "(AST)_t," : "_t," : "";
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("match(");
            stringBuffer3.append(string);
            stringBuffer3.append(getBitsetName(markBitsetForGen(lookaheadLook.fset)));
            stringBuffer3.append(");");
            println(stringBuffer3.toString());
            if (this.grammar instanceof TreeWalkerGrammar) {
                println("_t = _t.getNextSibling();");
            }
            return cSharpBlockFinishingInfo3;
        }
        if (alternativeBlock.getAlternatives().size() == 1) {
            Alternative alternativeAt = alternativeBlock.getAlternativeAt(0);
            if (alternativeAt.synPred != null) {
                this.antlrTool.warning("Syntactic predicate superfluous for single alternative", this.grammar.getFilename(), alternativeBlock.getAlternativeAt(0).synPred.getLine(), alternativeBlock.getAlternativeAt(0).synPred.getColumn());
            }
            if (z) {
                String str3 = alternativeAt.semPred;
                if (str3 != null) {
                    genSemPred(str3, alternativeBlock.line);
                }
                genAlt(alternativeAt, alternativeBlock);
                return cSharpBlockFinishingInfo3;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < alternativeBlock.getAlternatives().size(); i3++) {
            if (suitableForCaseExpression(alternativeBlock.getAlternativeAt(i3))) {
                i2++;
            }
        }
        String str4 = "}";
        if (i2 >= this.makeSwitchThreshold) {
            String strLookaheadString = lookaheadString(1);
            if (this.grammar instanceof TreeWalkerGrammar) {
                println("if (null == _t)");
                this.tabs++;
                println("_t = ASTNULL;");
                this.tabs--;
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("switch ( ");
            stringBuffer4.append(strLookaheadString);
            stringBuffer4.append(" )");
            println(stringBuffer4.toString());
            println("{");
            int i4 = 0;
            while (i4 < alternativeBlock.alternatives.size()) {
                Alternative alternativeAt2 = alternativeBlock.getAlternativeAt(i4);
                this.bSaveIndexCreated = z5;
                if (suitableForCaseExpression(alternativeAt2)) {
                    Lookahead lookahead = alternativeAt2.cache[1];
                    if (lookahead.fset.degree() != 0 || lookahead.containsEpsilon()) {
                        genCases(lookahead.fset);
                        println("{");
                        this.tabs++;
                        genAlt(alternativeAt2, alternativeBlock);
                        println("break;");
                        this.tabs--;
                        println("}");
                    } else {
                        this.antlrTool.warning("Alternate omitted due to empty prediction set", this.grammar.getFilename(), alternativeAt2.head.getLine(), alternativeAt2.head.getColumn());
                    }
                }
                i4++;
                z5 = false;
            }
            println("default:");
            this.tabs++;
            z2 = true;
        } else {
            z2 = false;
        }
        Grammar grammar = this.grammar;
        int i5 = grammar instanceof LexerGrammar ? grammar.maxk : 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 >= 0) {
            if (this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("checking depth ");
                stringBuffer5.append(i5);
                printStream2.println(stringBuffer5.toString());
            }
            int i8 = 0;
            while (i8 < alternativeBlock.alternatives.size()) {
                Alternative alternativeAt3 = alternativeBlock.getAlternativeAt(i8);
                if (this.DEBUG_CODE_GENERATOR) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("genAlt: ");
                    stringBuffer6.append(i8);
                    printStream3.println(stringBuffer6.toString());
                }
                if (!z2 || !suitableForCaseExpression(alternativeAt3)) {
                    Grammar grammar2 = this.grammar;
                    if (grammar2 instanceof LexerGrammar) {
                        int i9 = alternativeAt3.lookaheadDepth;
                        if (i9 == Integer.MAX_VALUE) {
                            i9 = grammar2.maxk;
                        }
                        while (i9 >= 1 && alternativeAt3.cache[i9].containsEpsilon()) {
                            i9--;
                        }
                        if (i9 == i5) {
                            zLookaheadIsEmpty = lookaheadIsEmpty(alternativeAt3, i9);
                            lookaheadTestExpression = getLookaheadTestExpression(alternativeAt3, i9);
                        } else if (this.DEBUG_CODE_GENERATOR) {
                            PrintStream printStream4 = System.out;
                            StringBuffer stringBuffer7 = new StringBuffer();
                            stringBuffer7.append("ignoring alt because effectiveDepth!=altDepth;");
                            stringBuffer7.append(i9);
                            stringBuffer7.append("!=");
                            stringBuffer7.append(i5);
                            printStream4.println(stringBuffer7.toString());
                        }
                    } else {
                        zLookaheadIsEmpty = lookaheadIsEmpty(alternativeAt3, grammar2.maxk);
                        lookaheadTestExpression = getLookaheadTestExpression(alternativeAt3, this.grammar.maxk);
                    }
                    if (alternativeAt3.cache[1].fset.degree() <= 127 || !suitableForCaseExpression(alternativeAt3)) {
                        if (zLookaheadIsEmpty && alternativeAt3.semPred == null && alternativeAt3.synPred == null) {
                            if (i7 == 0) {
                                println("{");
                            } else {
                                println("else {");
                            }
                            cSharpBlockFinishingInfo3.needAnErrorClause = false;
                        } else {
                            if (alternativeAt3.semPred != null) {
                                cSharpBlockFinishingInfo2 = cSharpBlockFinishingInfo3;
                                i = i8;
                                String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(alternativeAt3.semPred, alternativeBlock.line, this.currentRule, new ActionTransInfo());
                                Grammar grammar3 = this.grammar;
                                str = str4;
                                if (((grammar3 instanceof ParserGrammar) || (grammar3 instanceof LexerGrammar)) && grammar3.debuggingOutput) {
                                    StringBuffer stringBuffer8 = new StringBuffer();
                                    stringBuffer8.append("(");
                                    stringBuffer8.append(lookaheadTestExpression);
                                    stringBuffer8.append("&& fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.PREDICTING,");
                                    stringBuffer8.append(addSemPred(this.charFormatter.escapeString(strProcessActionForSpecialSymbols)));
                                    stringBuffer8.append(",");
                                    stringBuffer8.append(strProcessActionForSpecialSymbols);
                                    stringBuffer8.append("))");
                                    lookaheadTestExpression = stringBuffer8.toString();
                                } else {
                                    StringBuffer stringBuffer9 = new StringBuffer();
                                    stringBuffer9.append("(");
                                    stringBuffer9.append(lookaheadTestExpression);
                                    stringBuffer9.append("&&(");
                                    stringBuffer9.append(strProcessActionForSpecialSymbols);
                                    stringBuffer9.append("))");
                                    lookaheadTestExpression = stringBuffer9.toString();
                                }
                            } else {
                                cSharpBlockFinishingInfo2 = cSharpBlockFinishingInfo3;
                                i = i8;
                                str = str4;
                            }
                            if (i7 <= 0) {
                                SynPredBlock synPredBlock = alternativeAt3.synPred;
                                if (synPredBlock != null) {
                                    genSynPred(synPredBlock, lookaheadTestExpression);
                                } else {
                                    if (this.grammar instanceof TreeWalkerGrammar) {
                                        println("if (_t == null)");
                                        this.tabs++;
                                        println("_t = ASTNULL;");
                                        this.tabs--;
                                    }
                                    StringBuffer stringBuffer10 = new StringBuffer();
                                    stringBuffer10.append("if ");
                                    stringBuffer10.append(lookaheadTestExpression);
                                    println(stringBuffer10.toString());
                                    println("{");
                                }
                            } else if (alternativeAt3.synPred != null) {
                                println("else {");
                                this.tabs++;
                                genSynPred(alternativeAt3.synPred, lookaheadTestExpression);
                                i6++;
                            } else {
                                StringBuffer stringBuffer11 = new StringBuffer();
                                stringBuffer11.append("else if ");
                                stringBuffer11.append(lookaheadTestExpression);
                                stringBuffer11.append(" {");
                                println(stringBuffer11.toString());
                            }
                        }
                        i7++;
                        this.tabs++;
                        genAlt(alternativeAt3, alternativeBlock);
                        this.tabs--;
                        str2 = str;
                        println(str2);
                        i8 = i + 1;
                        z2 = z2;
                        str4 = str2;
                        string = string;
                        z6 = z6;
                        z4 = z4;
                        i5 = i5;
                        cSharpBlockFinishingInfo3 = cSharpBlockFinishingInfo2;
                    } else if (i7 == 0) {
                        StringBuffer stringBuffer12 = new StringBuffer();
                        stringBuffer12.append("if ");
                        stringBuffer12.append(lookaheadTestExpression);
                        println(stringBuffer12.toString());
                        println("{");
                    } else {
                        StringBuffer stringBuffer13 = new StringBuffer();
                        stringBuffer13.append("else if ");
                        stringBuffer13.append(lookaheadTestExpression);
                        println(stringBuffer13.toString());
                        println("{");
                    }
                    cSharpBlockFinishingInfo2 = cSharpBlockFinishingInfo3;
                    i = i8;
                    str = str4;
                    i7++;
                    this.tabs++;
                    genAlt(alternativeAt3, alternativeBlock);
                    this.tabs--;
                    str2 = str;
                    println(str2);
                    i8 = i + 1;
                    z2 = z2;
                    str4 = str2;
                    string = string;
                    z6 = z6;
                    z4 = z4;
                    i5 = i5;
                    cSharpBlockFinishingInfo3 = cSharpBlockFinishingInfo2;
                } else if (this.DEBUG_CODE_GENERATOR) {
                    System.out.println("ignoring alt because it was in the switch");
                }
                cSharpBlockFinishingInfo2 = cSharpBlockFinishingInfo3;
                i = i8;
                str2 = str4;
                i8 = i + 1;
                z2 = z2;
                str4 = str2;
                string = string;
                z6 = z6;
                z4 = z4;
                i5 = i5;
                cSharpBlockFinishingInfo3 = cSharpBlockFinishingInfo2;
            }
            i5--;
            cSharpBlockFinishingInfo3 = cSharpBlockFinishingInfo3;
        }
        CSharpBlockFinishingInfo cSharpBlockFinishingInfo4 = cSharpBlockFinishingInfo3;
        boolean z7 = z4;
        boolean z8 = z2;
        boolean z9 = z6;
        String str5 = str4;
        for (int i10 = 1; i10 <= i6; i10++) {
            StringBuffer stringBuffer14 = new StringBuffer();
            stringBuffer14.append(string);
            stringBuffer14.append(str5);
            string = stringBuffer14.toString();
        }
        this.genAST = z7;
        this.saveText = z9;
        if (z8) {
            this.tabs--;
            StringBuffer stringBuffer15 = new StringBuffer();
            stringBuffer15.append(string);
            stringBuffer15.append("break; }");
            cSharpBlockFinishingInfo = cSharpBlockFinishingInfo4;
            cSharpBlockFinishingInfo.postscript = stringBuffer15.toString();
            cSharpBlockFinishingInfo.generatedSwitch = true;
            cSharpBlockFinishingInfo.generatedAnIf = i7 > 0;
        } else {
            cSharpBlockFinishingInfo = cSharpBlockFinishingInfo4;
            cSharpBlockFinishingInfo.postscript = string;
            cSharpBlockFinishingInfo.generatedSwitch = false;
            cSharpBlockFinishingInfo.generatedAnIf = i7 > 0;
        }
        return cSharpBlockFinishingInfo;
    }

    protected void genHeader() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("// $ANTLR ");
        stringBuffer.append(Tool.version);
        stringBuffer.append(": ");
        stringBuffer.append("\"");
        Tool tool = this.antlrTool;
        stringBuffer.append(tool.fileMinusPath(tool.grammarFile));
        stringBuffer.append("\"");
        stringBuffer.append(" -> ");
        stringBuffer.append("\"");
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".cs\"$");
        println(stringBuffer.toString());
    }

    public void genInitFactory(Grammar grammar) {
        TokenSymbol tokenSymbol;
        if (grammar.buildAST) {
            println("static public void initializeASTFactory( ASTFactory factory )");
            println("{");
            this.tabs++;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("factory.setMaxNodeType(");
            stringBuffer.append(grammar.tokenManager.maxTokenType());
            stringBuffer.append(");");
            println(stringBuffer.toString());
            antlr.collections.impl.Vector vocabulary = grammar.tokenManager.getVocabulary();
            for (int i = 0; i < vocabulary.size(); i++) {
                String str = (String) vocabulary.elementAt(i);
                if (str != null && (tokenSymbol = grammar.tokenManager.getTokenSymbol(str)) != null && tokenSymbol.getASTNodeType() != null) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("factory.setTokenTypeASTNodeType(");
                    stringBuffer2.append(str);
                    stringBuffer2.append(", \"");
                    stringBuffer2.append(tokenSymbol.getASTNodeType());
                    stringBuffer2.append("\");");
                    println(stringBuffer2.toString());
                }
            }
            this.tabs--;
            println("}");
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
        if (!(grammarAtom instanceof CharLiteralElement)) {
            if (grammarAtom instanceof TokenRefElement) {
                genMatchUsingAtomText(grammarAtom);
                return;
            } else {
                if (grammarAtom instanceof WildcardElement) {
                    gen((WildcardElement) grammarAtom);
                    return;
                }
                return;
            }
        }
        if (this.grammar instanceof LexerGrammar) {
            genMatchUsingAtomText(grammarAtom);
            return;
        }
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("cannot ref character literals in grammar: ");
        stringBuffer.append(grammarAtom);
        tool.error(stringBuffer.toString());
    }

    protected void genMatchUsingAtomText(GrammarAtom grammarAtom) {
        String str;
        Grammar grammar = this.grammar;
        if (grammar instanceof TreeWalkerGrammar) {
            str = this.usingCustomAST ? "(AST)_t," : "_t,";
        } else {
            str = "";
        }
        if ((grammar instanceof LexerGrammar) && (!this.saveText || grammarAtom.getAutoGenType() == 3)) {
            declareSaveIndexVariableIfNeeded();
            println("_saveIndex = text.Length;");
        }
        print(grammarAtom.not ? "matchNot(" : "match(");
        _print(str);
        if (grammarAtom.atomText.equals("EOF")) {
            _print("Token.EOF_TYPE");
        } else {
            _print(grammarAtom.atomText);
        }
        _println(");");
        if (this.grammar instanceof LexerGrammar) {
            if (!this.saveText || grammarAtom.getAutoGenType() == 3) {
                declareSaveIndexVariableIfNeeded();
                println("text.Length = _saveIndex;");
            }
        }
    }

    protected void genMatchUsingAtomTokenType(GrammarAtom grammarAtom) {
        String str;
        if (this.grammar instanceof TreeWalkerGrammar) {
            str = this.usingCustomAST ? "(AST)_t," : "_t,";
        } else {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(getValueString(grammarAtom.getType()));
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(grammarAtom.not ? "matchNot(" : "match(");
        stringBuffer2.append(string);
        stringBuffer2.append(");");
        println(stringBuffer2.toString());
    }

    public void genRule(RuleSymbol ruleSymbol, boolean z, int i, TokenManager tokenManager) {
        int i2;
        int i3;
        int i4;
        this.tabs = 1;
        if (this.DEBUG_CODE_GENERATOR) {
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
        String str = ruleSymbol.comment;
        if (str != null) {
            _println(str);
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(ruleSymbol.access);
        stringBuffer3.append(" ");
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
        String str2 = "";
        if (block.argAction != null) {
            _println("");
            this.tabs++;
            println(block.argAction);
            this.tabs--;
            print(")");
        } else {
            _print(")");
        }
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append(" //throws ");
        stringBuffer6.append(this.exceptionThrown);
        _print(stringBuffer6.toString());
        Grammar grammar = this.grammar;
        if (grammar instanceof ParserGrammar) {
            _print(", TokenStreamException");
        } else if (grammar instanceof LexerGrammar) {
            _print(", CharStreamException, TokenStreamException");
        }
        if (block.throwsSpec != null) {
            if (this.grammar instanceof LexerGrammar) {
                Tool tool2 = this.antlrTool;
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("user-defined throws spec not allowed (yet) for lexer rule ");
                stringBuffer7.append(block.ruleName);
                tool2.error(stringBuffer7.toString());
            } else {
                StringBuffer stringBuffer8 = new StringBuffer();
                stringBuffer8.append(", ");
                stringBuffer8.append(block.throwsSpec);
                _print(stringBuffer8.toString());
            }
        }
        _println("");
        _println("{");
        this.tabs++;
        if (block.returnAction != null) {
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(block.returnAction);
            stringBuffer9.append(";");
            println(stringBuffer9.toString());
        }
        println(this.commonLocalVars);
        Grammar grammar2 = this.grammar;
        String str3 = "\");";
        if (grammar2.traceRules) {
            if (!(grammar2 instanceof TreeWalkerGrammar)) {
                StringBuffer stringBuffer10 = new StringBuffer();
                stringBuffer10.append("traceIn(\"");
                stringBuffer10.append(ruleSymbol.getId());
                stringBuffer10.append("\");");
                println(stringBuffer10.toString());
            } else if (this.usingCustomAST) {
                StringBuffer stringBuffer11 = new StringBuffer();
                stringBuffer11.append("traceIn(\"");
                stringBuffer11.append(ruleSymbol.getId());
                stringBuffer11.append("\",(AST)_t);");
                println(stringBuffer11.toString());
            } else {
                StringBuffer stringBuffer12 = new StringBuffer();
                stringBuffer12.append("traceIn(\"");
                stringBuffer12.append(ruleSymbol.getId());
                stringBuffer12.append("\",_t);");
                println(stringBuffer12.toString());
            }
        }
        if (this.grammar instanceof LexerGrammar) {
            if (ruleSymbol.getId().equals("mEOF")) {
                println("_ttype = Token.EOF_TYPE;");
            } else {
                StringBuffer stringBuffer13 = new StringBuffer();
                stringBuffer13.append("_ttype = ");
                stringBuffer13.append(ruleSymbol.getId().substring(1));
                stringBuffer13.append(";");
                println(stringBuffer13.toString());
            }
            this.bSaveIndexCreated = false;
        }
        Grammar grammar3 = this.grammar;
        if (grammar3.debuggingOutput) {
            if (grammar3 instanceof ParserGrammar) {
                StringBuffer stringBuffer14 = new StringBuffer();
                stringBuffer14.append("fireEnterRule(");
                stringBuffer14.append(i);
                stringBuffer14.append(",0);");
                println(stringBuffer14.toString());
            } else if (grammar3 instanceof LexerGrammar) {
                StringBuffer stringBuffer15 = new StringBuffer();
                stringBuffer15.append("fireEnterRule(");
                stringBuffer15.append(i);
                stringBuffer15.append(",_ttype);");
                println(stringBuffer15.toString());
            }
        }
        Grammar grammar4 = this.grammar;
        if (grammar4.debuggingOutput || grammar4.traceRules) {
            println("try { // debugging");
            this.tabs++;
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer16 = new StringBuffer();
            stringBuffer16.append(this.labeledElementASTType);
            stringBuffer16.append(" ");
            stringBuffer16.append(ruleSymbol.getId());
            stringBuffer16.append("_AST_in = (");
            stringBuffer16.append(this.labeledElementASTType);
            stringBuffer16.append(")_t;");
            println(stringBuffer16.toString());
        }
        if (this.grammar.buildAST) {
            println("returnAST = null;");
            println("ASTPair currentAST = new ASTPair();");
            StringBuffer stringBuffer17 = new StringBuffer();
            stringBuffer17.append(this.labeledElementASTType);
            stringBuffer17.append(" ");
            stringBuffer17.append(ruleSymbol.getId());
            stringBuffer17.append("_AST = null;");
            println(stringBuffer17.toString());
        }
        genBlockPreamble(block);
        genBlockInitAction(block);
        println("");
        ExceptionSpec exceptionSpecFindExceptionSpec = block.findExceptionSpec("");
        if (exceptionSpecFindExceptionSpec != null || block.getDefaultErrorHandler()) {
            println("try {      // for error handling");
            i2 = 1;
            this.tabs++;
        } else {
            i2 = 1;
        }
        if (block.alternatives.size() == i2) {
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
            z2 = z2;
            str2 = "";
            str3 = "\");";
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
            stringBuffer18.append(" ex)");
            println(stringBuffer18.toString());
            println("{");
            this.tabs++;
            if (this.grammar.hasSyntacticPredicate) {
                println("if (0 == inputState.guessing)");
                println("{");
                this.tabs++;
            }
            println("reportError(ex);");
            Grammar grammar5 = this.grammar;
            if (grammar5 instanceof TreeWalkerGrammar) {
                println("if (null != _t)");
                println("{");
                i3 = 1;
                this.tabs++;
                println("_t = _t.getNextSibling();");
                this.tabs--;
                println("}");
            } else {
                String bitsetName = getBitsetName(markBitsetForGen(grammar5.theLLkAnalyzer.FOLLOW(1, block.endNode).fset));
                println("consume();");
                StringBuffer stringBuffer19 = new StringBuffer();
                stringBuffer19.append("consumeUntil(");
                stringBuffer19.append(bitsetName);
                stringBuffer19.append(");");
                println(stringBuffer19.toString());
                i3 = 1;
            }
            if (this.grammar.hasSyntacticPredicate) {
                this.tabs -= i3;
                println("}");
                println("else");
                println("{");
                this.tabs += i3;
                println("throw;");
                this.tabs -= i3;
                println("}");
            }
            this.tabs -= i3;
            println("}");
        }
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer20 = new StringBuffer();
            stringBuffer20.append("returnAST = ");
            stringBuffer20.append(ruleSymbol.getId());
            stringBuffer20.append("_AST;");
            println(stringBuffer20.toString());
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("retTree_ = _t;");
        }
        if (block.getTestLiterals()) {
            if (ruleSymbol.access.equals("protected")) {
                genLiteralsTestForPartialToken();
            } else {
                genLiteralsTest();
            }
        }
        if (this.grammar instanceof LexerGrammar) {
            println("if (_createToken && (null == _token) && (_ttype != Token.SKIP))");
            println("{");
            this.tabs++;
            println("_token = makeToken(_ttype);");
            println("_token.setText(text.ToString(_begin, text.Length-_begin));");
            this.tabs--;
            println("}");
            println("returnToken_ = _token;");
        }
        if (block.returnAction != null) {
            StringBuffer stringBuffer21 = new StringBuffer();
            stringBuffer21.append("return ");
            stringBuffer21.append(extractIdOfAction(block.returnAction, block.getLine(), block.getColumn()));
            stringBuffer21.append(";");
            println(stringBuffer21.toString());
        }
        Grammar grammar6 = this.grammar;
        if (grammar6.debuggingOutput || grammar6.traceRules) {
            this.tabs--;
            println("}");
            println("finally");
            println("{ // debugging");
            this.tabs++;
            Grammar grammar7 = this.grammar;
            if (grammar7.debuggingOutput) {
                if (grammar7 instanceof ParserGrammar) {
                    StringBuffer stringBuffer22 = new StringBuffer();
                    stringBuffer22.append("fireExitRule(");
                    stringBuffer22.append(i);
                    stringBuffer22.append(",0);");
                    println(stringBuffer22.toString());
                } else if (grammar7 instanceof LexerGrammar) {
                    StringBuffer stringBuffer23 = new StringBuffer();
                    stringBuffer23.append("fireExitRule(");
                    stringBuffer23.append(i);
                    stringBuffer23.append(",_ttype);");
                    println(stringBuffer23.toString());
                }
            }
            Grammar grammar8 = this.grammar;
            if (grammar8.traceRules) {
                if (grammar8 instanceof TreeWalkerGrammar) {
                    StringBuffer stringBuffer24 = new StringBuffer();
                    stringBuffer24.append("traceOut(\"");
                    stringBuffer24.append(ruleSymbol.getId());
                    stringBuffer24.append("\",_t);");
                    println(stringBuffer24.toString());
                } else {
                    StringBuffer stringBuffer25 = new StringBuffer();
                    stringBuffer25.append("traceOut(\"");
                    stringBuffer25.append(ruleSymbol.getId());
                    stringBuffer25.append(str3);
                    println(stringBuffer25.toString());
                }
            }
            i4 = 1;
            this.tabs--;
            println("}");
        } else {
            i4 = 1;
        }
        this.tabs -= i4;
        println("}");
        println(str2);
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
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("  throw new SemanticException(\"");
        stringBuffer3.append(strEscapeString);
        stringBuffer3.append("\");");
        println(stringBuffer3.toString());
    }

    protected void genSemPredMap() {
        Enumeration enumerationElements = this.semPreds.elements();
        println("private string[] _semPredNames = {");
        this.tabs++;
        while (enumerationElements.hasMoreElements()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\"");
            stringBuffer.append(enumerationElements.nextElement());
            stringBuffer.append("\",");
            println(stringBuffer.toString());
        }
        this.tabs--;
        println("};");
    }

    protected void genSynPred(SynPredBlock synPredBlock, String str) {
        if (this.DEBUG_CODE_GENERATOR) {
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
        stringBuffer3.append(")");
        println(stringBuffer3.toString());
        println("{");
        this.tabs++;
        if (this.grammar instanceof TreeWalkerGrammar) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("AST __t");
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
        println("inputState.guessing++;");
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
        stringBuffer7.append(")");
        println(stringBuffer7.toString());
        println("{");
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
        println("inputState.guessing--;");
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
        stringBuffer12.append(" )");
        println(stringBuffer12.toString());
        println("{");
    }

    public void genTokenStrings() {
        println("");
        println("public static readonly string[] tokenNames_ = new string[] {");
        this.tabs++;
        antlr.collections.impl.Vector vocabulary = this.grammar.tokenManager.getVocabulary();
        for (int i = 0; i < vocabulary.size(); i++) {
            String strStripFrontBack = (String) vocabulary.elementAt(i);
            if (strStripFrontBack == null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("<");
                stringBuffer.append(String.valueOf(i));
                stringBuffer.append(">");
                strStripFrontBack = stringBuffer.toString();
            }
            if (!strStripFrontBack.startsWith("\"") && !strStripFrontBack.startsWith("<")) {
                TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(strStripFrontBack);
                if (tokenSymbol != null && tokenSymbol.getParaphrase() != null) {
                    strStripFrontBack = StringUtils.stripFrontBack(tokenSymbol.getParaphrase(), "\"", "\"");
                }
            } else if (strStripFrontBack.startsWith("\"")) {
                strStripFrontBack = StringUtils.stripFrontBack(strStripFrontBack, "\"", "\"");
            }
            print(this.charFormatter.literalString(strStripFrontBack));
            if (i != vocabulary.size() - 1) {
                _print(",");
            }
            _println("");
        }
        this.tabs--;
        println("};");
    }

    protected void genTokenTypes(TokenManager tokenManager) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tokenManager.getName());
        stringBuffer.append(CodeGenerator.TokenTypesFileSuffix);
        setupOutput(stringBuffer.toString());
        this.tabs = 0;
        genHeader();
        println(this.behavior.getHeaderAction(""));
        CSharpNameSpace cSharpNameSpace = nameSpace;
        if (cSharpNameSpace != null) {
            cSharpNameSpace.emitDeclarations(this.currentOutput);
        }
        this.tabs++;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("public class ");
        stringBuffer2.append(tokenManager.getName());
        stringBuffer2.append(CodeGenerator.TokenTypesFileSuffix);
        println(stringBuffer2.toString());
        println("{");
        this.tabs++;
        genTokenDefinitions(tokenManager);
        this.tabs--;
        println("}");
        this.tabs--;
        CSharpNameSpace cSharpNameSpace2 = nameSpace;
        if (cSharpNameSpace2 != null) {
            cSharpNameSpace2.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
        exitIfError();
    }

    @Override // antlr.CodeGenerator
    protected String getBitsetName(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("tokenSet_");
        stringBuffer.append(i);
        stringBuffer.append("_");
        return stringBuffer.toString();
    }

    public String getTokenTypesClassName() {
        TokenManager tokenManager = this.grammar.tokenManager;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tokenManager.getName());
        stringBuffer.append(CodeGenerator.TokenTypesFileSuffix);
        return new String(stringBuffer.toString());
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

    /* JADX WARN: Code duplicated, block: B:15:0x0031 */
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
            if (grammar.buildAST) {
                if (str.length() <= 3 || str.lastIndexOf("_in") != str.length() - 3) {
                    z = false;
                } else {
                    str = str.substring(0, str.length() - 3);
                }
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
        stringBuffer.append("(AST)");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public void setupOutput(String str) {
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".cs");
        this.currentOutput = tool.openOutputFile(stringBuffer.toString());
    }

    public CSharpCodeGenerator() {
        this.charFormatter = new CSharpCharFormatter();
    }

    private static String OctalToUnicode(String str) {
        if (4 <= str.length() && '\'' == str.charAt(0) && '\\' == str.charAt(1) && '0' <= str.charAt(2) && '7' >= str.charAt(2) && '\'' == str.charAt(str.length() - 1)) {
            Integer numValueOf = Integer.valueOf(str.substring(2, str.length() - 1), 8);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("'\\x");
            stringBuffer.append(Integer.toHexString(numValueOf.intValue()));
            stringBuffer.append("'");
            return stringBuffer.toString();
        }
        return str;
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
            println("try   // for error handling");
            println("{");
            this.tabs++;
        }
    }

    protected void genASTDeclaration(AlternativeElement alternativeElement, String str, String str2) {
        if (this.declaredASTVariables.contains(alternativeElement)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        stringBuffer.append(" ");
        stringBuffer.append(str);
        stringBuffer.append("_AST = null;");
        println(stringBuffer.toString());
        this.declaredASTVariables.put(alternativeElement, alternativeElement);
    }

    protected void genTokenDefinitions(TokenManager tokenManager) {
        antlr.collections.impl.Vector vocabulary = tokenManager.getVocabulary();
        println("public const int EOF = 1;");
        println("public const int NULL_TREE_LOOKAHEAD = 3;");
        for (int i = 4; i < vocabulary.size(); i++) {
            String str = (String) vocabulary.elementAt(i);
            if (str != null) {
                if (str.startsWith("\"")) {
                    StringLiteralSymbol stringLiteralSymbol = (StringLiteralSymbol) tokenManager.getTokenSymbol(str);
                    if (stringLiteralSymbol == null) {
                        Tool tool = this.antlrTool;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("String literal ");
                        stringBuffer.append(str);
                        stringBuffer.append(" not in symbol table");
                        tool.panic(stringBuffer.toString());
                    } else if (stringLiteralSymbol.label != null) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("public const int ");
                        stringBuffer2.append(stringLiteralSymbol.label);
                        stringBuffer2.append(" = ");
                        stringBuffer2.append(i);
                        stringBuffer2.append(";");
                        println(stringBuffer2.toString());
                    } else {
                        String strMangleLiteral = mangleLiteral(str);
                        if (strMangleLiteral != null) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("public const int ");
                            stringBuffer3.append(strMangleLiteral);
                            stringBuffer3.append(" = ");
                            stringBuffer3.append(i);
                            stringBuffer3.append(";");
                            println(stringBuffer3.toString());
                            stringLiteralSymbol.label = strMangleLiteral;
                        } else {
                            StringBuffer stringBuffer4 = new StringBuffer();
                            stringBuffer4.append("// ");
                            stringBuffer4.append(str);
                            stringBuffer4.append(" = ");
                            stringBuffer4.append(i);
                            println(stringBuffer4.toString());
                        }
                    }
                } else if (!str.startsWith("<")) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append("public const int ");
                    stringBuffer5.append(str);
                    stringBuffer5.append(" = ");
                    stringBuffer5.append(i);
                    stringBuffer5.append(";");
                    println(stringBuffer5.toString());
                }
            }
        }
        println("");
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
                stringBuffer2.append("||");
            }
            stringBuffer2.append(strLookaheadString);
            stringBuffer2.append("==");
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

    @Override // antlr.CodeGenerator
    public String getASTCreateString(GrammarAtom grammarAtom, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("astFactory.create(");
        stringBuffer.append(str);
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        if (grammarAtom == null) {
            return getASTCreateString(str);
        }
        if (grammarAtom.getASTNodeType() != null) {
            TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(grammarAtom.getText());
            if (tokenSymbol != null && tokenSymbol.getASTNodeType() == grammarAtom.getASTNodeType()) {
                if (tokenSymbol.getASTNodeType() == null) {
                    return string;
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("(");
                stringBuffer2.append(tokenSymbol.getASTNodeType());
                stringBuffer2.append(") ");
                stringBuffer2.append(string);
                return stringBuffer2.toString();
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("(");
            stringBuffer3.append(grammarAtom.getASTNodeType());
            stringBuffer3.append(") astFactory.create(");
            stringBuffer3.append(str);
            stringBuffer3.append(", \"");
            stringBuffer3.append(grammarAtom.getASTNodeType());
            stringBuffer3.append("\")");
            return stringBuffer3.toString();
        }
        if (!this.usingCustomAST) {
            return string;
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("(");
        stringBuffer4.append(this.labeledElementASTType);
        stringBuffer4.append(") ");
        stringBuffer4.append(string);
        return stringBuffer4.toString();
    }

    protected String getLookaheadTestExpression(Alternative alternative, int i) {
        int i2 = alternative.lookaheadDepth;
        if (i2 == Integer.MAX_VALUE) {
            i2 = this.grammar.maxk;
        }
        if (i == 0) {
            return "( true )";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("(");
        stringBuffer.append(getLookaheadTestExpression(alternative.cache, i2));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    @Override // antlr.CodeGenerator
    public void gen(ActionElement actionElement) {
        if (this.DEBUG_CODE_GENERATOR) {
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
            println("if (0==inputState.guessing)");
            println("{");
            this.tabs++;
        }
        ActionTransInfo actionTransInfo = new ActionTransInfo();
        String strProcessActionForSpecialSymbols = processActionForSpecialSymbols(actionElement.actionText, actionElement.getLine(), this.currentRule, actionTransInfo);
        if (actionTransInfo.refRuleRoot != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(actionTransInfo.refRuleRoot);
            stringBuffer2.append(" = (");
            stringBuffer2.append(this.labeledElementASTType);
            stringBuffer2.append(")currentAST.root;");
            println(stringBuffer2.toString());
        }
        printAction(strProcessActionForSpecialSymbols);
        if (actionTransInfo.assignToRoot) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("currentAST.root = ");
            stringBuffer3.append(actionTransInfo.refRuleRoot);
            stringBuffer3.append(";");
            println(stringBuffer3.toString());
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("if ( (null != ");
            stringBuffer4.append(actionTransInfo.refRuleRoot);
            stringBuffer4.append(") && (null != ");
            stringBuffer4.append(actionTransInfo.refRuleRoot);
            stringBuffer4.append(".getFirstChild()) )");
            println(stringBuffer4.toString());
            this.tabs++;
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("currentAST.child = ");
            stringBuffer5.append(actionTransInfo.refRuleRoot);
            stringBuffer5.append(".getFirstChild();");
            println(stringBuffer5.toString());
            this.tabs--;
            println("else");
            this.tabs++;
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("currentAST.child = ");
            stringBuffer6.append(actionTransInfo.refRuleRoot);
            stringBuffer6.append(";");
            println(stringBuffer6.toString());
            this.tabs--;
            println("currentAST.advanceChildToEnd();");
        }
        if (this.grammar.hasSyntacticPredicate) {
            this.tabs--;
            println("}");
        }
    }

    public String getASTCreateString(String str) {
        if (str == null) {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("astFactory.create(");
        stringBuffer.append(str);
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            str.substring(iIndexOf + 1, str.length()).indexOf(44);
            str = strSubstring;
        }
        TokenSymbol tokenSymbol = this.grammar.tokenManager.getTokenSymbol(str);
        if (tokenSymbol != null && tokenSymbol.getASTNodeType() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("(");
            stringBuffer2.append(tokenSymbol.getASTNodeType());
            stringBuffer2.append(") ");
            stringBuffer2.append(string);
            return stringBuffer2.toString();
        }
        if (!this.usingCustomAST) {
            return string;
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("(");
        stringBuffer3.append(this.labeledElementASTType);
        stringBuffer3.append(") ");
        stringBuffer3.append(string);
        return stringBuffer3.toString();
    }

    @Override // antlr.CodeGenerator
    public void gen(AlternativeBlock alternativeBlock) {
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen(");
            stringBuffer.append(alternativeBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        println("{");
        this.tabs++;
        genBlockPreamble(alternativeBlock);
        genBlockInitAction(alternativeBlock);
        String str = this.currentASTResult;
        if (alternativeBlock.getLabel() != null) {
            this.currentASTResult = alternativeBlock.getLabel();
        }
        this.grammar.theLLkAnalyzer.deterministic(alternativeBlock);
        genBlockFinish(genCommonBlock(alternativeBlock, true), this.throwNoViable);
        this.tabs--;
        println("}");
        this.currentASTResult = str;
    }

    @Override // antlr.CodeGenerator
    public void gen(BlockEndElement blockEndElement) {
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genRuleEnd(");
            stringBuffer.append(blockEndElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0057 */
    @Override // antlr.CodeGenerator
    public void gen(CharLiteralElement charLiteralElement) {
        boolean z;
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("genChar(");
            stringBuffer.append(charLiteralElement);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        if (charLiteralElement.getLabel() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(charLiteralElement.getLabel());
            stringBuffer2.append(" = ");
            stringBuffer2.append(this.lt1Value);
            stringBuffer2.append(";");
            println(stringBuffer2.toString());
        }
        boolean z2 = this.saveText;
        if (z2) {
            z = charLiteralElement.getAutoGenType() == 1;
        }
        this.saveText = z;
        genMatch(charLiteralElement);
        this.saveText = z2;
    }

    @Override // antlr.CodeGenerator
    public void gen(CharRangeElement charRangeElement) {
        if (charRangeElement.getLabel() != null && this.syntacticPredLevel == 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(charRangeElement.getLabel());
            stringBuffer.append(" = ");
            stringBuffer.append(this.lt1Value);
            stringBuffer.append(";");
            println(stringBuffer.toString());
        }
        boolean z = (this.grammar instanceof LexerGrammar) && (!this.saveText || charRangeElement.getAutoGenType() == 3);
        if (z) {
            println("_saveIndex = text.Length;");
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("matchRange(");
        stringBuffer2.append(OctalToUnicode(charRangeElement.beginText));
        stringBuffer2.append(",");
        stringBuffer2.append(OctalToUnicode(charRangeElement.endText));
        stringBuffer2.append(");");
        println(stringBuffer2.toString());
        if (z) {
            println("text.Length = _saveIndex;");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(LexerGrammar lexerGrammar) {
        if (lexerGrammar.debuggingOutput) {
            this.semPreds = new antlr.collections.impl.Vector();
        }
        setGrammar(lexerGrammar);
        if (!(this.grammar instanceof LexerGrammar)) {
            this.antlrTool.panic("Internal error generating lexer");
        }
        genBody(lexerGrammar);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:32:0x00ed */
    @Override // antlr.CodeGenerator
    public void gen(OneOrMoreBlock oneOrMoreBlock) {
        String string;
        String string2;
        boolean z;
        int i;
        if (this.DEBUG_CODE_GENERATOR) {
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
        println("for (;;)");
        println("{");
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
                if (this.DEBUG_CODE_GENERATOR) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("nongreedy (...)+ loop; exit depth is ");
                    stringBuffer6.append(oneOrMoreBlock.exitLookaheadDepth);
                    printStream2.println(stringBuffer6.toString());
                }
                String lookaheadTestExpression = getLookaheadTestExpression(oneOrMoreBlock.exitCache, i2);
                println("// nongreedy exit test");
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("if ((");
                stringBuffer7.append(string);
                stringBuffer7.append(" >= 1) && ");
                stringBuffer7.append(lookaheadTestExpression);
                stringBuffer7.append(") goto ");
                stringBuffer7.append(string2);
                stringBuffer7.append("_breakloop;");
                println(stringBuffer7.toString());
            }
            CSharpBlockFinishingInfo cSharpBlockFinishingInfoGenCommonBlock = genCommonBlock(oneOrMoreBlock, false);
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("if (");
            stringBuffer8.append(string);
            stringBuffer8.append(" >= 1) { goto ");
            stringBuffer8.append(string2);
            stringBuffer8.append("_breakloop; } else { ");
            stringBuffer8.append(this.throwNoViable);
            stringBuffer8.append("; }");
            genBlockFinish(cSharpBlockFinishingInfoGenCommonBlock, stringBuffer8.toString());
            StringBuffer stringBuffer9 = new StringBuffer();
            stringBuffer9.append(string);
            stringBuffer9.append("++;");
            println(stringBuffer9.toString());
            this.tabs--;
            println("}");
            StringBuffer stringBuffer10 = new StringBuffer();
            stringBuffer10.append(string2);
            stringBuffer10.append("_breakloop:");
            _print(stringBuffer10.toString());
            println(";");
            println("}    // ( ... )+");
            this.currentASTResult = str;
        }
        if (z) {
            if (this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer11 = new StringBuffer();
                stringBuffer11.append("nongreedy (...)+ loop; exit depth is ");
                stringBuffer11.append(oneOrMoreBlock.exitLookaheadDepth);
                printStream3.println(stringBuffer11.toString());
            }
            String lookaheadTestExpression2 = getLookaheadTestExpression(oneOrMoreBlock.exitCache, i2);
            println("// nongreedy exit test");
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append("if ((");
            stringBuffer12.append(string);
            stringBuffer12.append(" >= 1) && ");
            stringBuffer12.append(lookaheadTestExpression2);
            stringBuffer12.append(") goto ");
            stringBuffer12.append(string2);
            stringBuffer12.append("_breakloop;");
            println(stringBuffer12.toString());
        }
        CSharpBlockFinishingInfo cSharpBlockFinishingInfoGenCommonBlock2 = genCommonBlock(oneOrMoreBlock, false);
        StringBuffer stringBuffer13 = new StringBuffer();
        stringBuffer13.append("if (");
        stringBuffer13.append(string);
        stringBuffer13.append(" >= 1) { goto ");
        stringBuffer13.append(string2);
        stringBuffer13.append("_breakloop; } else { ");
        stringBuffer13.append(this.throwNoViable);
        stringBuffer13.append("; }");
        genBlockFinish(cSharpBlockFinishingInfoGenCommonBlock2, stringBuffer13.toString());
        StringBuffer stringBuffer14 = new StringBuffer();
        stringBuffer14.append(string);
        stringBuffer14.append("++;");
        println(stringBuffer14.toString());
        this.tabs--;
        println("}");
        StringBuffer stringBuffer15 = new StringBuffer();
        stringBuffer15.append(string2);
        stringBuffer15.append("_breakloop:");
        _print(stringBuffer15.toString());
        println(";");
        println("}    // ( ... )+");
        this.currentASTResult = str;
    }

    @Override // antlr.CodeGenerator
    public void gen(ParserGrammar parserGrammar) {
        if (parserGrammar.debuggingOutput) {
            this.semPreds = new antlr.collections.impl.Vector();
        }
        setGrammar(parserGrammar);
        if (!(this.grammar instanceof ParserGrammar)) {
            this.antlrTool.panic("Internal error generating parser");
        }
        genBody(parserGrammar);
    }

    @Override // antlr.CodeGenerator
    public void gen(RuleRefElement ruleRefElement) {
        if (this.DEBUG_CODE_GENERATOR) {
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
                stringBuffer2.append(" = _t==ASTNULL ? null : ");
                stringBuffer2.append(this.lt1Value);
                stringBuffer2.append(";");
                println(stringBuffer2.toString());
            }
            if ((this.grammar instanceof LexerGrammar) && (!this.saveText || ruleRefElement.getAutoGenType() == 3)) {
                declareSaveIndexVariableIfNeeded();
                println("_saveIndex = text.Length;");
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
                declareSaveIndexVariableIfNeeded();
                println("text.Length = _saveIndex;");
            }
            if (this.syntacticPredLevel == 0) {
                Grammar grammar = this.grammar;
                boolean z = grammar.hasSyntacticPredicate && ((grammar.buildAST && ruleRefElement.getLabel() != null) || (this.genAST && ruleRefElement.getAutoGenType() == 1));
                if (z) {
                    println("if (0 == inputState.guessing)");
                    println("{");
                    this.tabs++;
                }
                if (this.grammar.buildAST && ruleRefElement.getLabel() != null) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(ruleRefElement.getLabel());
                    stringBuffer6.append("_AST = (");
                    stringBuffer6.append(this.labeledElementASTType);
                    stringBuffer6.append(")returnAST;");
                    println(stringBuffer6.toString());
                }
                if (this.genAST) {
                    int autoGenType = ruleRefElement.getAutoGenType();
                    if (autoGenType != 1) {
                        if (autoGenType == 2) {
                            this.antlrTool.error("Internal: encountered ^ after rule reference");
                        }
                    } else if (this.usingCustomAST) {
                        println("astFactory.addASTChild(currentAST, (AST)returnAST);");
                    } else {
                        println("astFactory.addASTChild(currentAST, returnAST);");
                    }
                }
                if ((this.grammar instanceof LexerGrammar) && ruleRefElement.getLabel() != null) {
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append(ruleRefElement.getLabel());
                    stringBuffer7.append(" = returnToken_;");
                    println(stringBuffer7.toString());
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
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append("Rule '");
        stringBuffer8.append(ruleRefElement.targetRule);
        stringBuffer8.append("' is not defined");
        tool3.error(stringBuffer8.toString(), this.grammar.getFilename(), ruleRefElement.getLine(), ruleRefElement.getColumn());
    }

    public void genBody(ParserGrammar parserGrammar) {
        String strStripFrontBack;
        String strStripFrontBack2;
        setupOutput(this.grammar.getClassName());
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        genHeader();
        println(this.behavior.getHeaderAction(""));
        CSharpNameSpace cSharpNameSpace = nameSpace;
        if (cSharpNameSpace != null) {
            cSharpNameSpace.emitDeclarations(this.currentOutput);
        }
        this.tabs++;
        println("// Generate the header common to all output files.");
        println("using System;");
        println("");
        println("using TokenBuffer              = antlr.TokenBuffer;");
        println("using TokenStreamException     = antlr.TokenStreamException;");
        println("using TokenStreamIOException   = antlr.TokenStreamIOException;");
        println("using ANTLRException           = antlr.ANTLRException;");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("using ");
        stringBuffer.append(this.grammar.getSuperClass());
        stringBuffer.append(" = antlr.");
        stringBuffer.append(this.grammar.getSuperClass());
        stringBuffer.append(";");
        println(stringBuffer.toString());
        println("using Token                    = antlr.Token;");
        println("using TokenStream              = antlr.TokenStream;");
        println("using RecognitionException     = antlr.RecognitionException;");
        println("using NoViableAltException     = antlr.NoViableAltException;");
        println("using MismatchedTokenException = antlr.MismatchedTokenException;");
        println("using SemanticException        = antlr.SemanticException;");
        println("using ParserSharedInputState   = antlr.ParserSharedInputState;");
        println("using BitSet                   = antlr.collections.impl.BitSet;");
        if (this.genAST) {
            println("using AST                      = antlr.collections.AST;");
            println("using ASTPair                  = antlr.ASTPair;");
            println("using ASTFactory               = antlr.ASTFactory;");
            println("using ASTArray                 = antlr.collections.impl.ASTArray;");
        }
        println(this.grammar.preambleAction.getText());
        String string = this.grammar.superClass;
        if (string == null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("antlr.");
            stringBuffer2.append(this.grammar.getSuperClass());
            string = stringBuffer2.toString();
        }
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        Token token = (Token) this.grammar.options.get("classHeaderPrefix");
        if (token == null || (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) == null) {
            print("public ");
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(strStripFrontBack);
            stringBuffer3.append(" ");
            print(stringBuffer3.toString());
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("class ");
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append(" : ");
        stringBuffer4.append(string);
        println(stringBuffer4.toString());
        Token token2 = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token2 != null && (strStripFrontBack2 = StringUtils.stripFrontBack(token2.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("              , ");
            stringBuffer5.append(strStripFrontBack2);
            print(stringBuffer5.toString());
        }
        println("{");
        this.tabs++;
        genTokenDefinitions(this.grammar.tokenManager);
        if (this.grammar.debuggingOutput) {
            println("private const string[] _ruleNames = {");
            this.tabs++;
            Enumeration enumerationElements = this.grammar.rules.elements();
            while (enumerationElements.hasMoreElements()) {
                GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
                if (grammarSymbol instanceof RuleSymbol) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("  \"");
                    stringBuffer6.append(((RuleSymbol) grammarSymbol).getId());
                    stringBuffer6.append("\",");
                    println(stringBuffer6.toString());
                }
            }
            this.tabs--;
            println("};");
        }
        print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
        println("");
        println("protected void initialize()");
        println("{");
        this.tabs++;
        println("tokenNames = tokenNames_;");
        if (this.grammar.buildAST) {
            println("initializeFactory();");
        }
        if (this.grammar.debuggingOutput) {
            println("ruleNames  = _ruleNames;");
            println("semPredNames = _semPredNames;");
            println("setupDebugging(tokenBuf);");
        }
        this.tabs--;
        println("}");
        println("");
        println("");
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append("protected ");
        stringBuffer7.append(this.grammar.getClassName());
        stringBuffer7.append("(TokenBuffer tokenBuf, int k) : base(tokenBuf, k)");
        println(stringBuffer7.toString());
        println("{");
        this.tabs++;
        println("initialize();");
        this.tabs--;
        println("}");
        println("");
        StringBuffer stringBuffer8 = new StringBuffer();
        stringBuffer8.append("public ");
        stringBuffer8.append(this.grammar.getClassName());
        stringBuffer8.append("(TokenBuffer tokenBuf) : this(tokenBuf,");
        stringBuffer8.append(this.grammar.maxk);
        stringBuffer8.append(")");
        println(stringBuffer8.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("protected ");
        stringBuffer9.append(this.grammar.getClassName());
        stringBuffer9.append("(TokenStream lexer, int k) : base(lexer,k)");
        println(stringBuffer9.toString());
        println("{");
        this.tabs++;
        println("initialize();");
        this.tabs--;
        println("}");
        println("");
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append("public ");
        stringBuffer10.append(this.grammar.getClassName());
        stringBuffer10.append("(TokenStream lexer) : this(lexer,");
        stringBuffer10.append(this.grammar.maxk);
        stringBuffer10.append(")");
        println(stringBuffer10.toString());
        println("{");
        println("}");
        println("");
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append("public ");
        stringBuffer11.append(this.grammar.getClassName());
        stringBuffer11.append("(ParserSharedInputState state) : base(state,");
        stringBuffer11.append(this.grammar.maxk);
        stringBuffer11.append(")");
        println(stringBuffer11.toString());
        println("{");
        this.tabs++;
        println("initialize();");
        this.tabs--;
        println("}");
        println("");
        this.astTypes = new Vector(100);
        Enumeration enumerationElements2 = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements2.hasMoreElements()) {
            GrammarSymbol grammarSymbol2 = (GrammarSymbol) enumerationElements2.nextElement();
            if (grammarSymbol2 instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol2;
                genRule(ruleSymbol, ruleSymbol.references.size() == 0, i, this.grammar.tokenManager);
                i++;
            }
            exitIfError();
        }
        if (this.usingCustomAST) {
            StringBuffer stringBuffer12 = new StringBuffer();
            stringBuffer12.append("public new ");
            stringBuffer12.append(this.labeledElementASTType);
            stringBuffer12.append(" getAST()");
            println(stringBuffer12.toString());
            println("{");
            this.tabs++;
            StringBuffer stringBuffer13 = new StringBuffer();
            stringBuffer13.append("return (");
            stringBuffer13.append(this.labeledElementASTType);
            stringBuffer13.append(") returnAST;");
            println(stringBuffer13.toString());
            this.tabs--;
            println("}");
            println("");
        }
        println("private void initializeFactory()");
        println("{");
        this.tabs++;
        if (this.grammar.buildAST) {
            println("if (astFactory == null)");
            println("{");
            this.tabs++;
            if (this.usingCustomAST) {
                StringBuffer stringBuffer14 = new StringBuffer();
                stringBuffer14.append("astFactory = new ASTFactory(\"");
                stringBuffer14.append(this.labeledElementASTType);
                stringBuffer14.append("\");");
                println(stringBuffer14.toString());
            } else {
                println("astFactory = new ASTFactory();");
            }
            this.tabs--;
            println("}");
            println("initializeASTFactory( astFactory );");
        }
        this.tabs--;
        println("}");
        genInitFactory(parserGrammar);
        genTokenStrings();
        genBitsets(this.bitsetsUsed, this.grammar.tokenManager.maxTokenType());
        if (this.grammar.debuggingOutput) {
            genSemPredMap();
        }
        println("");
        this.tabs--;
        println("}");
        this.tabs--;
        CSharpNameSpace cSharpNameSpace2 = nameSpace;
        if (cSharpNameSpace2 != null) {
            cSharpNameSpace2.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e */
    @Override // antlr.CodeGenerator
    public void gen(StringLiteralElement stringLiteralElement) {
        boolean z;
        if (this.DEBUG_CODE_GENERATOR) {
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
            println("_t = _t.getNextSibling();");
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
        stringBuffer2.append(OctalToUnicode(tokenRangeElement.beginText));
        stringBuffer2.append(",");
        stringBuffer2.append(OctalToUnicode(tokenRangeElement.endText));
        stringBuffer2.append(");");
        println(stringBuffer2.toString());
        genErrorCatchForElement(tokenRangeElement);
    }

    @Override // antlr.CodeGenerator
    public void gen(TokenRefElement tokenRefElement) {
        if (this.DEBUG_CODE_GENERATOR) {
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
            println("_t = _t.getNextSibling();");
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeElement treeElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("AST __t");
        stringBuffer.append(treeElement.ID);
        stringBuffer.append(" = _t;");
        println(stringBuffer.toString());
        if (treeElement.root.getLabel() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(treeElement.root.getLabel());
            stringBuffer2.append(" = (ASTNULL == _t) ? null : (");
            stringBuffer2.append(this.labeledElementASTType);
            stringBuffer2.append(")_t;");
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
            stringBuffer3.append("ASTPair __currentAST");
            stringBuffer3.append(treeElement.ID);
            stringBuffer3.append(" = currentAST.copy();");
            println(stringBuffer3.toString());
            println("currentAST.root = currentAST.child;");
            println("currentAST.child = null;");
        }
        GrammarAtom grammarAtom = treeElement.root;
        if (grammarAtom instanceof WildcardElement) {
            println("if (null == _t) throw new MismatchedTokenException();");
        } else {
            genMatch(grammarAtom);
        }
        println("_t = _t.getFirstChild();");
        for (int i = 0; i < treeElement.getAlternatives().size(); i++) {
            for (AlternativeElement alternativeElement = treeElement.getAlternativeAt(i).head; alternativeElement != null; alternativeElement = alternativeElement.next) {
                alternativeElement.generate();
            }
        }
        if (this.grammar.buildAST) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("currentAST = __currentAST");
            stringBuffer4.append(treeElement.ID);
            stringBuffer4.append(";");
            println(stringBuffer4.toString());
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("_t = __t");
        stringBuffer5.append(treeElement.ID);
        stringBuffer5.append(";");
        println(stringBuffer5.toString());
        println("_t = _t.getNextSibling();");
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeWalkerGrammar treeWalkerGrammar) {
        setGrammar(treeWalkerGrammar);
        if (!(this.grammar instanceof TreeWalkerGrammar)) {
            this.antlrTool.panic("Internal error generating tree-walker");
        }
        genBody(treeWalkerGrammar);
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
            println("if (null == _t) throw new MismatchedTokenException();");
        } else if (grammar instanceof LexerGrammar) {
            if ((grammar instanceof LexerGrammar) && (!this.saveText || wildcardElement.getAutoGenType() == 3)) {
                declareSaveIndexVariableIfNeeded();
                println("_saveIndex = text.Length;");
            }
            println("matchNot(EOF/*_CHAR*/);");
            if ((this.grammar instanceof LexerGrammar) && (!this.saveText || wildcardElement.getAutoGenType() == 3)) {
                declareSaveIndexVariableIfNeeded();
                println("text.Length = _saveIndex;");
            }
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("matchNot(");
            stringBuffer2.append(getValueString(1));
            stringBuffer2.append(");");
            println(stringBuffer2.toString());
        }
        if (this.grammar instanceof TreeWalkerGrammar) {
            println("_t = _t.getNextSibling();");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9 */
    @Override // antlr.CodeGenerator
    public void gen(ZeroOrMoreBlock zeroOrMoreBlock) {
        String string;
        boolean z;
        int i;
        if (this.DEBUG_CODE_GENERATOR) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gen*(");
            stringBuffer.append(zeroOrMoreBlock);
            stringBuffer.append(")");
            printStream.println(stringBuffer.toString());
        }
        println("{    // ( ... )*");
        this.tabs++;
        genBlockPreamble(zeroOrMoreBlock);
        if (zeroOrMoreBlock.getLabel() != null) {
            string = zeroOrMoreBlock.getLabel();
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("_loop");
            stringBuffer2.append(zeroOrMoreBlock.ID);
            string = stringBuffer2.toString();
        }
        println("for (;;)");
        println("{");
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
                if (this.DEBUG_CODE_GENERATOR) {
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
                stringBuffer4.append("_breakloop;");
                println(stringBuffer4.toString());
            }
            CSharpBlockFinishingInfo cSharpBlockFinishingInfoGenCommonBlock = genCommonBlock(zeroOrMoreBlock, false);
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("goto ");
            stringBuffer5.append(string);
            stringBuffer5.append("_breakloop;");
            genBlockFinish(cSharpBlockFinishingInfoGenCommonBlock, stringBuffer5.toString());
            this.tabs--;
            println("}");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(string);
            stringBuffer6.append("_breakloop:");
            _print(stringBuffer6.toString());
            println(";");
            this.tabs--;
            println("}    // ( ... )*");
            this.currentASTResult = str;
        }
        if (z) {
            if (this.DEBUG_CODE_GENERATOR) {
                PrintStream printStream3 = System.out;
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append("nongreedy (...)* loop; exit depth is ");
                stringBuffer7.append(zeroOrMoreBlock.exitLookaheadDepth);
                printStream3.println(stringBuffer7.toString());
            }
            String lookaheadTestExpression2 = getLookaheadTestExpression(zeroOrMoreBlock.exitCache, i2);
            println("// nongreedy exit test");
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("if (");
            stringBuffer8.append(lookaheadTestExpression2);
            stringBuffer8.append(") goto ");
            stringBuffer8.append(string);
            stringBuffer8.append("_breakloop;");
            println(stringBuffer8.toString());
        }
        CSharpBlockFinishingInfo cSharpBlockFinishingInfoGenCommonBlock2 = genCommonBlock(zeroOrMoreBlock, false);
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append("goto ");
        stringBuffer9.append(string);
        stringBuffer9.append("_breakloop;");
        genBlockFinish(cSharpBlockFinishingInfoGenCommonBlock2, stringBuffer9.toString());
        this.tabs--;
        println("}");
        StringBuffer stringBuffer10 = new StringBuffer();
        stringBuffer10.append(string);
        stringBuffer10.append("_breakloop:");
        _print(stringBuffer10.toString());
        println(";");
        this.tabs--;
        println("}    // ( ... )*");
        this.currentASTResult = str;
    }

    public void genBody(TreeWalkerGrammar treeWalkerGrammar) {
        String strStripFrontBack;
        String strStripFrontBack2;
        setupOutput(this.grammar.getClassName());
        this.genAST = this.grammar.buildAST;
        this.tabs = 0;
        genHeader();
        println(this.behavior.getHeaderAction(""));
        CSharpNameSpace cSharpNameSpace = nameSpace;
        if (cSharpNameSpace != null) {
            cSharpNameSpace.emitDeclarations(this.currentOutput);
        }
        this.tabs++;
        println("// Generate header specific to the tree-parser CSharp file");
        println("using System;");
        println("");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("using ");
        stringBuffer.append(this.grammar.getSuperClass());
        stringBuffer.append(" = antlr.");
        stringBuffer.append(this.grammar.getSuperClass());
        stringBuffer.append(";");
        println(stringBuffer.toString());
        println("using Token                    = antlr.Token;");
        println("using AST                      = antlr.collections.AST;");
        println("using RecognitionException     = antlr.RecognitionException;");
        println("using ANTLRException           = antlr.ANTLRException;");
        println("using NoViableAltException     = antlr.NoViableAltException;");
        println("using MismatchedTokenException = antlr.MismatchedTokenException;");
        println("using SemanticException        = antlr.SemanticException;");
        println("using BitSet                   = antlr.collections.impl.BitSet;");
        println("using ASTPair                  = antlr.ASTPair;");
        println("using ASTFactory               = antlr.ASTFactory;");
        println("using ASTArray                 = antlr.collections.impl.ASTArray;");
        println(this.grammar.preambleAction.getText());
        String string = this.grammar.superClass;
        if (string == null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("antlr.");
            stringBuffer2.append(this.grammar.getSuperClass());
            string = stringBuffer2.toString();
        }
        println("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(str);
        }
        Token token = (Token) this.grammar.options.get("classHeaderPrefix");
        if (token == null || (strStripFrontBack = StringUtils.stripFrontBack(token.getText(), "\"", "\"")) == null) {
            print("public ");
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(strStripFrontBack);
            stringBuffer3.append(" ");
            print(stringBuffer3.toString());
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("class ");
        stringBuffer4.append(this.grammar.getClassName());
        stringBuffer4.append(" : ");
        stringBuffer4.append(string);
        println(stringBuffer4.toString());
        Token token2 = (Token) this.grammar.options.get("classHeaderSuffix");
        if (token2 != null && (strStripFrontBack2 = StringUtils.stripFrontBack(token2.getText(), "\"", "\"")) != null) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("              , ");
            stringBuffer5.append(strStripFrontBack2);
            print(stringBuffer5.toString());
        }
        println("{");
        this.tabs++;
        genTokenDefinitions(this.grammar.tokenManager);
        print(processActionForSpecialSymbols(this.grammar.classMemberAction.getText(), this.grammar.classMemberAction.getLine(), this.currentRule, null));
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append("public ");
        stringBuffer6.append(this.grammar.getClassName());
        stringBuffer6.append("()");
        println(stringBuffer6.toString());
        println("{");
        this.tabs++;
        println("tokenNames = tokenNames_;");
        this.tabs--;
        println("}");
        println("");
        this.astTypes = new Vector();
        Enumeration enumerationElements = this.grammar.rules.elements();
        int i = 0;
        while (enumerationElements.hasMoreElements()) {
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                RuleSymbol ruleSymbol = (RuleSymbol) grammarSymbol;
                genRule(ruleSymbol, ruleSymbol.references.size() == 0, i, this.grammar.tokenManager);
                i++;
            }
            exitIfError();
        }
        if (this.usingCustomAST) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("public new ");
            stringBuffer7.append(this.labeledElementASTType);
            stringBuffer7.append(" getAST()");
            println(stringBuffer7.toString());
            println("{");
            this.tabs++;
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append("return (");
            stringBuffer8.append(this.labeledElementASTType);
            stringBuffer8.append(") returnAST;");
            println(stringBuffer8.toString());
            this.tabs--;
            println("}");
            println("");
        }
        genInitFactory(this.grammar);
        genTokenStrings();
        genBitsets(this.bitsetsUsed, this.grammar.tokenManager.maxTokenType());
        this.tabs--;
        println("}");
        println("");
        this.tabs--;
        CSharpNameSpace cSharpNameSpace2 = nameSpace;
        if (cSharpNameSpace2 != null) {
            cSharpNameSpace2.emitClosures(this.currentOutput);
        }
        this.currentOutput.close();
        this.currentOutput = null;
    }
}
