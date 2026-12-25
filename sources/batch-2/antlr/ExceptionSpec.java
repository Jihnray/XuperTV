package antlr;

import antlr.collections.impl.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class ExceptionSpec {
    protected Vector handlers = new Vector();
    protected Token label;

    public void addHandler(ExceptionHandler exceptionHandler) {
        this.handlers.appendElement(exceptionHandler);
    }

    public ExceptionSpec(Token token) {
        this.label = token;
    }
}
