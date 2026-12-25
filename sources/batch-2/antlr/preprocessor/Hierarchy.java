package antlr.preprocessor;

import antlr.ANTLRException;
import antlr.TokenStreamException;
import antlr.collections.impl.IndexedVector;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Hierarchy {
    protected Grammar LexerRoot;
    protected Grammar ParserRoot;
    protected Grammar TreeParserRoot;
    protected antlr.Tool antlrTool;
    protected Hashtable symbols = new Hashtable(10);
    protected Hashtable files = new Hashtable(10);

    public static String optionsToString(IndexedVector indexedVector) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("options {");
        stringBuffer.append(System.getProperty("line.separator"));
        String string = stringBuffer.toString();
        Enumeration enumerationElements = indexedVector.elements();
        while (enumerationElements.hasMoreElements()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            stringBuffer2.append((Option) enumerationElements.nextElement());
            stringBuffer2.append(System.getProperty("line.separator"));
            string = stringBuffer2.toString();
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(string);
        stringBuffer3.append("}");
        stringBuffer3.append(System.getProperty("line.separator"));
        stringBuffer3.append(System.getProperty("line.separator"));
        return stringBuffer3.toString();
    }

    public void addGrammarFile(GrammarFile grammarFile) {
        this.files.put(grammarFile.getName(), grammarFile);
    }

    public GrammarFile getFile(String str) {
        return (GrammarFile) this.files.get(str);
    }

    public Grammar getGrammar(String str) {
        return (Grammar) this.symbols.get(str);
    }

    public antlr.Tool getTool() {
        return this.antlrTool;
    }

    public void readGrammarFile(String str) {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        addGrammarFile(new GrammarFile(this.antlrTool, str));
        PreprocessorLexer preprocessorLexer = new PreprocessorLexer(bufferedReader);
        preprocessorLexer.setFilename(str);
        Preprocessor preprocessor = new Preprocessor(preprocessorLexer);
        preprocessor.setTool(this.antlrTool);
        preprocessor.setFilename(str);
        try {
            preprocessor.grammarFile(this, str);
        } catch (TokenStreamException e) {
            antlr.Tool tool = this.antlrTool;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Token stream error reading grammar(s):\n");
            stringBuffer.append(e);
            tool.toolError(stringBuffer.toString());
        } catch (ANTLRException e2) {
            antlr.Tool tool2 = this.antlrTool;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("error reading grammar(s):\n");
            stringBuffer2.append(e2);
            tool2.toolError(stringBuffer2.toString());
        }
    }

    public void setTool(antlr.Tool tool) {
        this.antlrTool = tool;
    }

    public boolean verifyThatHierarchyIsComplete() {
        Enumeration enumerationElements = this.symbols.elements();
        boolean z = true;
        while (enumerationElements.hasMoreElements()) {
            Grammar grammar = (Grammar) enumerationElements.nextElement();
            if (grammar.getSuperGrammarName() != null && grammar.getSuperGrammar() == null) {
                antlr.Tool tool = this.antlrTool;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("grammar ");
                stringBuffer.append(grammar.getSuperGrammarName());
                stringBuffer.append(" not defined");
                tool.toolError(stringBuffer.toString());
                this.symbols.remove(grammar.getName());
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        Enumeration enumerationElements2 = this.symbols.elements();
        while (enumerationElements2.hasMoreElements()) {
            Grammar grammar2 = (Grammar) enumerationElements2.nextElement();
            if (grammar2.getSuperGrammarName() != null) {
                grammar2.setType(findRoot(grammar2).getName());
            }
        }
        return true;
    }

    public Hierarchy(antlr.Tool tool) {
        this.LexerRoot = null;
        this.ParserRoot = null;
        this.TreeParserRoot = null;
        this.antlrTool = tool;
        this.LexerRoot = new Grammar(tool, "Lexer", null, null);
        this.ParserRoot = new Grammar(tool, "Parser", null, null);
        this.TreeParserRoot = new Grammar(tool, "TreeParser", null, null);
        this.LexerRoot.setPredefined(true);
        this.ParserRoot.setPredefined(true);
        this.TreeParserRoot.setPredefined(true);
        this.symbols.put(this.LexerRoot.getName(), this.LexerRoot);
        this.symbols.put(this.ParserRoot.getName(), this.ParserRoot);
        this.symbols.put(this.TreeParserRoot.getName(), this.TreeParserRoot);
    }

    public void addGrammar(Grammar grammar) {
        grammar.setHierarchy(this);
        this.symbols.put(grammar.getName(), grammar);
        getFile(grammar.getFileName()).addGrammar(grammar);
    }

    public void expandGrammarsInFile(String str) {
        Enumeration enumerationElements = getFile(str).getGrammars().elements();
        while (enumerationElements.hasMoreElements()) {
            ((Grammar) enumerationElements.nextElement()).expandInPlace();
        }
    }

    public Grammar findRoot(Grammar grammar) {
        Grammar superGrammar;
        if (grammar.getSuperGrammarName() == null || (superGrammar = grammar.getSuperGrammar()) == null) {
            return grammar;
        }
        return findRoot(superGrammar);
    }
}
