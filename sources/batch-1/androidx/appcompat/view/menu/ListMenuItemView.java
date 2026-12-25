package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.s2;
import androidx.core.view.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f575d;
    private CheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f578h;
    private LinearLayout i;
    private Drawable j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f579l;
    private boolean m;
    private Drawable n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f580o;
    private LayoutInflater p;
    private boolean q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }

    private void a(View view) {
        d(view, -1);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean b() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        s2 s2VarU = s2.u(getContext(), attributeSet, R$styleable.E, i, 0);
        this.j = s2VarU.f(R$styleable.MenuView_android_itemBackground);
        this.k = s2VarU.m(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.m = s2VarU.a(R$styleable.MenuView_preserveIconSpacing, false);
        this.f579l = context;
        this.n = s2VarU.f(R$styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, R$attr.dropDownListViewStyle, 0);
        this.f580o = typedArrayObtainStyledAttributes.hasValue(0);
        s2VarU.v();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void d(View view, int i) {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    private LayoutInflater getInflater() {
        if (this.p == null) {
            this.p = LayoutInflater.from(getContext());
        }
        return this.p;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f577g;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f578h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f578h.getLayoutParams();
        rect.top += this.f578h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i) {
        this.f572a = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f572a;
    }

    public void h(boolean z2, char c2) {
        int i = (z2 && this.f572a.A()) ? 0 : 8;
        if (i == 0) {
            this.f576f.setText(this.f572a.h());
        }
        if (this.f576f.getVisibility() != i) {
            this.f576f.setVisibility(i);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f573b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f573b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f574c == null && this.e == null) {
            return;
        }
        if (this.f572a.m()) {
            if (this.f574c == null) {
                g();
            }
            compoundButton = this.f574c;
            view = this.e;
        } else {
            if (this.e == null) {
                e();
            }
            compoundButton = this.e;
            view = this.f574c;
        }
        if (z2) {
            compoundButton.setChecked(this.f572a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f574c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if (this.f572a.m()) {
            if (this.f574c == null) {
                g();
            }
            compoundButton = this.f574c;
        } else {
            if (this.e == null) {
                e();
            }
            compoundButton = this.e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.q = z2;
        this.m = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f578h;
        if (imageView != null) {
            imageView.setVisibility((this.f580o || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z2 = this.f572a.z() || this.q;
        if (z2 || this.m) {
            ImageView imageView = this.f573b;
            if (imageView == null && drawable == null && !this.m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.m) {
                this.f573b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f573b;
            if (!z2) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f573b.getVisibility() != 0) {
                this.f573b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f575d.getVisibility() != 8) {
                this.f575d.setVisibility(8);
            }
        } else {
            this.f575d.setText(charSequence);
            if (this.f575d.getVisibility() != 0) {
                this.f575d.setVisibility(0);
            }
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f573b = imageView;
        d(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f574c = radioButton;
        a(radioButton);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        q0.a0(this, this.j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f575d = textView;
        int i = this.k;
        if (i != -1) {
            textView.setTextAppearance(this.f579l, i);
        }
        this.f576f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f577g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.f578h = (ImageView) findViewById(R$id.group_divider);
        this.i = (LinearLayout) findViewById(R$id.content);
    }
}
