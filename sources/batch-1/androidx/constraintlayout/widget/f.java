package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f1098b = {0, 4, 8};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SparseIntArray f1099c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Integer, b> f1100a = new HashMap<>();

    private static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public int E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public int P;
        public float Q;
        public float R;
        public int S;
        public int T;
        public float U;
        public boolean V;
        public float W;
        public float X;
        public float Y;
        public float Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1101a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f1102a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1103b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public float f1104b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1105c;
        public float c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1106d;
        public float d0;
        public int e;
        public float e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1107f;
        public float f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1108g;
        public float g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1109h;
        public boolean h0;
        public int i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f1110i0;
        public int j;
        public int j0;
        public int k;
        public int k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1111l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public int f1112l0;
        public int m;
        public int m0;
        public int n;
        public int n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1113o;
        public int o0;
        public int p;
        public float p0;
        public int q;
        public float q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1114r;
        public boolean r0;
        public int s;
        public int s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f1115t;
        public int t0;
        public float u;
        public int[] u0;
        public float v;
        public String v0;
        public String w;
        public int x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f1116y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f1117z;

        private b() {
            this.f1101a = false;
            this.e = -1;
            this.f1107f = -1;
            this.f1108g = -1.0f;
            this.f1109h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.f1111l = -1;
            this.m = -1;
            this.n = -1;
            this.f1113o = -1;
            this.p = -1;
            this.q = -1;
            this.f1114r = -1;
            this.s = -1;
            this.f1115t = -1;
            this.u = 0.5f;
            this.v = 0.5f;
            this.w = null;
            this.x = -1;
            this.f1116y = 0;
            this.f1117z = 0.0f;
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = -1;
            this.I = -1;
            this.J = 0;
            this.K = -1;
            this.L = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            this.P = -1;
            this.Q = 0.0f;
            this.R = 0.0f;
            this.S = 0;
            this.T = 0;
            this.U = 1.0f;
            this.V = false;
            this.W = 0.0f;
            this.X = 0.0f;
            this.Y = 0.0f;
            this.Z = 0.0f;
            this.f1102a0 = 1.0f;
            this.f1104b0 = 1.0f;
            this.c0 = Float.NaN;
            this.d0 = Float.NaN;
            this.e0 = 0.0f;
            this.f0 = 0.0f;
            this.g0 = 0.0f;
            this.h0 = false;
            this.f1110i0 = false;
            this.j0 = 0;
            this.k0 = 0;
            this.f1112l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.o0 = -1;
            this.p0 = 1.0f;
            this.q0 = 1.0f;
            this.r0 = false;
            this.s0 = -1;
            this.t0 = -1;
        }

        private void e(int i, c.a aVar) {
            this.f1106d = i;
            this.f1109h = aVar.leftToLeft;
            this.i = aVar.leftToRight;
            this.j = aVar.rightToLeft;
            this.k = aVar.rightToRight;
            this.f1111l = aVar.topToTop;
            this.m = aVar.topToBottom;
            this.n = aVar.bottomToTop;
            this.f1113o = aVar.bottomToBottom;
            this.p = aVar.baselineToBaseline;
            this.q = aVar.startToEnd;
            this.f1114r = aVar.startToStart;
            this.s = aVar.endToStart;
            this.f1115t = aVar.endToEnd;
            this.u = aVar.horizontalBias;
            this.v = aVar.verticalBias;
            this.w = aVar.dimensionRatio;
            this.x = aVar.circleConstraint;
            this.f1116y = aVar.circleRadius;
            this.f1117z = aVar.circleAngle;
            this.A = aVar.editorAbsoluteX;
            this.B = aVar.editorAbsoluteY;
            this.C = aVar.orientation;
            this.f1108g = aVar.guidePercent;
            this.e = aVar.guideBegin;
            this.f1107f = aVar.guideEnd;
            this.f1103b = ((ViewGroup.MarginLayoutParams) aVar).width;
            this.f1105c = ((ViewGroup.MarginLayoutParams) aVar).height;
            this.D = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            this.E = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            this.F = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            this.G = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            this.Q = aVar.verticalWeight;
            this.R = aVar.horizontalWeight;
            this.T = aVar.verticalChainStyle;
            this.S = aVar.horizontalChainStyle;
            boolean z2 = aVar.constrainedWidth;
            this.f1110i0 = aVar.constrainedHeight;
            this.j0 = aVar.matchConstraintDefaultWidth;
            this.k0 = aVar.matchConstraintDefaultHeight;
            this.h0 = z2;
            this.f1112l0 = aVar.matchConstraintMaxWidth;
            this.m0 = aVar.matchConstraintMaxHeight;
            this.n0 = aVar.matchConstraintMinWidth;
            this.o0 = aVar.matchConstraintMinHeight;
            this.p0 = aVar.matchConstraintPercentWidth;
            this.q0 = aVar.matchConstraintPercentHeight;
            this.H = aVar.getMarginEnd();
            this.I = aVar.getMarginStart();
        }

        public void c(c.a aVar) {
            aVar.leftToLeft = this.f1109h;
            aVar.leftToRight = this.i;
            aVar.rightToLeft = this.j;
            aVar.rightToRight = this.k;
            aVar.topToTop = this.f1111l;
            aVar.topToBottom = this.m;
            aVar.bottomToTop = this.n;
            aVar.bottomToBottom = this.f1113o;
            aVar.baselineToBaseline = this.p;
            aVar.startToEnd = this.q;
            aVar.startToStart = this.f1114r;
            aVar.endToStart = this.s;
            aVar.endToEnd = this.f1115t;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = this.D;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = this.E;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = this.F;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = this.G;
            aVar.goneStartMargin = this.P;
            aVar.goneEndMargin = this.O;
            aVar.horizontalBias = this.u;
            aVar.verticalBias = this.v;
            aVar.circleConstraint = this.x;
            aVar.circleRadius = this.f1116y;
            aVar.circleAngle = this.f1117z;
            aVar.dimensionRatio = this.w;
            aVar.editorAbsoluteX = this.A;
            aVar.editorAbsoluteY = this.B;
            aVar.verticalWeight = this.Q;
            aVar.horizontalWeight = this.R;
            aVar.verticalChainStyle = this.T;
            aVar.horizontalChainStyle = this.S;
            aVar.constrainedWidth = this.h0;
            aVar.constrainedHeight = this.f1110i0;
            aVar.matchConstraintDefaultWidth = this.j0;
            aVar.matchConstraintDefaultHeight = this.k0;
            aVar.matchConstraintMaxWidth = this.f1112l0;
            aVar.matchConstraintMaxHeight = this.m0;
            aVar.matchConstraintMinWidth = this.n0;
            aVar.matchConstraintMinHeight = this.o0;
            aVar.matchConstraintPercentWidth = this.p0;
            aVar.matchConstraintPercentHeight = this.q0;
            aVar.orientation = this.C;
            aVar.guidePercent = this.f1108g;
            aVar.guideBegin = this.e;
            aVar.guideEnd = this.f1107f;
            ((ViewGroup.MarginLayoutParams) aVar).width = this.f1103b;
            ((ViewGroup.MarginLayoutParams) aVar).height = this.f1105c;
            aVar.setMarginStart(this.I);
            aVar.setMarginEnd(this.H);
            aVar.validate();
        }

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public b clone() {
            b bVar = new b();
            bVar.f1101a = this.f1101a;
            bVar.f1103b = this.f1103b;
            bVar.f1105c = this.f1105c;
            bVar.e = this.e;
            bVar.f1107f = this.f1107f;
            bVar.f1108g = this.f1108g;
            bVar.f1109h = this.f1109h;
            bVar.i = this.i;
            bVar.j = this.j;
            bVar.k = this.k;
            bVar.f1111l = this.f1111l;
            bVar.m = this.m;
            bVar.n = this.n;
            bVar.f1113o = this.f1113o;
            bVar.p = this.p;
            bVar.q = this.q;
            bVar.f1114r = this.f1114r;
            bVar.s = this.s;
            bVar.f1115t = this.f1115t;
            bVar.u = this.u;
            bVar.v = this.v;
            bVar.w = this.w;
            bVar.A = this.A;
            bVar.B = this.B;
            bVar.u = this.u;
            bVar.u = this.u;
            bVar.u = this.u;
            bVar.u = this.u;
            bVar.u = this.u;
            bVar.C = this.C;
            bVar.D = this.D;
            bVar.E = this.E;
            bVar.F = this.F;
            bVar.G = this.G;
            bVar.H = this.H;
            bVar.I = this.I;
            bVar.J = this.J;
            bVar.K = this.K;
            bVar.L = this.L;
            bVar.M = this.M;
            bVar.N = this.N;
            bVar.O = this.O;
            bVar.P = this.P;
            bVar.Q = this.Q;
            bVar.R = this.R;
            bVar.S = this.S;
            bVar.T = this.T;
            bVar.U = this.U;
            bVar.V = this.V;
            bVar.W = this.W;
            bVar.X = this.X;
            bVar.Y = this.Y;
            bVar.Z = this.Z;
            bVar.f1102a0 = this.f1102a0;
            bVar.f1104b0 = this.f1104b0;
            bVar.c0 = this.c0;
            bVar.d0 = this.d0;
            bVar.e0 = this.e0;
            bVar.f0 = this.f0;
            bVar.g0 = this.g0;
            bVar.h0 = this.h0;
            bVar.f1110i0 = this.f1110i0;
            bVar.j0 = this.j0;
            bVar.k0 = this.k0;
            bVar.f1112l0 = this.f1112l0;
            bVar.m0 = this.m0;
            bVar.n0 = this.n0;
            bVar.o0 = this.o0;
            bVar.p0 = this.p0;
            bVar.q0 = this.q0;
            bVar.s0 = this.s0;
            bVar.t0 = this.t0;
            int[] iArr = this.u0;
            if (iArr != null) {
                bVar.u0 = Arrays.copyOf(iArr, iArr.length);
            }
            bVar.x = this.x;
            bVar.f1116y = this.f1116y;
            bVar.f1117z = this.f1117z;
            bVar.r0 = this.r0;
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i, g.a aVar) {
            e(i, aVar);
            this.U = aVar.f1119a;
            this.X = aVar.f1122d;
            this.Y = aVar.e;
            this.Z = aVar.f1123f;
            this.f1102a0 = aVar.f1124g;
            this.f1104b0 = aVar.f1125h;
            this.c0 = aVar.i;
            this.d0 = aVar.j;
            this.e0 = aVar.k;
            this.f0 = aVar.f1126l;
            this.g0 = aVar.m;
            this.W = aVar.f1121c;
            this.V = aVar.f1120b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(androidx.constraintlayout.widget.b bVar, int i, g.a aVar) {
            f(i, aVar);
            if (bVar instanceof androidx.constraintlayout.widget.a) {
                this.t0 = 1;
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) bVar;
                this.s0 = aVar2.getType();
                this.u0 = aVar2.getReferencedIds();
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1099c = sparseIntArray;
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f1099c.append(R$styleable.ConstraintSet_layout_editor_absoluteX, 6);
        f1099c.append(R$styleable.ConstraintSet_layout_editor_absoluteY, 7);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintGuide_begin, 17);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintGuide_end, 18);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintGuide_percent, 19);
        f1099c.append(R$styleable.ConstraintSet_android_orientation, 27);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginLeft, 13);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginTop, 16);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginRight, 14);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginBottom, 11);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginStart, 15);
        f1099c.append(R$styleable.ConstraintSet_layout_goneMarginEnd, 12);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintVertical_weight, 40);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintVertical_bias, 37);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintDimensionRatio, 5);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintLeft_creator, 75);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintTop_creator, 75);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintRight_creator, 75);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintBottom_creator, 75);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintBaseline_creator, 75);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginLeft, 24);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginRight, 28);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginStart, 31);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginEnd, 8);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginTop, 34);
        f1099c.append(R$styleable.ConstraintSet_android_layout_marginBottom, 2);
        f1099c.append(R$styleable.ConstraintSet_android_layout_width, 23);
        f1099c.append(R$styleable.ConstraintSet_android_layout_height, 21);
        f1099c.append(R$styleable.ConstraintSet_android_visibility, 22);
        f1099c.append(R$styleable.ConstraintSet_android_alpha, 43);
        f1099c.append(R$styleable.ConstraintSet_android_elevation, 44);
        f1099c.append(R$styleable.ConstraintSet_android_rotationX, 45);
        f1099c.append(R$styleable.ConstraintSet_android_rotationY, 46);
        f1099c.append(R$styleable.ConstraintSet_android_rotation, 60);
        f1099c.append(R$styleable.ConstraintSet_android_scaleX, 47);
        f1099c.append(R$styleable.ConstraintSet_android_scaleY, 48);
        f1099c.append(R$styleable.ConstraintSet_android_transformPivotX, 49);
        f1099c.append(R$styleable.ConstraintSet_android_transformPivotY, 50);
        f1099c.append(R$styleable.ConstraintSet_android_translationX, 51);
        f1099c.append(R$styleable.ConstraintSet_android_translationY, 52);
        f1099c.append(R$styleable.ConstraintSet_android_translationZ, 53);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintWidth_default, 54);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHeight_default, 55);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintWidth_max, 56);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHeight_max, 57);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintWidth_min, 58);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHeight_min, 59);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintCircle, 61);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintCircleRadius, 62);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintCircleAngle, 63);
        f1099c.append(R$styleable.ConstraintSet_android_id, 38);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintWidth_percent, 69);
        f1099c.append(R$styleable.ConstraintSet_layout_constraintHeight_percent, 70);
        f1099c.append(R$styleable.ConstraintSet_chainUseRtl, 71);
        f1099c.append(R$styleable.ConstraintSet_barrierDirection, 72);
        f1099c.append(R$styleable.ConstraintSet_constraint_referenced_ids, 73);
        f1099c.append(R$styleable.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    private int[] c(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof c) && (designInformation = ((c) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    private b d(Context context, AttributeSet attributeSet) {
        b bVar = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f1088c);
        g(bVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return bVar;
    }

    private static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        if (resourceId == -1) {
            return typedArray.getInt(i, -1);
        }
        return resourceId;
    }

    private void g(b bVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f1099c.get(index);
            switch (i2) {
                case 1:
                    bVar.p = f(typedArray, index, bVar.p);
                    break;
                case 2:
                    bVar.G = typedArray.getDimensionPixelSize(index, bVar.G);
                    break;
                case 3:
                    bVar.f1113o = f(typedArray, index, bVar.f1113o);
                    break;
                case 4:
                    bVar.n = f(typedArray, index, bVar.n);
                    break;
                case 5:
                    bVar.w = typedArray.getString(index);
                    break;
                case 6:
                    bVar.A = typedArray.getDimensionPixelOffset(index, bVar.A);
                    break;
                case 7:
                    bVar.B = typedArray.getDimensionPixelOffset(index, bVar.B);
                    break;
                case 8:
                    bVar.H = typedArray.getDimensionPixelSize(index, bVar.H);
                    break;
                case 9:
                    bVar.f1115t = f(typedArray, index, bVar.f1115t);
                    break;
                case 10:
                    bVar.s = f(typedArray, index, bVar.s);
                    break;
                case 11:
                    bVar.N = typedArray.getDimensionPixelSize(index, bVar.N);
                    break;
                case 12:
                    bVar.O = typedArray.getDimensionPixelSize(index, bVar.O);
                    break;
                case 13:
                    bVar.K = typedArray.getDimensionPixelSize(index, bVar.K);
                    break;
                case 14:
                    bVar.M = typedArray.getDimensionPixelSize(index, bVar.M);
                    break;
                case 15:
                    bVar.P = typedArray.getDimensionPixelSize(index, bVar.P);
                    break;
                case 16:
                    bVar.L = typedArray.getDimensionPixelSize(index, bVar.L);
                    break;
                case 17:
                    bVar.e = typedArray.getDimensionPixelOffset(index, bVar.e);
                    break;
                case 18:
                    bVar.f1107f = typedArray.getDimensionPixelOffset(index, bVar.f1107f);
                    break;
                case 19:
                    bVar.f1108g = typedArray.getFloat(index, bVar.f1108g);
                    break;
                case 20:
                    bVar.u = typedArray.getFloat(index, bVar.u);
                    break;
                case 21:
                    bVar.f1105c = typedArray.getLayoutDimension(index, bVar.f1105c);
                    break;
                case 22:
                    bVar.J = f1098b[typedArray.getInt(index, bVar.J)];
                    break;
                case 23:
                    bVar.f1103b = typedArray.getLayoutDimension(index, bVar.f1103b);
                    break;
                case 24:
                    bVar.D = typedArray.getDimensionPixelSize(index, bVar.D);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModePopupWindowStyle /* 25 */:
                    bVar.f1109h = f(typedArray, index, bVar.f1109h);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModeSelectAllDrawable /* 26 */:
                    bVar.i = f(typedArray, index, bVar.i);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModeShareDrawable /* 27 */:
                    bVar.C = typedArray.getInt(index, bVar.C);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModeSplitBackground /* 28 */:
                    bVar.E = typedArray.getDimensionPixelSize(index, bVar.E);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModeStyle /* 29 */:
                    bVar.j = f(typedArray, index, bVar.j);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionModeTheme /* 30 */:
                    bVar.k = f(typedArray, index, bVar.k);
                    break;
                case 31:
                    bVar.I = typedArray.getDimensionPixelSize(index, bVar.I);
                    break;
                case 32:
                    bVar.q = f(typedArray, index, bVar.q);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_actionOverflowMenuStyle /* 33 */:
                    bVar.f1114r = f(typedArray, index, bVar.f1114r);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_activityChooserViewStyle /* 34 */:
                    bVar.F = typedArray.getDimensionPixelSize(index, bVar.F);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 35 */:
                    bVar.m = f(typedArray, index, bVar.m);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogCenterButtons /* 36 */:
                    bVar.f1111l = f(typedArray, index, bVar.f1111l);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogStyle /* 37 */:
                    bVar.v = typedArray.getFloat(index, bVar.v);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogTheme /* 38 */:
                    bVar.f1106d = typedArray.getResourceId(index, bVar.f1106d);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_autoCompleteTextViewStyle /* 39 */:
                    bVar.R = typedArray.getFloat(index, bVar.R);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_borderlessButtonStyle /* 40 */:
                    bVar.Q = typedArray.getFloat(index, bVar.Q);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarButtonStyle /* 41 */:
                    bVar.S = typedArray.getInt(index, bVar.S);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    bVar.T = typedArray.getInt(index, bVar.T);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    bVar.U = typedArray.getFloat(index, bVar.U);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 44 */:
                    bVar.V = true;
                    bVar.W = typedArray.getDimension(index, bVar.W);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarStyle /* 45 */:
                    bVar.Y = typedArray.getFloat(index, bVar.Y);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonStyle /* 46 */:
                    bVar.Z = typedArray.getFloat(index, bVar.Z);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    bVar.f1102a0 = typedArray.getFloat(index, bVar.f1102a0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    bVar.f1104b0 = typedArray.getFloat(index, bVar.f1104b0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_checkedTextViewStyle /* 49 */:
                    bVar.c0 = typedArray.getFloat(index, bVar.c0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_colorAccent /* 50 */:
                    bVar.d0 = typedArray.getFloat(index, bVar.d0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    bVar.e0 = typedArray.getDimension(index, bVar.e0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    bVar.f0 = typedArray.getDimension(index, bVar.f0);
                    break;
                case androidx.appcompat.R$styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    bVar.g0 = typedArray.getDimension(index, bVar.g0);
                    break;
                default:
                    switch (i2) {
                        case androidx.appcompat.R$styleable.AppCompatTheme_controlBackground /* 60 */:
                            bVar.X = typedArray.getFloat(index, bVar.X);
                            break;
                        case androidx.appcompat.R$styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                            bVar.x = f(typedArray, index, bVar.x);
                            break;
                        case androidx.appcompat.R$styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                            bVar.f1116y = typedArray.getDimensionPixelSize(index, bVar.f1116y);
                            break;
                        case androidx.appcompat.R$styleable.AppCompatTheme_dialogTheme /* 63 */:
                            bVar.f1117z = typedArray.getFloat(index, bVar.f1117z);
                            break;
                        default:
                            switch (i2) {
                                case androidx.appcompat.R$styleable.AppCompatTheme_editTextColor /* 69 */:
                                    bVar.p0 = typedArray.getFloat(index, 1.0f);
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_editTextStyle /* 70 */:
                                    bVar.q0 = typedArray.getFloat(index, 1.0f);
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                                    bVar.s0 = typedArray.getInt(index, bVar.s0);
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                                    bVar.v0 = typedArray.getString(index);
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                                    bVar.r0 = typedArray.getBoolean(index, bVar.r0);
                                    break;
                                case androidx.appcompat.R$styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1099c.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1099c.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    void a(c cVar) {
        int childCount = cVar.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f1100a.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = cVar.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.f1100a.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    b bVar = this.f1100a.get(Integer.valueOf(id));
                    if (childAt instanceof androidx.constraintlayout.widget.a) {
                        bVar.t0 = 1;
                    }
                    int i2 = bVar.t0;
                    if (i2 != -1 && i2 == 1) {
                        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) childAt;
                        aVar.setId(id);
                        aVar.setType(bVar.s0);
                        aVar.setAllowsGoneWidget(bVar.r0);
                        int[] iArr = bVar.u0;
                        if (iArr != null) {
                            aVar.setReferencedIds(iArr);
                        } else {
                            String str = bVar.v0;
                            if (str != null) {
                                int[] iArrC = c(aVar, str);
                                bVar.u0 = iArrC;
                                aVar.setReferencedIds(iArrC);
                            }
                        }
                    }
                    c.a aVar2 = (c.a) childAt.getLayoutParams();
                    bVar.c(aVar2);
                    childAt.setLayoutParams(aVar2);
                    childAt.setVisibility(bVar.J);
                    int i3 = Build.VERSION.SDK_INT;
                    childAt.setAlpha(bVar.U);
                    childAt.setRotation(bVar.X);
                    childAt.setRotationX(bVar.Y);
                    childAt.setRotationY(bVar.Z);
                    childAt.setScaleX(bVar.f1102a0);
                    childAt.setScaleY(bVar.f1104b0);
                    if (!Float.isNaN(bVar.c0)) {
                        childAt.setPivotX(bVar.c0);
                    }
                    if (!Float.isNaN(bVar.d0)) {
                        childAt.setPivotY(bVar.d0);
                    }
                    childAt.setTranslationX(bVar.e0);
                    childAt.setTranslationY(bVar.f0);
                    if (i3 >= 21) {
                        childAt.setTranslationZ(bVar.g0);
                        if (bVar.V) {
                            childAt.setElevation(bVar.W);
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        for (Integer num : hashSet) {
            b bVar2 = this.f1100a.get(num);
            int i4 = bVar2.t0;
            if (i4 != -1 && i4 == 1) {
                androidx.constraintlayout.widget.a aVar3 = new androidx.constraintlayout.widget.a(cVar.getContext());
                aVar3.setId(num.intValue());
                int[] iArr2 = bVar2.u0;
                if (iArr2 != null) {
                    aVar3.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar2.v0;
                    if (str2 != null) {
                        int[] iArrC2 = c(aVar3, str2);
                        bVar2.u0 = iArrC2;
                        aVar3.setReferencedIds(iArrC2);
                    }
                }
                aVar3.setType(bVar2.s0);
                c.a aVarGenerateDefaultLayoutParams = cVar.generateDefaultLayoutParams();
                aVar3.f();
                bVar2.c(aVarGenerateDefaultLayoutParams);
                cVar.addView(aVar3, aVarGenerateDefaultLayoutParams);
            }
            if (bVar2.f1101a) {
                View hVar = new h(cVar.getContext());
                hVar.setId(num.intValue());
                c.a aVarGenerateDefaultLayoutParams2 = cVar.generateDefaultLayoutParams();
                bVar2.c(aVarGenerateDefaultLayoutParams2);
                cVar.addView(hVar, aVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public void b(g gVar) {
        int childCount = gVar.getChildCount();
        this.f1100a.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = gVar.getChildAt(i);
            g.a aVar = (g.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f1100a.containsKey(Integer.valueOf(id))) {
                    this.f1100a.put(Integer.valueOf(id), new b());
                }
                b bVar = this.f1100a.get(Integer.valueOf(id));
                if (childAt instanceof androidx.constraintlayout.widget.b) {
                    bVar.g((androidx.constraintlayout.widget.b) childAt, id, aVar);
                }
                bVar.f(id, aVar);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        b bVarD = d(context, Xml.asAttributeSet(xml));
                        if (name.equalsIgnoreCase("Guideline")) {
                            bVarD.f1101a = true;
                        }
                        this.f1100a.put(Integer.valueOf(bVarD.f1106d), bVarD);
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }
}
