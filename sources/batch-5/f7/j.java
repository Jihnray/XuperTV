package f7;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import core.request.result.ShelveMatch;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j extends c9.c<ShelveMatch> {
    private boolean e;
    private ee.l<? super ShelveMatch, td.t> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ee.a<Boolean> f45g;

    public j() {
        super(R.layout.item_match_category, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(c9.g holder, j this$0, ShelveMatch bean, View view, boolean z) {
        kotlin.jvm.internal.k.f(holder, "$holder");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(bean, "$bean");
        int i8 = R.id.tvName;
        ((TextView) holder.a(i8)).setSelected(z);
        if (!z) {
            if (this$0.e) {
                ((RecyclerView.f0) holder).itemView.setSelected(true);
                ((TextView) holder.a(i8)).setSelected(false);
                ((TextView) holder.a(i8)).setEnabled(false);
                return;
            }
            return;
        }
        if (this$0.e) {
            ((RecyclerView.f0) holder).itemView.setSelected(false);
            ((TextView) holder.a(i8)).setSelected(true);
            ((TextView) holder.a(i8)).setEnabled(true);
        } else {
            ee.l<? super ShelveMatch, td.t> lVar = this$0.f;
            if (lVar != null) {
                lVar.invoke(bean);
            }
        }
        this$0.e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(j this$0, View view, int i8, KeyEvent keyEvent) {
        ee.a<Boolean> aVar;
        kotlin.jvm.internal.k.f(this$0, "this$0");
        if (keyEvent.getAction() == 0 && i8 == 22 && (aVar = this$0.f45g) != null) {
            return ((Boolean) aVar.invoke()).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g holder, final ShelveMatch bean) {
        kotlin.jvm.internal.k.f(holder, "holder");
        kotlin.jvm.internal.k.f(bean, "bean");
        ca.q0 q0Var = ca.q0.a;
        Context contextH = h();
        String logo = bean.getLogo();
        if (logo == null) {
            logo = "";
        }
        ca.q0.C(q0Var, contextH, logo, (ImageView) holder.a(R.id.mIvMatchLogo), Integer.valueOf(R.drawable.ic_match_logo_default), null, null, 0, 112, null);
        holder.c(R.id.tvName, bean.getMatchName());
        ((RecyclerView.f0) holder).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: f7.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                j.s(holder, this, bean, view, z);
            }
        });
        ((RecyclerView.f0) holder).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: f7.i
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
                return j.t(this.a, view, i8, keyEvent);
            }
        });
    }

    public final void u(boolean z) {
        this.e = z;
    }

    public final void v(ee.l<? super ShelveMatch, td.t> lVar) {
        this.f = lVar;
    }

    public final void w(ee.a<Boolean> aVar) {
        this.f45g = aVar;
    }
}
