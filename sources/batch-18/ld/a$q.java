package ld;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Level;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a$q implements Runnable {
    private final int a;
    private IOException b;
    private boolean c = false;
    final /* synthetic */ a d;

    public a$q(a aVar, int i) {
        this.d = aVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a.i(this.d).bind(a.g(this.d) != null ? new InetSocketAddress(a.g(this.d), a.h(this.d)) : new InetSocketAddress(a.h(this.d)));
            this.c = true;
            do {
                try {
                    Socket socketAccept = a.i(this.d).accept();
                    int i = this.a;
                    if (i > 0) {
                        socketAccept.setSoTimeout(i);
                    }
                    InputStream inputStream = socketAccept.getInputStream();
                    a aVar = this.d;
                    aVar.f.a(aVar.j(socketAccept, inputStream));
                } catch (IOException e) {
                    a.c().log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
            } while (!a.i(this.d).isClosed());
        } catch (IOException e2) {
            this.b = e2;
        }
    }
}
