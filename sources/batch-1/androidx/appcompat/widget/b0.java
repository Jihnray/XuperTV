package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b0 extends Spinner implements androidx.core.view.n0 {
    private static final int[] i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.g f798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s1 f800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f801d;
    private final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f804h;

    class a extends s1 {
        final /* synthetic */ e j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, e eVar) {
            super(view);
            this.j = eVar;
        }

        @Override // androidx.appcompat.widget.s1
        public h.e b() {
            return this.j;
        }

        @Override // androidx.appcompat.widget.s1
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (b0.this.getInternalPopup().isShowing()) {
                return true;
            }
            b0.this.b();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b0.this.getInternalPopup().isShowing()) {
                b0.this.b();
            }
            ViewTreeObserver viewTreeObserver = b0.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    class c implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.app.b f806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f808c;

        @Override // androidx.appcompat.widget.b0.g
        public int a() {
            return 0;
        }

        @Override // androidx.appcompat.widget.b0.g
        public Drawable f() {
            return null;
        }

        @Override // androidx.appcompat.widget.b0.g
        public int m() {
            return 0;
        }

        c() {
        }

        @Override // androidx.appcompat.widget.b0.g
        public void c(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.b0.g
        public CharSequence d() {
            return this.f808c;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f806a;
            if (bVar != null) {
                bVar.dismiss();
                this.f806a = null;
            }
        }

        @Override // androidx.appcompat.widget.b0.g
        public void g(CharSequence charSequence) {
            this.f808c = charSequence;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void i(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.b0.g
        public boolean isShowing() {
            androidx.appcompat.app.b bVar = this.f806a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void j(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.b0.g
        public void k(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.b0.g
        public void l(int i, int i2) {
            if (this.f807b == null) {
                return;
            }
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(b0.this.getPopupContext());
            CharSequence charSequence = this.f808c;
            if (charSequence != null) {
                aVar.h(charSequence);
            }
            androidx.appcompat.app.b bVarA = aVar.g(this.f807b, b0.this.getSelectedItemPosition(), this).a();
            this.f806a = bVarA;
            ListView listViewE = bVarA.e();
            listViewE.setTextDirection(i);
            listViewE.setTextAlignment(i2);
            this.f806a.show();
        }

        @Override // androidx.appcompat.widget.b0.g
        public void n(ListAdapter listAdapter) {
            this.f807b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            b0.this.setSelection(i);
            if (b0.this.getOnItemClickListener() != null) {
                b0.this.performItemClick(null, i, this.f807b.getItemId(i));
            }
            dismiss();
        }
    }

    private static class d implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f811b;

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f811b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f810a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f811b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f810a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        public d(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f810a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f811b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && c0.a(spinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapterA = d0.a(spinnerAdapter);
                    if (themedSpinnerAdapterA.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapterA.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof o2) {
                    o2 o2Var = (o2) spinnerAdapter;
                    if (o2Var.getDropDownViewTheme() == null) {
                        o2Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            if (getCount() == 0) {
                return true;
            }
            return false;
        }
    }

    class e extends x1 implements g {
        private CharSequence J;
        ListAdapter K;
        private final Rect L;
        private int V;

        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b0 f812a;

            a(b0 b0Var) {
                this.f812a = b0Var;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                b0.this.setSelection(i);
                if (b0.this.getOnItemClickListener() != null) {
                    e eVar = e.this;
                    b0.this.performItemClick(view, i, eVar.K.getItemId(i));
                }
                e.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                e eVar = e.this;
                if (!eVar.O(b0.this)) {
                    e.this.dismiss();
                } else {
                    e.this.M();
                    e.super.show();
                }
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f815a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f815a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = b0.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f815a);
                }
            }
        }

        public e(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.L = new Rect();
            x(b0.this);
            D(true);
            I(0);
            F(new a(b0.this));
        }

        public int N() {
            return this.V;
        }

        @Override // androidx.appcompat.widget.b0.g
        public CharSequence d() {
            return this.J;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void g(CharSequence charSequence) {
            this.J = charSequence;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void k(int i) {
            this.V = i;
        }

        void M() {
            int i;
            int iN;
            Drawable drawableF = f();
            if (drawableF != null) {
                drawableF.getPadding(b0.this.f804h);
                if (z2.b(b0.this)) {
                    i = b0.this.f804h.right;
                } else {
                    i = -b0.this.f804h.left;
                }
            } else {
                Rect rect = b0.this.f804h;
                rect.right = 0;
                rect.left = 0;
                i = 0;
            }
            int paddingLeft = b0.this.getPaddingLeft();
            int paddingRight = b0.this.getPaddingRight();
            int width = b0.this.getWidth();
            b0 b0Var = b0.this;
            int i2 = b0Var.f803g;
            if (i2 == -2) {
                int iA = b0Var.a((SpinnerAdapter) this.K, f());
                int i3 = b0.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = b0.this.f804h;
                int i4 = (i3 - rect2.left) - rect2.right;
                if (iA > i4) {
                    iA = i4;
                }
                z(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i2 == -1) {
                z((width - paddingLeft) - paddingRight);
            } else {
                z(i2);
            }
            if (z2.b(b0.this)) {
                iN = i + (((width - paddingRight) - t()) - N());
            } else {
                iN = i + paddingLeft + N();
            }
            c(iN);
        }

        boolean O(View view) {
            if (androidx.core.view.q0.I(view) && view.getGlobalVisibleRect(this.L)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.widget.b0.g
        public void l(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean zIsShowing = isShowing();
            M();
            C(2);
            super.show();
            ListView listViewH = h();
            listViewH.setChoiceMode(1);
            listViewH.setTextDirection(i);
            listViewH.setTextAlignment(i2);
            J(b0.this.getSelectedItemPosition());
            if (!zIsShowing && (viewTreeObserver = b0.this.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                E(new c(bVar));
            }
        }

        @Override // androidx.appcompat.widget.x1, androidx.appcompat.widget.b0.g
        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.K = listAdapter;
        }
    }

    static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f817a;

        class a implements Parcelable.Creator<f> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public f[] newArray(int i) {
                return new f[i];
            }
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        f(Parcel parcel) {
            super(parcel);
            this.f817a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f817a ? (byte) 1 : (byte) 0);
        }
    }

    interface g {
        int a();

        void c(int i);

        CharSequence d();

        void dismiss();

        Drawable f();

        void g(CharSequence charSequence);

        void i(Drawable drawable);

        boolean isShowing();

        void j(int i);

        void k(int i);

        void l(int i, int i2);

        int m();

        void n(ListAdapter listAdapter);
    }

    public b0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f804h);
        Rect rect = this.f804h;
        return iMax2 + rect.left + rect.right;
    }

    public b0(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, -1);
    }

    void b() {
        this.f802f.l(getTextDirection(), getTextAlignment());
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f802f;
        return gVar != null ? gVar.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f802f;
        return gVar != null ? gVar.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f802f != null ? this.f803g : super.getDropDownWidth();
    }

    final g getInternalPopup() {
        return this.f802f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f802f;
        return gVar != null ? gVar.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f799b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f802f;
        return gVar != null ? gVar.d() : super.getPrompt();
    }

    @Override // androidx.core.view.n0
    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            return gVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        if (!fVar.f817a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        g gVar = this.f802f;
        fVar.f817a = gVar != null && gVar.isShowing();
        return fVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        s1 s1Var = this.f800c;
        if (s1Var == null || !s1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        g gVar = this.f802f;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.isShowing()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.e) {
            this.f801d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f802f != null) {
            Context context = this.f799b;
            if (context == null) {
                context = getContext();
            }
            this.f802f.n(new d(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        g gVar = this.f802f;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i2);
        } else {
            gVar.k(i2);
            this.f802f.c(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        g gVar = this.f802f;
        if (gVar != null) {
            gVar.j(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.f802f != null) {
            this.f803g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f802f;
        if (gVar != null) {
            gVar.i(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f802f;
        if (gVar != null) {
            gVar.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            gVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            gVar.j(mode);
        }
    }

    public b0(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, attributeSet, i2, i3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            gVar.b();
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f802f;
        if (gVar != null && gVar.isShowing()) {
            this.f802f.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f802f != null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            gVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        androidx.appcompat.widget.g gVar = this.f798a;
        if (gVar != null) {
            gVar.g(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(e.b.d(getPopupContext(), i2));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0070 */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:41:0x00db */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.b0] */
    public b0(Context context, AttributeSet attributeSet, int i2, int i3, Resources.Theme theme) throws Throwable {
        Throwable th;
        Exception e2;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrP;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i2);
        this.f804h = new Rect();
        n2.a(this, getContext());
        s2 s2VarU = s2.u(context, attributeSet, R$styleable.J, i2, 0);
        this.f798a = new androidx.appcompat.widget.g(this);
        if (theme != null) {
            this.f799b = new g.d(context, theme);
        } else {
            int iM = s2VarU.m(R$styleable.Spinner_popupTheme, 0);
            if (iM != 0) {
                this.f799b = new g.d(context, iM);
            } else {
                this.f799b = context;
            }
        }
        ?? r11 = -1;
        ?? r2 = 0;
        try {
            if (i3 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i, i2, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e2);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i3 != 0) {
                            c cVar = new c();
                            this.f802f = cVar;
                            cVar.g(s2VarU.n(R$styleable.Spinner_android_prompt));
                        } else if (i3 == 1) {
                            e eVar = new e(this.f799b, attributeSet, i2);
                            s2 s2VarU2 = s2.u(this.f799b, attributeSet, R$styleable.J, i2, 0);
                            this.f803g = s2VarU2.l(R$styleable.Spinner_android_dropDownWidth, -2);
                            eVar.i(s2VarU2.f(R$styleable.Spinner_android_popupBackground));
                            eVar.g(s2VarU.n(R$styleable.Spinner_android_prompt));
                            s2VarU2.v();
                            this.f802f = eVar;
                            this.f800c = new a(this, eVar);
                        }
                        charSequenceArrP = s2VarU.p(R$styleable.Spinner_android_entries);
                        if (charSequenceArrP != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrP);
                            arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        s2VarU.v();
                        this.e = true;
                        spinnerAdapter = this.f801d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f801d = null;
                        }
                        this.f798a.e(attributeSet, i2);
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r2 != 0) {
                        r2.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i3 != 0) {
                c cVar2 = new c();
                this.f802f = cVar2;
                cVar2.g(s2VarU.n(R$styleable.Spinner_android_prompt));
            } else if (i3 == 1) {
                e eVar2 = new e(this.f799b, attributeSet, i2);
                s2 s2VarU3 = s2.u(this.f799b, attributeSet, R$styleable.J, i2, 0);
                this.f803g = s2VarU3.l(R$styleable.Spinner_android_dropDownWidth, -2);
                eVar2.i(s2VarU3.f(R$styleable.Spinner_android_popupBackground));
                eVar2.g(s2VarU.n(R$styleable.Spinner_android_prompt));
                s2VarU3.v();
                this.f802f = eVar2;
                this.f800c = new a(this, eVar2);
            }
            charSequenceArrP = s2VarU.p(R$styleable.Spinner_android_entries);
            if (charSequenceArrP != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrP);
                arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            s2VarU.v();
            this.e = true;
            spinnerAdapter = this.f801d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f801d = null;
            }
            this.f798a.e(attributeSet, i2);
        } catch (Throwable th3) {
            th = th3;
            r2 = r11;
        }
    }
}
