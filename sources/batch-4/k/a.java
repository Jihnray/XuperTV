package k;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;
import w.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    LayoutInflater a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler.Callback f590d = new C0016a();
    Handler b = new Handler(this.f590d);
    d c = d.b();

    /* JADX INFO: renamed from: k.a$a, reason: collision with other inner class name */
    class C0016a implements Handler.Callback {
        C0016a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f591d == null) {
                cVar.f591d = a.this.a.inflate(cVar.c, cVar.b, false);
            }
            cVar.f592e.a(cVar.f591d, cVar.c, cVar.b);
            a.this.c.d(cVar);
            return true;
        }
    }

    private static class b extends LayoutInflater {
        private static final String[] a = {"android.widget.", "android.webkit.", "android.app."};

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) {
            for (String str2 : a) {
                try {
                    View viewCreateView = createView(str, str2, attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }

        b(Context context) {
            super(context);
        }
    }

    private static class d extends Thread {
        private static final d c;
        private ArrayBlockingQueue<c> a = new ArrayBlockingQueue<>(10);
        private f<c> b = new f<>(10);

        public void d(c cVar) {
            cVar.f592e = null;
            cVar.a = null;
            cVar.b = null;
            cVar.c = 0;
            cVar.f591d = null;
            this.b.a(cVar);
        }

        static {
            d dVar = new d();
            c = dVar;
            dVar.start();
        }

        public static d b() {
            return c;
        }

        public void a(c cVar) {
            try {
                this.a.put(cVar);
            } catch (InterruptedException e8) {
                throw new RuntimeException("Failed to enqueue async inflate request", e8);
            }
        }

        public c c() {
            c cVar = (c) this.b.b();
            return cVar == null ? new c() : cVar;
        }

        public void e() {
            try {
                c cVarTake = this.a.take();
                try {
                    cVarTake.f591d = cVarTake.a.a.inflate(cVarTake.c, cVarTake.b, false);
                } catch (RuntimeException e8) {
                    Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e8);
                }
                Message.obtain(cVarTake.a.b, 0, cVarTake).sendToTarget();
            } catch (InterruptedException e9) {
                Log.w("AsyncLayoutInflater", e9);
            }
        }

        private d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                e();
            }
        }
    }

    public interface e {
        void a(View view, int i, ViewGroup viewGroup);
    }

    private static class c {
        a a;
        ViewGroup b;
        int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f592e;

        c() {
        }
    }

    public void a(int i, ViewGroup viewGroup, e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarC = this.c.c();
        cVarC.a = this;
        cVarC.c = i;
        cVarC.b = viewGroup;
        cVarC.f592e = eVar;
        this.c.a(cVarC);
    }

    public a(Context context) {
        this.a = new b(context);
    }
}
