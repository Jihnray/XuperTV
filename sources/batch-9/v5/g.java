package v5;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g implements j, k {
    private static final ThreadFactory f = new ThreadFactory() { // from class: v5.b
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return g.m(runnable);
        }
    };
    private final x5.b<r> a;
    private final Context b;
    private final x5.b<g6.i> c;
    private final Set<h> d;
    private final Executor e;

    private g(final Context context, final String str, Set<h> set, x5.b<g6.i> bVar) {
        this(new x5.b() { // from class: v5.f
            @Override // x5.b
            public final Object get() {
                return g.k(context, str);
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f), bVar, context);
    }

    public static z4.d<g> h() {
        return z4.d.d(g.class, j.class, k.class).b(z4.r.j(Context.class)).b(z4.r.j(x4.d.class)).b(z4.r.l(h.class)).b(z4.r.k(g6.i.class)).f(new z4.h() { // from class: v5.e
            public final Object a(z4.e eVar) {
                return g.i(eVar);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j() {
        String string;
        synchronized (this) {
            r rVar = this.a.get();
            List<s> listC = rVar.c();
            rVar.b();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < listC.size(); i++) {
                s sVar = listC.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", sVar.c());
                jSONObject.put("dates", new JSONArray((Collection) sVar.b()));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                try {
                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                    gZIPOutputStream.close();
                    base64OutputStream.close();
                    string = byteArrayOutputStream.toString("UTF-8");
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    base64OutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void l() {
        synchronized (this) {
            this.a.get().k(System.currentTimeMillis(), this.c.get().getUserAgent());
        }
        return null;
    }

    @Override // v5.k
    public synchronized k.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r rVar = this.a.get();
        if (!rVar.i(jCurrentTimeMillis)) {
            return k.a.NONE;
        }
        rVar.g();
        return k.a.GLOBAL;
    }

    g(x5.b<r> bVar, Set<h> set, Executor executor, x5.b<g6.i> bVar2, Context context) {
        this.a = bVar;
        this.d = set;
        this.e = executor;
        this.c = bVar2;
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g i(z4.e eVar) {
        return new g((Context) eVar.a(Context.class), ((x4.d) eVar.a(x4.d.class)).n(), eVar.d(h.class), eVar.b(g6.i.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r k(Context context, String str) {
        return new r(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread m(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // v5.j
    public Task<String> a() {
        return t.m.a(this.b) ^ true ? v4.k.e("") : v4.k.c(this.e, new Callable() { // from class: v5.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.j();
            }
        });
    }

    public Task<Void> n() {
        if (this.d.size() <= 0) {
            return v4.k.e(null);
        }
        return t.m.a(this.b) ^ true ? v4.k.e(null) : v4.k.c(this.e, new Callable() { // from class: v5.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.l();
            }
        });
    }
}
