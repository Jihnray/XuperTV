package antlr.collections.impl;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class LLEnumeration implements Enumeration {
    LLCell cursor;
    LList list;

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.cursor != null;
    }

    public LLEnumeration(LList lList) {
        this.list = lList;
        this.cursor = lList.head;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        if (hasMoreElements()) {
            LLCell lLCell = this.cursor;
            this.cursor = lLCell.next;
            return lLCell.data;
        }
        throw new NoSuchElementException();
    }
}
