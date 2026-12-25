package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.m0;
import androidx.core.view.q0;
import androidx.core.view.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"UnknownNullness"})
public abstract class f0 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f1551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f1552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f1553d;
        final /* synthetic */ ArrayList e;

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f1550a; i++) {
                q0.i0((View) this.f1551b.get(i), (String) this.f1552c.get(i));
                q0.i0((View) this.f1553d.get(i), (String) this.e.get(i));
            }
        }

        a(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f1550a = i;
            this.f1551b = arrayList;
            this.f1552c = arrayList2;
            this.f1553d = arrayList3;
            this.e = arrayList4;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f1555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f1556b;

        b(ArrayList arrayList, Map map) {
            this.f1555a = arrayList;
            this.f1556b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f1555a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f1555a.get(i);
                String strD = q0.D(view);
                if (strD != null) {
                    q0.i0(view, f0.i(this.f1556b, strD));
                }
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f1558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f1559b;

        c(ArrayList arrayList, Map map) {
            this.f1558a = arrayList;
            this.f1559b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f1558a.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f1558a.get(i);
                q0.i0(view, (String) this.f1559b.get(q0.D(view)));
            }
        }
    }

    private static boolean h(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    public abstract void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract Object B(Object obj);

    public abstract void a(Object obj, View view);

    public abstract void b(Object obj, ArrayList<View> arrayList);

    public abstract void c(ViewGroup viewGroup, Object obj);

    public abstract boolean e(Object obj);

    public abstract Object g(Object obj);

    public abstract Object m(Object obj, Object obj2, Object obj3);

    public abstract Object n(Object obj, Object obj2, Object obj3);

    public abstract void p(Object obj, View view);

    public abstract void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract void r(Object obj, View view, ArrayList<View> arrayList);

    public abstract void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public abstract void u(Object obj, Rect rect);

    public abstract void v(Object obj, View view);

    public abstract void z(Object obj, View view, ArrayList<View> arrayList);

    protected static boolean l(List list) {
        return list == null || list.isEmpty();
    }

    ArrayList<String> o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(q0.D(view));
            q0.i0(view, null);
        }
        return arrayList2;
    }

    void s(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        m0.a(viewGroup, new c(arrayList, map));
    }

    void x(View view, ArrayList<View> arrayList, Map<String, String> map) {
        m0.a(view, new b(arrayList, map));
    }

    protected static void d(List<View> list, View view) {
        int size = list.size();
        if (h(list, view, size)) {
            return;
        }
        if (q0.D(view) != null) {
            list.add(view);
        }
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!h(list, childAt, size) && q0.D(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    static String i(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    void f(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (y0.a(viewGroup)) {
                    arrayList.add(viewGroup);
                    return;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    f(arrayList, viewGroup.getChildAt(i));
                }
                return;
            }
            arrayList.add(view);
        }
    }

    void j(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String strD = q0.D(view);
            if (strD != null) {
                map.put(strD, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    j(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    protected void k(View view, Rect rect) {
        if (!q0.I(view)) {
            return;
        }
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getMatrix().mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            view2.getMatrix().mapRect(rectF);
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
        int[] iArr = new int[2];
        view.getRootView().getLocationOnScreen(iArr);
        rectF.offset(iArr[0], iArr[1]);
        rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    public void w(Fragment fragment, Object obj, t.b bVar, Runnable runnable) {
        runnable.run();
    }

    void y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String strD = q0.D(view2);
            arrayList4.add(strD);
            if (strD != null) {
                q0.i0(view2, null);
                String str = map.get(strD);
                for (int i2 = 0; i2 < size; i2++) {
                    if (str.equals(arrayList3.get(i2))) {
                        q0.i0(arrayList2.get(i2), strD);
                        break;
                    }
                }
            }
        }
        m0.a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }
}
