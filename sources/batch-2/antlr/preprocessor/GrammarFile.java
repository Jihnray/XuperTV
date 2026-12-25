package antlr.preprocessor;

import antlr.collections.impl.IndexedVector;
import java.io.PrintWriter;
import java.util.Enumeration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GrammarFile {
    protected String fileName;
    protected IndexedVector options;
    protected antlr.Tool tool;
    protected String headerAction = "";
    protected boolean expanded = false;
    protected IndexedVector grammars = new IndexedVector();

    public void addGrammar(Grammar grammar) {
        this.grammars.appendElement(grammar.getName(), grammar);
    }

    public void addHeaderAction(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.headerAction);
        stringBuffer.append(str);
        stringBuffer.append(System.getProperty("line.separator"));
        this.headerAction = stringBuffer.toString();
    }

    public void generateExpandedFile() {
        if (this.expanded) {
            PrintWriter printWriterOpenOutputFile = this.tool.openOutputFile(nameForExpandedGrammarFile(getName()));
            printWriterOpenOutputFile.println(toString());
            printWriterOpenOutputFile.close();
        }
    }

    public IndexedVector getGrammars() {
        return this.grammars;
    }

    public String getName() {
        return this.fileName;
    }

    public String nameForExpandedGrammarFile(String str) {
        if (!this.expanded) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("expanded");
        stringBuffer.append(this.tool.fileMinusPath(str));
        return stringBuffer.toString();
    }

    public void setExpanded(boolean z) {
        this.expanded = z;
    }

    public void setOptions(IndexedVector indexedVector) {
        this.options = indexedVector;
    }

    public String toString() {
        String str = this.headerAction;
        if (str == null) {
            str = "";
        }
        IndexedVector indexedVector = this.options;
        String strOptionsToString = indexedVector != null ? Hierarchy.optionsToString(indexedVector) : "";
        StringBuffer stringBuffer = new StringBuffer(10000);
        stringBuffer.append(str);
        stringBuffer.append(strOptionsToString);
        Enumeration enumerationElements = this.grammars.elements();
        while (enumerationElements.hasMoreElements()) {
            stringBuffer.append(((Grammar) enumerationElements.nextElement()).toString());
        }
        return stringBuffer.toString();
    }

    public GrammarFile(antlr.Tool tool, String str) {
        this.fileName = str;
        this.tool = tool;
    }
}
