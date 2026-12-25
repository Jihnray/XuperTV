package z8;

import android.os.AsyncTask;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends AsyncTask<String, Void, String> {
    private final a a;

    public interface a {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:22:0x007c */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0 */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public String doInBackground(String... strArr) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        IOException e;
        HttpURLConnection httpURLConnection2;
        String str;
        String str2 = strArr[0];
        HttpURLConnection httpURLConnection3 = null;
        String str3 = strArr.length > 1 ? strArr[1] : null;
        try {
            httpURLConnection2 = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(10000);
                httpURLConnection2.setRequestMethod("GET");
                if (httpURLConnection2.getResponseCode() == 200) {
                    Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                    str = headerFields.containsKey("Content-Md5") ? headerFields.get("Content-Md5").get(0) : null;
                } else {
                    HttpURLConnection httpURLConnection4 = (HttpURLConnection) new URL(str3).openConnection();
                    try {
                        httpURLConnection4.setConnectTimeout(10000);
                        httpURLConnection4.setReadTimeout(10000);
                        httpURLConnection4.setRequestMethod("GET");
                        if (httpURLConnection4.getResponseCode() == 200) {
                            Map<String, List<String>> headerFields2 = httpURLConnection4.getHeaderFields();
                            if (headerFields2.containsKey("Content-Md5")) {
                                httpURLConnection3 = httpURLConnection4;
                                str = headerFields2.get("Content-Md5").get(0);
                            } else {
                                httpURLConnection3 = httpURLConnection4;
                                str = null;
                            }
                        } else {
                            httpURLConnection3 = httpURLConnection4;
                            str = null;
                        }
                    } catch (IOException e2) {
                        httpURLConnection = httpURLConnection4;
                        e = e2;
                        try {
                            e.printStackTrace();
                            Log.e("FetchHeaderTask", "Error fetching headers", e);
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            if (httpURLConnection == null) {
                                return null;
                            }
                            httpURLConnection.disconnect();
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection3 = httpURLConnection2;
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        httpURLConnection3 = httpURLConnection2;
                        httpURLConnection = httpURLConnection4;
                        th = th3;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                httpURLConnection2.disconnect();
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                }
                return str;
            } catch (IOException e3) {
                e = e3;
                httpURLConnection = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                httpURLConnection3 = httpURLConnection2;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            httpURLConnection = null;
            httpURLConnection2 = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    public d(a aVar) {
        this.a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void onPostExecute(String str) {
        super.onPostExecute(str);
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(str);
        }
    }
}
