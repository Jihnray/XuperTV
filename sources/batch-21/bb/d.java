package bb;

import android.content.Context;
import com.dcs.bean.DomainInfo;
import eb.d0;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import m2.j;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d {
    public static final d a;
    private static final String b;
    private static int c;
    private static String d;
    private static int e;
    private static final ScheduledThreadPoolExecutor f;
    private static bb.a g;
    private static String h;
    private static String i;
    private static final td.f j;

    static final class a extends l implements ee.a<DomainInfo> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final DomainInfo invoke() {
            return w2.a.a.b(na.a.g().first.toString(), na.a.g().second.toString(), "key_epg");
        }
    }

    public static final class b implements Callback<ResponseBody> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Response response) {
            k.f(response, "$response");
            int iB = response.b();
            if (response.d()) {
                d dVar = d.a;
                if (dVar.o(response)) {
                    return;
                }
                dVar.p();
                return;
            }
            if (iB == 304) {
                d.a.n();
            } else if (iB == 404 || iB == 500) {
                d.a.p();
            } else {
                d.a.p();
            }
        }

        public void a(Call<ResponseBody> call, Throwable th) {
            k.f(call, "call");
            k.f(th, "t");
            if (th instanceof UnknownHostException) {
                d.c = 4;
            } else {
                d.a.p();
            }
        }

        public void b(Call<ResponseBody> call, final Response<ResponseBody> response) {
            k.f(call, "call");
            k.f(response, "response");
            d.f.submit(new g.e("epg download", new Runnable() { // from class: bb.e
                @Override // java.lang.Runnable
                public final void run() {
                    d.b.d(response);
                }
            }, false));
        }
    }

    public static final class c implements Callback<ResponseBody> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Response response) {
            k.f(response, "$response");
            int iB = response.b();
            if (response.d()) {
                if (d.a.o(response)) {
                    return;
                }
                d.c = 2;
            } else {
                if (iB == 304) {
                    d.a.n();
                    return;
                }
                w2.a.a.v(d.a.h(), "key_epg");
                if (iB == 404 || iB == 500) {
                    d.c = 4;
                } else {
                    d.c = 2;
                }
            }
        }

        public void a(Call<ResponseBody> call, Throwable th) {
            k.f(call, "call");
            k.f(th, "t");
            w2.a.a.v(d.a.h(), "key_epg");
            if (th instanceof UnknownHostException) {
                d.c = 4;
            } else {
                d.c = 2;
            }
        }

        public void b(Call<ResponseBody> call, final Response<ResponseBody> response) {
            k.f(call, "call");
            k.f(response, "response");
            d.f.submit(new g.e("epg download", new Runnable() { // from class: bb.f
                @Override // java.lang.Runnable
                public final void run() {
                    d.c.d(response);
                }
            }, false));
        }
    }

    private d() {
    }

    private final void l() {
        c = 1;
        f.submit(new g.e("epg request", new Runnable() { // from class: bb.b
            @Override // java.lang.Runnable
            public final void run() {
                d.m();
            }
        }, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        c = 3;
        bb.a aVar = g;
        if (aVar != null) {
            aVar.onFinished();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        c = 1;
        f.submit(new g.e("epg request", new Runnable() { // from class: bb.c
            @Override // java.lang.Runnable
            public final void run() {
                d.q();
            }
        }, false));
    }

    static {
        d dVar = new d();
        a = dVar;
        b = dVar.getClass().getSimpleName();
        d = "";
        f = g.d();
        h = "";
        i = "";
        j = td.g.a(a.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m() {
        String strC = d0.a.c();
        String strR = a.r("epg_info");
        if (wa.b.c(strR)) {
            strR = "966c1ba6e09b4d96-8617e8c0a0a21587";
        }
        db.f.f.a().s("http", h, strC, e, strR).w(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(Response<ResponseBody> response) throws NoSuchAlgorithmException {
        File file = new File(d, "epg");
        if (file.exists()) {
            file.delete();
        }
        ResponseBody responseBody = (ResponseBody) response.a();
        if (responseBody == null) {
            return false;
        }
        InputStream inputStreamByteStream = responseBody.byteStream();
        k.e(inputStreamByteStream, "body.byteStream()");
        String strT = t(inputStreamByteStream, file);
        if (wa.b.c(strT)) {
            return false;
        }
        bb.a aVar = g;
        if (aVar != null) {
            aVar.a(file);
        }
        u(strT);
        if (file.exists()) {
            file.delete();
        }
        c = 3;
        bb.a aVar2 = g;
        if (aVar2 == null) {
            return true;
        }
        aVar2.onFinished();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q() {
        String strC = d0.a.c();
        String strR = a.r("epg_info");
        if (wa.b.c(strR)) {
            strR = "966c1ba6e09b4d96-8617e8c0a0a21587";
        }
        db.f.f.a().s("http", i, strC, e, strR).w(new c());
    }

    private final String r(String str) {
        File file = new File(d, str);
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        eb.g.a.a(new Closeable[]{fileInputStream});
                        String string = sb.toString();
                        k.e(string, "sb.toString()");
                        return string;
                    }
                    sb.append(new String(bArr, 0, i2, me.d.b));
                    eb.g.a.a(new Closeable[]{fileInputStream});
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                eb.g.a.a(new Closeable[]{fileInputStream});
                return "";
            }
        } catch (Throwable th) {
            eb.g.a.a(new Closeable[]{fileInputStream});
            throw th;
        }
    }

    private final String t(InputStream inputStream, File file) throws NoSuchAlgorithmException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        try {
            try {
                byte[] bArr = new byte[8192];
                u uVar = new u();
                while (true) {
                    int i2 = inputStream.read(bArr);
                    uVar.a = i2;
                    if (i2 == -1) {
                        fileOutputStream.flush();
                        String strB = j.b(messageDigest.digest());
                        k.e(strB, "bytesToHexString(digest.digest())");
                        eb.g.a.a(new Closeable[]{inputStream, fileOutputStream});
                        return strB;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                    messageDigest.update(bArr, 0, uVar.a);
                    eb.g.a.a(new Closeable[]{inputStream, fileOutputStream});
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                eb.g.a.a(new Closeable[]{inputStream, fileOutputStream});
                return "";
            }
        } catch (Throwable th) {
            eb.g.a.a(new Closeable[]{inputStream, fileOutputStream});
            throw th;
        }
    }

    private final void u(String str) {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(d, "epg_info"));
        try {
            try {
                byte[] bytes = str.getBytes(me.d.b);
                k.e(bytes, "this as java.lang.String).getBytes(charset)");
                fileOutputStream.write(bytes, 0, bytes.length);
                fileOutputStream.flush();
                eb.g.a.a(new Closeable[]{fileOutputStream});
            } catch (Exception e2) {
                e2.printStackTrace();
                eb.g.a.a(new Closeable[]{fileOutputStream});
            }
        } catch (Throwable th) {
            eb.g.a.a(new Closeable[]{fileOutputStream});
            throw th;
        }
    }

    public final DomainInfo h() {
        return (DomainInfo) j.getValue();
    }

    public final void i(Context context, int i2) {
        String first;
        String second;
        k.f(context, "context");
        String absolutePath = context.getFilesDir().getAbsolutePath();
        k.e(absolutePath, "context.filesDir.absolutePath");
        d = absolutePath;
        e = i2;
        DomainInfo domainInfoH = h();
        String str = "";
        if (domainInfoH == null || (first = domainInfoH.getFirst()) == null) {
            first = "";
        }
        h = first;
        DomainInfo domainInfoH2 = h();
        if (domainInfoH2 != null && (second = domainInfoH2.getSecond()) != null) {
            str = second;
        }
        i = str;
    }

    public final boolean j() {
        int i2 = c;
        return i2 == 3 || i2 == 4 || i2 == 2;
    }

    public final boolean k() {
        int i2 = c;
        return i2 == 3 || i2 == 4;
    }

    public final void s() {
        int i2 = c;
        if (i2 == 0 || i2 == 2) {
            l();
        }
    }

    public final void v(bb.a aVar) {
        k.f(aVar, "callback");
        g = aVar;
    }
}
