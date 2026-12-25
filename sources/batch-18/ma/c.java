package ma;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.p1;
import ca.y;
import com.module.db.UmengPush;
import com.vod.R;
import com.vod.ui.activity.VodDetailsActivity;
import e9.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends e {
    private View G0;
    private UmengPush H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String F0 = c.class.getSimpleName();

    static final class a extends l implements ee.l<Intent, Intent> {
        final /* synthetic */ UmengPush e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(UmengPush umengPush) {
            super(1);
            this.e = umengPush;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_play_type", "1");
            intent.putExtra("extra_type", this.e.getType());
            Intent intentPutExtra = intent.putExtra("extra_umeng_event_key", p1.c.a.f());
            k.e(intentPutExtra, "intent.putExtra(VodDetai…gEventVodKey.CH_PLAY_VOD)");
            return intentPutExtra;
        }
    }

    public void C9() {
        this.I0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.I0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I9(c cVar, View view) {
        k.f(cVar, "this$0");
        UmengPush umengPush = cVar.H0;
        if (umengPush != null) {
            cVar.L9(umengPush);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(c cVar, View view) {
        k.f(cVar, "this$0");
        cVar.m9();
    }

    public final void H9() {
        ((Button) G9(R.id.mBtnToWatch)).setOnClickListener(new View.OnClickListener() { // from class: ma.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.I9(this.a, view);
            }
        });
        ((Button) G9(R.id.mBtnToReturn)).setOnClickListener(new View.OnClickListener() { // from class: ma.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.J9(this.a, view);
            }
        });
    }

    public final void K9(o oVar, String str, UmengPush umengPush) {
        k.f(oVar, "manager");
        k.f(str, "tag");
        k.f(umengPush, "message");
        super.B9(oVar, str);
        this.H0 = umengPush;
    }

    public final void L9(UmengPush umengPush) {
        k.f(umengPush, "bean");
        Context contextG6 = G6();
        if (contextG6 != null) {
            y.d(y.a, contextG6, VodDetailsActivity.class, null, new a(umengPush), 2, null);
        }
        m9();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_msg_push_program, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void X0() {
        String title;
        String text;
        UmengPush umengPush = this.H0;
        if (umengPush != null) {
            k.c(umengPush);
            if (k.a(umengPush.getType(), "1")) {
                ((TextView) G9(R.id.mDialogTitle)).setText(g7(R.string.push_program_title));
            } else {
                ((TextView) G9(R.id.mDialogTitle)).setText(g7(R.string.push_dram_title));
            }
            TextView textView = (TextView) G9(R.id.mProgramTitle);
            UmengPush umengPush2 = this.H0;
            String str = "";
            if (umengPush2 == null || (title = umengPush2.getTitle()) == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = (TextView) G9(R.id.mProgramUpdateContent);
            UmengPush umengPush3 = this.H0;
            if (umengPush3 != null && (text = umengPush3.getText()) != null) {
                str = text;
            }
            textView2.setText(str);
        }
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        k.f(view, "view");
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        H9();
        X0();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void g8() {
        Window window;
        super.g8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            window = dialogP9.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = bd.b.j(980);
            int iG = bd.b.g(580);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }

    public void m9() {
        super.m9();
    }
}
