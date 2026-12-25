package s0;

import android.content.Context;
import com.advertlib.bean.AdInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.k;
import m0.h;
import o0.o;
import okhttp3.ResponseBody;
import retrofit2.Response;
import td.t;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements a {
    private t0.b a;
    private final String b;
    private final String c;
    private final String d;
    private final long e;
    private String f;
    private h1.b g;
    private AtomicInteger h;

    private final boolean f(String str) {
        try {
            h1.b.e eVarY = h(this.f).Y(h.c(str, ""));
            File fileA = eVarY != null ? eVarY.a(0) : null;
            if (fileA != null && fileA.exists()) {
                String absolutePath = fileA.getAbsolutePath();
                k.e(absolutePath, "file.absolutePath");
                String strI = i(absolutePath);
                if (strI == null || strI.length() == 0) {
                    return false;
                }
                File file = new File(strI);
                if (!file.exists()) {
                    return !new File(strI).exists();
                }
                u0.c.a.b(file);
                return false;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private final File g(String str) {
        if (!(str == null || str.length() == 0) && f(str)) {
            try {
                h1.b.e eVarY = h(this.f).Y(h.c(str, ""));
                if (eVarY != null) {
                    return eVarY.a(0);
                }
                return null;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private final boolean l(String str, String str2, InputStream inputStream) {
        File fileF;
        if (inputStream == null) {
            return false;
        }
        h1.b.c cVarO = h(str).O(h.c(str2, ""));
        if (cVarO == null || (fileF = cVarO.f(0)) == null) {
            return false;
        }
        String absolutePath = fileF.getAbsolutePath();
        k.e(absolutePath, "cacheFile.absolutePath");
        String strI = i(absolutePath);
        u0.c cVar = u0.c.a;
        cVar.d(strI);
        if (cVar.a(inputStream, fileF)) {
            cVar.c(strI);
            cVarO.e();
            return true;
        }
        cVar.c(strI);
        cVarO.b();
        return false;
    }

    public f(t0.b bVar) {
        k.f(bVar, "mAdRequestModel");
        this.a = bVar;
        this.b = f.class.getSimpleName();
        this.c = "ad_video";
        this.d = ".tmp";
        this.e = 104857600L;
        this.f = "";
        this.h = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f fVar, Context context, String str, AdInfo adInfo, r0.b bVar) {
        k.f(fVar, "this$0");
        k.f(context, "$context");
        k.f(str, "$adType");
        k.f(adInfo, "$adInfo");
        fVar.m(context, str, adInfo, bVar);
        if (fVar.h.decrementAndGet() == 0) {
            o.a.R().a("video");
        }
    }

    private final h1.b h(String str) {
        if (this.g == null) {
            synchronized (f.class) {
                if (this.g == null) {
                    this.g = h1.b.a0(new File(str, this.c), 1, 1, this.e);
                }
                t tVar = t.a;
            }
        }
        h1.b bVar = this.g;
        k.c(bVar);
        return bVar;
    }

    private final String i(String str) {
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, str.length() - 2);
        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(this.d);
        return sb.toString();
    }

    private final void j(final r0.b bVar, final String str, final boolean z) {
        o.a.V().post(new Runnable() { // from class: s0.e
            @Override // java.lang.Runnable
            public final void run() {
                f.k(bVar, str, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(r0.b bVar, String str, boolean z) {
        k.f(str, "$adType");
        if (bVar != null) {
            bVar.a(str, z);
        }
    }

    private final void n(Context context) {
        String str = this.f;
        if (str == null || str.length() == 0) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            k.e(absolutePath, "context.cacheDir.absolutePath");
            this.f = absolutePath;
        }
    }

    @Override // s0.a
    public File a(Context context, String str, AdInfo adInfo) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(adInfo, "adInfo");
        n(context);
        String url = adInfo.getUrl();
        if (url == null) {
            url = "";
        }
        return g(url);
    }

    @Override // s0.a
    public void b(final Context context, final String str, final AdInfo adInfo, final r0.b bVar) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(adInfo, "adInfo");
        u0.d dVar = u0.d.a;
        String str2 = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append("send request: ");
        String url = adInfo.getUrl();
        k.c(url);
        sb.append(url);
        dVar.a(str2, sb.toString());
        String url2 = adInfo.getUrl();
        if (url2 == null || url2.length() == 0) {
            return;
        }
        this.h.getAndIncrement();
        o.a.W().submit(new g.e("video cache", new Runnable() { // from class: s0.d
            @Override // java.lang.Runnable
            public final void run() {
                f.e(this.a, context, str, adInfo, bVar);
            }
        }, false));
    }

    private final void m(Context context, String str, AdInfo adInfo, r0.b bVar) {
        n(context);
        String url = adInfo.getUrl();
        k.c(url);
        if (f(url)) {
            j(bVar, str, true);
            return;
        }
        try {
            t0.b bVar2 = this.a;
            String url2 = adInfo.getUrl();
            k.c(url2);
            Response responseExecute = bVar2.j(url2).execute();
            if (!responseExecute.d()) {
                j(bVar, str, false);
                o.a aVarU = o.a.U();
                if (aVarU != null) {
                    aVarU.onBusinessFailure();
                    return;
                }
                return;
            }
            ResponseBody responseBody = (ResponseBody) responseExecute.a();
            if (responseBody == null) {
                j(bVar, str, false);
                return;
            }
            String str2 = this.f;
            String url3 = adInfo.getUrl();
            if (url3 == null) {
                url3 = "";
            }
            if (l(str2, url3, responseBody.byteStream())) {
                j(bVar, str, true);
            } else {
                j(bVar, str, false);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            j(bVar, str, false);
            o.a aVarU2 = o.a.U();
            if (aVarU2 != null) {
                aVarU2.onBusinessFailure();
            }
        }
    }
}
