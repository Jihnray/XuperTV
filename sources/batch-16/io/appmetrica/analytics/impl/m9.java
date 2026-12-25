package io.appmetrica.analytics.impl;

import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m9 extends Gf {
    public final C0008nh a;
    public final C0054ph b;
    public final bh c;

    public final X8 a(int i) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = cb.a(i).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.c);
        } else if (iOrdinal == 27) {
            linkedList.add(this.b);
            linkedList.add(this.a);
        }
        return new W8(linkedList);
    }

    public m9(Y4 y4) {
        this.a = new C0008nh(y4);
        this.b = new C0054ph(y4);
        this.c = new bh(y4);
    }
}
