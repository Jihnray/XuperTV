package antlr.collections.impl;

import antlr.collections.AST;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ASTArray {
    public AST[] array;
    public int size = 0;

    public ASTArray add(AST ast) {
        AST[] astArr = this.array;
        int i = this.size;
        this.size = i + 1;
        astArr[i] = ast;
        return this;
    }

    public ASTArray(int i) {
        this.array = new AST[i];
    }
}
