package antlr.collections.impl;

import antlr.collections.AST;
import antlr.collections.ASTEnumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ASTEnumerator implements ASTEnumeration {
    int i = 0;
    VectorEnumerator nodes;

    @Override // antlr.collections.ASTEnumeration
    public boolean hasMoreNodes() {
        boolean z;
        synchronized (this.nodes) {
            z = this.i <= this.nodes.vector.lastElement;
        }
        return z;
    }

    @Override // antlr.collections.ASTEnumeration
    public AST nextNode() {
        AST ast;
        synchronized (this.nodes) {
            int i = this.i;
            Vector vector = this.nodes.vector;
            if (i > vector.lastElement) {
                throw new NoSuchElementException("ASTEnumerator");
            }
            Object[] objArr = vector.data;
            this.i = i + 1;
            ast = (AST) objArr[i];
        }
        return ast;
    }

    public ASTEnumerator(Vector vector) {
        this.nodes = new VectorEnumerator(vector);
    }
}
