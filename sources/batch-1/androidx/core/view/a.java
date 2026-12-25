package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R$id;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f1231c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f1232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f1233b;

    /* JADX INFO: renamed from: androidx.core.view.a$a, reason: collision with other inner class name */
    static final class C0019a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f1234a;

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f1234a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            x.g0 g0VarB = this.f1234a.b(view);
            if (g0VarB != null) {
                return (AccessibilityNodeProvider) g0VarB.a();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1234a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1234a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f1234a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f1234a.j(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f1234a.l(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f1234a.m(view, accessibilityEvent);
        }

        C0019a(a aVar) {
            this.f1234a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            x.d0 d0VarT = x.d0.T(accessibilityNodeInfo);
            d0VarT.P(q0.K(view));
            d0VarT.N(q0.H(view));
            d0VarT.O(q0.n(view));
            d0VarT.R(q0.C(view));
            this.f1234a.g(view, d0VarT);
            d0VarT.d(accessibilityNodeInfo.getText(), view);
            List<x.d0.a> listC = a.c(view);
            for (int i = 0; i < listC.size(); i++) {
                d0VarT.b(listC.get(i));
            }
        }
    }

    public a() {
        this(f1231c);
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM = x.d0.m(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; clickableSpanArrM != null && i < clickableSpanArrM.length; i++) {
                if (clickableSpan.equals(clickableSpanArrM[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1232a = accessibilityDelegate;
        this.f1233b = new C0019a(this);
    }

    static List<x.d0.a> c(View view) {
        List<x.d0.a> list = (List) view.getTag(R$id.tag_accessibility_actions);
        return list == null ? Collections.emptyList() : list;
    }

    private boolean k(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R$id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1232a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public x.g0 b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1232a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new x.g0(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f1233b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f1232a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, x.d0 d0Var) {
        this.f1232a.onInitializeAccessibilityNodeInfo(view, d0Var.S());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f1232a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1232a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public void l(View view, int i) {
        this.f1232a.sendAccessibilityEvent(view, i);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f1232a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public boolean j(View view, int i, Bundle bundle) {
        List<x.d0.a> listC = c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i2 = 0; i2 < listC.size(); i2++) {
            x.d0.a aVar = listC.get(i2);
            if (aVar.b() == i) {
                zPerformAccessibilityAction = aVar.d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f1232a.performAccessibilityAction(view, i, bundle);
        }
        if (!zPerformAccessibilityAction && i == R$id.accessibility_action_clickable_span) {
            return k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
        }
        return zPerformAccessibilityAction;
    }
}
