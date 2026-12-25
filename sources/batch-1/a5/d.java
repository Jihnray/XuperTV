package a5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a<y4.a> f207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile c5.a f208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d5.b f209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<d5.a> f210d;

    public d(x5.a<y4.a> aVar) {
        this(aVar, new d5.c(), new c5.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(d5.a aVar) {
        synchronized (this) {
            if (this.f209c instanceof d5.c) {
                this.f210d.add(aVar);
            }
            this.f209c.a(aVar);
        }
    }

    public d(x5.a<y4.a> aVar, d5.b bVar, c5.a aVar2) {
        this.f207a = aVar;
        this.f209c = bVar;
        this.f210d = new ArrayList();
        this.f208b = aVar2;
        f();
    }

    private void f() {
        this.f207a.a(new x5.a.InterfaceC0032a() { // from class: a5.c
            @Override // x5.a.InterfaceC0032a
            public final void a(x5.b bVar) {
                this.f206a.i(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, Bundle bundle) {
        this.f208b.a(str, bundle);
    }

    private static y4.a.InterfaceC0035a j(y4.a aVar, e eVar) {
        y4.a.InterfaceC0035a interfaceC0035aB = aVar.b("clx", eVar);
        if (interfaceC0035aB == null) {
            b5.f.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            interfaceC0035aB = aVar.b("crash", eVar);
            if (interfaceC0035aB != null) {
                b5.f.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return interfaceC0035aB;
    }

    public c5.a d() {
        return new c5.a() { // from class: a5.b
            @Override // c5.a
            public final void a(String str, Bundle bundle) {
                this.f205a.g(str, bundle);
            }
        };
    }

    public d5.b e() {
        return new d5.b() { // from class: a5.a
            @Override // d5.b
            public final void a(d5.a aVar) {
                this.f204a.h(aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(x5.b bVar) {
        b5.f.f().b("AnalyticsConnector now available.");
        y4.a aVar = (y4.a) bVar.get();
        c5.e eVar = new c5.e(aVar);
        e eVar2 = new e();
        if (j(aVar, eVar2) != null) {
            b5.f.f().b("Registered Firebase Analytics listener.");
            c5.d dVar = new c5.d();
            c5.c cVar = new c5.c(eVar, 500, TimeUnit.MILLISECONDS);
            synchronized (this) {
                Iterator<d5.a> it = this.f210d.iterator();
                while (it.hasNext()) {
                    dVar.a(it.next());
                }
                eVar2.d(dVar);
                eVar2.e(cVar);
                this.f209c = dVar;
                this.f208b = cVar;
            }
            return;
        }
        b5.f.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
    }
}
