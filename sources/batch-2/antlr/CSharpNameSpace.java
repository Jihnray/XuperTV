package antlr;

import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CSharpNameSpace extends NameSpace {
    @Override // antlr.NameSpace
    void emitClosures(PrintWriter printWriter) {
        printWriter.println("}");
    }

    @Override // antlr.NameSpace
    void emitDeclarations(PrintWriter printWriter) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("namespace ");
        stringBuffer.append(getName());
        printWriter.println(stringBuffer.toString());
        printWriter.println("{");
    }

    public CSharpNameSpace(String str) {
        super(str);
    }
}
