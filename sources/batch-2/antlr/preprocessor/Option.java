package antlr.preprocessor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Option {
    protected Grammar enclosingGrammar;
    protected String name;
    protected String rhs;

    public Grammar getEnclosingGrammar() {
        return this.enclosingGrammar;
    }

    public String getName() {
        return this.name;
    }

    public String getRHS() {
        return this.rhs;
    }

    public void setEnclosingGrammar(Grammar grammar) {
        this.enclosingGrammar = grammar;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRHS(String str) {
        this.rhs = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\t");
        stringBuffer.append(this.name);
        stringBuffer.append("=");
        stringBuffer.append(this.rhs);
        return stringBuffer.toString();
    }

    public Option(String str, String str2, Grammar grammar) {
        this.name = str;
        this.rhs = str2;
        setEnclosingGrammar(grammar);
    }
}
