package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DefaultLifecycleObserverAdapter implements g {
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(b bVar, g gVar) {
        kotlin.jvm.internal.k.f(bVar, "defaultLifecycleObserver");
        this.a = bVar;
        this.f6b = gVar;
    }

    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        switch (a.a[aVar.ordinal()]) {
            case 1:
                this.a.b(iVar);
                break;
            case 2:
                this.a.onStart(iVar);
                break;
            case 3:
                this.a.a(iVar);
                break;
            case 4:
                this.a.c(iVar);
                break;
            case 5:
                this.a.onStop(iVar);
                break;
            case 6:
                this.a.onDestroy(iVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        g gVar = this.f6b;
        if (gVar != null) {
            gVar.onStateChanged(iVar, aVar);
        }
    }
}
