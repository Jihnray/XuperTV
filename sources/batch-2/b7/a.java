package b7;

import android.os.Process;
import android.text.TextUtils;
import d7.b;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements Runnable {
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z6.a f341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y6.a f342c;
    private final d7.a d;
    private final InterfaceC0017a e;
    private long f;
    private InputStream g;

    /* JADX INFO: renamed from: b7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0017a {
        void a();

        void c();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x010a */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe */
    /* JADX WARN: Code duplicated, block: B:81:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.net.HttpURLConnection] */
    private void b(String str) throws Throwable {
        Throwable th;
        Exception e;
        IOException e2;
        ProtocolException e3;
        InputStream inputStream;
        try {
            try {
                HttpURLConnection httpURLConnectionD = d(str);
                try {
                    long jF = this.a.f();
                    if (this.d.r()) {
                        jF = this.a.f() + this.f;
                        httpURLConnectionD.setRequestProperty("Range", "bytes=" + jF + "-" + this.a.c());
                    }
                    int responseCode = httpURLConnectionD.getResponseCode();
                    if (responseCode != 206 && responseCode != 200) {
                        throw new e7.a(8, responseCode, "UnSupported response code:" + responseCode);
                    }
                    this.g = httpURLConnectionD.getInputStream();
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.d.i(), "rwd");
                    randomAccessFile.seek(jF);
                    byte[] bArr = new byte[4096];
                    int i = 0;
                    while (true) {
                        a();
                        int i2 = this.g.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        randomAccessFile.write(bArr, 0, i2);
                        i += i2;
                        this.a.l(this.f + ((long) i));
                        this.e.c();
                    }
                    this.e.a();
                    a();
                    InputStream inputStream2 = this.g;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                            this.g = null;
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    httpURLConnectionD.disconnect();
                } catch (e7.b e5) {
                } catch (e7.a e6) {
                } catch (ProtocolException e7) {
                    e3 = e7;
                    throw new e7.a(4, "Protocol error", e3);
                } catch (IOException e8) {
                    e2 = e8;
                    throw new e7.a(5, "IO error", e2);
                } catch (Exception e9) {
                    e = e9;
                    throw new e7.a(9, "Unknown error", e);
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = this.g;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        this.g = null;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                if (str != 0) {
                    throw th;
                }
                str.disconnect();
                throw th;
            }
        } catch (e7.b e11) {
            throw e11;
        } catch (e7.a e12) {
            throw e12;
        } catch (ProtocolException e13) {
            e3 = e13;
        } catch (IOException e14) {
            e2 = e14;
        } catch (Exception e15) {
            e = e15;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            inputStream = this.g;
            if (inputStream != null) {
                try {
                    inputStream.close();
                    this.g = null;
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            if (str != 0) {
                throw th;
            }
            str.disconnect();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:66:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.net.HttpURLConnection] */
    private void c(String str, String str2) throws Throwable {
        Throwable th;
        Exception e;
        HttpURLConnection httpURLConnectionD;
        InputStream inputStream;
        try {
            try {
                httpURLConnectionD = d(str);
                try {
                    long jF = this.a.f();
                    if (this.d.r()) {
                        jF = this.a.f() + this.f;
                        httpURLConnectionD.setRequestProperty("Range", "bytes=" + jF + "-" + this.a.c());
                    }
                    int responseCode = httpURLConnectionD.getResponseCode();
                    if (responseCode != 206 && responseCode != 200) {
                        throw new e7.a(8, responseCode, "UnSupported response code:" + responseCode);
                    }
                    this.g = httpURLConnectionD.getInputStream();
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.d.i(), "rwd");
                    randomAccessFile.seek(jF);
                    byte[] bArr = new byte[4096];
                    int i = 0;
                    while (true) {
                        a();
                        int i2 = this.g.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        randomAccessFile.write(bArr, 0, i2);
                        i += i2;
                        this.a.l(this.f + ((long) i));
                        this.e.c();
                    }
                    this.e.a();
                    a();
                    InputStream inputStream2 = this.g;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                            this.g = null;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    b(str2);
                    InputStream inputStream3 = this.g;
                    if (inputStream3 != null) {
                        try {
                            inputStream3.close();
                            this.g = null;
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (httpURLConnectionD == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = this.g;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        this.g = null;
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (str != 0) {
                    throw th;
                }
                str.disconnect();
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            httpURLConnectionD = null;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            inputStream = this.g;
            if (inputStream != null) {
                try {
                    inputStream.close();
                    this.g = null;
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            if (str != 0) {
                throw th;
            }
            str.disconnect();
            throw th;
        }
        httpURLConnectionD.disconnect();
    }

    public HttpURLConnection d(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(this.f342c.a());
                httpURLConnection.setReadTimeout(this.f342c.h());
                httpURLConnection.setRequestMethod(this.f342c.g());
                this.a.f();
                if (this.d.r()) {
                    httpURLConnection.setRequestProperty("Range", "bytes=" + (this.a.f() + this.f) + "-" + this.a.c());
                }
                httpURLConnection.disconnect();
                return httpURLConnection;
            } catch (Exception unused) {
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return httpURLConnection2;
            } catch (Throwable th2) {
                th = th2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    private void a() {
        if (this.d.q()) {
            throw new e7.b(7);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Process.setThreadPriority(10);
        try {
            a();
            if ((this.a.f() + this.f) - 1 == this.a.c()) {
                this.e.a();
            } else if (TextUtils.isEmpty(this.a.a())) {
                b(this.a.h());
            } else {
                c(this.a.h(), this.a.a());
            }
        } catch (e7.a e) {
            if (e.a() != 7) {
                this.f341b.a(this.d, e);
                return;
            }
            this.d.D(6);
            this.d.y(e);
            this.f341b.b(this.d);
        }
    }

    public a(b bVar, z6.a aVar, y6.a aVar2, d7.a aVar3, InterfaceC0017a interfaceC0017a) {
        long jE;
        this.a = bVar;
        this.f341b = aVar;
        this.f342c = aVar2;
        this.d = aVar3;
        if (aVar3.r()) {
            jE = bVar.e();
        } else {
            jE = 0;
        }
        this.f = jE;
        this.e = interfaceC0017a;
    }
}
