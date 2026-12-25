package ia;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$string;
import com.module.R$style;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends Dialog implements View.OnClickListener {
    private InterfaceC0007a a;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        void a();
    }

    private final void c() {
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        ((Button) findViewById(R$id.mContinueUseBtn)).setOnClickListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, R$style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "context");
        setContentView(R$layout.dialog_auto_exit);
    }

    public final void a(String str) {
        kotlin.jvm.internal.k.f(str, "msg");
        TextView textView = (TextView) findViewById(R$id.mContentText);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = getContext().getResources().getString(R$string.exit_app_content);
        kotlin.jvm.internal.k.e(string, "context.resources.getStr….string.exit_app_content)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView.setText(Html.fromHtml(str2));
    }

    public final void b(InterfaceC0007a interfaceC0007a) {
        this.a = interfaceC0007a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        if (view.getId() == R$id.mContinueUseBtn) {
            dismiss();
            InterfaceC0007a interfaceC0007a = this.a;
            if (interfaceC0007a != null) {
                interfaceC0007a.a();
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c();
    }
}
