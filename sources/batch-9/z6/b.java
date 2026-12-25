package z6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements z6.a {
    private final Handler a = new a(Looper.getMainLooper());
    private final c7.b b;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            d7.a aVar = (d7.a) message.obj;
            switch (aVar.l()) {
                case 1:
                    if (aVar.d() != null) {
                        aVar.d().onStart();
                    }
                    break;
                case 2:
                    if (aVar.d() != null) {
                        aVar.d().d(aVar.j(), aVar.k());
                    }
                    break;
                case 3:
                    if (aVar.d() != null) {
                        aVar.d().b();
                    }
                    break;
                case 4:
                    if (aVar.d() != null) {
                        aVar.d().c();
                    }
                    break;
                case 5:
                    if (aVar.d() != null) {
                        aVar.d().a();
                    }
                    break;
                case 6:
                    if (aVar.d() != null) {
                        aVar.d().e(aVar.g());
                    }
                    break;
                case 7:
                    if (aVar.d() != null) {
                        aVar.d().f();
                    }
                    break;
            }
        }
    }

    public b(c7.b bVar) {
        this.b = bVar;
    }

    @Override // z6.a
    public void a(d7.a aVar, e7.a aVar2) {
        if (aVar2.a() == 7) {
            return;
        }
        aVar.D(6);
        aVar.y(aVar2);
        b(aVar);
    }

    @Override // z6.a
    public void b(d7.a aVar) {
        if (aVar.l() != 7) {
            this.b.f(aVar);
            if (aVar.e() != null) {
                Iterator it = aVar.e().iterator();
                while (it.hasNext()) {
                    this.b.c((d7.b) it.next());
                }
            }
        }
        Message messageObtainMessage = this.a.obtainMessage(aVar.h().hashCode());
        messageObtainMessage.obj = aVar;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            this.a.handleMessage(messageObtainMessage);
        } else {
            messageObtainMessage.sendToTarget();
        }
    }
}
