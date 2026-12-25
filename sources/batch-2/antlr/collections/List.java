package antlr.collections;

import java.util.Enumeration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface List {
    void add(Object obj);

    void append(Object obj);

    Object elementAt(int i);

    Enumeration elements();

    boolean includes(Object obj);

    int length();
}
