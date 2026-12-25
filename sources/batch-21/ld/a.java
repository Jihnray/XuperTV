package ld;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a {
    private static final Pattern h = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    private static final Pattern i = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    private static final Pattern j = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    private static final Logger k = Logger.getLogger(a.class.getName());
    private final String a;
    private final int b;
    private volatile ServerSocket c;
    private r d;
    private Thread e;
    protected b f;
    private u g;

    public a(int i2) {
        this(null, i2);
    }

    public a(String str, int i2) {
        this.d = new h();
        this.a = str;
        this.b = i2;
        v(new k(this, null));
        u(new g());
    }

    protected static String l(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            k.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public static o o(String str) {
        return q(o.d.d, "text/html", str);
    }

    public static o p(o.c cVar, String str, InputStream inputStream, long j2) {
        return new o(cVar, str, inputStream, j2);
    }

    public static o q(o.c cVar, String str, String str2) {
        byte[] bytes;
        d dVar = new d(str);
        if (str2 == null) {
            return p(cVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(dVar.e()).newEncoder().canEncode(str2)) {
                dVar = dVar.g();
            }
            bytes = str2.getBytes(dVar.e());
        } catch (UnsupportedEncodingException e) {
            k.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bytes = new byte[0];
        }
        return p(cVar, dVar.c(), new ByteArrayInputStream(bytes), bytes.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e) {
                k.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    protected c j(Socket socket, InputStream inputStream) {
        return new c(this, inputStream, socket);
    }

    protected q k(int i2) {
        return new q(this, i2);
    }

    public final int m() {
        if (this.c == null) {
            return -1;
        }
        return this.c.getLocalPort();
    }

    public r n() {
        return this.d;
    }

    @Deprecated
    public o s(String str, n nVar, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return q(o.d.r, "text/plain", "Not Found");
    }

    public o t(m mVar) {
        HashMap map = new HashMap();
        n nVarD = mVar.d();
        if (n.b.equals(nVarD) || n.c.equals(nVarD)) {
            try {
                mVar.c(map);
            } catch (IOException e) {
                return q(o.d.E, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            } catch (p e2) {
                return q(e2.a(), "text/plain", e2.getMessage());
            }
        }
        Map mapB = mVar.b();
        mapB.put("NanoHttpd.QUERY_STRING", mVar.e());
        return s(mVar.f(), nVarD, mVar.a(), mapB, map);
    }

    public void u(b bVar) {
        this.f = bVar;
    }

    public void v(u uVar) {
        this.g = uVar;
    }

    public void w(int i2, boolean z) throws IOException {
        this.c = n().a();
        this.c.setReuseAddress(true);
        q qVarK = k(i2);
        Thread thread = new Thread(qVarK);
        this.e = thread;
        thread.setDaemon(z);
        this.e.setName("NanoHttpd Main Listener");
        this.e.start();
        while (!q.a(qVarK) && q.b(qVarK) == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (q.b(qVarK) == null) {
        } else {
            throw q.b(qVarK);
        }
    }

    protected boolean x(o oVar) {
        if (oVar.d() != null && (oVar.d().toLowerCase().contains("text/") || oVar.d().toLowerCase().contains("/json"))) {
            return true;
        }
        return false;
    }
}
