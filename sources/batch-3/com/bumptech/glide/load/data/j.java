package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j implements d<InputStream> {
    static final b g = new a();
    private final q1.i a;
    private final int b;
    private final b c;
    private HttpURLConnection d;
    private InputStream e;
    private volatile boolean f;

    interface b {
        HttpURLConnection a(URL url);
    }

    public j(q1.i iVar, int i) {
        this(iVar, i, g);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws k1.e {
        try {
            HttpURLConnection httpURLConnectionA = this.c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.b);
            httpURLConnectionA.setReadTimeout(this.b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new k1.e("URL.openConnection threw", 0, e);
        }
    }

    private InputStream i(URL url, int i, URL url2, Map<String, String> map) throws k1.e {
        if (i >= 5) {
            throw new k1.e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new k1.e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.d = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int iE = e(this.d);
            if (g(iE)) {
                return f(this.d);
            }
            if (!h(iE)) {
                if (iE == -1) {
                    throw new k1.e(iE);
                }
                try {
                    throw new k1.e(this.d.getResponseMessage(), iE);
                } catch (IOException e) {
                    throw new k1.e("Failed to get a response message", iE, e);
                }
            }
            String headerField = this.d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new k1.e("Received empty or null redirect url", iE);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return i(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new k1.e("Bad redirect url: " + headerField, iE, e2);
            }
        } catch (IOException e3) {
            throw new k1.e("Failed to connect or obtain data", e(this.d), e3);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f = true;
    }

    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    j(q1.i iVar, int i, b bVar) {
        this.a = iVar;
        this.b = i;
        this.c = bVar;
    }

    private InputStream f(HttpURLConnection httpURLConnection) throws k1.e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.e = f2.c.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.e = httpURLConnection.getInputStream();
            }
            return this.e;
        } catch (IOException e) {
            throw new k1.e("Failed to obtain InputStream", e(httpURLConnection), e);
        }
    }

    private static boolean g(int i) {
        return i / 100 == 2;
    }

    private static boolean h(int i) {
        return i / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(com.bumptech.glide.h hVar, d.a<? super InputStream> aVar) {
        StringBuilder sb;
        long jB = f2.g.b();
        try {
            aVar.e(i(this.a.i(), 0, null, this.a.e()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(f2.g.a(jB));
                String string = sb.toString();
            }
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            aVar.c(e);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            } else {
                sb = new StringBuilder();
            }
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + f2.g.a(jB));
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public k1.a getDataSource() {
        return k1.a.b;
    }

    private static int e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to get a response code", e);
                return -1;
            }
            return -1;
        }
    }
}
