package g;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.widget.n1;
import androidx.appcompat.widget.s2;
import androidx.core.view.b0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g extends MenuInflater {
    static final Class<?>[] e;
    static final Class<?>[] f;
    final Object[] a;
    final Object[] b;
    Context c;
    private Object d;

    private static class a implements MenuItem.OnMenuItemClickListener {
        private static final Class<?>[] c = {MenuItem.class};
        private Object a;
        private Method b;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.b.invoke(this.a, menuItem)).booleanValue();
                }
                this.b.invoke(this.a, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        public a(Object obj, String str) {
            this.a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.b = cls.getMethod(str, c);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;
        private Menu a;
        private int b;
        private int c;
        private int d;
        private int e;
        private boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f63g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f64h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f65i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f66j;
        private CharSequence k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f67l;
        private int m;
        private char n;
        private int o;
        private char p;
        private int q;
        private int r;
        private boolean s;
        private boolean t;
        private boolean u;
        private int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f68w;
        private String x;
        private String y;
        private String z;

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        public void a() {
            this.f64h = true;
            i(this.a.add(this.b, this.f65i, this.f66j, this.k));
        }

        public SubMenu b() {
            this.f64h = true;
            SubMenu subMenuAddSubMenu = this.a.addSubMenu(this.b, this.f65i, this.f66j, this.k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public void h() {
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = true;
            this.f63g = true;
        }

        public b(Menu menu) {
            this.a = menu;
            h();
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.f67l).setIcon(this.m);
            int i8 = this.v;
            if (i8 >= 0) {
                menuItem.setShowAsAction(i8);
            }
            if (this.z != null) {
                if (g.this.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.z));
            }
            if (this.r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof h.c) {
                    ((h.c) menuItem).h(true);
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.e, g.this.a));
                z = true;
            }
            int i9 = this.f68w;
            if (i9 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i9);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                b0.a(menuItem, bVar);
            }
            b0.c(menuItem, this.B);
            b0.g(menuItem, this.C);
            b0.b(menuItem, this.n, this.o);
            b0.f(menuItem, this.p, this.q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                b0.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                b0.d(menuItem, colorStateList);
            }
        }

        public boolean d() {
            return this.f64h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.c.obtainStyledAttributes(attributeSet, R.styleable.C);
            this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.d = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.e = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.f63g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            s2 s2VarT = s2.t(g.this.c, attributeSet, R.styleable.D);
            this.f65i = s2VarT.m(R.styleable.MenuItem_android_id, 0);
            this.f66j = (s2VarT.j(R.styleable.MenuItem_android_menuCategory, this.c) & (-65536)) | (s2VarT.j(R.styleable.MenuItem_android_orderInCategory, this.d) & 65535);
            this.k = s2VarT.o(R.styleable.MenuItem_android_title);
            this.f67l = s2VarT.o(R.styleable.MenuItem_android_titleCondensed);
            this.m = s2VarT.m(R.styleable.MenuItem_android_icon, 0);
            this.n = c(s2VarT.n(R.styleable.MenuItem_android_alphabeticShortcut));
            this.o = s2VarT.j(R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.p = c(s2VarT.n(R.styleable.MenuItem_android_numericShortcut));
            this.q = s2VarT.j(R.styleable.MenuItem_numericModifiers, 4096);
            int i8 = R.styleable.MenuItem_android_checkable;
            if (s2VarT.r(i8)) {
                this.r = s2VarT.a(i8, false) ? 1 : 0;
            } else {
                this.r = this.e;
            }
            this.s = s2VarT.a(R.styleable.MenuItem_android_checked, false);
            this.t = s2VarT.a(R.styleable.MenuItem_android_visible, this.f);
            this.u = s2VarT.a(R.styleable.MenuItem_android_enabled, this.f63g);
            this.v = s2VarT.j(R.styleable.MenuItem_showAsAction, -1);
            this.z = s2VarT.n(R.styleable.MenuItem_android_onClick);
            this.f68w = s2VarT.m(R.styleable.MenuItem_actionLayout, 0);
            this.x = s2VarT.n(R.styleable.MenuItem_actionViewClass);
            String strN = s2VarT.n(R.styleable.MenuItem_actionProviderClass);
            this.y = strN;
            boolean z = strN != null;
            if (z && this.f68w == 0 && this.x == null) {
                this.A = (androidx.core.view.b) e(strN, g.f, g.this.b);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = s2VarT.o(R.styleable.MenuItem_contentDescription);
            this.C = s2VarT.o(R.styleable.MenuItem_tooltipText);
            int i9 = R.styleable.MenuItem_iconTintMode;
            if (s2VarT.r(i9)) {
                this.E = n1.d(s2VarT.j(i9, -1), this.E);
            } else {
                this.E = null;
            }
            int i10 = R.styleable.MenuItem_iconTint;
            if (s2VarT.r(i10)) {
                this.D = s2VarT.c(i10);
            } else {
                this.D = null;
            }
            s2VarT.v();
            this.f64h = false;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.d == null) {
            this.d = a(this.c);
        }
        return this.d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i8, Menu menu) {
        if (!(menu instanceof r.a)) {
            super.inflate(i8, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                layout = this.c.getResources().getLayout(i8);
                c(layout, Xml.asAttributeSet(layout), menu);
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    public g(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }
}
