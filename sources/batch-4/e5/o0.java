package e5;

import android.app.ApplicationExitInfo;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o0 {
    private final o a;
    private final j5.e b;
    private final k5.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f5.c f509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f5.i f510e;

    private static g5.a0.a e(ApplicationExitInfo applicationExitInfo) {
        String strF = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strF = f(traceInputStream);
            }
        } catch (IOException e8) {
            b5.f.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e8);
        }
        return g5.a0.a.a().b(applicationExitInfo.getImportance()).d(applicationExitInfo.getProcessName()).f(applicationExitInfo.getReason()).h(applicationExitInfo.getTimestamp()).c(applicationExitInfo.getPid()).e(applicationExitInfo.getPss()).g(applicationExitInfo.getRss()).i(strF).a();
    }

    private void q(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.b.y(c(this.a.c(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public Task<Void> v(Executor executor) {
        return w(executor, null);
    }

    private g5.a0.e.d c(g5.a0.e.d dVar) {
        return d(dVar, this.f509d, this.f510e);
    }

    public static String f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static o0 g(Context context, w wVar, j5.f fVar, a aVar, f5.c cVar, f5.i iVar, m5.d dVar, l5.i iVar2, b0 b0Var) {
        return new o0(new o(context, wVar, aVar, dVar), new j5.e(fVar, iVar2), k5.b.b(context, iVar2, b0Var), cVar, iVar);
    }

    private ApplicationExitInfo j(String str, List<ApplicationExitInfo> list) {
        long jQ = this.b.q(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = l0.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    private static List<g5.a0.c> k(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(g5.a0.c.a().b(entry.getKey()).c(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: e5.m0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return o0.m((g5.a0.c) obj, (g5.a0.c) obj2);
            }
        });
        return arrayList;
    }

    public void i(long j, String str) {
        this.b.k(str, j);
    }

    public boolean l() {
        return this.b.r();
    }

    public SortedSet<String> n() {
        return this.b.p();
    }

    public void o(String str, long j) {
        this.b.z(this.a.d(str, j));
    }

    public void u() {
        this.b.i();
    }

    public Task<Void> w(Executor executor, String str) {
        List<p> listW = this.b.w();
        ArrayList arrayList = new ArrayList();
        for (p pVar : listW) {
            if (str == null || str.equals(pVar.d())) {
                arrayList.add(this.c.c(pVar, str != null).f(executor, new v4.a() { // from class: e5.n0
                    @Override // v4.a
                    public final Object a(Task task) {
                        return Boolean.valueOf(this.a.p(task));
                    }
                }));
            }
        }
        return v4.k.f(arrayList);
    }

    o0(o oVar, j5.e eVar, k5.b bVar, f5.c cVar, f5.i iVar) {
        this.a = oVar;
        this.b = eVar;
        this.c = bVar;
        this.f509d = cVar;
        this.f510e = iVar;
    }

    private g5.a0.e.d d(g5.a0.e.d dVar, f5.c cVar, f5.i iVar) {
        g5.a0.e.d.b bVarG = dVar.g();
        String strC = cVar.c();
        if (strC != null) {
            bVarG.d(g5.a0.e.d.d.a().b(strC).a());
        } else {
            b5.f.f().i("No log data to include with this event.");
        }
        List<g5.a0.c> listK = k(iVar.e());
        List<g5.a0.c> listK2 = k(iVar.f());
        if (!listK.isEmpty() || !listK2.isEmpty()) {
            bVarG.b(dVar.b().g().c(g5.b0.e(listK)).e(g5.b0.e(listK2)).a());
        }
        return bVarG.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int m(g5.a0.c cVar, g5.a0.c cVar2) {
        return cVar.b().compareTo(cVar2.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p(Task<p> task) {
        if (task.o()) {
            p pVar = (p) task.k();
            b5.f.f().b("Crashlytics report successfully enqueued to DataTransport: " + pVar.d());
            File fileC = pVar.c();
            if (fileC.delete()) {
                b5.f.f().b("Deleted report file: " + fileC.getPath());
                return true;
            }
            b5.f.f().k("Crashlytics could not delete report file: " + fileC.getPath());
            return true;
        }
        b5.f.f().l("Crashlytics report could not be enqueued to DataTransport", task.j());
        return false;
    }

    public void h(String str, List<z> list) {
        b5.f.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<z> it = list.iterator();
        while (it.hasNext()) {
            g5.a0.d.b bVarC = it.next().c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        this.b.l(str, g5.a0.d.a().b(g5.b0.e(arrayList)).a());
    }

    public void r(Throwable th, Thread thread, String str, long j) {
        b5.f.f().i("Persisting fatal event for session " + str);
        q(th, thread, str, "crash", j, true);
    }

    public void s(Throwable th, Thread thread, String str, long j) {
        b5.f.f().i("Persisting non-fatal event for session " + str);
        q(th, thread, str, "error", j, false);
    }

    public void t(String str, List<ApplicationExitInfo> list, f5.c cVar, f5.i iVar) {
        ApplicationExitInfo applicationExitInfoJ = j(str, list);
        if (applicationExitInfoJ == null) {
            b5.f.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        g5.a0.e.d dVarB = this.a.b(e(applicationExitInfoJ));
        b5.f.f().b("Persisting anr for session " + str);
        this.b.y(d(dVarB, cVar, iVar), str, true);
    }
}
