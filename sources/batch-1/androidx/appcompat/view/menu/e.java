package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e implements r.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f627d;
    private a e;
    private ContextMenu.ContextMenuInfo m;
    CharSequence n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f632o;
    View p;
    private g x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f636z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f631l = 0;
    private boolean q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f633r = false;
    private boolean s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f634t = false;
    private boolean u = false;
    private ArrayList<g> v = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<j>> w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f635y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<g> f628f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<g> f629g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f630h = true;
    private ArrayList<g> i = new ArrayList<>();
    private ArrayList<g> j = new ArrayList<>();
    private boolean k = true;

    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    public interface b {
        boolean a(g gVar);
    }

    public e D() {
        return this;
    }

    void I(g gVar) {
        this.k = true;
        K(true);
    }

    void J(g gVar) {
        this.f630h = true;
        K(true);
    }

    public boolean L(MenuItem menuItem, int i) {
        return M(menuItem, null, i);
    }

    protected e U(int i) {
        W(0, null, i, null, null);
        return this;
    }

    protected e V(Drawable drawable) {
        W(0, null, 0, drawable, null);
        return this;
    }

    protected e X(int i) {
        W(i, null, 0, null, null);
        return this;
    }

    protected e Y(CharSequence charSequence) {
        W(0, charSequence, 0, null, null);
        return this;
    }

    protected e Z(View view) {
        W(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void c0() {
        this.q = false;
        if (this.f633r) {
            this.f633r = false;
            K(this.s);
        }
    }

    public void clearHeader() {
        this.f632o = null;
        this.n = null;
        this.p = null;
        K(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public int l(int i) {
        return m(i, 0);
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    private static int B(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = A;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void N(int i, boolean z2) {
        if (i < 0 || i >= this.f628f.size()) {
            return;
        }
        this.f628f.remove(i);
        if (z2) {
            K(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c */
    private void b0(boolean z2) {
        boolean z3;
        if (z2) {
            z3 = this.f625b.getConfiguration().keyboard != 1 && w0.e(ViewConfiguration.get(this.f624a), this.f624a);
        }
        this.f627d = z3;
    }

    private g g(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new g(this, i, i2, i3, i4, charSequence, i5);
    }

    private void i(boolean z2) {
        if (this.w.isEmpty()) {
            return;
        }
        d0();
        for (WeakReference<j> weakReference : this.w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.w.remove(weakReference);
            } else {
                jVar.b(z2);
            }
        }
        c0();
    }

    private boolean j(m mVar, j jVar) {
        if (this.w.isEmpty()) {
            return false;
        }
        boolean zI = jVar != null ? jVar.i(mVar) : false;
        for (WeakReference<j> weakReference : this.w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null) {
                this.w.remove(weakReference);
            } else if (!zI) {
                zI = jVar2.i(mVar);
            }
        }
        return zI;
    }

    boolean A() {
        return this.f634t;
    }

    Resources C() {
        return this.f625b;
    }

    public ArrayList<g> E() {
        if (!this.f630h) {
            return this.f629g;
        }
        this.f629g.clear();
        int size = this.f628f.size();
        for (int i = 0; i < size; i++) {
            g gVar = this.f628f.get(i);
            if (gVar.isVisible()) {
                this.f629g.add(gVar);
            }
        }
        this.f630h = false;
        this.k = true;
        return this.f629g;
    }

    public boolean F() {
        return this.f635y;
    }

    boolean G() {
        return this.f626c;
    }

    public boolean H() {
        return this.f627d;
    }

    public void K(boolean z2) {
        if (this.q) {
            this.f633r = true;
            if (z2) {
                this.s = true;
                return;
            }
            return;
        }
        if (z2) {
            this.f630h = true;
            this.k = true;
        }
        i(z2);
    }

    public boolean M(MenuItem menuItem, j jVar, int i) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean zK = gVar.k();
        androidx.core.view.b bVarB = gVar.b();
        boolean z2 = bVarB != null && bVarB.a();
        if (gVar.j()) {
            zK |= gVar.expandActionView();
            if (zK) {
                e(true);
            }
        } else if (gVar.hasSubMenu() || z2) {
            if ((i & 4) == 0) {
                e(false);
            }
            if (!gVar.hasSubMenu()) {
                gVar.x(new m(u(), this, gVar));
            }
            m mVar = (m) gVar.getSubMenu();
            if (z2) {
                bVarB.f(mVar);
            }
            zK |= j(mVar, jVar);
            if (!zK) {
                e(true);
            }
        } else if ((i & 1) == 0) {
            e(true);
        }
        return zK;
    }

    public void O(j jVar) {
        for (WeakReference<j> weakReference : this.w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.w.remove(weakReference);
            }
        }
    }

    public void P(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).P(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void R(a aVar) {
        this.e = aVar;
    }

    public e S(int i) {
        this.f631l = i;
        return this;
    }

    public void a0(boolean z2) {
        this.f636z = z2;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.f625b.getString(i));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f624a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f625b.getString(i));
    }

    public void b(j jVar) {
        c(jVar, this.f624a);
    }

    public void c(j jVar, Context context) {
        this.w.add(new WeakReference<>(jVar));
        jVar.g(context, this);
        this.k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.x;
        if (gVar != null) {
            f(gVar);
        }
        this.f628f.clear();
        K(true);
    }

    public void d() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        if (this.q) {
            return;
        }
        this.q = true;
        this.f633r = false;
        this.s = false;
    }

    public final void e(boolean z2) {
        if (this.u) {
            return;
        }
        this.u = true;
        for (WeakReference<j> weakReference : this.w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.w.remove(weakReference);
            } else {
                jVar.a(this, z2);
            }
        }
        this.u = false;
    }

    public boolean f(g gVar) {
        boolean zD = false;
        if (!this.w.isEmpty() && this.x == gVar) {
            d0();
            for (WeakReference<j> weakReference : this.w) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zD = jVar.d(this, gVar);
                    if (zD) {
                        break;
                    }
                } else {
                    this.w.remove(weakReference);
                }
            }
            c0();
            if (zD) {
                this.x = null;
            }
        }
        return zD;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f628f.get(i);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f636z) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f628f.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean k(g gVar) {
        boolean zE = false;
        if (this.w.isEmpty()) {
            return false;
        }
        d0();
        for (WeakReference<j> weakReference : this.w) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zE = jVar.e(this, gVar);
                if (zE) {
                    break;
                }
            } else {
                this.w.remove(weakReference);
            }
        }
        c0();
        if (zE) {
            this.x = gVar;
        }
        return zE;
    }

    g p(int i, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.v;
        arrayList.clear();
        q(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zG = G();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = arrayList.get(i2);
            char alphabeticShortcut = zG ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zG && alphabeticShortcut == '\b' && i == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z2, boolean z3) {
        int size = this.f628f.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f628f.get(i2);
            if (gVar.getGroupId() == i) {
                gVar.t(z3);
                gVar.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f635y = z2;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z2) {
        int size = this.f628f.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f628f.get(i2);
            if (gVar.getGroupId() == i) {
                gVar.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z2) {
        int size = this.f628f.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f628f.get(i2);
            if (gVar.getGroupId() == i && gVar.y(z2)) {
                z3 = true;
            }
        }
        if (z3) {
            K(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f626c = z2;
        K(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f628f.size();
    }

    public Context u() {
        return this.f624a;
    }

    public g v() {
        return this.x;
    }

    public Drawable w() {
        return this.f632o;
    }

    public CharSequence x() {
        return this.n;
    }

    public View y() {
        return this.p;
    }

    public e(Context context) {
        this.f624a = context;
        this.f625b = context.getResources();
        b0(true);
    }

    private void W(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.p = view;
            this.n = null;
            this.f632o = null;
        } else {
            if (i > 0) {
                this.n = resourcesC.getText(i);
            } else if (charSequence != null) {
                this.n = charSequence;
            }
            if (i2 > 0) {
                this.f632o = androidx.core.content.a.f(u(), i2);
            } else if (drawable != null) {
                this.f632o = drawable;
            }
            this.p = null;
        }
        K(false);
    }

    private static int n(ArrayList<g> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    public void Q(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    void T(MenuItem menuItem) {
        boolean z2;
        int groupId = menuItem.getGroupId();
        int size = this.f628f.size();
        d0();
        for (int i = 0; i < size; i++) {
            g gVar = this.f628f.get(i);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                if (gVar == menuItem) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gVar.s(z2);
            }
        }
        c0();
    }

    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int iB = B(i3);
        g gVarG = g(i, i2, i3, iB, charSequence, this.f631l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.m;
        if (contextMenuInfo != null) {
            gVarG.v(contextMenuInfo);
        }
        ArrayList<g> arrayList = this.f628f;
        arrayList.add(n(arrayList, iB), gVarG);
        K(true);
        return gVarG;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        g gVar = (g) a(i, i2, i3, charSequence);
        m mVar = new m(this.f624a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f628f.get(i2);
            if (gVar.getItemId() == i) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        if (p(i, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public int m(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f628f.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public int o(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f628f.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return L(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        boolean zL;
        g gVarP = p(i, keyEvent);
        if (gVarP != null) {
            zL = L(gVarP, i2);
        } else {
            zL = false;
        }
        if ((i2 & 2) != 0) {
            e(true);
        }
        return zL;
    }

    void q(List<g> list, int i, KeyEvent keyEvent) {
        char numericShortcut;
        int numericModifiers;
        boolean z2;
        boolean zG = G();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (!keyEvent.getKeyData(keyData) && i != 67) {
            return;
        }
        int size = this.f628f.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f628f.get(i2);
            if (gVar.hasSubMenu()) {
                ((e) gVar.getSubMenu()).q(list, i, keyEvent);
            }
            if (zG) {
                numericShortcut = gVar.getAlphabeticShortcut();
            } else {
                numericShortcut = gVar.getNumericShortcut();
            }
            if (zG) {
                numericModifiers = gVar.getAlphabeticModifiers();
            } else {
                numericModifiers = gVar.getNumericModifiers();
            }
            if ((modifiers & 69647) == (numericModifiers & 69647)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && numericShortcut != 0) {
                char[] cArr = keyData.meta;
                if ((numericShortcut == cArr[0] || numericShortcut == cArr[2] || (zG && numericShortcut == '\b' && i == 67)) && gVar.isEnabled()) {
                    list.add(gVar);
                }
            }
        }
    }

    public void r() {
        ArrayList<g> arrayListE = E();
        if (!this.k) {
            return;
        }
        boolean zC = false;
        for (WeakReference<j> weakReference : this.w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.w.remove(weakReference);
            } else {
                zC |= jVar.c();
            }
        }
        if (zC) {
            this.i.clear();
            this.j.clear();
            int size = arrayListE.size();
            for (int i = 0; i < size; i++) {
                g gVar = arrayListE.get(i);
                if (gVar.l()) {
                    this.i.add(gVar);
                } else {
                    this.j.add(gVar);
                }
            }
        } else {
            this.i.clear();
            this.j.clear();
            this.j.addAll(E());
        }
        this.k = false;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iL = l(i);
        if (iL >= 0) {
            int size = this.f628f.size() - iL;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.f628f.get(iL).getGroupId() != i) {
                    break;
                }
                N(iL, false);
                i2 = i3;
            }
            K(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        N(o(i), true);
    }

    public ArrayList<g> s() {
        r();
        return this.i;
    }

    public ArrayList<g> z() {
        r();
        return this.j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.f625b.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f625b.getString(i4));
    }
}
