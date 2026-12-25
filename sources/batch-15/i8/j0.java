package i8;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j0 extends c9.c<k0> {
    public j0() {
        super(R.layout.layout_item_package_label, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (!z) {
            ((TextView) gVar.a(R.id.mTvDescription)).setSelected(false);
            ((TextView) gVar.a(R.id.mTvLabel)).setSelected(false);
        } else {
            view.setSelected(false);
            ((TextView) gVar.a(R.id.mTvDescription)).setSelected(true);
            ((TextView) gVar.a(R.id.mTvLabel)).setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(c9.g gVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (keyEvent.getAction() == 0) {
            if (gVar.getBindingAdapterPosition() == 0) {
                view.setSelected(false);
            }
            if (i == 19 || i == 20) {
                view.setSelected(true);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, k0 k0Var) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(k0Var, "bean");
        ((TextView) gVar.a(R.id.mTvLabel)).setText(k0Var.b());
        ((TextView) gVar.a(R.id.mTvDescription)).setText(k0Var.a());
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.h0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                j0.s(gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.i0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return j0.t(gVar, view, i, keyEvent);
            }
        });
    }

    public int getItemCount() {
        if (g().size() > 3) {
            return 3;
        }
        return super.getItemCount();
    }
}
