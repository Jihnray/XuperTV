package a4;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u0 extends n4.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f190a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(c cVar, Looper looper) {
        super(looper);
        this.f190a = cVar;
    }

    private static final void a(Message message) {
        v0 v0Var = (v0) message.obj;
        v0Var.b();
        v0Var.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f190a.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.f190a.t()) || message.what == 5)) && !this.f190a.f()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.f190a.f95z = new x3.b(message.arg2);
            if (c.h0(this.f190a)) {
                c cVar = this.f190a;
                if (!cVar.A) {
                    cVar.i0(3, null);
                    return;
                }
            }
            c cVar2 = this.f190a;
            x3.b bVar = cVar2.f95z != null ? cVar2.f95z : new x3.b(8);
            this.f190a.p.c(bVar);
            this.f190a.L(bVar);
            return;
        }
        if (i2 == 5) {
            c cVar3 = this.f190a;
            x3.b bVar2 = cVar3.f95z != null ? cVar3.f95z : new x3.b(8);
            this.f190a.p.c(bVar2);
            this.f190a.L(bVar2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            x3.b bVar3 = new x3.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f190a.p.c(bVar3);
            this.f190a.L(bVar3);
            return;
        }
        if (i2 == 6) {
            this.f190a.i0(5, null);
            c cVar4 = this.f190a;
            if (cVar4.u != null) {
                cVar4.u.b(message.arg2);
            }
            this.f190a.M(message.arg2);
            c.g0(this.f190a, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.f190a.i()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((v0) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
