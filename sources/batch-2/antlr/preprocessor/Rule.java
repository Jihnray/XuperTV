package antlr.preprocessor;

import antlr.collections.impl.IndexedVector;
import java.util.Enumeration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Rule {
    protected String args;
    protected boolean bang = false;
    protected String block;
    protected Grammar enclosingGrammar;
    protected String initAction;
    protected String name;
    protected IndexedVector options;
    protected String returnValue;
    protected String throwsSpec;
    protected String visibility;

    public void setBang() {
        this.bang = true;
    }

    public String getArgs() {
        return this.args;
    }

    public boolean getBang() {
        return this.bang;
    }

    public String getName() {
        return this.name;
    }

    public String getReturnValue() {
        return this.returnValue;
    }

    public String getVisibility() {
        return this.visibility;
    }

    public boolean narrowerVisibility(Rule rule) {
        if (this.visibility.equals("public")) {
            return !rule.equals("public");
        }
        if (this.visibility.equals("protected")) {
            return rule.equals("private");
        }
        this.visibility.equals("private");
        return false;
    }

    public boolean sameSignature(Rule rule) {
        boolean zEquals = this.name.equals(rule.getName());
        String str = this.args;
        boolean zEquals2 = str != null ? str.equals(rule.getArgs()) : true;
        String str2 = this.returnValue;
        return zEquals && zEquals2 && (str2 != null ? str2.equals(rule.getReturnValue()) : true);
    }

    public void setArgs(String str) {
        this.args = str;
    }

    public void setEnclosingGrammar(Grammar grammar) {
        this.enclosingGrammar = grammar;
    }

    public void setInitAction(String str) {
        this.initAction = str;
    }

    public void setOptions(IndexedVector indexedVector) {
        this.options = indexedVector;
    }

    public void setReturnValue(String str) {
        this.returnValue = str;
    }

    public void setThrowsSpec(String str) {
        this.throwsSpec = str;
    }

    public void setVisibility(String str) {
        this.visibility = str;
    }

    public String toString() {
        String string;
        String string2 = "";
        if (this.returnValue == null) {
            string = "";
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("returns ");
            stringBuffer.append(this.returnValue);
            string = stringBuffer.toString();
        }
        String str = this.args;
        if (str == null) {
            str = "";
        }
        String str2 = getBang() ? "!" : "";
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("");
        if (this.visibility != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(this.visibility);
            stringBuffer3.append(" ");
            string2 = stringBuffer3.toString();
        }
        stringBuffer2.append(string2);
        String string3 = stringBuffer2.toString();
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(string3);
        stringBuffer4.append(this.name);
        stringBuffer4.append(str2);
        stringBuffer4.append(str);
        stringBuffer4.append(" ");
        stringBuffer4.append(string);
        stringBuffer4.append(this.throwsSpec);
        String string4 = stringBuffer4.toString();
        if (this.options != null) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(string4);
            stringBuffer5.append(System.getProperty("line.separator"));
            stringBuffer5.append("options {");
            stringBuffer5.append(System.getProperty("line.separator"));
            String string5 = stringBuffer5.toString();
            Enumeration enumerationElements = this.options.elements();
            while (enumerationElements.hasMoreElements()) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(string5);
                stringBuffer6.append((Option) enumerationElements.nextElement());
                stringBuffer6.append(System.getProperty("line.separator"));
                string5 = stringBuffer6.toString();
            }
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(string5);
            stringBuffer7.append("}");
            stringBuffer7.append(System.getProperty("line.separator"));
            string4 = stringBuffer7.toString();
        }
        if (this.initAction != null) {
            StringBuffer stringBuffer8 = new StringBuffer();
            stringBuffer8.append(string4);
            stringBuffer8.append(this.initAction);
            stringBuffer8.append(System.getProperty("line.separator"));
            string4 = stringBuffer8.toString();
        }
        StringBuffer stringBuffer9 = new StringBuffer();
        stringBuffer9.append(string4);
        stringBuffer9.append(this.block);
        return stringBuffer9.toString();
    }

    public Rule(String str, String str2, IndexedVector indexedVector, Grammar grammar) {
        this.name = str;
        this.block = str2;
        this.options = indexedVector;
        setEnclosingGrammar(grammar);
    }
}
