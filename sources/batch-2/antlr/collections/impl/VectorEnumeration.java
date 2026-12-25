package antlr.collections.impl;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class VectorEnumeration implements Enumeration {
    int i = 0;
    Vector vector;

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        boolean z;
        synchronized (this.vector) {
            z = this.i <= this.vector.lastElement;
        }
        return z;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj;
        synchronized (this.vector) {
            int i = this.i;
            Vector vector = this.vector;
            if (i > vector.lastElement) {
                throw new NoSuchElementException("VectorEnumerator");
            }
            Object[] objArr = vector.data;
            this.i = i + 1;
            obj = objArr[i];
        }
        return obj;
    }

    VectorEnumeration(Vector vector) {
        this.vector = vector;
    }
}
