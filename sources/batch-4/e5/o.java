package e5;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f507f;
    private final Context a;
    private final w b;
    private final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m5.d f508d;

    private g5.b0<g5.a0.e.d.a.b.a> g() {
        return g5.b0.f(new g5.a0.e.d.a.b.a[]{f()});
    }

    private g5.a0.e.d.a.b.c k(m5.e eVar, int i, int i2) {
        return l(eVar, i, i2, 0);
    }

    private g5.a0.e.d.a.b.e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    public g5.a0.e.d c(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        return g5.a0.e.d.a().f(str).e(j).b(i(i3, new m5.e(th, this.f508d), thread, i, i2, z)).c(j(i3)).a();
    }

    static {
        HashMap map = new HashMap();
        f506e = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f507f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.13");
    }

    private static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f506e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private g5.a0.e.d.a i(int i, m5.e eVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = g.j(this.c.f483d, this.a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        return g5.a0.e.d.a.a().b(boolValueOf).f(i).d(n(eVar, thread, i2, i3, z)).a();
    }

    private g5.a0.e.d.c j(int i) {
        d dVarA = d.a(this.a);
        Float fB = dVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = dVarA.c();
        boolean zO = g.o(this.a);
        return g5.a0.e.d.c.a().b(dValueOf).c(iC).f(zO).e(i).g(g.s() - g.a(this.a)).d(g.b(Environment.getDataDirectory().getPath())).a();
    }

    private g5.a0.e.d.a.b.c l(m5.e eVar, int i, int i2, int i3) {
        String str = eVar.b;
        String str2 = eVar.a;
        StackTraceElement[] stackTraceElementArr = eVar.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        m5.e eVar2 = eVar.d;
        if (i3 >= i2) {
            m5.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.d;
                i4++;
            }
        }
        g5.a0.e.d.a.b.c.a aVarD = g5.a0.e.d.a.b.c.a().f(str).e(str2).c(g5.b0.e(p(stackTraceElementArr, i))).d(i4);
        if (eVar2 != null && i4 == 0) {
            aVarD.b(l(eVar2, i, i2, i3 + 1));
        }
        return aVarD.a();
    }

    private g5.b0<g5.a0.e.d.a.b.e.b> p(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(o(stackTraceElement, g5.a0.e.d.a.b.e.b.a().c(i)));
        }
        return g5.b0.e(arrayList);
    }

    private g5.a0.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iE = e();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jS = g.s();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zY = g.y();
        int iM = g.m();
        String str = Build.MANUFACTURER;
        return g5.a0.e.c.a().b(iE).f(Build.MODEL).c(iAvailableProcessors).h(jS).d(blockCount).i(zY).j(iM).e(str).g(Build.PRODUCT).a();
    }

    private g5.b0<g5.a0.e.d.a.b.e> x(m5.e eVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, eVar.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.f508d.a(entry.getValue())));
                }
            }
        }
        return g5.b0.e(arrayList);
    }

    public g5.a0.e.d b(g5.a0.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        return g5.a0.e.d.a().f("anr").e(aVar.h()).b(h(i, aVar)).c(j(i)).a();
    }

    public o(Context context, w wVar, a aVar, m5.d dVar) {
        this.a = context;
        this.b = wVar;
        this.c = aVar;
        this.f508d = dVar;
    }

    private g5.a0.b a() {
        return g5.a0.b().h("18.2.13").d(this.c.a).e(this.b.a()).b(this.c.f484e).c(this.c.f485f).g(4);
    }

    private g5.a0.e.d.a.b.a f() {
        return g5.a0.e.d.a.b.a.a().b(0L).d(0L).c(this.c.f483d).e(this.c.b).a();
    }

    private g5.a0.e.d.a h(int i, g5.a0.a aVar) {
        boolean z;
        if (aVar.b() != 100) {
            z = true;
        } else {
            z = false;
        }
        return g5.a0.e.d.a.a().b(Boolean.valueOf(z)).f(i).d(m(aVar)).a();
    }

    private g5.a0.e.d.a.b m(g5.a0.a aVar) {
        return g5.a0.e.d.a.b.a().b(aVar).e(u()).c(g()).a();
    }

    private g5.a0.e.d.a.b n(m5.e eVar, Thread thread, int i, int i2, boolean z) {
        return g5.a0.e.d.a.b.a().f(x(eVar, thread, i, z)).d(k(eVar, i, i2)).e(u()).c(g()).a();
    }

    private g5.a0.e.d.a.b.e.b o(StackTraceElement stackTraceElement, g5.a0.e.d.a.b.e.b.a aVar) {
        long jMax;
        long lineNumber = 0;
        if (stackTraceElement.isNativeMethod()) {
            jMax = Math.max(stackTraceElement.getLineNumber(), 0L);
        } else {
            jMax = 0;
        }
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return aVar.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    private g5.a0.e.a q() {
        return g5.a0.e.a.a().e(this.b.f()).g(this.c.f484e).d(this.c.f485f).f(this.b.a()).b(this.c.g.d()).c(this.c.g.e()).a();
    }

    private g5.a0.e r(String str, long j) {
        return g5.a0.e.a().l(j).i(str).g(f507f).b(q()).k(t()).d(s()).h(3).a();
    }

    private g5.a0.e.e t() {
        return g5.a0.e.e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(g.z()).a();
    }

    private g5.a0.e.d.a.b.d u() {
        return g5.a0.e.d.a.b.d.a().d("0").c("0").b(0L).a();
    }

    private g5.a0.e.d.a.b.e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return g5.a0.e.d.a.b.e.a().d(thread.getName()).c(i).b(g5.b0.e(p(stackTraceElementArr, i))).a();
    }

    public g5.a0 d(String str, long j) {
        return a().i(r(str, j)).a();
    }
}
