package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class m implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o f1603a;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f1604a;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        a(v vVar) {
            this.f1604a = vVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f1604a.k();
            this.f1604a.m();
            i0.n((ViewGroup) fragmentK.H.getParent(), m.this.f1603a).j();
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        v vVarV;
        if (i.class.getName().equals(str)) {
            return new i(context, attributeSet, this.f1603a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f1422d);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !k.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentG0 = resourceId != -1 ? this.f1603a.g0(resourceId) : null;
        if (fragmentG0 == null && string != null) {
            fragmentG0 = this.f1603a.h0(string);
        }
        if (fragmentG0 == null && id != -1) {
            fragmentG0 = this.f1603a.g0(id);
        }
        if (fragmentG0 == null) {
            fragmentG0 = this.f1603a.q0().a(context.getClassLoader(), attributeValue);
            fragmentG0.n = true;
            fragmentG0.w = resourceId != 0 ? resourceId : id;
            fragmentG0.x = id;
            fragmentG0.f1438y = string;
            fragmentG0.f1435o = true;
            o oVar = this.f1603a;
            fragmentG0.s = oVar;
            fragmentG0.f1437t = oVar.t0();
            fragmentG0.V7(this.f1603a.t0().f(), attributeSet, fragmentG0.f1426b);
            vVarV = this.f1603a.g(fragmentG0);
            if (o.F0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentG0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentG0.f1435o) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentG0.f1435o = true;
            o oVar2 = this.f1603a;
            fragmentG0.s = oVar2;
            fragmentG0.f1437t = oVar2.t0();
            fragmentG0.V7(this.f1603a.t0().f(), attributeSet, fragmentG0.f1426b);
            vVarV = this.f1603a.v(fragmentG0);
            if (o.F0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentG0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        fragmentG0.G = (ViewGroup) view;
        vVarV.m();
        vVarV.j();
        View view2 = fragmentG0.H;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentG0.H.getTag() == null) {
            fragmentG0.H.setTag(string);
        }
        fragmentG0.H.addOnAttachStateChangeListener(new a(vVarV));
        return fragmentG0.H;
    }

    m(o oVar) {
        this.f1603a = oVar;
    }
}
