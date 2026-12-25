package com.titan.ranger;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.google.gson.Gson;
import com.titan.ranger.bean.RangerResult;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class NativeJni {
    public static String d;
    private static NativeJni e;
    private final String a = NativeJni.class.getSimpleName();
    private Handler b;
    private HandlerThread c;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ com.titan.ranger.e e;

        a(int i, String str, long j, long j2, com.titan.ranger.e eVar) {
            this.a = i;
            this.b = str;
            this.c = j;
            this.d = j2;
            this.e = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("Seek", com.titan.ranger.a.n(this.a, this.b, this.c, this.d), null);
            com.titan.ranger.e eVar = this.e;
            if (eVar != null) {
                eVar.a("");
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        b(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("SetMedia", com.titan.ranger.a.o(this.a, this.b, this.c), null);
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;

        c(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("Pause", com.titan.ranger.a.l(this.a, this.b), null);
        }
    }

    class d implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;

        d(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("Resume", com.titan.ranger.a.l(this.a, this.b), null);
        }
    }

    class e implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;

        e(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("StopProgram", com.titan.ranger.a.l(this.a, this.b), null);
        }
    }

    class f implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        f(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnPlayBuffer", com.titan.ranger.a.g(this.a, this.b, this.c), null);
        }
    }

    class g implements com.titan.ranger.e {
        g() {
        }

        public void a(String str) {
            NativeJni.d = str;
        }
    }

    class h implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        h(int i, String str, String str2, int i2) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnPlayerOperation", com.titan.ranger.a.i(this.a, this.b, this.c, this.d), null);
        }
    }

    class i implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ long e;
        final /* synthetic */ String f;

        i(int i, String str, int i2, int i3, long j, String str2) {
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = i3;
            this.e = j;
            this.f = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnPlayerEvent", com.titan.ranger.a.h(this.a, this.b, this.c, this.d, this.e, this.f), null);
        }
    }

    class j implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        j(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnMediaInfo", com.titan.ranger.a.e(this.a, this.b, this.c), null);
        }
    }

    class k implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        k(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnPlayEvent", com.titan.ranger.a.f(this.a, this.b, this.c), null);
        }
    }

    class l implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        l(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("OnSystemEvent", com.titan.ranger.a.j(this.a, this.b, this.c), null);
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ ByteBuffer f;

        m(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = byteBuffer;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("DoHttp", com.titan.ranger.a.b(this.a, this.b, this.c, this.d, this.e), this.f);
        }
    }

    class n implements Runnable {
        final /* synthetic */ String a;

        n(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("CancelHttp", com.titan.ranger.a.a(this.a), null);
        }
    }

    class o implements Runnable {
        final /* synthetic */ String a;

        o(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("SetServices", com.titan.ranger.a.p(this.a), null);
        }
    }

    class p implements Runnable {
        final /* synthetic */ String a;

        p(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strB = cc.b.b(cc.a.d().getEncoded());
            HashMap map = new HashMap();
            map.put("work_path", this.a);
            map.put("key", strB);
            NativeJni.this.a("Init", cc.c.a().toJson(map), null);
        }
    }

    class q implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ int f;
        final /* synthetic */ String g;
        final /* synthetic */ ByteBuffer h;

        q(String str, String str2, String str3, String str4, String str5, int i, String str6, ByteBuffer byteBuffer) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = i;
            this.g = str6;
            this.h = byteBuffer;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("session", this.a);
                jSONObject.put("service_name", this.b);
                jSONObject.put("method", this.c);
                jSONObject.put("url", this.d);
                jSONObject.put("headers", this.e);
                jSONObject.put("timeout", this.f);
                jSONObject.put("data", this.g);
                string = jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                string = "";
            }
            NativeJni.this.a("DoHttpSec", string, this.h);
        }
    }

    class r implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ int f;
        final /* synthetic */ String g;
        final /* synthetic */ ByteBuffer h;

        r(String str, String str2, String str3, String str4, String str5, int i, String str6, ByteBuffer byteBuffer) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = i;
            this.g = str6;
            this.h = byteBuffer;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("session", this.a);
                jSONObject.put("service_name", this.b);
                jSONObject.put("method", this.c);
                jSONObject.put("url", this.d);
                jSONObject.put("headers", this.e);
                jSONObject.put("timeout", this.f);
                jSONObject.put("data", this.g);
                string = jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                string = "";
            }
            NativeJni.this.a("DoHttpSecP", string, this.h);
        }
    }

    class s implements Runnable {
        final /* synthetic */ com.titan.ranger.e a;

        s(com.titan.ranger.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String res = ((RangerResult) cc.c.a().fromJson(NativeJni.this.a("GetVersion", "{}", null), RangerResult.class)).getRes();
            com.titan.ranger.e eVar = this.a;
            if (eVar != null) {
                eVar.a(res);
            }
        }
    }

    class t implements Runnable {
        final /* synthetic */ String a;

        t(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("SetEnv", com.titan.ranger.a.d(this.a), null);
        }
    }

    class u implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        u(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("SetEntries", com.titan.ranger.a.c(this.a, this.b), null);
        }
    }

    class v implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        v(int i, String str, int i2) {
            this.a = i;
            this.b = str;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("SetPlayer", com.titan.ranger.a.k(this.a, this.b, this.c), null);
        }
    }

    class w implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        w(int i, String str, String str2, String str3) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeJni.this.a("PrepareProgram", com.titan.ranger.a.m(this.a, this.b, this.c, this.d), null);
        }
    }

    private native String Call(String str, String str2, ByteBuffer byteBuffer);

    public void c(String str, String str2, String str3, String str4, ByteBuffer byteBuffer, String str5) {
        this.b.post(new m(str, str2, str3, str4, str5, byteBuffer));
    }

    public void e(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i2, String str6) {
        this.b.post(new q(str, str2, str3, str4, str5, i2, str6, byteBuffer));
    }

    public void f(String str, String str2, String str3, String str4, String str5, ByteBuffer byteBuffer, int i2, String str6) {
        this.b.post(new r(str, str2, str3, str4, str5, i2, str6, byteBuffer));
    }

    public void o(int i2, String str, int i3, int i4, long j2, String str2) {
        this.b.post(new i(i2, str, i3, i4, j2, str2));
    }

    public void u(int i2, String str, long j2, long j3, com.titan.ranger.e eVar) {
        this.b.post(new a(i2, str, j2, j3, eVar));
    }

    static {
        System.loadLibrary("ranger-jni");
        System.loadLibrary("c++_shared");
        d = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, ByteBuffer byteBuffer) {
        if (!str.equals("Init") && !str.equals("GetVersion") && !str.equals("GetWallTime") && !str.equals("GetDebugInfo")) {
            try {
                str2 = cc.a.b(str2, cc.a.d());
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
        return Call(str, str2, byteBuffer);
    }

    public static NativeJni g() {
        if (e == null) {
            synchronized (NativeJni.class) {
                if (e == null) {
                    NativeJni nativeJni = new NativeJni();
                    e = nativeJni;
                    nativeJni.h(new g());
                }
            }
        }
        return e;
    }

    public void b(String str) {
        this.b.post(new n(str));
    }

    public void h(com.titan.ranger.e eVar) {
        this.b.post(new s(eVar));
    }

    public void j(String str) {
        Handler handler = this.b;
        if (handler == null) {
            Log.e(this.a, "threadHandler is not initialized");
        } else {
            handler.post(new p(str));
        }
    }

    public void k(int i2, String str, int i3) {
        this.b.post(new v(i2, str, i3));
    }

    public void l(int i2, String str, String str2) {
        this.b.post(new j(i2, str, str2));
    }

    public void m(int i2, String str, String str2) {
        this.b.post(new k(i2, str, str2));
    }

    public void n(int i2, long j2, long j3) {
        this.b.post(new f(i2, j2, j3));
    }

    public void p(int i2, String str, String str2, int i3) {
        this.b.post(new h(i2, str, str2, i3));
    }

    public void q(String str, String str2, String str3) {
        this.b.post(new l(str, str2, str3));
    }

    public void r(int i2, String str) {
        this.b.post(new c(i2, str));
    }

    public void s(int i2, String str, String str2, String str3) {
        this.b.post(new w(i2, str, str2, str3));
    }

    public void t(int i2, String str) {
        this.b.post(new d(i2, str));
    }

    public void v(String str, String str2) {
        this.b.post(new u(str, str2));
    }

    public void w(int i2, String str, String str2) {
        this.b.post(new b(i2, str, str2));
    }

    public void x(String str) {
        this.b.post(new t(str));
    }

    public void y(String str) {
        this.b.post(new o(str));
    }

    public void z(int i2, String str) {
        this.b.post(new e(i2, str));
    }

    private NativeJni() {
        HandlerThread handlerThread = new HandlerThread("handlerRanger");
        this.c = handlerThread;
        handlerThread.start();
        this.b = new Handler(this.c.getLooper());
    }

    public void i(int i2, String str, com.titan.ranger.d dVar) {
        String strA = a("GetStatus", com.titan.ranger.a.l(i2, str), null);
        Gson gsonA = cc.c.a();
        Status status = (Status) gsonA.fromJson(((RangerResult) gsonA.fromJson(strA, RangerResult.class)).getRes(), Status.class);
        if (dVar != null) {
            dVar.a(status);
        }
    }
}
