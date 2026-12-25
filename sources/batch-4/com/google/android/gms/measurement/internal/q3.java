package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q3 implements Runnable {
    private final URL a;
    private final byte[] b;
    private final o3 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ r3 f148f;

    public q3(r3 r3Var, String str, URL url, byte[] bArr, Map map, o3 o3Var) {
        this.f148f = r3Var;
        a4.n.e(str);
        a4.n.i(url);
        a4.n.i(o3Var);
        this.a = url;
        this.b = bArr;
        this.c = o3Var;
        this.f146d = str;
        this.f147e = map;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0144 */
    /* JADX WARN: Code duplicated, block: B:77:0x0184 */
    /* JADX WARN: Code duplicated, block: B:79:0x0168 */
    /* JADX WARN: Code duplicated, block: B:81:0x0128 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00fe: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:251), block:B:42:0x00fc */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0104: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:257), block:B:44:0x0101 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        IOException e8;
        int i;
        p3 p3Var;
        o4 o4VarA;
        IOException iOException;
        int i2;
        Map map;
        Map map2;
        Throwable th2;
        InputStream inputStream;
        this.f148f.g();
        OutputStream outputStream = null;
        Map map3 = null;
        Map map4 = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        OutputStream outputStream2 = null;
        try {
            r3 r3Var = this.f148f;
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            ((j5) r3Var).a.z();
            httpURLConnection.setConnectTimeout(60000);
            ((j5) r3Var).a.z();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map5 = this.f147e;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (this.b != null) {
                    byte[] bArrO = this.f148f.b.g0().O(this.b);
                    k3 k3VarV = ((j5) this.f148f).a.b().v();
                    int length = bArrO.length;
                    k3VarV.b("Uploading data. size", Integer.valueOf(length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream3 = httpURLConnection.getOutputStream();
                    try {
                        outputStream3.write(bArrO);
                        outputStream3.close();
                    } catch (IOException e9) {
                        e8 = e9;
                        outputStream2 = outputStream3;
                        iOException = e8;
                        i2 = 0;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e10) {
                                ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e10);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        o4VarA = ((j5) this.f148f).a.a();
                        p3Var = new p3(this.f146d, this.c, i2, iOException, null, map4, null);
                        o4VarA.z(p3Var);
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = outputStream3;
                        i = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e11) {
                                ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        ((j5) this.f148f).a.a().z(new p3(this.f146d, this.c, i, null, null, map3, null));
                        throw th;
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i3 = inputStream.read(bArr);
                                    if (i3 <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i3);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                inputStream.close();
                                httpURLConnection.disconnect();
                                o4VarA = ((j5) this.f148f).a.a();
                                p3Var = new p3(this.f146d, this.c, responseCode, null, byteArray, headerFields, null);
                            } catch (Throwable th4) {
                                th2 = th4;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th2;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            inputStream = null;
                        }
                    } catch (IOException e12) {
                        map4 = null;
                        iOException = e12;
                        i2 = responseCode;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e13) {
                                ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e13);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        o4VarA = ((j5) this.f148f).a.a();
                        p3Var = new p3(this.f146d, this.c, i2, iOException, null, map4, null);
                    } catch (Throwable th6) {
                        th = th6;
                        map3 = null;
                        i = responseCode;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e14) {
                                ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e14);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        ((j5) this.f148f).a.a().z(new p3(this.f146d, this.c, i, null, null, map3, null));
                        throw th;
                    }
                } catch (IOException e15) {
                    iOException = e15;
                    i2 = responseCode;
                    map4 = map2;
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (IOException e16) {
                            ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e16);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    o4VarA = ((j5) this.f148f).a.a();
                    p3Var = new p3(this.f146d, this.c, i2, iOException, null, map4, null);
                } catch (Throwable th7) {
                    th = th7;
                    i = responseCode;
                    map3 = map;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e17) {
                            ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e17);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    ((j5) this.f148f).a.a().z(new p3(this.f146d, this.c, i, null, null, map3, null));
                    throw th;
                }
            } catch (IOException e18) {
                map4 = null;
                iOException = e18;
                i2 = 0;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException e19) {
                        ((j5) this.f148f).a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", m3.z(this.f146d), e19);
                    }
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                o4VarA = ((j5) this.f148f).a.a();
                p3Var = new p3(this.f146d, this.c, i2, iOException, null, map4, null);
                o4VarA.z(p3Var);
            } catch (Throwable th8) {
                th = th8;
            }
            o4VarA.z(p3Var);
        } catch (IOException e20) {
            e8 = e20;
            httpURLConnection = null;
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
        }
    }
}
