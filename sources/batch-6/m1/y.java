package m1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class y {
    private boolean a;
    private final Handler b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).b();
            return true;
        }
    }

    synchronized void a(v<?> vVar, boolean z) {
        if (this.a || z) {
            this.b.obtainMessage(1, vVar).sendToTarget();
        } else {
            this.a = true;
            vVar.b();
            this.a = false;
        }
    }

    y() {
    }
}
