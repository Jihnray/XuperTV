package c9;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.module.R$id;
import com.module.R$layout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u extends c<String> {
    private final ee.l<Integer, td.t> e;

    /* JADX WARN: Multi-variable type inference failed */
    public u(ee.l<? super Integer, td.t> lVar) {
        super(R$layout.layout_item_selection_interval, null, 2, null);
        this.e = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(u uVar, g gVar, View view, MotionEvent motionEvent) {
        ee.l<Integer, td.t> lVar;
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (motionEvent.getAction() == 1 && (lVar = uVar.e) != null) {
            lVar.invoke(Integer.valueOf(gVar.getAdapterPosition()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c9.c
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        TextView textView = (TextView) gVar.a(R$id.mTextTitle);
        textView.setText(str);
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: c9.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return u.r(this.a, gVar, view, motionEvent);
            }
        });
    }
}
