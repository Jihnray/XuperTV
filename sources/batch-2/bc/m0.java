package bc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import com.titan.ranger.JniHandler;
import com.titan.ranger.NativeJni;
import com.titan.ranger.bean.Entry;
import com.titan.ranger.bean.Env;
import com.titan.ranger.bean.Program;
import com.titan.ranger.bean.Service;
import com.titan.thumbnail.PreviewUtil;
import com.titan.thumbnail.ThumbnailRequest;
import java.nio.ByteBuffer;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m0 {
    public static final b l = new b(null);
    private static final td.f<m0> m = td.g.a(a.e);
    public static final String n = "2.9.12-f98248e";
    private static String o = "[2.9.12-f98248e]";
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q[] f343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f344c;
    private ac.a d;
    private zb.b e;
    private zb.c f;
    private Env g;
    private volatile boolean h;
    private HandlerThread i;
    private Handler j;
    private volatile boolean k;

    public /* synthetic */ m0(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final m0 b() {
            return (m0) m0.m.getValue();
        }

        public final m0 a() {
            return b();
        }

        public final String c() {
            return m0.o;
        }
    }

    private m0() {
        String simpleName = m0.class.getSimpleName();
        kotlin.jvm.internal.k.e(simpleName, "javaClass.simpleName");
        this.a = simpleName;
        this.f343b = new q[2];
        this.f344c = "";
        HandlerThread handlerThread = new HandlerThread("handlerTitan", -4);
        this.i = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.i;
        this.j = new Handler(handlerThread2 != null ? handlerThread2.getLooper() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i, String str6) {
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$service_name");
        kotlin.jvm.internal.k.f(str3, "$method");
        kotlin.jvm.internal.k.f(str4, "$url");
        kotlin.jvm.internal.k.f(str5, "$headers");
        kotlin.jvm.internal.k.f(str6, "$data");
        NativeJni.g().f(str, str2, str3, str4, str5, byteBuffer, i, str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(m0 m0Var, String str, zb.b bVar, zb.c cVar) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$workPath");
        kotlin.jvm.internal.k.f(bVar, "$playerCallback");
        kotlin.jvm.internal.k.f(cVar, "$rangerCallback");
        m0Var.f344c = str;
        m0Var.e = bVar;
        m0Var.f = cVar;
        NativeJni.g().j(str);
        m0Var.I(0);
        m0Var.I(1);
        m0Var.k = true;
        ac.a aVar = new ac.a(0);
        m0Var.d = aVar;
        aVar.w(5000, false);
        Log.i(m0Var.a, "========= version =========");
        Log.i(m0Var.a, "titan:" + n + ";ranger:" + NativeJni.d);
    }

    private final void I(int i) {
        this.f343b[i] = new q(i);
        zb.b bVar = this.e;
        if (bVar == null || this.f == null) {
            return;
        }
        q qVar = this.f343b[i];
        if (qVar != null) {
            kotlin.jvm.internal.k.c(bVar);
            zb.c cVar = this.f;
            kotlin.jvm.internal.k.c(cVar);
            qVar.q0(bVar, cVar);
        }
        if (i == 0) {
            PreviewUtil previewUtil = PreviewUtil.INSTANCE;
            q qVar2 = this.f343b[i];
            previewUtil.setPreviewCallback(qVar2 != null ? qVar2.R() : null);
            ThumbnailRequest thumbnailRequest = ThumbnailRequest.INSTANCE;
            q qVar3 = this.f343b[i];
            thumbnailRequest.setThumbnailCallback(qVar3 != null ? qVar3.R() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yb.d dVar, yb.e eVar, yb.c cVar) {
        kotlin.jvm.internal.k.f(dVar, "$obj");
        kotlin.jvm.internal.k.f(eVar, "$type");
        kotlin.jvm.internal.k.f(cVar, "$event");
        NativeJni.g().q(dVar.e(), eVar.e(), cVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(m0 m0Var, int i, String str) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.d0(str);
        }
    }

    private final void O(Runnable runnable) {
        Handler handler = this.j;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(m0 m0Var, int i, String str, Program program, String str2) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        kotlin.jvm.internal.k.f(program, "$program");
        kotlin.jvm.internal.k.f(str2, "$extra");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.e0(str, program, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(m0 m0Var, int i, String str) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.k0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(m0 m0Var, int i, String str, long j) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.o0(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(List list, String str) {
        kotlin.jvm.internal.k.f(list, "$entries");
        kotlin.jvm.internal.k.f(str, "$entriesCache");
        NativeJni.g().v(cc.c.a().toJson(list), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(Env env, m0 m0Var) {
        kotlin.jvm.internal.k.f(env, "$env");
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        ac.a aVar = m0Var.d;
        env.setTitan_port(aVar != null ? aVar.m() : -1);
        m0Var.g = env;
        NativeJni.g().x(cc.c.a().toJson(env));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(m0 m0Var, int i, String str, String str2) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        kotlin.jvm.internal.k.f(str2, "$media");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.w0(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(m0 m0Var, int i, String str, String str2, Context context, int i2) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$key");
        kotlin.jvm.internal.k.f(str2, "$value");
        q qVar = m0Var.f343b[i];
        if (kotlin.jvm.internal.k.a(str, "player")) {
            if (qVar != null) {
                qVar.v0(context);
            }
            if (!m0Var.h && kotlin.jvm.internal.k.a(str2, "ijk")) {
                String strLoadLibrariesOnce = IjkMediaPlayer.loadLibrariesOnce(null);
                if (strLoadLibrariesOnce != null) {
                    NativeJni.g().o(i, "onError", 0, 1300, 0L, strLoadLibrariesOnce);
                }
                m0Var.h = true;
                Log.i(m0Var.a, "========= version =========");
                Log.i(m0Var.a, "ijk:" + IjkMediaPlayer.getIjkVersion() + ";ffmpeg:" + IjkMediaPlayer.getFFVersion());
                o += "-[" + IjkMediaPlayer.getIjkVersion() + "]-[" + IjkMediaPlayer.getFFVersion() + ']';
            }
            if (qVar != null) {
                qVar.R0(str2, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(m0 m0Var, int i, String str, int i2) {
        String str2;
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$key");
        q qVar = m0Var.f343b[i];
        switch (str.hashCode()) {
            case -2060497896:
                str2 = "subtitle";
                break;
            case -1662454116:
                str2 = "subtitle_delay";
                break;
            case -1024974996:
                str2 = "buffer_time";
                break;
            case -810883302:
                if (str.equals("volume") && qVar != null) {
                    qVar.L0(i2);
                    return;
                }
                return;
            case -46576386:
                str2 = "latency";
                break;
            case 3327652:
                if (str.equals("loop") && qVar != null) {
                    qVar.u0(i2);
                    return;
                }
                return;
            case 93166550:
                if (!str.equals("audio") || qVar == null) {
                    return;
                }
                qVar.p0(i2);
                return;
            case 109641799:
                if (str.equals("speed") && qVar != null) {
                    qVar.I0(i2);
                    return;
                }
                return;
            case 782236819:
                str2 = "hdr_map";
                break;
            case 1330532588:
                if (str.equals("thumbnail") && qVar != null) {
                    qVar.s0(i2);
                    return;
                }
                return;
            case 1689832893:
                if (str.equals("polling_period") && qVar != null) {
                    qVar.H0(i2);
                    return;
                }
                return;
            case 1943400114:
                if (str.equals("mediacodec") && qVar != null) {
                    qVar.t0(i2);
                    return;
                }
                return;
            case 2132222038:
                str2 = "default_subtitle";
                break;
            default:
                return;
        }
        str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(List list) {
        kotlin.jvm.internal.k.f(list, "$services");
        NativeJni.g().y(cc.c.a().toJson(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(m0 m0Var, int i, Surface surface, String str) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$surfaceId");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.J0(surface, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(m0 m0Var, int i, String str) {
        kotlin.jvm.internal.k.f(m0Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$name");
        q qVar = m0Var.f343b[i];
        if (qVar != null) {
            qVar.Q0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(String str) {
        kotlin.jvm.internal.k.f(str, "$session");
        NativeJni.g().b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(String str, String str2, String str3, String str4, ByteBuffer byteBuffer, String str5) {
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$method");
        kotlin.jvm.internal.k.f(str3, "$url");
        kotlin.jvm.internal.k.f(str4, "$headers");
        kotlin.jvm.internal.k.f(str5, "$data");
        NativeJni.g().c(str, str2, str3, str4, byteBuffer, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i, String str6) {
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$service_name");
        kotlin.jvm.internal.k.f(str3, "$method");
        kotlin.jvm.internal.k.f(str4, "$url");
        kotlin.jvm.internal.k.f(str5, "$headers");
        kotlin.jvm.internal.k.f(str6, "$data");
        NativeJni.g().e(str, str2, str3, str4, str5, byteBuffer, i, str6);
    }

    public final void A(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i, String str6) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "service_name");
        kotlin.jvm.internal.k.f(str3, "method");
        kotlin.jvm.internal.k.f(str4, "url");
        kotlin.jvm.internal.k.f(str5, "headers");
        kotlin.jvm.internal.k.f(str6, "data");
        O(new z(str, str2, str3, str4, str5, byteBuffer, i, str6));
    }

    public final Env C() {
        return this.g;
    }

    public final String D(int i) {
        String strM;
        q qVar = this.f343b[i];
        return (qVar == null || (strM = qVar.M()) == null) ? "none" : strM;
    }

    public final long E(int i) {
        q qVar = this.f343b[i];
        if (qVar != null) {
            return qVar.F();
        }
        return -1L;
    }

    public final xb.c F(int i) {
        q qVar = this.f343b[i];
        if (qVar != null) {
            return qVar.P();
        }
        return null;
    }

    public final void G(String str, zb.b bVar, zb.c cVar) {
        kotlin.jvm.internal.k.f(str, "workPath");
        kotlin.jvm.internal.k.f(bVar, "playerCallback");
        kotlin.jvm.internal.k.f(cVar, "rangerCallback");
        O(new y(this, str, bVar, cVar));
    }

    public final boolean J(int i) {
        q qVar = this.f343b[i];
        if (qVar != null) {
            return qVar.Z();
        }
        return false;
    }

    public final void K(yb.d dVar, yb.e eVar, yb.c cVar) {
        kotlin.jvm.internal.k.f(dVar, "obj");
        kotlin.jvm.internal.k.f(eVar, "type");
        kotlin.jvm.internal.k.f(cVar, "event");
        O(new d0(dVar, eVar, cVar));
    }

    public final void M(int i, String str) {
        kotlin.jvm.internal.k.f(str, "name");
        O(new j0(this, i, str));
    }

    public final void P(int i, String str, Program program, String str2) {
        kotlin.jvm.internal.k.f(str, "name");
        kotlin.jvm.internal.k.f(program, "program");
        kotlin.jvm.internal.k.f(str2, "extra");
        O(new i0(this, i, str, program, str2));
    }

    public final void R(int i, String str) {
        kotlin.jvm.internal.k.f(str, "name");
        O(new f0(this, i, str));
    }

    public final void T(int i, String str, long j) {
        kotlin.jvm.internal.k.f(str, "name");
        O(new k0(this, i, str, j));
    }

    public final void V(List<Entry> list, String str) {
        kotlin.jvm.internal.k.f(list, "entries");
        kotlin.jvm.internal.k.f(str, "entriesCache");
        O(new x(list, str));
    }

    public final void X(Env env) {
        kotlin.jvm.internal.k.f(env, "env");
        O(new w(env, this));
    }

    public final void Z(zb.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "httpCallback");
        JniHandler.j(aVar);
    }

    public final void a0(int i, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "name");
        kotlin.jvm.internal.k.f(str2, "media");
        O(new u(this, i, str, str2));
    }

    public final void c0(int i, String str, int i2) {
        kotlin.jvm.internal.k.f(str, "key");
        O(new h0(this, i, str, i2));
    }

    public final void d0(int i, String str, String str2, Context context, int i2) {
        kotlin.jvm.internal.k.f(str, "key");
        kotlin.jvm.internal.k.f(str2, "value");
        O(new g0(this, i, str, str2, context, i2));
    }

    public final void g0(List<Service> list) {
        kotlin.jvm.internal.k.f(list, "services");
        O(new v(list));
    }

    public final void i0(int i, Surface surface, String str) {
        kotlin.jvm.internal.k.f(str, "surfaceId");
        O(new e0(this, i, surface, str));
    }

    public final void k0(int i, String str) {
        kotlin.jvm.internal.k.f(str, "name");
        O(new l0(this, i, str));
    }

    public final void u(String str) {
        kotlin.jvm.internal.k.f(str, "session");
        O(new a0(str));
    }

    public final void w(String str, String str2, String str3, String str4, ByteBuffer byteBuffer, String str5) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "method");
        kotlin.jvm.internal.k.f(str3, "url");
        kotlin.jvm.internal.k.f(str4, "headers");
        kotlin.jvm.internal.k.f(str5, "data");
        O(new c0(str, str2, str3, str4, byteBuffer, str5));
    }

    public final void y(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i, String str6) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "service_name");
        kotlin.jvm.internal.k.f(str3, "method");
        kotlin.jvm.internal.k.f(str4, "url");
        kotlin.jvm.internal.k.f(str5, "headers");
        kotlin.jvm.internal.k.f(str6, "data");
        O(new b0(str, str2, str3, str4, str5, byteBuffer, i, str6));
    }
}
