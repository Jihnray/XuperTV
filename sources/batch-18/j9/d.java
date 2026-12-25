package j9;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.o;
import com.module.R;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.f;
import td.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    private static long f;
    private i9.e a;
    private i9.d b;
    private i9.a c;
    public static final b d = new b(null);
    private static final f<d> e = h.a(a.e);
    private static String g = "";

    static final class a extends l implements ee.a<d> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final d invoke() {
            return new d(null);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public static /* synthetic */ void f(b bVar, Context context, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            bVar.e(context, str, z);
        }

        public final void e(Context context, String str, boolean z) {
            k.f(context, "context");
            k.f(str, "text");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - d.f >= 1000 || !k.a(str, d.g)) {
                d.f = jCurrentTimeMillis;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_childlock_toast, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(R.id.tv_toast);
                k.e(viewFindViewById, "view.findViewById(R.id.tv_toast)");
                TextView textView = (TextView) viewFindViewById;
                if (z) {
                    textView.setText(Html.fromHtml(str));
                } else {
                    textView.setText(str);
                }
                Toast toast = new Toast(context);
                u2.a.a(toast);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                viewInflate.setLayoutParams(layoutParams);
                toast.setView(viewInflate);
                toast.setDuration(1);
                if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                    toast.show();
                }
                d.g = str;
            }
        }

        private final d b() {
            return (d) d.e.getValue();
        }

        public final d a() {
            return b();
        }

        public final boolean c() {
            double dCurrentTimeMillis = System.currentTimeMillis() - e.a.d();
            Double.isNaN(dCurrentTimeMillis);
            double d = 60000;
            Double.isNaN(d);
            if ((dCurrentTimeMillis * 1.0d) / d <= 5.0d) {
                return true;
            }
            return false;
        }

        public final boolean d() {
            double dCurrentTimeMillis = System.currentTimeMillis() - e.a.c();
            Double.isNaN(dCurrentTimeMillis);
            double d = 3600000;
            Double.isNaN(d);
            if ((dCurrentTimeMillis * 1.0d) / d >= 2.0d) {
                return true;
            }
            return false;
        }
    }

    private d() {
    }

    public /* synthetic */ d(g gVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(d dVar, DialogInterface dialogInterface) {
        k.f(dVar, "this$0");
        dVar.c = null;
    }

    public static /* synthetic */ void m(d dVar, o oVar, i9.d.a aVar, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dVar.l(oVar, aVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(d dVar, DialogInterface dialogInterface) {
        k.f(dVar, "this$0");
        dVar.b = null;
    }

    public static /* synthetic */ void p(d dVar, o oVar, i9.e.a aVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        dVar.o(oVar, aVar, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(d dVar, DialogInterface dialogInterface) {
        k.f(dVar, "this$0");
        dVar.a = null;
    }

    public final void i() {
        Dialog dialogP9;
        i9.d dVar = this.b;
        boolean z = false;
        if (dVar != null && (dialogP9 = dVar.p9()) != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            i9.d dVar2 = this.b;
            if (dVar2 != null) {
                dVar2.M9();
            }
            i9.d dVar3 = this.b;
            if (dVar3 != null) {
                dVar3.n9();
            }
            this.b = null;
        }
    }

    public final void j(o oVar, i9.e.a aVar) {
        Dialog dialogP9;
        k.f(oVar, "fragmentManager");
        k.f(aVar, "passwordCallback");
        i9.a aVar2 = this.c;
        boolean z = false;
        if (aVar2 != null && (dialogP9 = aVar2.p9()) != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            i9.a aVar3 = this.c;
            if (aVar3 != null) {
                aVar3.n9();
            }
            this.c = null;
        }
        i9.a aVar4 = new i9.a();
        this.c = aVar4;
        aVar4.B9(oVar, "AttentionDialog");
        i9.a aVar5 = this.c;
        if (aVar5 != null) {
            aVar5.G9(aVar);
        }
        i9.a aVar6 = this.c;
        if (aVar6 != null) {
            aVar6.F9(new DialogInterface.OnDismissListener() { // from class: j9.c
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    d.k(this.a, dialogInterface);
                }
            });
        }
    }

    public final void l(o oVar, i9.d.a aVar, boolean z) {
        i9.d dVar;
        k.f(oVar, "fragmentManager");
        i();
        i9.d dVar2 = new i9.d();
        this.b = dVar2;
        dVar2.B9(oVar, "InputPasswordDialog");
        i9.d dVar3 = this.b;
        if (dVar3 != null) {
            dVar3.W9(aVar);
        }
        i9.d dVar4 = this.b;
        if (dVar4 != null) {
            dVar4.V9(new DialogInterface.OnDismissListener() { // from class: j9.a
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    d.n(this.a, dialogInterface);
                }
            });
        }
        if (!z || (dVar = this.b) == null) {
            return;
        }
        dVar.Q9();
    }

    public final void o(o oVar, i9.e.a aVar, boolean z, boolean z2) {
        Dialog dialogP9;
        k.f(oVar, "fragmentManager");
        i9.e eVar = this.a;
        boolean z3 = false;
        if (eVar != null && (dialogP9 = eVar.p9()) != null && dialogP9.isShowing()) {
            z3 = true;
        }
        if (z3) {
            i9.e eVar2 = this.a;
            if (eVar2 != null) {
                eVar2.F9();
            }
            i9.e eVar3 = this.a;
            if (eVar3 != null) {
                eVar3.n9();
            }
            this.a = null;
        }
        i9.e eVar4 = new i9.e();
        eVar4.B9(oVar, "SetPasswordDialog");
        if (z) {
            eVar4.O9();
        }
        if (z2) {
            eVar4.H9();
        }
        eVar4.N9(aVar);
        eVar4.L9(new DialogInterface.OnDismissListener() { // from class: j9.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                d.q(this.a, dialogInterface);
            }
        });
        this.a = eVar4;
    }
}
