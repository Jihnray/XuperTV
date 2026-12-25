package ld;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a$g implements a$b {
    private long a;
    private final List<a$c> b = Collections.synchronizedList(new ArrayList());

    @Override // ld.a$b
    public void a(a$c a_c) {
        this.a++;
        Thread thread = new Thread(a_c);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.a + ")");
        this.b.add(a_c);
        thread.start();
    }

    @Override // ld.a$b
    public void b(a$c a_c) {
        this.b.remove(a_c);
    }
}
