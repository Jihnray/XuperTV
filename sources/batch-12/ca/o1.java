package ca;

import android.app.Activity;
import android.content.Context;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.module.R$id;
import com.module.R$layout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o1 {
    private static long b;
    public static final o1 a = new o1();
    private static String c = "";

    private o1() {
    }

    public static /* synthetic */ void c(o1 o1Var, Context context, Spanned spanned, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 17;
        }
        o1Var.a(context, spanned, i, i2);
    }

    public static /* synthetic */ void d(o1 o1Var, Context context, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 17;
        }
        o1Var.b(context, str, i, i2);
    }

    public static /* synthetic */ void f(o1 o1Var, Context context, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 17;
        }
        o1Var.e(context, str, i, i2);
    }

    public final void a(Context context, Spanned spanned, int i, int i2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(spanned, "text");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_common_toast, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R$id.mTvContent);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(spanned);
        Toast toast = new Toast(context);
        u2.a.a(toast);
        toast.setView(viewInflate);
        toast.setGravity(i2, 0, 0);
        toast.setDuration(i);
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        toast.show();
    }

    public final void b(Context context, String str, int i, int i2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "text");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_common_toast, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R$id.mTvContent);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(str);
        Toast toast = new Toast(context);
        u2.a.a(toast);
        toast.setView(viewInflate);
        toast.setGravity(i2, 0, 0);
        toast.setDuration(i);
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        toast.show();
    }

    public final void e(Context context, String str, int i, int i2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "text");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - b >= 1000 || !kotlin.jvm.internal.k.a(str, c)) {
            b = jCurrentTimeMillis;
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_seach_empty_dialog, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R$id.tv_error_msg);
            kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById).setText(str);
            Toast toast = new Toast(context);
            u2.a.a(toast);
            toast.setView(viewInflate);
            toast.setGravity(i2, 0, 0);
            toast.setDuration(i);
            if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                toast.show();
            }
            c = str;
        }
    }
}
