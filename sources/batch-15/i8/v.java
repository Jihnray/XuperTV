package i8;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import org.xutils.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v extends c9.c<String> {
    private ee.p<? super Integer, ? super Boolean, td.t> e;
    private boolean f;
    private int g;

    public v() {
        super(R.layout.layout_item_member_center_tab, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(v vVar, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (z) {
            view.setSelected(false);
            vVar.f = true;
            vVar.g = gVar.getBindingAdapterPosition();
            Log.d("MemberCenter", "holder.adapterPosition:" + gVar.getBindingAdapterPosition());
            ee.p<? super Integer, ? super Boolean, td.t> pVar = vVar.e;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(gVar.getBindingAdapterPosition()), Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(v vVar, c9.g gVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i != 20) {
            if (i != 21 || gVar.getBindingAdapterPosition() != 0) {
                return (i == 22 && gVar.getBindingAdapterPosition() == vVar.g().size() - 1) || i == 19;
            }
            view.setSelected(true);
            return false;
        }
        view.setSelected(true);
        int bindingAdapterPosition = gVar.getBindingAdapterPosition();
        vVar.g = bindingAdapterPosition;
        if (!BuildConfig.DEBUG) {
            return false;
        }
        Log.d("MemberCenter", "isRemember:" + vVar.f + ";focusIndex:" + bindingAdapterPosition + ";" + gVar.getBindingAdapterPosition());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(v vVar, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(vVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ee.p<? super Integer, ? super Boolean, td.t> pVar = vVar.e;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(gVar.getBindingAdapterPosition()), Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        ((TextView) gVar.a(R.id.mTvTab)).setText(str);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: i8.s
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                v.t(this.a, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: i8.t
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return v.u(this.a, gVar, view, i, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: i8.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.v(this.a, gVar, view);
            }
        });
    }

    public final void w(ee.p<? super Integer, ? super Boolean, td.t> pVar) {
        this.e = pVar;
    }

    public final void x(boolean z) {
        this.f = z;
    }

    public int getItemCount() {
        return g().size();
    }
}
