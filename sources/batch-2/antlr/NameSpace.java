package antlr;

import java.io.PrintWriter;
import java.util.Enumeration;
import java.util.StringTokenizer;
import java.util.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NameSpace {
    private String _name;
    private Vector names = new Vector();

    void emitClosures(PrintWriter printWriter) {
        for (int i = 0; i < this.names.size(); i++) {
            printWriter.println("ANTLR_END_NAMESPACE");
        }
    }

    void emitDeclarations(PrintWriter printWriter) {
        Enumeration enumerationElements = this.names.elements();
        while (enumerationElements.hasMoreElements()) {
            String str = (String) enumerationElements.nextElement();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("ANTLR_BEGIN_NAMESPACE(");
            stringBuffer.append(str);
            stringBuffer.append(")");
            printWriter.println(stringBuffer.toString());
        }
    }

    public String getName() {
        return this._name;
    }

    protected void parse(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "::");
        while (stringTokenizer.hasMoreTokens()) {
            this.names.addElement(stringTokenizer.nextToken());
        }
    }

    public NameSpace(String str) {
        this._name = new String(str);
        parse(str);
    }
}
