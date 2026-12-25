package ib;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.swlauthnew.R;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends Dialog {
    private final void c() {
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        if (k2.a.a.a().C()) {
            ((Button) findViewById(R.id.mBtnReLogin)).setOnClickListener(new View.OnClickListener() { // from class: ib.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.d(this.a, view);
                }
            });
        } else {
            ((Button) findViewById(R.id.mBtnReLogin)).setVisibility(8);
        }
        ((Button) findViewById(R.id.mBtnExit)).setOnClickListener(new View.OnClickListener() { // from class: ib.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.e(this.a, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, R.style.dialog);
        k.f(context, "context");
        setContentView(R.layout.dialog_page_expired);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g gVar, View view) {
        k.f(gVar, "this$0");
        re.c.d().m(new h2.a(true));
        gVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(g gVar, View view) {
        k.f(gVar, "this$0");
        re.c.d().m(new h2.a(false));
        gVar.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c();
    }
}
