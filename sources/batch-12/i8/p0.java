package i8;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R$id;
import com.mine.R$layout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p0 extends c9.c<w> {
    private a e;
    private boolean f;
    private int g;

    public interface a {
        void a(int i);

        void b(int i, boolean z);
    }

    public p0() {
        super(R$layout.item_person_menu, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(p0 p0Var, int i, TextView textView, ImageView imageView, w wVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(p0Var, "this$0");
        kotlin.jvm.internal.k.f(textView, "$mTvMenu");
        kotlin.jvm.internal.k.f(imageView, "$mIvMenu");
        kotlin.jvm.internal.k.f(wVar, "$tabBean");
        a aVar = p0Var.e;
        if (aVar != null) {
            aVar.b(i, z);
        }
        textView.setFocusable(z);
        textView.setSelected(z);
        if (z) {
            p0Var.f = false;
            p0Var.g = i;
            view.setSelected(false);
            Integer numA = wVar.a();
            imageView.setImageResource(numA != null ? numA.intValue() : 0);
            return;
        }
        view.setSelected(p0Var.f && p0Var.g == i);
        if (view.isSelected()) {
            Integer numC = wVar.c();
            imageView.setImageResource(numC != null ? numC.intValue() : 0);
        } else {
            Integer numB = wVar.b();
            imageView.setImageResource(numB != null ? numB.intValue() : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(p0 p0Var, int i, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(p0Var, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i2 != 22) {
            return i2 == 20 && i == p0Var.getItemCount() - 1;
        }
        a aVar = p0Var.e;
        if (aVar != null) {
            aVar.a(i);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(p0 p0Var, int i, View view) {
        kotlin.jvm.internal.k.f(p0Var, "this$0");
        a aVar = p0Var.e;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c9.c
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(c9.g gVar, w wVar) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(wVar, "bean");
        int adapterPosition = gVar.getAdapterPosition();
        ImageView imageView = (ImageView) gVar.a(R$id.mIvMenu);
        TextView textView = (TextView) gVar.a(R$id.mTvMenu);
        textView.setText(wVar.e());
        Integer numB = wVar.b();
        boolean z = false;
        imageView.setImageResource(numB != null ? numB.intValue() : 0);
        View view = ((RecyclerView.f0) gVar).itemView;
        if (this.f && this.g == adapterPosition) {
            z = true;
        }
        view.setSelected(z);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new m0(this, adapterPosition, textView, imageView, wVar));
        if (adapterPosition == getItemCount() - 1) {
            ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new n0(this, adapterPosition));
        } else {
            ((RecyclerView.f0) gVar).itemView.setOnKeyListener(null);
        }
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new o0(this, adapterPosition));
    }

    public final void w(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.e = aVar;
    }

    public final void x(boolean z) {
        this.f = z;
    }

    @Override // c9.c
    public int getItemCount() {
        return g().size();
    }
}
