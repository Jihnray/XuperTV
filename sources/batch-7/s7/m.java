package s7;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.R;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m implements View.OnFocusChangeListener, View.OnClickListener {
    private Context a;
    private ViewGroup b;
    private final String c;
    private ViewGroup d;
    private View e;
    private View f;
    private View g;
    private View h;
    private ee.l<? super Integer, t> i;
    private ee.l<? super Integer, t> j;
    private ee.l<? super Integer, Boolean> k;

    public m(Context context, ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(viewGroup, "mParent");
        this.a = context;
        this.b = viewGroup;
        this.c = "LiveMosaicoBorder";
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_mosaico_border, this.b, false);
        kotlin.jvm.internal.k.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        this.d = viewGroup2;
        View viewFindViewById = viewGroup2.findViewById(R.id.topLeftFocus);
        kotlin.jvm.internal.k.e(viewFindViewById, "mRootView.findViewById(R.id.topLeftFocus)");
        this.e = viewFindViewById;
        View viewFindViewById2 = this.d.findViewById(R.id.bottomLeftFocus);
        kotlin.jvm.internal.k.e(viewFindViewById2, "mRootView.findViewById(R.id.bottomLeftFocus)");
        this.f = viewFindViewById2;
        View viewFindViewById3 = this.d.findViewById(R.id.topRightFocus);
        kotlin.jvm.internal.k.e(viewFindViewById3, "mRootView.findViewById(R.id.topRightFocus)");
        this.g = viewFindViewById3;
        View viewFindViewById4 = this.d.findViewById(R.id.bottomRightFocus);
        kotlin.jvm.internal.k.e(viewFindViewById4, "mRootView.findViewById(R.id.bottomRightFocus)");
        this.h = viewFindViewById4;
        this.e.setOnFocusChangeListener(this);
        this.f.setOnFocusChangeListener(this);
        this.g.setOnFocusChangeListener(this);
        this.h.setOnFocusChangeListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(int i, m mVar) {
        kotlin.jvm.internal.k.f(mVar, "this$0");
        if (i == 0) {
            mVar.e.requestFocus();
            return;
        }
        if (i == 1) {
            mVar.g.requestFocus();
            return;
        }
        if (i == 2) {
            mVar.f.requestFocus();
        } else if (i != 3) {
            mVar.e.requestFocus();
        } else {
            mVar.h.requestFocus();
        }
    }

    public final void b(final int i) {
        ViewParent parent = this.d.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && !kotlin.jvm.internal.k.a(viewGroup, this.b)) {
            viewGroup.removeView(this.d);
        }
        if (!kotlin.jvm.internal.k.a(viewGroup, this.b)) {
            this.b.addView(this.d);
        }
        this.b.post(new Runnable() { // from class: s7.l
            @Override // java.lang.Runnable
            public final void run() {
                m.c(i, this);
            }
        });
    }

    public final boolean d() {
        ViewParent parent = this.d.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        return (viewGroup == null || !kotlin.jvm.internal.k.a(viewGroup, this.b) || this.d.getFocusedChild() == null) ? false : true;
    }

    public final boolean e(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (!d() || i == 4) {
            return false;
        }
        if (i != 66 && i != 82) {
            switch (i) {
                case 19:
                    if (this.f.hasFocus()) {
                        this.e.requestFocus();
                    } else {
                        if (!this.h.hasFocus()) {
                            return false;
                        }
                        this.g.requestFocus();
                    }
                    return true;
                case 20:
                    if (this.e.hasFocus()) {
                        this.f.requestFocus();
                    } else {
                        if (!this.g.hasFocus()) {
                            return false;
                        }
                        this.h.requestFocus();
                    }
                    return true;
                case 21:
                    if (this.h.hasFocus()) {
                        this.f.requestFocus();
                    } else {
                        if (!this.g.hasFocus()) {
                            if (!this.f.hasFocus() && !this.e.hasFocus()) {
                                return false;
                            }
                            ee.l<? super Integer, Boolean> lVar = this.k;
                            kotlin.jvm.internal.k.a(lVar != null ? (Boolean) lVar.invoke(17) : null, Boolean.TRUE);
                            return true;
                        }
                        this.e.requestFocus();
                    }
                    return true;
                case 22:
                    if (this.f.hasFocus()) {
                        this.h.requestFocus();
                    } else {
                        if (!this.e.hasFocus()) {
                            return false;
                        }
                        this.g.requestFocus();
                    }
                    return true;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final void f(ee.l<? super Integer, Boolean> lVar) {
        this.k = lVar;
    }

    public final void g(ee.l<? super Integer, t> lVar) {
        this.j = lVar;
    }

    public final void h(ee.l<? super Integer, t> lVar) {
        this.i = lVar;
    }

    public final void i() {
        ViewParent parent = this.d.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.d);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 0;
        if (!kotlin.jvm.internal.k.a(view, this.e)) {
            if (kotlin.jvm.internal.k.a(view, this.g)) {
                i = 1;
            } else if (kotlin.jvm.internal.k.a(view, this.f)) {
                i = 2;
            } else if (kotlin.jvm.internal.k.a(view, this.h)) {
                i = 3;
            }
        }
        ee.l<? super Integer, t> lVar = this.j;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i));
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            int i = 0;
            if (!kotlin.jvm.internal.k.a(view, this.e)) {
                if (kotlin.jvm.internal.k.a(view, this.g)) {
                    i = 1;
                } else if (kotlin.jvm.internal.k.a(view, this.f)) {
                    i = 2;
                } else if (kotlin.jvm.internal.k.a(view, this.h)) {
                    i = 3;
                }
            }
            ee.l<? super Integer, t> lVar = this.i;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(i));
            }
        }
    }
}
