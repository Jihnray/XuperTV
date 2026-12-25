package a7;

import android.os.Process;
import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f237a = "GetFileInfoTask";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z6.a f238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0003a f240d;

    /* JADX INFO: renamed from: a7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0003a {
        void b(long j, boolean z2);
    }

    private void a() {
        if (this.f239c.q()) {
            throw new e7.a(7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.net.HttpURLConnection] */
    private void b(String str) throws Throwable {
        Throwable th;
        IOException e;
        ProtocolException e2;
        MalformedURLException e3;
        this.f239c.x(str);
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Range", "bytes=0-");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        d(httpURLConnection, false);
                    } else {
                        if (responseCode != 206) {
                            throw new e7.a(3, responseCode, "UnSupported response code:" + responseCode);
                        }
                        d(httpURLConnection, true);
                    }
                    httpURLConnection.disconnect();
                } catch (MalformedURLException e4) {
                    e3 = e4;
                    throw new e7.a(2, "Bad url.", e3);
                } catch (ProtocolException e5) {
                    e2 = e5;
                    throw new e7.a(4, "Protocol error", e2);
                } catch (IOException e6) {
                    e = e6;
                    throw new e7.a(5, "IO error", e);
                }
            } catch (Throwable th2) {
                th = th2;
                if (str != 0) {
                    str.disconnect();
                }
                throw th;
            }
        } catch (MalformedURLException e7) {
            e3 = e7;
        } catch (ProtocolException e8) {
            e2 = e8;
        } catch (IOException e9) {
            e = e9;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            if (str != 0) {
                str.disconnect();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v4 */
    private void c(String str, String str2) throws Throwable {
        Throwable th;
        Exception e;
        HttpURLConnection httpURLConnection;
        this.f239c.x(str);
        ?? r0 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Range", "bytes=0-");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        d(httpURLConnection, false);
                    } else {
                        if (responseCode != 206) {
                            throw new e7.a(3, responseCode, "UnSupported response code:" + responseCode);
                        }
                        d(httpURLConnection, true);
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    b(str2);
                    if (httpURLConnection == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = str;
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != 0) {
                r0.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }

    private void d(HttpURLConnection httpURLConnection, boolean z2) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        long contentLength = (TextUtils.isEmpty(headerField) || headerField.equals("0") || headerField.equals("-1")) ? httpURLConnection.getContentLength() : Long.parseLong(headerField);
        if (contentLength <= 0) {
            throw new e7.a(6, "length <= 0");
        }
        a();
        this.f240d.b(contentLength, z2);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Process.setThreadPriority(10);
        try {
            if (TextUtils.isEmpty(this.f239c.a())) {
                b(this.f239c.n());
            } else {
                c(this.f239c.n(), this.f239c.a());
            }
        } catch (e7.a e) {
            this.f238b.a(this.f239c, e);
        } catch (Exception e2) {
            this.f238b.a(this.f239c, new e7.a(9, e2));
        }
    }

    public a(z6.a aVar, d7.a aVar2, InterfaceC0003a interfaceC0003a) {
        this.f238b = aVar;
        this.f239c = aVar2;
        this.f240d = interfaceC0003a;
    }
}
