package lb;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.view.Window;
import android.view.WindowManager;
import com.swlauthnew.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private long a;
    private Context b;
    private ib.a c;
    private ib.b d;
    private String e;
    private mb.a f;
    private String g;
    private int h;
    private String i;
    private String j;
    private String k;
    Handler l;
    Runnable m;

    /* JADX INFO: renamed from: lb.a$a, reason: collision with other inner class name */
    class HandlerC0008a extends Handler {
        HandlerC0008a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 16) {
                a.this.p();
                return;
            }
            if (i != 32) {
                if (i == 48 && a.this.d != null) {
                    String str = a.this.k;
                    a aVar = a.this;
                    aVar.s(aVar.d.b(), a.this.d.c(), a.this.i, str);
                    a.this.d.dismiss();
                    a.this.d = null;
                    return;
                }
                return;
            }
            String string = a.this.b.getResources().getString(R.string.authmanager_tips);
            String str2 = a.this.h > 0 ? String.format(a.this.g, Integer.valueOf(a.this.h)) : a.this.g;
            String str3 = a.this.k;
            if (a.this.f == mb.a.SHOW_IN_CENTER) {
                a aVar2 = a.this;
                aVar2.s(string, str2, aVar2.i, str3);
            } else if (a.this.f == mb.a.SHOW_IN_BOTTOM) {
                a aVar3 = a.this;
                aVar3.l.removeCallbacks(aVar3.m);
                a aVar4 = a.this;
                aVar4.l.postDelayed(aVar4.m, aVar4.a * 1000);
                a aVar5 = a.this;
                aVar5.t(string, str2, aVar5.i, str3);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.l.sendMessage(a.this.l.obtainMessage(16));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            a.this.c = null;
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c != null) {
                a.this.c.b();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.d != null) {
                a.this.d.a();
            }
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: lb.a$f$a, reason: collision with other inner class name */
        class DialogInterfaceOnDismissListenerC0009a implements DialogInterface.OnDismissListener {
            DialogInterfaceOnDismissListenerC0009a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                a.this.d = null;
            }
        }

        f(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.d != null) {
                a.this.d.show();
                return;
            }
            a.this.d = new ib.b(a.this.b, R.style.dialog, this.a, this.b, this.c);
            a.this.d.setCanceledOnTouchOutside(true);
            a.this.d.setCancelable(true);
            a.this.d.setOnDismissListener(new DialogInterfaceOnDismissListenerC0009a());
            Window window = a.this.d.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 11;
            attributes.y = 20;
            window.setAttributes(attributes);
            window.setGravity(85);
            a.this.d.show();
        }
    }

    public a(Context context, String str, String str2, int i, String str3, String str4) {
        this(context, str, str2, i, str3, null, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str, String str2, String str3, String str4) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str, String str2, String str3, String str4) {
    }

    public a(Context context, String str, String str2, int i, String str3, String str4, String str5) {
        this.a = 10L;
        this.e = "AuthManager";
        this.g = "";
        this.h = -1;
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = new HandlerC0008a();
        this.m = new b();
        this.b = context;
        this.f = mb.a.e(str);
        this.g = str2;
        this.h = i;
        this.i = str3;
        this.j = str4;
        this.k = str5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (this.d != null) {
            this.l.removeCallbacks(this.m);
            if (this.d.isShowing()) {
                this.d.dismiss();
            }
        }
        this.d = null;
    }

    public void o() {
        ib.a aVar = this.c;
        if (aVar != null && aVar.isShowing()) {
            this.l.postDelayed(new d(), 1000L);
        }
        ib.b bVar = this.d;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.l.postDelayed(new e(), 1000L);
    }

    public void q() {
        if (this.d != null) {
            this.l.removeCallbacks(this.m);
            if (this.d.isShowing()) {
                this.d.dismiss();
            }
        }
        this.d = null;
        ib.a aVar = this.c;
        if (aVar != null && aVar.isShowing()) {
            this.c.dismiss();
        }
        this.c = null;
    }

    public boolean r() {
        ib.b bVar = this.d;
        return bVar != null && bVar.isShowing();
    }

    public boolean u() {
        if (r()) {
            this.l.sendMessage(this.l.obtainMessage(48));
            return true;
        }
        return false;
    }
}
