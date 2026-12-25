package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Toolbar extends ViewGroup {
    private ColorStateList A;
    private boolean B;
    private boolean C;
    private final ArrayList<View> D;
    private final ArrayList<View> E;
    private final int[] F;
    private final ActionMenuView.e G;
    private t2 H;
    private androidx.appcompat.widget.e I;
    private d J;
    private androidx.appcompat.view.menu.j.a K;
    private androidx.appcompat.view.menu.e.a L;
    private boolean V;
    private final Runnable W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActionMenuView f758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f761d;
    private ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f764h;
    View i;
    private Context j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f765l;
    private int m;
    int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f766o;
    private int p;
    private int q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f767r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private i2 f768t;
    private int u;
    private int v;
    private int w;
    private CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f769y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f770z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            Toolbar.this.getClass();
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.N();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    private class d implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.e f774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.g f775b;

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z2) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean i(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(boolean z2) {
            if (this.f775b != null) {
                androidx.appcompat.view.menu.e eVar = this.f774a;
                boolean z3 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f774a.getItem(i) == this.f775b) {
                            z3 = true;
                            break;
                        }
                    }
                }
                if (z3) {
                    return;
                }
                d(this.f774a, this.f775b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.i;
            if (callback instanceof g.c) {
                ((g.c) callback).d();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f764h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.i = null;
            toolbar3.a();
            this.f775b = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f764h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f764h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f764h);
            }
            Toolbar.this.i = gVar.getActionView();
            this.f775b = gVar;
            ViewParent parent2 = Toolbar.this.i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.i);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f454a = (toolbar4.n & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
                eVarGenerateDefaultLayoutParams.f777b = 2;
                toolbar4.i.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.i);
            }
            Toolbar.this.G();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.i;
            if (callback instanceof g.c) {
                ((g.c) callback).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void g(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f774a;
            if (eVar2 != null && (gVar = this.f775b) != null) {
                eVar2.f(gVar);
            }
            this.f774a = eVar;
        }
    }

    public static class e extends androidx.appcompat.app.a.C0008a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f777b;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f777b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(int i, int i2) {
            super(i, i2);
            this.f777b = 0;
            this.f454a = 8388627;
        }

        public e(e eVar) {
            super((androidx.appcompat.app.a.C0008a) eVar);
            this.f777b = 0;
            this.f777b = eVar.f777b;
        }

        public e(androidx.appcompat.app.a.C0008a c0008a) {
            super(c0008a);
            this.f777b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f777b = 0;
            a(marginLayoutParams);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f777b = 0;
        }
    }

    public interface f {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    private int u(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            e eVar = (e) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0289 */
    /* JADX WARN: Code duplicated, block: B:102:0x028c */
    /* JADX WARN: Code duplicated, block: B:105:0x029f */
    /* JADX WARN: Code duplicated, block: B:108:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:112:0x02eb */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed */
    /* JADX WARN: Code duplicated, block: B:114:0x02f1 */
    /* JADX WARN: Code duplicated, block: B:117:0x02fa */
    /* JADX WARN: Code duplicated, block: B:19:0x005f */
    /* JADX WARN: Code duplicated, block: B:20:0x0061 */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 */
    /* JADX WARN: Code duplicated, block: B:26:0x007f */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:40:0x0100 */
    /* JADX WARN: Code duplicated, block: B:42:0x0105 */
    /* JADX WARN: Code duplicated, block: B:43:0x011d */
    /* JADX WARN: Code duplicated, block: B:49:0x012b */
    /* JADX WARN: Code duplicated, block: B:50:0x012d */
    /* JADX WARN: Code duplicated, block: B:51:0x0130 */
    /* JADX WARN: Code duplicated, block: B:53:0x0134 */
    /* JADX WARN: Code duplicated, block: B:54:0x0137 */
    /* JADX WARN: Code duplicated, block: B:57:0x0147 */
    /* JADX WARN: Code duplicated, block: B:59:0x014f */
    /* JADX WARN: Code duplicated, block: B:66:0x0168 */
    /* JADX WARN: Code duplicated, block: B:68:0x016c */
    /* JADX WARN: Code duplicated, block: B:70:0x017e */
    /* JADX WARN: Code duplicated, block: B:71:0x0181 */
    /* JADX WARN: Code duplicated, block: B:73:0x018c */
    /* JADX WARN: Code duplicated, block: B:75:0x0198 */
    /* JADX WARN: Code duplicated, block: B:76:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:78:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:80:0x01bc */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:84:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:87:0x021b */
    /* JADX WARN: Code duplicated, block: B:89:0x021e */
    /* JADX WARN: Code duplicated, block: B:91:0x0227 */
    /* JADX WARN: Code duplicated, block: B:92:0x0229 */
    /* JADX WARN: Code duplicated, block: B:93:0x022d */
    /* JADX WARN: Code duplicated, block: B:96:0x0241 */
    /* JADX WARN: Code duplicated, block: B:97:0x0264 */
    /* JADX WARN: Code duplicated, block: B:99:0x0267 */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int iB;
        int iC;
        int iMax;
        int iMin;
        boolean zM;
        boolean zM2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        e eVar;
        e eVar2;
        boolean z3;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int size;
        int i19;
        int i20;
        int size2;
        int i21;
        int i22;
        int i23;
        int size3;
        boolean z5 = androidx.core.view.q0.v(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iW = androidx.core.view.q0.w(this);
        int iMin2 = iW >= 0 ? Math.min(iW, i4 - i2) : 0;
        if (M(this.f761d)) {
            if (z5) {
                iC = C(this.f761d, i24, iArr, iMin2);
                iB = paddingLeft;
            } else {
                iB = B(this.f761d, paddingLeft, iArr, iMin2);
            }
            if (M(this.f764h)) {
                if (z5) {
                    iC = C(this.f764h, iC, iArr, iMin2);
                } else {
                    iB = B(this.f764h, iB, iArr, iMin2);
                }
            }
            if (M(this.f758a)) {
                if (z5) {
                    iB = B(this.f758a, iB, iArr, iMin2);
                } else {
                    iC = C(this.f758a, iC, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iB);
            iArr[1] = Math.max(0, currentContentInsetRight - (i24 - iC));
            iMax = Math.max(iB, currentContentInsetLeft);
            iMin = Math.min(iC, i24 - currentContentInsetRight);
            if (M(this.i)) {
                if (z5) {
                    iMin = C(this.i, iMin, iArr, iMin2);
                } else {
                    iMax = B(this.i, iMax, iArr, iMin2);
                }
            }
            if (M(this.e)) {
                if (z5) {
                    iMin = C(this.e, iMin, iArr, iMin2);
                } else {
                    iMax = B(this.e, iMax, iArr, iMin2);
                }
            }
            zM = M(this.f759b);
            zM2 = M(this.f760c);
            if (zM) {
                e eVar3 = (e) this.f759b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f759b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zM2) {
                e eVar4 = (e) this.f760c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) eVar4).topMargin + this.f760c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zM || zM2) {
                if (zM) {
                    textView = this.f759b;
                } else {
                    textView = this.f760c;
                }
                if (zM2) {
                    textView2 = this.f760c;
                } else {
                    textView2 = this.f759b;
                }
                eVar = (e) textView.getLayoutParams();
                eVar2 = (e) textView2.getLayoutParams();
                z3 = (!zM && this.f759b.getMeasuredWidth() > 0) || (zM2 && this.f760c.getMeasuredWidth() > 0);
                i5 = this.w & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f767r;
                } else if (i5 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    i15 = this.f767r;
                    if (iMax2 < i14 + i15) {
                        iMax2 = i14 + i15;
                    } else {
                        i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i17 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i18 = this.s;
                        if (i16 < i17 + i18) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i18) - i16));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.s) - measuredHeight;
                }
                if (z5) {
                    if (z3) {
                        i11 = this.p;
                    } else {
                        i11 = 0;
                    }
                    int i25 = i11 - iArr[1];
                    iMin -= Math.max(0, i25);
                    iArr[1] = Math.max(0, -i25);
                    if (zM) {
                        e eVar5 = (e) this.f759b.getLayoutParams();
                        int measuredWidth = iMin - this.f759b.getMeasuredWidth();
                        int measuredHeight2 = this.f759b.getMeasuredHeight() + paddingTop;
                        this.f759b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth - this.q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zM2) {
                        int i26 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                        this.f760c.layout(iMin - this.f760c.getMeasuredWidth(), i26, iMin, this.f760c.getMeasuredHeight() + i26);
                        i13 = iMin - this.q;
                    } else {
                        i13 = iMin;
                    }
                    if (z3) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = iMax;
                } else {
                    if (z3) {
                        i8 = this.p;
                        i7 = 0;
                    } else {
                        i7 = 0;
                        i8 = 0;
                    }
                    int i27 = i8 - iArr[i7];
                    iMax += Math.max(i7, i27);
                    iArr[i7] = Math.max(i7, -i27);
                    if (zM) {
                        e eVar6 = (e) this.f759b.getLayoutParams();
                        int measuredWidth2 = this.f759b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f759b.getMeasuredHeight() + paddingTop;
                        this.f759b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i9 = measuredWidth2 + this.q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zM2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f760c.getMeasuredWidth() + iMax;
                        this.f760c.layout(iMax, i28, measuredWidth3, this.f760c.getMeasuredHeight() + i28);
                        i10 = measuredWidth3 + this.q;
                    } else {
                        i10 = iMax;
                    }
                    if (z3) {
                        iMax = Math.max(i9, i10);
                    }
                }
                b(this.D, 3);
                size = this.D.size();
                for (i19 = 0; i19 < size; i19++) {
                    iMax = B(this.D.get(i19), iMax, iArr, iMin2);
                }
                i20 = iMin2;
                b(this.D, 5);
                size2 = this.D.size();
                for (i21 = 0; i21 < size2; i21++) {
                    iMin = C(this.D.get(i21), iMin, iArr, i20);
                }
                b(this.D, 1);
                int iU = u(this.D, iArr);
                i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iU / 2);
                i23 = iU + i22;
                if (i22 >= iMax) {
                    if (i23 > iMin) {
                        iMax = i22 - (i23 - iMin);
                    } else {
                        iMax = i22;
                    }
                }
                size3 = this.D.size();
                while (i7 < size3) {
                    iMax = B(this.D.get(i7), iMax, iArr, i20);
                    i7++;
                }
                this.D.clear();
            }
            i6 = paddingLeft;
            iMin2 = iMin2;
            i7 = 0;
            b(this.D, 3);
            size = this.D.size();
            while (i19 < size) {
                iMax = B(this.D.get(i19), iMax, iArr, iMin2);
            }
            i20 = iMin2;
            b(this.D, 5);
            size2 = this.D.size();
            while (i21 < size2) {
                iMin = C(this.D.get(i21), iMin, iArr, i20);
            }
            b(this.D, 1);
            int iU2 = u(this.D, iArr);
            i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iU2 / 2);
            i23 = iU2 + i22;
            if (i22 >= iMax) {
                if (i23 > iMin) {
                    iMax = i22 - (i23 - iMin);
                } else {
                    iMax = i22;
                }
            }
            size3 = this.D.size();
            while (i7 < size3) {
                iMax = B(this.D.get(i7), iMax, iArr, i20);
                i7++;
            }
            this.D.clear();
        }
        iB = paddingLeft;
        iC = i24;
        if (M(this.f764h)) {
            if (z5) {
                iC = C(this.f764h, iC, iArr, iMin2);
            } else {
                iB = B(this.f764h, iB, iArr, iMin2);
            }
        }
        if (M(this.f758a)) {
            if (z5) {
                iB = B(this.f758a, iB, iArr, iMin2);
            } else {
                iC = C(this.f758a, iC, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iB);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - iC));
        iMax = Math.max(iB, currentContentInsetLeft2);
        iMin = Math.min(iC, i24 - currentContentInsetRight2);
        if (M(this.i)) {
            if (z5) {
                iMin = C(this.i, iMin, iArr, iMin2);
            } else {
                iMax = B(this.i, iMax, iArr, iMin2);
            }
        }
        if (M(this.e)) {
            if (z5) {
                iMin = C(this.e, iMin, iArr, iMin2);
            } else {
                iMax = B(this.e, iMax, iArr, iMin2);
            }
        }
        zM = M(this.f759b);
        zM2 = M(this.f760c);
        if (zM) {
            e eVar7 = (e) this.f759b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) eVar7).topMargin + this.f759b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar7).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zM2) {
            e eVar8 = (e) this.f760c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) eVar8).topMargin + this.f760c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin;
        }
        if (zM) {
            if (zM) {
                textView = this.f759b;
            } else {
                textView = this.f760c;
            }
            if (zM2) {
                textView2 = this.f760c;
            } else {
                textView2 = this.f759b;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zM) {
            }
            i5 = this.w & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f767r;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i15 = this.f767r;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i18 = this.s;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.s) - measuredHeight;
            }
            if (z5) {
                if (z3) {
                    i11 = this.p;
                } else {
                    i11 = 0;
                }
                int i29 = i11 - iArr[1];
                iMin -= Math.max(0, i29);
                iArr[1] = Math.max(0, -i29);
                if (zM) {
                    e eVar9 = (e) this.f759b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f759b.getMeasuredWidth();
                    int measuredHeight4 = this.f759b.getMeasuredHeight() + paddingTop;
                    this.f759b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth4 - this.q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zM2) {
                    int i210 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                    this.f760c.layout(iMin - this.f760c.getMeasuredWidth(), i210, iMin, this.f760c.getMeasuredHeight() + i210);
                    i13 = iMin - this.q;
                } else {
                    i13 = iMin;
                }
                if (z3) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i7 = 0;
            } else {
                if (z3) {
                    i8 = this.p;
                    i7 = 0;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                int i211 = i8 - iArr[i7];
                iMax += Math.max(i7, i211);
                iArr[i7] = Math.max(i7, -i211);
                if (zM) {
                    e eVar10 = (e) this.f759b.getLayoutParams();
                    int measuredWidth5 = this.f759b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f759b.getMeasuredHeight() + paddingTop;
                    this.f759b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i9 = measuredWidth5 + this.q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zM2) {
                    int i212 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f760c.getMeasuredWidth() + iMax;
                    this.f760c.layout(iMax, i212, measuredWidth6, this.f760c.getMeasuredHeight() + i212);
                    i10 = measuredWidth6 + this.q;
                } else {
                    i10 = iMax;
                }
                if (z3) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zM) {
                textView = this.f759b;
            } else {
                textView = this.f760c;
            }
            if (zM2) {
                textView2 = this.f760c;
            } else {
                textView2 = this.f759b;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zM) {
            }
            i5 = this.w & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f767r;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i15 = this.f767r;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i18 = this.s;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.s) - measuredHeight;
            }
            if (z5) {
                if (z3) {
                    i11 = this.p;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zM) {
                    e eVar11 = (e) this.f759b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f759b.getMeasuredWidth();
                    int measuredHeight6 = this.f759b.getMeasuredHeight() + paddingTop;
                    this.f759b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth7 - this.q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zM2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                    this.f760c.layout(iMin - this.f760c.getMeasuredWidth(), i214, iMin, this.f760c.getMeasuredHeight() + i214);
                    i13 = iMin - this.q;
                } else {
                    i13 = iMin;
                }
                if (z3) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i7 = 0;
            } else {
                if (z3) {
                    i8 = this.p;
                    i7 = 0;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                int i215 = i8 - iArr[i7];
                iMax += Math.max(i7, i215);
                iArr[i7] = Math.max(i7, -i215);
                if (zM) {
                    e eVar12 = (e) this.f759b.getLayoutParams();
                    int measuredWidth8 = this.f759b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f759b.getMeasuredHeight() + paddingTop;
                    this.f759b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i9 = measuredWidth8 + this.q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zM2) {
                    int i216 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f760c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f760c.getMeasuredWidth() + iMax;
                    this.f760c.layout(iMax, i216, measuredWidth9, this.f760c.getMeasuredHeight() + i216);
                    i10 = measuredWidth9 + this.q;
                } else {
                    i10 = iMax;
                }
                if (z3) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        b(this.D, 3);
        size = this.D.size();
        while (i19 < size) {
            iMax = B(this.D.get(i19), iMax, iArr, iMin2);
        }
        i20 = iMin2;
        b(this.D, 5);
        size2 = this.D.size();
        while (i21 < size2) {
            iMin = C(this.D.get(i21), iMin, iArr, i20);
        }
        b(this.D, 1);
        int iU3 = u(this.D, iArr);
        i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iU3 / 2);
        i23 = iU3 + i22;
        if (i22 >= iMax) {
            if (i23 > iMin) {
                iMax = i22 - (i23 - iMin);
            } else {
                iMax = i22;
            }
        }
        size3 = this.D.size();
        while (i7 < size3) {
            iMax = B(this.D.get(i7), iMax, iArr, i20);
            i7++;
        }
        this.D.clear();
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(e.b.d(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(e.b.d(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(e.b.d(getContext(), i));
    }

    public void setOnMenuItemClickListener(f fVar) {
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public static class g extends b0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f779d;

        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
            public g[] newArray(int i) {
                return new g[i];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f778c = parcel.readInt();
            this.f779d = parcel.readInt() != 0;
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f778c);
            parcel.writeInt(this.f779d ? 1 : 0);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = 8388627;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.G = new a();
        this.W = new b();
        Context context2 = getContext();
        int[] iArr = R$styleable.O;
        s2 s2VarU = s2.u(context2, attributeSet, iArr, i, 0);
        androidx.core.view.q0.X(this, context, iArr, attributeSet, s2VarU.q(), i, 0);
        this.f765l = s2VarU.m(R$styleable.Toolbar_titleTextAppearance, 0);
        this.m = s2VarU.m(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.w = s2VarU.k(R$styleable.Toolbar_android_gravity, this.w);
        this.n = s2VarU.k(R$styleable.Toolbar_buttonGravity, 48);
        int iD = s2VarU.d(R$styleable.Toolbar_titleMargin, 0);
        int i2 = R$styleable.Toolbar_titleMargins;
        iD = s2VarU.r(i2) ? s2VarU.d(i2, iD) : iD;
        this.s = iD;
        this.f767r = iD;
        this.q = iD;
        this.p = iD;
        int iD2 = s2VarU.d(R$styleable.Toolbar_titleMarginStart, -1);
        if (iD2 >= 0) {
            this.p = iD2;
        }
        int iD3 = s2VarU.d(R$styleable.Toolbar_titleMarginEnd, -1);
        if (iD3 >= 0) {
            this.q = iD3;
        }
        int iD4 = s2VarU.d(R$styleable.Toolbar_titleMarginTop, -1);
        if (iD4 >= 0) {
            this.f767r = iD4;
        }
        int iD5 = s2VarU.d(R$styleable.Toolbar_titleMarginBottom, -1);
        if (iD5 >= 0) {
            this.s = iD5;
        }
        this.f766o = s2VarU.e(R$styleable.Toolbar_maxButtonHeight, -1);
        int iD6 = s2VarU.d(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iD7 = s2VarU.d(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iE = s2VarU.e(R$styleable.Toolbar_contentInsetLeft, 0);
        int iE2 = s2VarU.e(R$styleable.Toolbar_contentInsetRight, 0);
        h();
        this.f768t.e(iE, iE2);
        if (iD6 != Integer.MIN_VALUE || iD7 != Integer.MIN_VALUE) {
            this.f768t.g(iD6, iD7);
        }
        this.u = s2VarU.d(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.v = s2VarU.d(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f762f = s2VarU.f(R$styleable.Toolbar_collapseIcon);
        this.f763g = s2VarU.o(R$styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceO = s2VarU.o(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = s2VarU.o(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.j = getContext();
        setPopupTheme(s2VarU.m(R$styleable.Toolbar_popupTheme, 0));
        Drawable drawableF = s2VarU.f(R$styleable.Toolbar_navigationIcon);
        if (drawableF != null) {
            setNavigationIcon(drawableF);
        }
        CharSequence charSequenceO3 = s2VarU.o(R$styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableF2 = s2VarU.f(R$styleable.Toolbar_logo);
        if (drawableF2 != null) {
            setLogo(drawableF2);
        }
        CharSequence charSequenceO4 = s2VarU.o(R$styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        int i3 = R$styleable.Toolbar_titleTextColor;
        if (s2VarU.r(i3)) {
            setTitleTextColor(s2VarU.c(i3));
        }
        int i4 = R$styleable.Toolbar_subtitleTextColor;
        if (s2VarU.r(i4)) {
            setSubtitleTextColor(s2VarU.c(i4));
        }
        int i5 = R$styleable.Toolbar_menu;
        if (s2VarU.r(i5)) {
            x(s2VarU.m(i5, 0));
        }
        s2VarU.v();
    }

    private void F() {
        removeCallbacks(this.W);
        post(this.W);
    }

    private boolean L() {
        if (!this.V) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (M(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean M(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private MenuInflater getMenuInflater() {
        return new g.g(getContext());
    }

    private void h() {
        if (this.f768t == null) {
            this.f768t = new i2();
        }
    }

    private void i() {
        if (this.e == null) {
            this.e = new r(getContext());
        }
    }

    private void k() {
        if (this.f758a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f758a = actionMenuView;
            actionMenuView.setPopupTheme(this.k);
            this.f758a.setOnMenuItemClickListener(this.G);
            this.f758a.M(this.K, this.L);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f454a = (this.n & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388613;
            this.f758a.setLayoutParams(eVarGenerateDefaultLayoutParams);
            c(this.f758a, false);
        }
    }

    private void l() {
        if (this.f761d == null) {
            this.f761d = new o(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f454a = (this.n & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            this.f761d.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    private int r(int i) {
        int i2 = i & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.w & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle;
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f758a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void I(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.e eVar2) {
        if (eVar == null && this.f758a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarL = this.f758a.L();
        if (eVarL == eVar) {
            return;
        }
        if (eVarL != null) {
            eVarL.O(this.I);
            eVarL.O(this.J);
        }
        if (this.J == null) {
            this.J = new d();
        }
        eVar2.G(true);
        if (eVar != null) {
            eVar.c(eVar2, this.j);
            eVar.c(this.J, this.j);
        } else {
            eVar2.g(this.j, null);
            this.J.g(this.j, null);
            eVar2.b(true);
            this.J.b(true);
        }
        this.f758a.setPopupTheme(this.k);
        this.f758a.setPresenter(eVar2);
        this.I = eVar2;
    }

    public void J(Context context, int i) {
        this.m = i;
        TextView textView = this.f760c;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void K(Context context, int i) {
        this.f765l = i;
        TextView textView = this.f759b;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public boolean N() {
        ActionMenuView actionMenuView = this.f758a;
        return actionMenuView != null && actionMenuView.N();
    }

    void a() {
        for (int size = this.E.size() - 1; size >= 0; size--) {
            addView(this.E.get(size));
        }
        this.E.clear();
    }

    public void e() {
        d dVar = this.J;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f775b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f758a;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f764h == null) {
            o oVar = new o(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.f764h = oVar;
            oVar.setImageDrawable(this.f762f);
            this.f764h.setContentDescription(this.f763g);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f454a = (this.n & R$styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            eVarGenerateDefaultLayoutParams.f777b = 2;
            this.f764h.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f764h.setOnClickListener(new c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f764h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f764h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        i2 i2Var = this.f768t;
        if (i2Var != null) {
            return i2Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        i2 i2Var = this.f768t;
        if (i2Var != null) {
            return i2Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        i2 i2Var = this.f768t;
        if (i2Var != null) {
            return i2Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        i2 i2Var = this.f768t;
        if (i2Var != null) {
            return i2Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarL;
        ActionMenuView actionMenuView = this.f758a;
        return actionMenuView != null && (eVarL = actionMenuView.L()) != null && eVarL.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.v, 0)) : getContentInsetEnd();
    }

    public Drawable getLogo() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f761d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f761d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.e getOuterActionMenuPresenter() {
        return this.I;
    }

    Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.k;
    }

    public CharSequence getSubtitle() {
        return this.f769y;
    }

    final TextView getSubtitleTextView() {
        return this.f760c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.s;
    }

    public int getTitleMarginEnd() {
        return this.q;
    }

    public int getTitleMarginStart() {
        return this.p;
    }

    public int getTitleMarginTop() {
        return this.f767r;
    }

    final TextView getTitleTextView() {
        return this.f759b;
    }

    public m1 getWrapper() {
        if (this.H == null) {
            this.H = new t2(this, true);
        }
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.C0008a) {
            return new e((androidx.appcompat.app.a.C0008a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.F;
        boolean zB = z2.b(this);
        int i3 = !zB ? 1 : 0;
        if (M(this.f761d)) {
            E(this.f761d, i, 0, i2, 0, this.f766o);
            measuredWidth = this.f761d.getMeasuredWidth() + s(this.f761d);
            iMax = Math.max(0, this.f761d.getMeasuredHeight() + t(this.f761d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f761d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (M(this.f764h)) {
            E(this.f764h, i, 0, i2, 0, this.f766o);
            measuredWidth = this.f764h.getMeasuredWidth() + s(this.f764h);
            iMax = Math.max(iMax, this.f764h.getMeasuredHeight() + t(this.f764h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f764h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (M(this.f758a)) {
            E(this.f758a, i, iMax3, i2, 0, this.f766o);
            measuredWidth2 = this.f758a.getMeasuredWidth() + s(this.f758a);
            iMax = Math.max(iMax, this.f758a.getMeasuredHeight() + t(this.f758a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f758a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (M(this.i)) {
            iMax4 += D(this.i, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.i.getMeasuredHeight() + t(this.i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        if (M(this.e)) {
            iMax4 += D(this.e, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.e.getMeasuredHeight() + t(this.e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((e) childAt.getLayoutParams()).f777b == 0 && M(childAt)) {
                iMax4 += D(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.f767r + this.s;
        int i6 = this.p + this.q;
        if (M(this.f759b)) {
            D(this.f759b, i, iMax4 + i6, i2, i5, iArr);
            int measuredWidth3 = this.f759b.getMeasuredWidth() + s(this.f759b);
            measuredHeight = this.f759b.getMeasuredHeight() + t(this.f759b);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f759b.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (M(this.f760c)) {
            iMax2 = Math.max(iMax2, D(this.f760c, i, iMax4 + i6, i2, measuredHeight + i5, iArr));
            measuredHeight += this.f760c.getMeasuredHeight() + t(this.f760c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f760c.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), L() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        ActionMenuView actionMenuView = this.f758a;
        androidx.appcompat.view.menu.e eVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i = gVar.f778c;
        if (i != 0 && this.J != null && eVarL != null && (menuItemFindItem = eVarL.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f779d) {
            F();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.J;
        if (dVar != null && (gVar = dVar.f775b) != null) {
            gVar2.f778c = gVar.getItemId();
        }
        gVar2.f779d = A();
        return gVar2;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f764h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f764h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f764h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f762f);
            }
        }
    }

    public void setCollapsible(boolean z2) {
        this.V = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.u) {
            this.u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!y(this.e)) {
                c(this.e, true);
            }
        } else {
            ImageView imageView = this.e;
            if (imageView != null && y(imageView)) {
                removeView(this.e);
                this.E.remove(this.e);
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f761d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!y(this.f761d)) {
                c(this.f761d, true);
            }
        } else {
            ImageButton imageButton = this.f761d;
            if (imageButton != null && y(imageButton)) {
                removeView(this.f761d);
                this.E.remove(this.f761d);
            }
        }
        ImageButton imageButton2 = this.f761d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setPopupTheme(int i) {
        if (this.k != i) {
            this.k = i;
            if (i == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f760c;
            if (textView != null && y(textView)) {
                removeView(this.f760c);
                this.E.remove(this.f760c);
            }
        } else {
            if (this.f760c == null) {
                Context context = getContext();
                v0 v0Var = new v0(context);
                this.f760c = v0Var;
                v0Var.setSingleLine();
                this.f760c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.f760c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f760c.setTextColor(colorStateList);
                }
            }
            if (!y(this.f760c)) {
                c(this.f760c, true);
            }
        }
        TextView textView2 = this.f760c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f769y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f760c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f759b;
            if (textView != null && y(textView)) {
                removeView(this.f759b);
                this.E.remove(this.f759b);
            }
        } else {
            if (this.f759b == null) {
                Context context = getContext();
                v0 v0Var = new v0(context);
                this.f759b = v0Var;
                v0Var.setSingleLine();
                this.f759b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f765l;
                if (i != 0) {
                    this.f759b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f770z;
                if (colorStateList != null) {
                    this.f759b.setTextColor(colorStateList);
                }
            }
            if (!y(this.f759b)) {
                c(this.f759b, true);
            }
        }
        TextView textView2 = this.f759b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f767r = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f770z = colorStateList;
        TextView textView = this.f759b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        d dVar = this.J;
        return (dVar == null || dVar.f775b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f758a;
        return actionMenuView != null && actionMenuView.F();
    }

    public boolean z() {
        ActionMenuView actionMenuView = this.f758a;
        return actionMenuView != null && actionMenuView.G();
    }

    private int B(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iQ = q(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    private int C(View view, int i, int[] iArr, int i2) {
        e eVar = (e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iQ = q(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    private int D(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void E(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void b(List<View> list, int i) {
        boolean z2;
        if (androidx.core.view.q0.v(this) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int childCount = getChildCount();
        int iA = androidx.core.view.r.a(i, androidx.core.view.q0.v(this));
        list.clear();
        if (z2) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f777b == 0 && M(childAt) && p(eVar.f454a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f777b == 0 && M(childAt2) && p(eVar2.f454a) == iA) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z2) {
        e eVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            eVarGenerateLayoutParams = generateLayoutParams(layoutParams);
        } else {
            eVarGenerateLayoutParams = (e) layoutParams;
        }
        eVarGenerateLayoutParams.f777b = 1;
        if (z2 && this.i != null) {
            view.setLayoutParams(eVarGenerateLayoutParams);
            this.E.add(view);
        } else {
            addView(view, eVarGenerateLayoutParams);
        }
    }

    private void j() {
        k();
        if (this.f758a.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f758a.getMenu();
            if (this.J == null) {
                this.J = new d();
            }
            this.f758a.setExpandedActionViewsExclusive(true);
            eVar.c(this.J, this.j);
        }
    }

    private int p(int i) {
        int iV = androidx.core.view.q0.v(this);
        int iA = androidx.core.view.r.a(i, iV) & 7;
        if (iA != 1 && iA != 3 && iA != 5) {
            if (iV != 1) {
                return 3;
            }
            return 5;
        }
        return iA;
    }

    private int q(View view, int i) {
        int i2;
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i > 0) {
            i2 = (measuredHeight - i) / 2;
        } else {
            i2 = 0;
        }
        int iR = r(eVar.f454a);
        if (iR != 48) {
            if (iR != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i3 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                if (iMax < i3) {
                    iMax = i3;
                } else {
                    int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
                    int i5 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    if (i4 < i5) {
                        iMax = Math.max(0, iMax - (i5 - i4));
                    }
                }
                return paddingTop + iMax;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i2;
        }
        return getPaddingTop() - i2;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.u.b(marginLayoutParams) + androidx.core.view.u.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private boolean y(View view) {
        if (view.getParent() != this && !this.E.contains(view)) {
            return false;
        }
        return true;
    }

    void G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((e) childAt.getLayoutParams()).f777b != 2 && childAt != this.f758a) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    public void H(int i, int i2) {
        h();
        this.f768t.g(i, i2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof e)) {
            return true;
        }
        return false;
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        if (getVisibility() == 0 && (actionMenuView = this.f758a) != null && actionMenuView.I()) {
            return true;
        }
        return false;
    }

    public int getCurrentContentInsetLeft() {
        if (androidx.core.view.q0.v(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (androidx.core.view.q0.v(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.u, 0));
        }
        return getContentInsetStart();
    }

    public Menu getMenu() {
        j();
        return this.f758a.getMenu();
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f758a.getOverflowIcon();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        h();
        i2 i2Var = this.f768t;
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        i2Var.f(z2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f761d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f758a.setOverflowIcon(drawable);
    }

    public void x(int i) {
        getMenuInflater().inflate(i, getMenu());
    }
}
