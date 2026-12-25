package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MultiInstanceInvalidationService extends Service {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, String> f159b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RemoteCallbackList<h0.a> f160c = new b();
    private final h0.b.a d = new a();

    public static final class a extends h0.b.a {
        a() {
        }

        @Override // h0.b
        public void D(h0.a aVar, int i) {
            k.f(aVar, "callback");
            RemoteCallbackList<h0.a> remoteCallbackListA = MultiInstanceInvalidationService.this.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListA) {
                multiInstanceInvalidationService.a().unregister(aVar);
                multiInstanceInvalidationService.b().remove(Integer.valueOf(i));
            }
        }

        @Override // h0.b
        public int Y(h0.a aVar, String str) {
            k.f(aVar, "callback");
            int i = 0;
            if (str == null) {
                return 0;
            }
            RemoteCallbackList<h0.a> remoteCallbackListA = MultiInstanceInvalidationService.this.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListA) {
                multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() + 1);
                int iC = multiInstanceInvalidationService.c();
                if (multiInstanceInvalidationService.a().register(aVar, Integer.valueOf(iC))) {
                    multiInstanceInvalidationService.b().put(Integer.valueOf(iC), str);
                    i = iC;
                } else {
                    multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() - 1);
                    multiInstanceInvalidationService.c();
                }
            }
            return i;
        }

        @Override // h0.b
        public void c0(int i, String[] strArr) {
            k.f(strArr, "tables");
            RemoteCallbackList<h0.a> remoteCallbackListA = MultiInstanceInvalidationService.this.a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListA) {
                String str = multiInstanceInvalidationService.b().get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.a().beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.a().getBroadcastCookie(i2);
                        k.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) broadcastCookie).intValue();
                        String str2 = multiInstanceInvalidationService.b().get(Integer.valueOf(iIntValue));
                        if (i != iIntValue && k.a(str, str2)) {
                            try {
                                ((h0.a) multiInstanceInvalidationService.a().getBroadcastItem(i2)).t(strArr);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.a().finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService.a().finishBroadcast();
                t tVar = t.a;
            }
        }
    }

    public static final class b extends RemoteCallbackList<h0.a> {
        b() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onCallbackDied(h0.a aVar, Object obj) {
            k.f(aVar, "callback");
            k.f(obj, "cookie");
            MultiInstanceInvalidationService.this.b().remove((Integer) obj);
        }
    }

    public final RemoteCallbackList<h0.a> a() {
        return this.f160c;
    }

    public final Map<Integer, String> b() {
        return this.f159b;
    }

    public final int c() {
        return this.a;
    }

    public final void d(int i) {
        this.a = i;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        k.f(intent, "intent");
        return this.d;
    }
}
