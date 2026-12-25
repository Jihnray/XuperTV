package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r6 implements Runnable {
    private final URL a;
    private final String b;
    final /* synthetic */ s6 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r4.n f162d;

    public r6(s6 s6Var, String str, URL url, byte[] bArr, Map map, r4.n nVar, byte[] bArr2) {
        this.c = s6Var;
        a4.n.e(str);
        a4.n.i(url);
        a4.n.i(nVar);
        this.a = url;
        this.f162d = nVar;
        this.b = str;
    }

    private final void b(final int i, final Exception exc, final byte[] bArr, final Map map) {
        ((j5) this.c).a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.q6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(i, exc, bArr, map);
            }
        });
    }

    final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        r4.n nVar = this.f162d;
        nVar.a.h(this.b, i, exc, bArr, map);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008c */
    /* JADX WARN: Code duplicated, block: B:50:0x009a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.measurement.internal.r6] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        IOException e8;
        Throwable th2;
        int responseCode;
        IOException e9;
        Throwable th3;
        InputStream inputStream;
        this.c.g();
        ?? r1 = 0;
        ?? r6 = 0;
        try {
            s6 s6Var = this.c;
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            ((j5) s6Var).a.z();
            r6 = 60000;
            r1 = 60000;
            httpURLConnection.setConnectTimeout(60000);
            ((j5) s6Var).a.z();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        b(responseCode, null, byteArray, headerFields);
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            th3 = th5;
                            inputStream = null;
                        }
                    } catch (IOException e10) {
                        e9 = e10;
                        r1 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, e9, null, r1);
                    } catch (Throwable th6) {
                        th2 = th6;
                        r6 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, null, null, r6);
                        throw th2;
                    }
                } catch (IOException e11) {
                    e9 = e11;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, e9, null, r1);
                } catch (Throwable th7) {
                    th2 = th7;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, null, null, r6);
                    throw th2;
                }
            } catch (IOException e12) {
                e8 = e12;
                e9 = e8;
                responseCode = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                b(responseCode, e9, null, r1);
            } catch (Throwable th8) {
                th = th8;
                th2 = th;
                responseCode = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                b(responseCode, null, null, r6);
                throw th2;
            }
        } catch (IOException e13) {
            e8 = e13;
            httpURLConnection = null;
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
        }
    }
}
