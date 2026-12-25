package antlr;

import antlr.collections.impl.Vector;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HTMLCodeGenerator extends CodeGenerator {
    protected boolean firstElementInAlt;
    protected int syntacticPredLevel = 0;
    protected boolean doingLexRules = false;
    protected AlternativeElement prevAltElem = null;

    @Override // antlr.CodeGenerator
    public void gen(ActionElement actionElement) {
    }

    public void genCommonBlock(AlternativeBlock alternativeBlock) {
        for (int i = 0; i < alternativeBlock.alternatives.size(); i++) {
            Alternative alternativeAt = alternativeBlock.getAlternativeAt(i);
            AlternativeElement alternativeElement = alternativeAt.head;
            if (i > 0 && alternativeBlock.alternatives.size() > 1) {
                _println("");
                print("|\t");
            }
            boolean z = this.firstElementInAlt;
            this.firstElementInAlt = true;
            this.tabs++;
            genAlt(alternativeAt);
            this.tabs--;
            this.firstElementInAlt = z;
        }
    }

    public void genLookaheadSetForBlock(AlternativeBlock alternativeBlock) {
        int i = 0;
        for (int i2 = 0; i2 < alternativeBlock.alternatives.size(); i2++) {
            int i3 = alternativeBlock.getAlternativeAt(i2).lookaheadDepth;
            if (i3 == Integer.MAX_VALUE) {
                i = this.grammar.maxk;
                break;
            } else {
                if (i < i3) {
                    i = i3;
                }
            }
        }
        for (int i4 = 1; i4 <= i; i4++) {
            printSet(i, i4, this.grammar.theLLkAnalyzer.look(i4, alternativeBlock));
        }
    }

    @Override // antlr.CodeGenerator
    public String getASTCreateString(GrammarAtom grammarAtom, String str) {
        return null;
    }

    @Override // antlr.CodeGenerator
    public String mapTreeId(String str, ActionTransInfo actionTransInfo) {
        return str;
    }

    @Override // antlr.CodeGenerator
    protected String processActionForSpecialSymbols(String str, int i, RuleBlock ruleBlock, ActionTransInfo actionTransInfo) {
        return str;
    }

    static String HTMLEncode(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                stringBuffer.append("&amp;");
            } else if (cCharAt == '\"') {
                stringBuffer.append("&quot;");
            } else if (cCharAt == '\'') {
                stringBuffer.append("&#039;");
            } else if (cCharAt == '<') {
                stringBuffer.append("&lt;");
            } else if (cCharAt == '>') {
                stringBuffer.append("&gt;");
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    @Override // antlr.CodeGenerator
    public void gen(BlockEndElement blockEndElement) {
    }

    public void genFollowSetForRuleBlock(RuleBlock ruleBlock) {
        printSet(this.grammar.maxk, 1, this.grammar.theLLkAnalyzer.FOLLOW(1, ruleBlock.endNode));
    }

    protected void genGenericBlock(AlternativeBlock alternativeBlock, String str) {
        if (alternativeBlock.alternatives.size() <= 1) {
            _print("( ");
        } else if (this.firstElementInAlt) {
            _print("(\t");
        } else {
            AlternativeElement alternativeElement = this.prevAltElem;
            if (alternativeElement == null || !(alternativeElement instanceof AlternativeBlock) || ((AlternativeBlock) alternativeElement).alternatives.size() == 1) {
                _println("");
                print("(\t");
            } else {
                _print("(\t");
            }
        }
        genCommonBlock(alternativeBlock);
        if (alternativeBlock.alternatives.size() <= 1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(")");
            stringBuffer.append(str);
            stringBuffer.append(" ");
            _print(stringBuffer.toString());
            return;
        }
        _println("");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(")");
        stringBuffer2.append(str);
        stringBuffer2.append(" ");
        print(stringBuffer2.toString());
        if (alternativeBlock.next instanceof BlockEndElement) {
            return;
        }
        _println("");
        print("");
    }

    protected void genHeader() {
        println("<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">");
        println("<HTML>");
        println("<HEAD>");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TITLE>Grammar ");
        stringBuffer.append(this.antlrTool.grammarFile);
        stringBuffer.append("</TITLE>");
        println(stringBuffer.toString());
        println("</HEAD>");
        println("<BODY>");
        println("<table summary=\"\" border=\"1\" cellpadding=\"5\">");
        println("<tr>");
        println("<td>");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("<font size=\"+2\">Grammar ");
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append("</font><br>");
        println(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("<a href=\"http://www.ANTLR.org\">ANTLR</a>-generated HTML file from ");
        stringBuffer3.append(this.antlrTool.grammarFile);
        println(stringBuffer3.toString());
        println("<p>");
        println("Terence Parr, <a href=\"http://www.magelang.com\">MageLang Institute</a>");
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("<br>ANTLR Version ");
        stringBuffer4.append(Tool.version);
        stringBuffer4.append("; 1989-1999");
        println(stringBuffer4.toString());
        println("</td>");
        println("</tr>");
        println("</table>");
        println("<PRE>");
    }

    protected void genLookaheadSetForAlt(Alternative alternative) {
        if (this.doingLexRules && alternative.cache[1].containsEpsilon()) {
            println("MATCHES ALL");
            return;
        }
        int i = alternative.lookaheadDepth;
        if (i == Integer.MAX_VALUE) {
            i = this.grammar.maxk;
        }
        for (int i2 = 1; i2 <= i; i2++) {
            printSet(i, i2, alternative.cache[i2]);
        }
    }

    public void genNextToken() {
        println("");
        println("/** Lexer nextToken rule:");
        println(" *  The lexer nextToken rule is synthesized from all of the user-defined");
        println(" *  lexer rules.  It logically consists of one big alternative block with");
        println(" *  each user-defined rule being an alternative.");
        println(" */");
        Grammar grammar = this.grammar;
        RuleBlock ruleBlockCreateNextTokenRule = MakeGrammar.createNextTokenRule(grammar, grammar.rules, "nextToken");
        RuleSymbol ruleSymbol = new RuleSymbol("mnextToken");
        ruleSymbol.setDefined();
        ruleSymbol.setBlock(ruleBlockCreateNextTokenRule);
        ruleSymbol.access = "private";
        this.grammar.define(ruleSymbol);
        genCommonBlock(ruleBlockCreateNextTokenRule);
    }

    public void genRule(RuleSymbol ruleSymbol) {
        if (ruleSymbol == null || !ruleSymbol.isDefined()) {
            return;
        }
        println("");
        String str = ruleSymbol.comment;
        if (str != null) {
            _println(HTMLEncode(str));
        }
        if (ruleSymbol.access.length() != 0 && !ruleSymbol.access.equals("public")) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(ruleSymbol.access);
            stringBuffer.append(" ");
            _print(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("<a name=\"");
        stringBuffer2.append(ruleSymbol.getId());
        stringBuffer2.append("\">");
        _print(stringBuffer2.toString());
        _print(ruleSymbol.getId());
        _print("</a>");
        RuleBlock block = ruleSymbol.getBlock();
        _println("");
        this.tabs++;
        print(":\t");
        genCommonBlock(block);
        _println("");
        println(";");
        this.tabs--;
    }

    protected void genSynPred(SynPredBlock synPredBlock) {
        this.syntacticPredLevel++;
        genGenericBlock(synPredBlock, " =>");
        this.syntacticPredLevel--;
    }

    public void genTail() {
        println("</PRE>");
        println("</BODY>");
        println("</HTML>");
    }

    protected void genTokenTypes(TokenManager tokenManager) {
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Generating ");
        stringBuffer.append(tokenManager.getName());
        stringBuffer.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer.append(CodeGenerator.TokenTypesFileExt);
        tool.reportProgress(stringBuffer.toString());
        Tool tool2 = this.antlrTool;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(tokenManager.getName());
        stringBuffer2.append(CodeGenerator.TokenTypesFileSuffix);
        stringBuffer2.append(CodeGenerator.TokenTypesFileExt);
        this.currentOutput = tool2.openOutputFile(stringBuffer2.toString());
        this.tabs = 0;
        genHeader();
        println("");
        println("*** Tokens used by the parser");
        println("This is a list of the token numeric values and the corresponding");
        println("token identifiers.  Some tokens are literals, and because of that");
        println("they have no identifiers.  Literals are double-quoted.");
        this.tabs++;
        Vector vocabulary = tokenManager.getVocabulary();
        for (int i = 4; i < vocabulary.size(); i++) {
            String str = (String) vocabulary.elementAt(i);
            if (str != null) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str);
                stringBuffer3.append(" = ");
                stringBuffer3.append(i);
                println(stringBuffer3.toString());
            }
        }
        this.tabs--;
        println("*** End of tokens used by the parser");
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public String getASTCreateString(Vector vector) {
        return null;
    }

    public void printSet(int i, int i2, Lookahead lookahead) {
        int[] array = lookahead.fset.toArray();
        if (i != 1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("k==");
            stringBuffer.append(i2);
            stringBuffer.append(": {");
            print(stringBuffer.toString());
        } else {
            print("{ ");
        }
        if (array.length > 5) {
            _println("");
            this.tabs++;
            print("");
        }
        int i3 = 0;
        for (int i4 = 0; i4 < array.length; i4++) {
            i3++;
            if (i3 > 5) {
                _println("");
                print("");
                i3 = 0;
            }
            if (this.doingLexRules) {
                _print(this.charFormatter.literalChar(array[i4]));
            } else {
                _print((String) this.grammar.tokenManager.getVocabulary().elementAt(array[i4]));
            }
            if (i4 != array.length - 1) {
                _print(", ");
            }
        }
        if (array.length > 5) {
            _println("");
            this.tabs--;
            print("");
        }
        _println(" }");
    }

    public HTMLCodeGenerator() {
        this.charFormatter = new JavaCharFormatter();
    }

    @Override // antlr.CodeGenerator
    public void gen() {
        try {
            Enumeration enumerationElements = this.behavior.grammars.elements();
            while (enumerationElements.hasMoreElements()) {
                Grammar grammar = (Grammar) enumerationElements.nextElement();
                grammar.setCodeGenerator(this);
                grammar.generate();
                if (this.antlrTool.hasError()) {
                    this.antlrTool.fatalError("Exiting due to errors.");
                }
            }
        } catch (IOException e) {
            this.antlrTool.reportException(e, null);
        }
    }

    protected void genAlt(Alternative alternative) {
        if (alternative.getTreeSpecifier() != null) {
            _print(alternative.getTreeSpecifier().getText());
        }
        this.prevAltElem = null;
        for (AlternativeElement alternativeElement = alternative.head; !(alternativeElement instanceof BlockEndElement); alternativeElement = alternativeElement.next) {
            alternativeElement.generate();
            this.firstElementInAlt = false;
            this.prevAltElem = alternativeElement;
        }
    }

    @Override // antlr.CodeGenerator
    public void gen(AlternativeBlock alternativeBlock) {
        genGenericBlock(alternativeBlock, "");
    }

    @Override // antlr.CodeGenerator
    public void gen(CharLiteralElement charLiteralElement) {
        if (charLiteralElement.not) {
            _print("~");
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(HTMLEncode(charLiteralElement.atomText));
        stringBuffer.append(" ");
        _print(stringBuffer.toString());
    }

    @Override // antlr.CodeGenerator
    public void gen(CharRangeElement charRangeElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(charRangeElement.beginText);
        stringBuffer.append("..");
        stringBuffer.append(charRangeElement.endText);
        stringBuffer.append(" ");
        print(stringBuffer.toString());
    }

    @Override // antlr.CodeGenerator
    public void gen(LexerGrammar lexerGrammar) {
        setGrammar(lexerGrammar);
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Generating ");
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(CodeGenerator.TokenTypesFileExt);
        tool.reportProgress(stringBuffer.toString());
        Tool tool2 = this.antlrTool;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(CodeGenerator.TokenTypesFileExt);
        this.currentOutput = tool2.openOutputFile(stringBuffer2.toString());
        this.tabs = 0;
        this.doingLexRules = true;
        genHeader();
        println("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(HTMLEncode(str));
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("Definition of lexer ");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append(", which is a subclass of ");
        stringBuffer3.append(this.grammar.getSuperClass());
        stringBuffer3.append(".");
        println(stringBuffer3.toString());
        genNextToken();
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            RuleSymbol ruleSymbol = (RuleSymbol) enumerationElements.nextElement();
            if (!ruleSymbol.id.equals("mnextToken")) {
                genRule(ruleSymbol);
            }
        }
        this.currentOutput.close();
        this.currentOutput = null;
        this.doingLexRules = false;
    }

    @Override // antlr.CodeGenerator
    public void gen(OneOrMoreBlock oneOrMoreBlock) {
        genGenericBlock(oneOrMoreBlock, "+");
    }

    @Override // antlr.CodeGenerator
    public void gen(ParserGrammar parserGrammar) {
        setGrammar(parserGrammar);
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Generating ");
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".html");
        tool.reportProgress(stringBuffer.toString());
        Tool tool2 = this.antlrTool;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(".html");
        this.currentOutput = tool2.openOutputFile(stringBuffer2.toString());
        this.tabs = 0;
        genHeader();
        println("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(HTMLEncode(str));
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("Definition of parser ");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append(", which is a subclass of ");
        stringBuffer3.append(this.grammar.getSuperClass());
        stringBuffer3.append(".");
        println(stringBuffer3.toString());
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            println("");
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                genRule((RuleSymbol) grammarSymbol);
            }
        }
        this.tabs--;
        println("");
        genTail();
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public void gen(RuleRefElement ruleRefElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<a href=\"");
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".html#");
        stringBuffer.append(ruleRefElement.targetRule);
        stringBuffer.append("\">");
        _print(stringBuffer.toString());
        _print(ruleRefElement.targetRule);
        _print("</a>");
        _print(" ");
    }

    @Override // antlr.CodeGenerator
    public void gen(StringLiteralElement stringLiteralElement) {
        if (stringLiteralElement.not) {
            _print("~");
        }
        _print(HTMLEncode(stringLiteralElement.atomText));
        _print(" ");
    }

    @Override // antlr.CodeGenerator
    public void gen(TokenRangeElement tokenRangeElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tokenRangeElement.beginText);
        stringBuffer.append("..");
        stringBuffer.append(tokenRangeElement.endText);
        stringBuffer.append(" ");
        print(stringBuffer.toString());
    }

    @Override // antlr.CodeGenerator
    public void gen(TokenRefElement tokenRefElement) {
        if (tokenRefElement.not) {
            _print("~");
        }
        _print(tokenRefElement.atomText);
        _print(" ");
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeElement treeElement) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(treeElement);
        stringBuffer.append(" ");
        print(stringBuffer.toString());
    }

    @Override // antlr.CodeGenerator
    public void gen(TreeWalkerGrammar treeWalkerGrammar) {
        setGrammar(treeWalkerGrammar);
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Generating ");
        stringBuffer.append(this.grammar.getClassName());
        stringBuffer.append(".html");
        tool.reportProgress(stringBuffer.toString());
        Tool tool2 = this.antlrTool;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.grammar.getClassName());
        stringBuffer2.append(".html");
        this.currentOutput = tool2.openOutputFile(stringBuffer2.toString());
        this.tabs = 0;
        genHeader();
        println("");
        println("");
        String str = this.grammar.comment;
        if (str != null) {
            _println(HTMLEncode(str));
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("Definition of tree parser ");
        stringBuffer3.append(this.grammar.getClassName());
        stringBuffer3.append(", which is a subclass of ");
        stringBuffer3.append(this.grammar.getSuperClass());
        stringBuffer3.append(".");
        println(stringBuffer3.toString());
        println("");
        this.tabs++;
        Enumeration enumerationElements = this.grammar.rules.elements();
        while (enumerationElements.hasMoreElements()) {
            println("");
            GrammarSymbol grammarSymbol = (GrammarSymbol) enumerationElements.nextElement();
            if (grammarSymbol instanceof RuleSymbol) {
                genRule((RuleSymbol) grammarSymbol);
            }
        }
        this.tabs--;
        println("");
        this.currentOutput.close();
        this.currentOutput = null;
    }

    @Override // antlr.CodeGenerator
    public void gen(WildcardElement wildcardElement) {
        _print(". ");
    }

    @Override // antlr.CodeGenerator
    public void gen(ZeroOrMoreBlock zeroOrMoreBlock) {
        genGenericBlock(zeroOrMoreBlock, "*");
    }
}
