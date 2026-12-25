package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.c2;
import androidx.appcompat.widget.y1;
import androidx.core.view.q0;
import androidx.core.view.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends h implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = R$layout.abc_cascading_menu_item_layout;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f590d;
    private final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f592g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f595o;
    View p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f596r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f597t;
    private int u;
    private boolean w;
    private j.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f598y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f599z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<e> f593h = new ArrayList();
    final List<d> i = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener j = new a();
    private final View.OnAttachStateChangeListener k = new ViewOnAttachStateChangeListenerC0010b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y1 f594l = new c();
    private int m = 0;
    private int n = 0;
    private boolean v = false;
    private int q = B();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.isShowing() || b.this.i.size() <= 0 || b.this.i.get(0).f607a.v()) {
                return;
            }
            View view = b.this.p;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.i.iterator();
            while (it.hasNext()) {
                it.next().f607a.show();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0010b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        ViewOnAttachStateChangeListenerC0010b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f598y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f598y = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f598y.removeGlobalOnLayoutListener(bVar.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements y1 {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f603a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f604b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f605c;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f603a = dVar;
                this.f604b = menuItem;
                this.f605c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f603a;
                if (dVar != null) {
                    b.this.A = true;
                    dVar.f608b.e(false);
                    b.this.A = false;
                }
                if (this.f604b.isEnabled() && this.f604b.hasSubMenu()) {
                    this.f605c.L(this.f604b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.y1
        public void b(e eVar, MenuItem menuItem) {
            b.this.f592g.removeCallbacksAndMessages(null);
            int size = b.this.i.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (eVar == b.this.i.get(i).f608b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            b.this.f592g.postAtTime(new a(i2 < b.this.i.size() ? b.this.i.get(i2) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.y1
        public void e(e eVar, MenuItem menuItem) {
            b.this.f592g.removeCallbacksAndMessages(eVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c2 f607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f609c;

        public ListView a() {
            return this.f607a.h();
        }

        public d(c2 c2Var, e eVar, int i) {
            this.f607a = c2Var;
            this.f608b = eVar;
            this.f609c = i;
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i) {
        this.f596r = true;
        this.f597t = i;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i) {
        this.s = true;
        this.u = i;
    }

    private View A(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemZ = z(dVar.f608b, eVar);
        if (menuItemZ == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemZ == dVar2.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int B() {
        return q0.v(this.f595o) == 1 ? 0 : 1;
    }

    private int C(int i) {
        List<d> list = this.i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.p.getWindowVisibleDisplayFrame(rect);
        if (this.q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    private void D(e eVar) {
        d dVar;
        View viewA;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f588b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f591f, B);
        if (!isShowing() && this.v) {
            dVar2.d(true);
        } else if (isShowing()) {
            dVar2.d(h.v(eVar));
        }
        int iM = h.m(dVar2, null, this.f588b, this.f589c);
        c2 c2VarX = x();
        c2VarX.n(dVar2);
        c2VarX.z(iM);
        c2VarX.A(this.n);
        if (this.i.size() > 0) {
            List<d> list = this.i;
            dVar = list.get(list.size() - 1);
            viewA = A(dVar, eVar);
        } else {
            dVar = null;
            viewA = null;
        }
        if (viewA != null) {
            c2VarX.O(false);
            c2VarX.L(null);
            int iC = C(iM);
            boolean z2 = iC == 1;
            this.q = iC;
            if (Build.VERSION.SDK_INT >= 26) {
                c2VarX.x(viewA);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f595o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                if ((this.n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f595o.getWidth();
                    iArr2[0] = iArr2[0] + viewA.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.n & 5) == 5) {
                if (z2) {
                    i3 = i + iM;
                } else {
                    iM = viewA.getWidth();
                    i3 = i - iM;
                }
            } else if (z2) {
                iM = viewA.getWidth();
                i3 = i + iM;
            } else {
                i3 = i - iM;
            }
            c2VarX.c(i3);
            c2VarX.G(true);
            c2VarX.j(i2);
        } else {
            if (this.f596r) {
                c2VarX.c(this.f597t);
            }
            if (this.s) {
                c2VarX.j(this.u);
            }
            c2VarX.B(l());
        }
        this.i.add(new d(c2VarX, eVar, this.q));
        c2VarX.show();
        ListView listViewH = c2VarX.h();
        listViewH.setOnKeyListener(this);
        if (dVar == null && this.w && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewH, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewH.addHeaderView(frameLayout, null, false);
            c2VarX.show();
        }
    }

    private c2 x() {
        c2 c2Var = new c2(this.f588b, null, this.f590d, this.e);
        c2Var.N(this.f594l);
        c2Var.F(this);
        c2Var.E(this);
        c2Var.x(this.f595o);
        c2Var.A(this.n);
        c2Var.D(true);
        c2Var.C(2);
        return c2Var;
    }

    private int y(e eVar) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (eVar == this.i.get(i).f608b) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z2) {
        Iterator<d> it = this.i.iterator();
        while (it.hasNext()) {
            h.w(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // h.e
    public void dismiss() {
        int size = this.i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.i.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.f607a.isShowing()) {
                    dVar.f607a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.x = aVar;
    }

    @Override // h.e
    public ListView h() {
        if (this.i.isEmpty()) {
            return null;
        }
        List<d> list = this.i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        for (d dVar : this.i) {
            if (mVar == dVar.f608b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        j(mVar);
        j.a aVar = this.x;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // h.e
    public boolean isShowing() {
        return this.i.size() > 0 && this.i.get(0).f607a.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) {
        eVar.c(this, this.f588b);
        if (isShowing()) {
            D(eVar);
        } else {
            this.f593h.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(View view) {
        if (this.f595o != view) {
            this.f595o = view;
            this.n = r.a(this.m, q0.v(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = this.i.get(i);
            if (!dVar.f607a.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dVar != null) {
            dVar.f608b.e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(boolean z2) {
        this.v = z2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = r.a(i, q0.v(this.f595o));
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f599z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z2) {
        this.w = z2;
    }

    public b(Context context, View view, int i, int i2, boolean z2) {
        this.f588b = context;
        this.f595o = view;
        this.f590d = i;
        this.e = i2;
        this.f591f = z2;
        Resources resources = context.getResources();
        this.f589c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f592g = new Handler();
    }

    private MenuItem z(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = eVar.getItem(i);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        int iY = y(eVar);
        if (iY < 0) {
            return;
        }
        int i = iY + 1;
        if (i < this.i.size()) {
            this.i.get(i).f608b.e(false);
        }
        d dVarRemove = this.i.remove(iY);
        dVarRemove.f608b.O(this);
        if (this.A) {
            dVarRemove.f607a.M(null);
            dVarRemove.f607a.y(0);
        }
        dVarRemove.f607a.dismiss();
        int size = this.i.size();
        if (size > 0) {
            this.q = this.i.get(size - 1).f609c;
        } else {
            this.q = B();
        }
        if (size == 0) {
            dismiss();
            j.a aVar = this.x;
            if (aVar != null) {
                aVar.a(eVar, true);
            }
            ViewTreeObserver viewTreeObserver = this.f598y;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.f598y.removeGlobalOnLayoutListener(this.j);
                }
                this.f598y = null;
            }
            this.p.removeOnAttachStateChangeListener(this.k);
            this.f599z.onDismiss();
            return;
        }
        if (z2) {
            this.i.get(0).f608b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // h.e
    public void show() {
        boolean z2;
        if (isShowing()) {
            return;
        }
        Iterator<e> it = this.f593h.iterator();
        while (it.hasNext()) {
            D(it.next());
        }
        this.f593h.clear();
        View view = this.f595o;
        this.p = view;
        if (view != null) {
            if (this.f598y == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f598y = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }
}
