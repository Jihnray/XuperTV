package oc;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.o;
import com.module.childlock.view.MarqueTextView;
import com.module.db.UmengPush;
import com.vod.R;
import e9.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends e {
    private View G0;
    private UmengPush H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String F0 = b.class.getSimpleName();

    public void C9() {
        this.I0.clear();
    }

    public View F9(int i) {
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
    public static final void H9(b bVar, View view) {
        k.f(bVar, "this$0");
        bVar.n9();
    }

    public final void G9() {
        ((Button) F9(R.id.mBtnOk)).setOnClickListener(new View.OnClickListener() { // from class: oc.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.H9(this.a, view);
            }
        });
    }

    public final void I9(o oVar, String str, UmengPush umengPush) {
        k.f(oVar, "manager");
        k.f(str, "tag");
        k.f(umengPush, "message");
        super.B9(oVar, str);
        this.H0 = umengPush;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_msg_push, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 */
    public final void X0() {
        String strG7;
        String text;
        if (this.H0 != null) {
            TextView textView = (TextView) F9(R.id.mTvTitle);
            UmengPush umengPush = this.H0;
            String messageType = umengPush != null ? umengPush.getMessageType() : null;
            if (messageType != null) {
                switch (messageType) {
                    case "1":
                        strG7 = g7(R.string.push_program_title);
                        break;
                    case "2":
                        strG7 = g7(R.string.account_tips);
                        break;
                    case "3":
                        strG7 = g7(R.string.version_upgrade_str);
                        break;
                    case "4":
                        strG7 = g7(R.string.event_notification);
                        break;
                    default:
                        strG7 = g7(R.string.account_tips);
                        break;
                }
            } else {
                strG7 = g7(R.string.account_tips);
            }
            textView.setText(strG7);
            MarqueTextView marqueTextView = (MarqueTextView) F9(R.id.mTvContent);
            if (marqueTextView == null) {
                return;
            }
            UmengPush umengPush2 = this.H0;
            if (umengPush2 == null || (text = umengPush2.getText()) == null) {
                text = "";
            }
            marqueTextView.setText(text);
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
        G9();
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
            attributes.width = bd.b.j(860);
            int iG = bd.b.g(540);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }
}
