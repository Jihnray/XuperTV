package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import n.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends ViewGroup {
    static final boolean ALLOWS_EMBEDDED = false;
    private static final boolean CACHE_MEASURED_DIMENSION = false;
    private static final boolean DEBUG = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-1.1.3";
    SparseArray<View> mChildrenByIds;
    private ArrayList<b> mConstraintHelpers;
    private f mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    private boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    n.g mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    private m.f mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOptimizationLevel;
    private final ArrayList<n.f> mVariableDimensionsWidgets;

    public static class a extends ViewGroup.MarginLayoutParams {
        public static final int BASELINE = 5;
        public static final int BOTTOM = 4;
        public static final int CHAIN_PACKED = 2;
        public static final int CHAIN_SPREAD = 0;
        public static final int CHAIN_SPREAD_INSIDE = 1;
        public static final int END = 7;
        public static final int HORIZONTAL = 0;
        public static final int LEFT = 1;
        public static final int MATCH_CONSTRAINT = 0;
        public static final int MATCH_CONSTRAINT_PERCENT = 2;
        public static final int MATCH_CONSTRAINT_SPREAD = 0;
        public static final int MATCH_CONSTRAINT_WRAP = 1;
        public static final int PARENT_ID = 0;
        public static final int RIGHT = 2;
        public static final int START = 6;
        public static final int TOP = 3;
        public static final int UNSET = -1;
        public static final int VERTICAL = 1;
        public int baselineToBaseline;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String dimensionRatio;
        int dimensionRatioSide;
        float dimensionRatioValue;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean helped;
        public float horizontalBias;
        public int horizontalChainStyle;
        boolean horizontalDimensionFixed;
        public float horizontalWeight;
        boolean isGuideline;
        boolean isHelper;
        boolean isInPlaceholder;
        public int leftToLeft;
        public int leftToRight;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        boolean needsBaseline;
        public int orientation;
        int resolveGoneLeftMargin;
        int resolveGoneRightMargin;
        int resolvedGuideBegin;
        int resolvedGuideEnd;
        float resolvedGuidePercent;
        float resolvedHorizontalBias;
        int resolvedLeftToLeft;
        int resolvedLeftToRight;
        int resolvedRightToLeft;
        int resolvedRightToRight;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        boolean verticalDimensionFixed;
        public float verticalWeight;
        n.f widget;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        private static class C0015a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f1097a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1097a = sparseIntArray;
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new n.f();
            this.helped = false;
            this.guideBegin = aVar.guideBegin;
            this.guideEnd = aVar.guideEnd;
            this.guidePercent = aVar.guidePercent;
            this.leftToLeft = aVar.leftToLeft;
            this.leftToRight = aVar.leftToRight;
            this.rightToLeft = aVar.rightToLeft;
            this.rightToRight = aVar.rightToRight;
            this.topToTop = aVar.topToTop;
            this.topToBottom = aVar.topToBottom;
            this.bottomToTop = aVar.bottomToTop;
            this.bottomToBottom = aVar.bottomToBottom;
            this.baselineToBaseline = aVar.baselineToBaseline;
            this.circleConstraint = aVar.circleConstraint;
            this.circleRadius = aVar.circleRadius;
            this.circleAngle = aVar.circleAngle;
            this.startToEnd = aVar.startToEnd;
            this.startToStart = aVar.startToStart;
            this.endToStart = aVar.endToStart;
            this.endToEnd = aVar.endToEnd;
            this.goneLeftMargin = aVar.goneLeftMargin;
            this.goneTopMargin = aVar.goneTopMargin;
            this.goneRightMargin = aVar.goneRightMargin;
            this.goneBottomMargin = aVar.goneBottomMargin;
            this.goneStartMargin = aVar.goneStartMargin;
            this.goneEndMargin = aVar.goneEndMargin;
            this.horizontalBias = aVar.horizontalBias;
            this.verticalBias = aVar.verticalBias;
            this.dimensionRatio = aVar.dimensionRatio;
            this.dimensionRatioValue = aVar.dimensionRatioValue;
            this.dimensionRatioSide = aVar.dimensionRatioSide;
            this.horizontalWeight = aVar.horizontalWeight;
            this.verticalWeight = aVar.verticalWeight;
            this.horizontalChainStyle = aVar.horizontalChainStyle;
            this.verticalChainStyle = aVar.verticalChainStyle;
            this.constrainedWidth = aVar.constrainedWidth;
            this.constrainedHeight = aVar.constrainedHeight;
            this.matchConstraintDefaultWidth = aVar.matchConstraintDefaultWidth;
            this.matchConstraintDefaultHeight = aVar.matchConstraintDefaultHeight;
            this.matchConstraintMinWidth = aVar.matchConstraintMinWidth;
            this.matchConstraintMaxWidth = aVar.matchConstraintMaxWidth;
            this.matchConstraintMinHeight = aVar.matchConstraintMinHeight;
            this.matchConstraintMaxHeight = aVar.matchConstraintMaxHeight;
            this.matchConstraintPercentWidth = aVar.matchConstraintPercentWidth;
            this.matchConstraintPercentHeight = aVar.matchConstraintPercentHeight;
            this.editorAbsoluteX = aVar.editorAbsoluteX;
            this.editorAbsoluteY = aVar.editorAbsoluteY;
            this.orientation = aVar.orientation;
            this.horizontalDimensionFixed = aVar.horizontalDimensionFixed;
            this.verticalDimensionFixed = aVar.verticalDimensionFixed;
            this.needsBaseline = aVar.needsBaseline;
            this.isGuideline = aVar.isGuideline;
            this.resolvedLeftToLeft = aVar.resolvedLeftToLeft;
            this.resolvedLeftToRight = aVar.resolvedLeftToRight;
            this.resolvedRightToLeft = aVar.resolvedRightToLeft;
            this.resolvedRightToRight = aVar.resolvedRightToRight;
            this.resolveGoneLeftMargin = aVar.resolveGoneLeftMargin;
            this.resolveGoneRightMargin = aVar.resolveGoneRightMargin;
            this.resolvedHorizontalBias = aVar.resolvedHorizontalBias;
            this.widget = aVar.widget;
        }

        public void validate() {
            this.isGuideline = false;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.constrainedWidth) {
                this.horizontalDimensionFixed = false;
                this.matchConstraintDefaultWidth = 1;
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.constrainedHeight) {
                this.verticalDimensionFixed = false;
                this.matchConstraintDefaultHeight = 1;
            }
            if (i == 0 || i == -1) {
                this.horizontalDimensionFixed = false;
                if (i == 0 && this.matchConstraintDefaultWidth == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.constrainedWidth = c.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.verticalDimensionFixed = false;
                if (i2 == 0 && this.matchConstraintDefaultHeight == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.constrainedHeight = c.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.guidePercent == -1.0f && this.guideBegin == -1 && this.guideEnd == -1) {
                return;
            }
            this.isGuideline = c.USE_CONSTRAINTS_HELPER;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            if (!(this.widget instanceof n.i)) {
                this.widget = new n.i();
            }
            ((n.i) this.widget).M0(this.orientation);
        }

        public void reset() {
            n.f fVar = this.widget;
            if (fVar != null) {
                fVar.Q();
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0048 */
        /* JADX WARN: Code duplicated, block: B:19:0x004f */
        /* JADX WARN: Code duplicated, block: B:22:0x0056 */
        /* JADX WARN: Code duplicated, block: B:25:0x005c */
        /* JADX WARN: Code duplicated, block: B:28:0x0062 */
        /* JADX WARN: Code duplicated, block: B:35:0x0078 */
        /* JADX WARN: Code duplicated, block: B:36:0x0080 */
        /* JADX WARN: Code duplicated, block: B:38:0x0084 */
        /* JADX WARN: Code duplicated, block: B:39:0x008b */
        /* JADX WARN: Code duplicated, block: B:41:0x008f */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            float f2;
            int i6;
            int i7;
            int i8 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i9 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i);
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolveGoneLeftMargin = this.goneLeftMargin;
            this.resolveGoneRightMargin = this.goneRightMargin;
            this.resolvedHorizontalBias = this.horizontalBias;
            this.resolvedGuideBegin = this.guideBegin;
            this.resolvedGuideEnd = this.guideEnd;
            this.resolvedGuidePercent = this.guidePercent;
            boolean z2 = false;
            if (1 == getLayoutDirection() ? c.USE_CONSTRAINTS_HELPER : false) {
                int i10 = this.startToEnd;
                if (i10 != -1) {
                    this.resolvedRightToLeft = i10;
                } else {
                    int i11 = this.startToStart;
                    if (i11 != -1) {
                        this.resolvedRightToRight = i11;
                    } else {
                        i2 = this.endToStart;
                        if (i2 != -1) {
                            this.resolvedLeftToRight = i2;
                            z2 = c.USE_CONSTRAINTS_HELPER;
                        }
                        i3 = this.endToEnd;
                        if (i3 != -1) {
                            this.resolvedLeftToLeft = i3;
                            z2 = c.USE_CONSTRAINTS_HELPER;
                        }
                        i4 = this.goneStartMargin;
                        if (i4 != -1) {
                            this.resolveGoneRightMargin = i4;
                        }
                        i5 = this.goneEndMargin;
                        if (i5 != -1) {
                            this.resolveGoneLeftMargin = i5;
                        }
                        if (z2) {
                            this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                        }
                        if (this.isGuideline && this.orientation == 1) {
                            f2 = this.guidePercent;
                            if (f2 != -1.0f) {
                                this.resolvedGuidePercent = 1.0f - f2;
                                this.resolvedGuideBegin = -1;
                                this.resolvedGuideEnd = -1;
                            } else {
                                i6 = this.guideBegin;
                                if (i6 != -1) {
                                    this.resolvedGuideEnd = i6;
                                    this.resolvedGuideBegin = -1;
                                    this.resolvedGuidePercent = -1.0f;
                                } else {
                                    i7 = this.guideEnd;
                                    if (i7 != -1) {
                                        this.resolvedGuideBegin = i7;
                                        this.resolvedGuideEnd = -1;
                                        this.resolvedGuidePercent = -1.0f;
                                    }
                                }
                            }
                        }
                    }
                }
                z2 = c.USE_CONSTRAINTS_HELPER;
                i2 = this.endToStart;
                if (i2 != -1) {
                    this.resolvedLeftToRight = i2;
                    z2 = c.USE_CONSTRAINTS_HELPER;
                }
                i3 = this.endToEnd;
                if (i3 != -1) {
                    this.resolvedLeftToLeft = i3;
                    z2 = c.USE_CONSTRAINTS_HELPER;
                }
                i4 = this.goneStartMargin;
                if (i4 != -1) {
                    this.resolveGoneRightMargin = i4;
                }
                i5 = this.goneEndMargin;
                if (i5 != -1) {
                    this.resolveGoneLeftMargin = i5;
                }
                if (z2) {
                    this.resolvedHorizontalBias = 1.0f - this.horizontalBias;
                }
                if (this.isGuideline) {
                    f2 = this.guidePercent;
                    if (f2 != -1.0f) {
                        this.resolvedGuidePercent = 1.0f - f2;
                        this.resolvedGuideBegin = -1;
                        this.resolvedGuideEnd = -1;
                    } else {
                        i6 = this.guideBegin;
                        if (i6 != -1) {
                            this.resolvedGuideEnd = i6;
                            this.resolvedGuideBegin = -1;
                            this.resolvedGuidePercent = -1.0f;
                        } else {
                            i7 = this.guideEnd;
                            if (i7 != -1) {
                                this.resolvedGuideBegin = i7;
                                this.resolvedGuideEnd = -1;
                                this.resolvedGuidePercent = -1.0f;
                            }
                        }
                    }
                }
            } else {
                int i12 = this.startToEnd;
                if (i12 != -1) {
                    this.resolvedLeftToRight = i12;
                }
                int i13 = this.startToStart;
                if (i13 != -1) {
                    this.resolvedLeftToLeft = i13;
                }
                int i14 = this.endToStart;
                if (i14 != -1) {
                    this.resolvedRightToLeft = i14;
                }
                int i15 = this.endToEnd;
                if (i15 != -1) {
                    this.resolvedRightToRight = i15;
                }
                int i16 = this.goneStartMargin;
                if (i16 != -1) {
                    this.resolveGoneLeftMargin = i16;
                }
                int i17 = this.goneEndMargin;
                if (i17 != -1) {
                    this.resolveGoneRightMargin = i17;
                }
            }
            if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
                int i18 = this.rightToLeft;
                if (i18 != -1) {
                    this.resolvedRightToLeft = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                    }
                } else {
                    int i19 = this.rightToRight;
                    if (i19 != -1) {
                        this.resolvedRightToRight = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                        }
                    }
                }
                int i20 = this.leftToLeft;
                if (i20 != -1) {
                    this.resolvedLeftToLeft = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                    return;
                }
                int i21 = this.leftToRight;
                if (i21 != -1) {
                    this.resolvedLeftToRight = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                }
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            int i;
            super(context, attributeSet);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new n.f();
            this.helped = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f1086a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = C0015a.f1097a.get(index);
                switch (i3) {
                    case 1:
                        this.orientation = typedArrayObtainStyledAttributes.getInt(index, this.orientation);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.circleConstraint);
                        this.circleConstraint = resourceId;
                        if (resourceId == -1) {
                            this.circleConstraint = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.circleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.circleRadius);
                        break;
                    case 4:
                        float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.circleAngle) % 360.0f;
                        this.circleAngle = f2;
                        if (f2 < 0.0f) {
                            this.circleAngle = (360.0f - f2) % 360.0f;
                        }
                        break;
                    case 5:
                        this.guideBegin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideBegin);
                        break;
                    case 6:
                        this.guideEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideEnd);
                        break;
                    case 7:
                        this.guidePercent = typedArrayObtainStyledAttributes.getFloat(index, this.guidePercent);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToLeft);
                        this.leftToLeft = resourceId2;
                        if (resourceId2 == -1) {
                            this.leftToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToRight);
                        this.leftToRight = resourceId3;
                        if (resourceId3 == -1) {
                            this.leftToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToLeft);
                        this.rightToLeft = resourceId4;
                        if (resourceId4 == -1) {
                            this.rightToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToRight);
                        this.rightToRight = resourceId5;
                        if (resourceId5 == -1) {
                            this.rightToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToTop);
                        this.topToTop = resourceId6;
                        if (resourceId6 == -1) {
                            this.topToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToBottom);
                        this.topToBottom = resourceId7;
                        if (resourceId7 == -1) {
                            this.topToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToTop);
                        this.bottomToTop = resourceId8;
                        if (resourceId8 == -1) {
                            this.bottomToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToBottom);
                        this.bottomToBottom = resourceId9;
                        if (resourceId9 == -1) {
                            this.bottomToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.baselineToBaseline);
                        this.baselineToBaseline = resourceId10;
                        if (resourceId10 == -1) {
                            this.baselineToBaseline = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToEnd);
                        this.startToEnd = resourceId11;
                        if (resourceId11 == -1) {
                            this.startToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToStart);
                        this.startToStart = resourceId12;
                        if (resourceId12 == -1) {
                            this.startToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToStart);
                        this.endToStart = resourceId13;
                        if (resourceId13 == -1) {
                            this.endToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToEnd);
                        this.endToEnd = resourceId14;
                        if (resourceId14 == -1) {
                            this.endToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.goneLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneLeftMargin);
                        break;
                    case 22:
                        this.goneTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneTopMargin);
                        break;
                    case 23:
                        this.goneRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneRightMargin);
                        break;
                    case 24:
                        this.goneBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBottomMargin);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModePopupWindowStyle /* 25 */:
                        this.goneStartMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneStartMargin);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModeSelectAllDrawable /* 26 */:
                        this.goneEndMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneEndMargin);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModeShareDrawable /* 27 */:
                        this.constrainedWidth = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedWidth);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModeSplitBackground /* 28 */:
                        this.constrainedHeight = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedHeight);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModeStyle /* 29 */:
                        this.horizontalBias = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalBias);
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionModeTheme /* 30 */:
                        this.verticalBias = typedArrayObtainStyledAttributes.getFloat(index, this.verticalBias);
                        break;
                    case 31:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.matchConstraintDefaultWidth = i4;
                        if (i4 == 1) {
                            Log.e(c.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.matchConstraintDefaultHeight = i5;
                        if (i5 == 1) {
                            Log.e(c.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_actionOverflowMenuStyle /* 33 */:
                        try {
                            this.matchConstraintMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinWidth);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinWidth) == -2) {
                                this.matchConstraintMinWidth = -2;
                            }
                        }
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_activityChooserViewStyle /* 34 */:
                        try {
                            this.matchConstraintMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxWidth);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxWidth) == -2) {
                                this.matchConstraintMaxWidth = -2;
                            }
                        }
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 35 */:
                        this.matchConstraintPercentWidth = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentWidth));
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogCenterButtons /* 36 */:
                        try {
                            this.matchConstraintMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinHeight);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinHeight) == -2) {
                                this.matchConstraintMinHeight = -2;
                            }
                        }
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogStyle /* 37 */:
                        try {
                            this.matchConstraintMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxHeight);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxHeight) == -2) {
                                this.matchConstraintMaxHeight = -2;
                            }
                        }
                        break;
                    case androidx.appcompat.R$styleable.AppCompatTheme_alertDialogTheme /* 38 */:
                        this.matchConstraintPercentHeight = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentHeight));
                        break;
                    default:
                        switch (i3) {
                            case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 44 */:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.dimensionRatio = string;
                                this.dimensionRatioValue = Float.NaN;
                                this.dimensionRatioSide = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.dimensionRatio.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.dimensionRatio.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.dimensionRatioSide = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.dimensionRatioSide = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.dimensionRatio.indexOf(58);
                                    try {
                                        if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
                                            String strSubstring2 = this.dimensionRatio.substring(i, iIndexOf2);
                                            String strSubstring3 = this.dimensionRatio.substring(iIndexOf2 + 1);
                                            if (strSubstring2.length() > 0 && strSubstring3.length() > 0) {
                                                float f3 = Float.parseFloat(strSubstring2);
                                                float f4 = Float.parseFloat(strSubstring3);
                                                if (f3 > 0.0f && f4 > 0.0f) {
                                                    if (this.dimensionRatioSide == 1) {
                                                        this.dimensionRatioValue = Math.abs(f4 / f3);
                                                    } else {
                                                        this.dimensionRatioValue = Math.abs(f3 / f4);
                                                    }
                                                }
                                            }
                                        } else {
                                            String strSubstring4 = this.dimensionRatio.substring(i);
                                            if (strSubstring4.length() > 0) {
                                                this.dimensionRatioValue = Float.parseFloat(strSubstring4);
                                            }
                                        }
                                    } catch (NumberFormatException unused5) {
                                    }
                                }
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_buttonBarStyle /* 45 */:
                                this.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalWeight);
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_buttonStyle /* 46 */:
                                this.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.verticalWeight);
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                                this.horizontalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_checkboxStyle /* 48 */:
                                this.verticalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_checkedTextViewStyle /* 49 */:
                                this.editorAbsoluteX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteX);
                                break;
                            case androidx.appcompat.R$styleable.AppCompatTheme_colorAccent /* 50 */:
                                this.editorAbsoluteY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteY);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            validate();
        }

        public a(int i, int i2) {
            super(i, i2);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new n.f();
            this.helped = false;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.circleRadius = 0;
            this.circleAngle = 0.0f;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatio = null;
            this.dimensionRatioValue = 0.0f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.horizontalChainStyle = 0;
            this.verticalChainStyle = 0;
            this.matchConstraintDefaultWidth = 0;
            this.matchConstraintDefaultHeight = 0;
            this.matchConstraintMinWidth = 0;
            this.matchConstraintMinHeight = 0;
            this.matchConstraintMaxWidth = 0;
            this.matchConstraintMaxHeight = 0;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.constrainedWidth = false;
            this.constrainedHeight = false;
            this.horizontalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.verticalDimensionFixed = c.USE_CONSTRAINTS_HELPER;
            this.needsBaseline = false;
            this.isGuideline = false;
            this.isHelper = false;
            this.isInPlaceholder = false;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new n.f();
            this.helped = false;
        }
    }

    public c(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(null);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private final n.f getTargetWidget(int i) {
        if (i == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((a) viewFindViewById.getLayoutParams()).widget;
    }

    private void init(AttributeSet attributeSet) {
        this.mLayoutWidget.W(this);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f1086a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        f fVar = new f();
                        this.mConstraintSet = fVar;
                        fVar.e(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.d1(this.mOptimizationLevel);
    }

    private void internalMeasureChildren(int i, int i2) {
        boolean z2;
        boolean z3;
        int baseline;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z5;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                n.f fVar = aVar.widget;
                if (!aVar.isGuideline && !aVar.isHelper) {
                    fVar.x0(childAt.getVisibility());
                    int measuredWidth = ((ViewGroup.MarginLayoutParams) aVar).width;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).height;
                    boolean z6 = aVar.horizontalDimensionFixed;
                    if ((z6 || (z5 = aVar.verticalDimensionFixed) || (!z6 && aVar.matchConstraintDefaultWidth == 1) || measuredWidth == -1 || (!z5 && (aVar.matchConstraintDefaultHeight == 1 || measuredHeight == -1))) ? USE_CONSTRAINTS_HELPER : false) {
                        if (measuredWidth == 0) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -2);
                            z2 = USE_CONSTRAINTS_HELPER;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -1);
                            z2 = false;
                        } else {
                            z2 = measuredWidth == -2 ? USE_CONSTRAINTS_HELPER : false;
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
                            z3 = USE_CONSTRAINTS_HELPER;
                        } else if (measuredHeight == -1) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -1);
                            z3 = false;
                        } else {
                            z3 = measuredHeight == -2 ? USE_CONSTRAINTS_HELPER : false;
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, measuredHeight);
                        }
                        childAt.measure(childMeasureSpec, childMeasureSpec2);
                        fVar.z0(measuredWidth == -2 ? USE_CONSTRAINTS_HELPER : false);
                        fVar.c0(measuredHeight == -2 ? USE_CONSTRAINTS_HELPER : false);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                    fVar.y0(measuredWidth);
                    fVar.b0(measuredHeight);
                    if (z2) {
                        fVar.B0(measuredWidth);
                    }
                    if (z3) {
                        fVar.A0(measuredHeight);
                    }
                    if (aVar.needsBaseline && (baseline = childAt.getBaseline()) != -1) {
                        fVar.V(baseline);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x029b */
    private void internalMeasureDimensions(int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        int childMeasureSpec;
        int i5;
        boolean z3;
        int i6;
        int childMeasureSpec2;
        int baseline;
        int baseline2;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            i3 = 8;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                n.f fVar = aVar.widget;
                if (!aVar.isGuideline && !aVar.isHelper) {
                    fVar.x0(childAt.getVisibility());
                    int i8 = ((ViewGroup.MarginLayoutParams) aVar).width;
                    int i9 = ((ViewGroup.MarginLayoutParams) aVar).height;
                    if (i8 == 0 || i9 == 0) {
                        fVar.x().c();
                        fVar.w().c();
                    } else {
                        boolean z5 = i8 == -2 ? USE_CONSTRAINTS_HELPER : false;
                        int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i, paddingLeft, i8);
                        boolean z6 = i9 == -2 ? USE_CONSTRAINTS_HELPER : false;
                        childAt.measure(childMeasureSpec3, ViewGroup.getChildMeasureSpec(i2, paddingTop, i9));
                        fVar.z0(i8 == -2 ? USE_CONSTRAINTS_HELPER : false);
                        fVar.c0(i9 == -2 ? USE_CONSTRAINTS_HELPER : false);
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        fVar.y0(measuredWidth);
                        fVar.b0(measuredHeight);
                        if (z5) {
                            fVar.B0(measuredWidth);
                        }
                        if (z6) {
                            fVar.A0(measuredHeight);
                        }
                        if (aVar.needsBaseline && (baseline2 = childAt.getBaseline()) != -1) {
                            fVar.V(baseline2);
                        }
                        if (aVar.horizontalDimensionFixed && aVar.verticalDimensionFixed) {
                            fVar.x().h(measuredWidth);
                            fVar.w().h(measuredHeight);
                        }
                    }
                }
            }
            i7++;
        }
        this.mLayoutWidget.f1();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() == i3) {
                i4 = childCount;
            } else {
                a aVar2 = (a) childAt2.getLayoutParams();
                n.f fVar2 = aVar2.widget;
                if (aVar2.isGuideline || aVar2.isHelper) {
                    i4 = childCount;
                } else {
                    fVar2.x0(childAt2.getVisibility());
                    int iK = ((ViewGroup.MarginLayoutParams) aVar2).width;
                    int i11 = ((ViewGroup.MarginLayoutParams) aVar2).height;
                    if (iK == 0 || i11 == 0) {
                        n.e.d dVar = n.e.d.b;
                        m mVarF = fVar2.h(dVar).f();
                        n.e.d dVar2 = n.e.d.d;
                        m mVarF2 = fVar2.h(dVar2).f();
                        boolean z7 = (fVar2.h(dVar).i() == null || fVar2.h(dVar2).i() == null) ? false : USE_CONSTRAINTS_HELPER;
                        n.e.d dVar3 = n.e.d.c;
                        m mVarF3 = fVar2.h(dVar3).f();
                        n.e.d dVar4 = n.e.d.e;
                        m mVarF4 = fVar2.h(dVar4).f();
                        boolean z8 = (fVar2.h(dVar3).i() == null || fVar2.h(dVar4).i() == null) ? false : USE_CONSTRAINTS_HELPER;
                        if (iK == 0 && i11 == 0 && z7 && z8) {
                            i4 = childCount;
                        } else {
                            n.f.b bVarS = this.mLayoutWidget.s();
                            n.f.b bVar = n.f.b.b;
                            i4 = childCount;
                            boolean z9 = bVarS != bVar ? USE_CONSTRAINTS_HELPER : false;
                            boolean z10 = this.mLayoutWidget.B() != bVar ? USE_CONSTRAINTS_HELPER : false;
                            if (!z9) {
                                fVar2.x().c();
                            }
                            if (!z10) {
                                fVar2.w().c();
                            }
                            if (iK == 0) {
                                if (z9 && fVar2.P() && z7 && mVarF.d() && mVarF2.d()) {
                                    iK = (int) (mVarF2.k() - mVarF.k());
                                    fVar2.x().h(iK);
                                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, iK);
                                    z2 = false;
                                } else {
                                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -2);
                                    z2 = USE_CONSTRAINTS_HELPER;
                                    z9 = false;
                                }
                            } else if (iK == -1) {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -1);
                                z2 = false;
                            } else {
                                z2 = iK == -2 ? USE_CONSTRAINTS_HELPER : false;
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, iK);
                            }
                            if (i11 == 0) {
                                if (z10 && fVar2.O() && z8 && mVarF3.d() && mVarF4.d()) {
                                    int iK2 = (int) (mVarF4.k() - mVarF3.k());
                                    fVar2.w().h(iK2);
                                    i6 = iK2;
                                    z3 = false;
                                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, iK2);
                                    i5 = -2;
                                } else {
                                    i5 = -2;
                                    int childMeasureSpec4 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
                                    i6 = i11;
                                    z3 = USE_CONSTRAINTS_HELPER;
                                    childMeasureSpec2 = childMeasureSpec4;
                                    z10 = false;
                                }
                            } else if (i11 == -1) {
                                i6 = i11;
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -1);
                                i5 = -2;
                                z3 = false;
                            } else {
                                i5 = -2;
                                z3 = i11 == -2 ? USE_CONSTRAINTS_HELPER : false;
                                i6 = i11;
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, i11);
                            }
                            childAt2.measure(childMeasureSpec, childMeasureSpec2);
                            fVar2.z0(iK == i5 ? USE_CONSTRAINTS_HELPER : false);
                            fVar2.c0(i6 == i5 ? USE_CONSTRAINTS_HELPER : false);
                            int measuredWidth2 = childAt2.getMeasuredWidth();
                            int measuredHeight2 = childAt2.getMeasuredHeight();
                            fVar2.y0(measuredWidth2);
                            fVar2.b0(measuredHeight2);
                            if (z2) {
                                fVar2.B0(measuredWidth2);
                            }
                            if (z3) {
                                fVar2.A0(measuredHeight2);
                            }
                            if (z9) {
                                fVar2.x().h(measuredWidth2);
                            } else {
                                fVar2.x().g();
                            }
                            if (z10) {
                                fVar2.w().h(measuredHeight2);
                            } else {
                                fVar2.w().g();
                            }
                            if (aVar2.needsBaseline && (baseline = childAt2.getBaseline()) != -1) {
                                fVar2.V(baseline);
                            }
                        }
                    } else {
                        i4 = childCount;
                    }
                }
            }
            i10++;
            childCount = i4;
            i3 = 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [android.view.View, android.view.ViewGroup, androidx.constraintlayout.widget.c] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v32 */
    private void setChildrenConstraints() {
        float f2;
        int i;
        int i2;
        n.f targetWidget;
        n.f targetWidget2;
        n.f targetWidget3;
        n.f targetWidget4;
        int i3;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        ?? r3 = 0;
        if (zIsInEditMode) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).X(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            n.f viewWidget = getViewWidget(getChildAt(i5));
            if (viewWidget != null) {
                viewWidget.Q();
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof g)) {
                    this.mConstraintSet = ((g) childAt2).getConstraintSet();
                }
            }
        }
        f fVar = this.mConstraintSet;
        if (fVar != null) {
            fVar.a(this);
        }
        this.mLayoutWidget.M0();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).e(this);
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt3 = getChildAt(i8);
            if (childAt3 instanceof i) {
                ((i) childAt3).b(this);
            }
        }
        int i9 = 0;
        while (i9 < childCount) {
            View childAt4 = getChildAt(i9);
            n.f viewWidget2 = getViewWidget(childAt4);
            if (viewWidget2 != null) {
                a aVar = (a) childAt4.getLayoutParams();
                aVar.validate();
                if (aVar.helped) {
                    aVar.helped = r3;
                } else if (zIsInEditMode) {
                    try {
                        String resourceName2 = getResources().getResourceName(childAt4.getId());
                        setDesignInformation(r3, resourceName2, Integer.valueOf(childAt4.getId()));
                        getTargetWidget(childAt4.getId()).X(resourceName2.substring(resourceName2.indexOf("id/") + 3));
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                viewWidget2.x0(childAt4.getVisibility());
                if (aVar.isInPlaceholder) {
                    viewWidget2.x0(8);
                }
                viewWidget2.W(childAt4);
                this.mLayoutWidget.I0(viewWidget2);
                if (!aVar.verticalDimensionFixed || !aVar.horizontalDimensionFixed) {
                    this.mVariableDimensionsWidgets.add(viewWidget2);
                }
                if (aVar.isGuideline) {
                    n.i iVar = (n.i) viewWidget2;
                    int i10 = aVar.resolvedGuideBegin;
                    int i11 = aVar.resolvedGuideEnd;
                    float f3 = aVar.resolvedGuidePercent;
                    if (f3 != -1.0f) {
                        iVar.L0(f3);
                    } else if (i10 != -1) {
                        iVar.J0(i10);
                    } else if (i11 != -1) {
                        iVar.K0(i11);
                    }
                } else if (aVar.leftToLeft != -1 || aVar.leftToRight != -1 || aVar.rightToLeft != -1 || aVar.rightToRight != -1 || aVar.startToStart != -1 || aVar.startToEnd != -1 || aVar.endToStart != -1 || aVar.endToEnd != -1 || aVar.topToTop != -1 || aVar.topToBottom != -1 || aVar.bottomToTop != -1 || aVar.bottomToBottom != -1 || aVar.baselineToBaseline != -1 || aVar.editorAbsoluteX != -1 || aVar.editorAbsoluteY != -1 || aVar.circleConstraint != -1 || ((ViewGroup.MarginLayoutParams) aVar).width == -1 || ((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                    int i12 = aVar.resolvedLeftToLeft;
                    int i13 = aVar.resolvedLeftToRight;
                    int i14 = aVar.resolvedRightToLeft;
                    int i15 = aVar.resolvedRightToRight;
                    int i16 = aVar.resolveGoneLeftMargin;
                    int i17 = aVar.resolveGoneRightMargin;
                    float f4 = aVar.resolvedHorizontalBias;
                    int i18 = aVar.circleConstraint;
                    if (i18 != -1) {
                        n.f targetWidget5 = getTargetWidget(i18);
                        if (targetWidget5 != null) {
                            viewWidget2.f(targetWidget5, aVar.circleAngle, aVar.circleRadius);
                        }
                    } else {
                        if (i12 != -1) {
                            n.f targetWidget6 = getTargetWidget(i12);
                            if (targetWidget6 != null) {
                                n.e.d dVar = n.e.d.b;
                                f2 = f4;
                                i = i17;
                                i2 = i15;
                                viewWidget2.J(dVar, targetWidget6, dVar, ((ViewGroup.MarginLayoutParams) aVar).leftMargin, i16);
                            } else {
                                f2 = f4;
                                i = i17;
                                i2 = i15;
                            }
                        } else {
                            f2 = f4;
                            i = i17;
                            i2 = i15;
                            if (i13 != -1 && (targetWidget = getTargetWidget(i13)) != null) {
                                viewWidget2.J(n.e.d.b, targetWidget, n.e.d.d, ((ViewGroup.MarginLayoutParams) aVar).leftMargin, i16);
                            }
                        }
                        if (i14 != -1) {
                            n.f targetWidget7 = getTargetWidget(i14);
                            if (targetWidget7 != null) {
                                viewWidget2.J(n.e.d.d, targetWidget7, n.e.d.b, ((ViewGroup.MarginLayoutParams) aVar).rightMargin, i);
                            }
                        } else {
                            int i19 = i2;
                            if (i19 != -1 && (targetWidget2 = getTargetWidget(i19)) != null) {
                                n.e.d dVar2 = n.e.d.d;
                                viewWidget2.J(dVar2, targetWidget2, dVar2, ((ViewGroup.MarginLayoutParams) aVar).rightMargin, i);
                            }
                        }
                        int i20 = aVar.topToTop;
                        if (i20 != -1) {
                            n.f targetWidget8 = getTargetWidget(i20);
                            if (targetWidget8 != null) {
                                n.e.d dVar3 = n.e.d.c;
                                viewWidget2.J(dVar3, targetWidget8, dVar3, ((ViewGroup.MarginLayoutParams) aVar).topMargin, aVar.goneTopMargin);
                            }
                        } else {
                            int i21 = aVar.topToBottom;
                            if (i21 != -1 && (targetWidget3 = getTargetWidget(i21)) != null) {
                                viewWidget2.J(n.e.d.c, targetWidget3, n.e.d.e, ((ViewGroup.MarginLayoutParams) aVar).topMargin, aVar.goneTopMargin);
                            }
                        }
                        int i22 = aVar.bottomToTop;
                        if (i22 != -1) {
                            n.f targetWidget9 = getTargetWidget(i22);
                            if (targetWidget9 != null) {
                                viewWidget2.J(n.e.d.e, targetWidget9, n.e.d.c, ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, aVar.goneBottomMargin);
                            }
                        } else {
                            int i23 = aVar.bottomToBottom;
                            if (i23 != -1 && (targetWidget4 = getTargetWidget(i23)) != null) {
                                n.e.d dVar4 = n.e.d.e;
                                viewWidget2.J(dVar4, targetWidget4, dVar4, ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, aVar.goneBottomMargin);
                            }
                        }
                        int i24 = aVar.baselineToBaseline;
                        if (i24 != -1) {
                            View view = this.mChildrenByIds.get(i24);
                            n.f targetWidget10 = getTargetWidget(aVar.baselineToBaseline);
                            if (targetWidget10 != null && view != null && (view.getLayoutParams() instanceof a)) {
                                a aVar2 = (a) view.getLayoutParams();
                                aVar.needsBaseline = USE_CONSTRAINTS_HELPER;
                                aVar2.needsBaseline = USE_CONSTRAINTS_HELPER;
                                n.e.d dVar5 = n.e.d.f;
                                viewWidget2.h(dVar5).a(targetWidget10.h(dVar5), 0, -1, n.e.c.b, 0, USE_CONSTRAINTS_HELPER);
                                viewWidget2.h(n.e.d.c).m();
                                viewWidget2.h(n.e.d.e).m();
                            }
                        }
                        if (f2 >= 0.0f && f2 != 0.5f) {
                            viewWidget2.d0(f2);
                        }
                        float f5 = aVar.verticalBias;
                        if (f5 >= 0.0f && f5 != 0.5f) {
                            viewWidget2.r0(f5);
                        }
                    }
                    if (zIsInEditMode && ((i3 = aVar.editorAbsoluteX) != -1 || aVar.editorAbsoluteY != -1)) {
                        viewWidget2.o0(i3, aVar.editorAbsoluteY);
                    }
                    if (aVar.horizontalDimensionFixed) {
                        viewWidget2.g0(n.f.b.a);
                        viewWidget2.y0(((ViewGroup.MarginLayoutParams) aVar).width);
                    } else if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                        viewWidget2.g0(n.f.b.d);
                        viewWidget2.h(n.e.d.b).e = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                        viewWidget2.h(n.e.d.d).e = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    } else {
                        viewWidget2.g0(n.f.b.c);
                        viewWidget2.y0(0);
                    }
                    if (aVar.verticalDimensionFixed) {
                        r3 = 0;
                        viewWidget2.u0(n.f.b.a);
                        viewWidget2.b0(((ViewGroup.MarginLayoutParams) aVar).height);
                    } else if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                        viewWidget2.u0(n.f.b.d);
                        viewWidget2.h(n.e.d.c).e = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        viewWidget2.h(n.e.d.e).e = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        r3 = 0;
                    } else {
                        viewWidget2.u0(n.f.b.c);
                        r3 = 0;
                        viewWidget2.b0(0);
                    }
                    String str = aVar.dimensionRatio;
                    if (str != null) {
                        viewWidget2.Y(str);
                    }
                    viewWidget2.i0(aVar.horizontalWeight);
                    viewWidget2.w0(aVar.verticalWeight);
                    viewWidget2.e0(aVar.horizontalChainStyle);
                    viewWidget2.s0(aVar.verticalChainStyle);
                    viewWidget2.h0(aVar.matchConstraintDefaultWidth, aVar.matchConstraintMinWidth, aVar.matchConstraintMaxWidth, aVar.matchConstraintPercentWidth);
                    viewWidget2.v0(aVar.matchConstraintDefaultHeight, aVar.matchConstraintMinHeight, aVar.matchConstraintMaxHeight, aVar.matchConstraintPercentHeight);
                }
            }
            i9++;
            r3 = r3;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public void fillMetrics(m.f fVar) {
        this.mLayoutWidget.R0(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public Object getDesignInformation(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.S0();
    }

    public View getViewById(int i) {
        return this.mChildrenByIds.get(i);
    }

    public final n.f getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).widget;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0117 */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z5;
        int i3;
        int i4;
        int baseline;
        int i5;
        c cVar = this;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        cVar.mLayoutWidget.C0(paddingLeft);
        cVar.mLayoutWidget.D0(paddingTop);
        cVar.mLayoutWidget.k0(cVar.mMaxWidth);
        cVar.mLayoutWidget.j0(cVar.mMaxHeight);
        int iCombineMeasuredStates = 0;
        cVar.mLayoutWidget.e1(getLayoutDirection() == 1 ? USE_CONSTRAINTS_HELPER : false);
        setSelfDimensionBehaviour(i, i2);
        int iD = cVar.mLayoutWidget.D();
        int iR = cVar.mLayoutWidget.r();
        if (cVar.mDirtyHierarchy) {
            cVar.mDirtyHierarchy = false;
            updateHierarchy();
            z2 = USE_CONSTRAINTS_HELPER;
        } else {
            z2 = false;
        }
        boolean z6 = (cVar.mOptimizationLevel & 8) == 8 ? USE_CONSTRAINTS_HELPER : false;
        if (z6) {
            cVar.mLayoutWidget.b1();
            cVar.mLayoutWidget.Z0(iD, iR);
            internalMeasureDimensions(i, i2);
        } else {
            internalMeasureChildren(i, i2);
        }
        updatePostMeasures();
        if (getChildCount() > 0 && z2) {
            n.a.a(cVar.mLayoutWidget);
        }
        n.g gVar = cVar.mLayoutWidget;
        if (gVar.I0) {
            if (gVar.J0 && mode == Integer.MIN_VALUE) {
                int i6 = gVar.L0;
                if (i6 < size) {
                    gVar.y0(i6);
                }
                cVar.mLayoutWidget.g0(n.f.b.a);
            }
            n.g gVar2 = cVar.mLayoutWidget;
            if (gVar2.K0 && mode2 == Integer.MIN_VALUE) {
                int i7 = gVar2.M0;
                if (i7 < size2) {
                    gVar2.b0(i7);
                }
                cVar.mLayoutWidget.u0(n.f.b.a);
            }
        }
        if ((cVar.mOptimizationLevel & 32) == 32) {
            int iD2 = cVar.mLayoutWidget.D();
            int iR2 = cVar.mLayoutWidget.r();
            if (cVar.mLastMeasureWidth != iD2 && mode == 1073741824) {
                n.a.i(cVar.mLayoutWidget.H0, 0, iD2);
            }
            if (cVar.mLastMeasureHeight != iR2 && mode2 == 1073741824) {
                n.a.i(cVar.mLayoutWidget.H0, 1, iR2);
            }
            n.g gVar3 = cVar.mLayoutWidget;
            if (!gVar3.J0 || gVar3.L0 <= size) {
                iCombineMeasuredStates = 0;
            } else {
                iCombineMeasuredStates = 0;
                n.a.i(gVar3.H0, 0, size);
            }
            n.g gVar4 = cVar.mLayoutWidget;
            if (gVar4.K0 && gVar4.M0 > size2) {
                n.a.i(gVar4.H0, 1, size2);
            }
        }
        if (getChildCount() > 0) {
            cVar.solveLinearSystem("First pass");
        }
        int size3 = cVar.mVariableDimensionsWidgets.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size3 > 0) {
            n.f.b bVarS = cVar.mLayoutWidget.s();
            n.f.b bVar = n.f.b.b;
            boolean z7 = bVarS == bVar ? USE_CONSTRAINTS_HELPER : false;
            boolean z8 = cVar.mLayoutWidget.B() == bVar ? USE_CONSTRAINTS_HELPER : false;
            int iMax = Math.max(cVar.mLayoutWidget.D(), cVar.mMinWidth);
            int iMax2 = Math.max(cVar.mLayoutWidget.r(), cVar.mMinHeight);
            int iMax3 = iMax;
            int i8 = 0;
            boolean z9 = false;
            while (i8 < size3) {
                n.f fVar = cVar.mVariableDimensionsWidgets.get(i8);
                int i9 = size3;
                View view = (View) fVar.m();
                if (view == null) {
                    i4 = iD;
                    i3 = iR;
                } else {
                    i3 = iR;
                    a aVar = (a) view.getLayoutParams();
                    i4 = iD;
                    if (!aVar.isHelper && !aVar.isGuideline && view.getVisibility() != 8 && (!z6 || !fVar.x().d() || !fVar.w().d())) {
                        int i10 = ((ViewGroup.MarginLayoutParams) aVar).width;
                        int childMeasureSpec = (i10 == -2 && aVar.horizontalDimensionFixed) ? ViewGroup.getChildMeasureSpec(i, paddingRight, i10) : View.MeasureSpec.makeMeasureSpec(fVar.D(), 1073741824);
                        int i11 = ((ViewGroup.MarginLayoutParams) aVar).height;
                        view.measure(childMeasureSpec, (i11 == -2 && aVar.verticalDimensionFixed) ? ViewGroup.getChildMeasureSpec(i2, paddingBottom, i11) : View.MeasureSpec.makeMeasureSpec(fVar.r(), 1073741824));
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        if (measuredWidth != fVar.D()) {
                            fVar.y0(measuredWidth);
                            if (z6) {
                                fVar.x().h(measuredWidth);
                            }
                            if (z7) {
                                i5 = iMax3;
                                if (fVar.y() > i5) {
                                    iMax3 = Math.max(i5, fVar.y() + fVar.h(n.e.d.d).d());
                                }
                                z9 = USE_CONSTRAINTS_HELPER;
                            } else {
                                i5 = iMax3;
                            }
                            iMax3 = i5;
                            z9 = USE_CONSTRAINTS_HELPER;
                        }
                        if (measuredHeight != fVar.r()) {
                            fVar.b0(measuredHeight);
                            if (z6) {
                                fVar.w().h(measuredHeight);
                            }
                            if (z8 && fVar.l() > iMax2) {
                                iMax2 = Math.max(iMax2, fVar.l() + fVar.h(n.e.d.e).d());
                            }
                            z9 = USE_CONSTRAINTS_HELPER;
                        }
                        if (aVar.needsBaseline && (baseline = view.getBaseline()) != -1 && baseline != fVar.j()) {
                            fVar.V(baseline);
                            z9 = USE_CONSTRAINTS_HELPER;
                        }
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    }
                    i8++;
                    cVar = this;
                    iD = i4;
                    size3 = i9;
                    iR = i3;
                }
                iMax3 = iMax3;
                i8++;
                cVar = this;
                iD = i4;
                size3 = i9;
                iR = i3;
            }
            int i12 = size3;
            int i13 = iD;
            int i14 = iR;
            int i15 = iMax3;
            cVar = this;
            if (z9) {
                cVar.mLayoutWidget.y0(i13);
                cVar.mLayoutWidget.b0(i14);
                if (z6) {
                    cVar.mLayoutWidget.f1();
                }
                cVar.solveLinearSystem("2nd pass");
                if (cVar.mLayoutWidget.D() < i15) {
                    cVar.mLayoutWidget.y0(i15);
                    z3 = USE_CONSTRAINTS_HELPER;
                } else {
                    z3 = false;
                }
                if (cVar.mLayoutWidget.r() < iMax2) {
                    cVar.mLayoutWidget.b0(iMax2);
                    z5 = USE_CONSTRAINTS_HELPER;
                } else {
                    z5 = z3;
                }
                if (z5) {
                    cVar.solveLinearSystem("3rd pass");
                }
            }
            for (int i16 = 0; i16 < i12; i16++) {
                n.f fVar2 = cVar.mVariableDimensionsWidgets.get(i16);
                View view2 = (View) fVar2.m();
                if (view2 != null && (view2.getMeasuredWidth() != fVar2.D() || view2.getMeasuredHeight() != fVar2.r())) {
                    if (fVar2.C() != 8) {
                        view2.measure(View.MeasureSpec.makeMeasureSpec(fVar2.D(), 1073741824), View.MeasureSpec.makeMeasureSpec(fVar2.r(), 1073741824));
                    }
                }
            }
        } else {
            iCombineMeasuredStates = 0;
        }
        int iD3 = cVar.mLayoutWidget.D() + paddingRight;
        int iR3 = cVar.mLayoutWidget.r() + paddingBottom;
        int iResolveSizeAndState = View.resolveSizeAndState(iD3, i, iCombineMeasuredStates);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iR3, i2, iCombineMeasuredStates << 16) & 16777215;
        int iMin = Math.min(cVar.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(cVar.mMaxHeight, iResolveSizeAndState2);
        if (cVar.mLayoutWidget.W0()) {
            iMin |= 16777216;
        }
        if (cVar.mLayoutWidget.U0()) {
            iMin2 |= 16777216;
        }
        cVar.setMeasuredDimension(iMin, iMin2);
        cVar.mLastMeasureWidth = iMin;
        cVar.mLastMeasureHeight = iMin2;
    }

    public void setConstraintSet(f fVar) {
        this.mConstraintSet = fVar;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.View
    public void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i;
        requestLayout();
    }

    public void setOptimizationLevel(int i) {
        this.mLayoutWidget.d1(i);
    }

    protected void solveLinearSystem(String str) {
        this.mLayoutWidget.K0();
    }

    private void setSelfDimensionBehaviour(int i, int i2) {
        int iMin;
        n.f.b bVar;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        n.f.b bVar2 = n.f.b.a;
        getLayoutParams();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    bVar = bVar2;
                } else {
                    iMin = Math.min(this.mMaxWidth, size) - paddingLeft;
                    bVar = bVar2;
                }
            } else {
                bVar = n.f.b.b;
            }
            iMin = 0;
        } else {
            iMin = size;
            bVar = n.f.b.b;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    size2 = Math.min(this.mMaxHeight, size2) - paddingTop;
                }
            } else {
                bVar2 = n.f.b.b;
            }
            size2 = 0;
        } else {
            bVar2 = n.f.b.b;
        }
        this.mLayoutWidget.m0(0);
        this.mLayoutWidget.l0(0);
        this.mLayoutWidget.g0(bVar);
        this.mLayoutWidget.y0(iMin);
        this.mLayoutWidget.u0(bVar2);
        this.mLayoutWidget.b0(size2);
        this.mLayoutWidget.m0((this.mMinWidth - getPaddingLeft()) - getPaddingRight());
        this.mLayoutWidget.l0((this.mMinHeight - getPaddingTop()) - getPaddingBottom());
    }

    private void updateHierarchy() {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z2 = USE_CONSTRAINTS_HELPER;
                break;
            }
        }
        if (z2) {
            this.mVariableDimensionsWidgets.clear();
            setChildrenConstraints();
        }
    }

    private void updatePostMeasures() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i) {
                ((i) childAt).a(this);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.mConstraintHelpers.get(i2).d(this);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        int i4 = Integer.parseInt(strArrSplit[2]);
                        int i5 = (int) ((i2 / 1080.0f) * width);
                        int i6 = (int) ((i3 / 1920.0f) * height);
                        int i7 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = i5;
                        float f3 = i6;
                        float f4 = i5 + ((int) ((i4 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i6 + i7;
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            n.f fVar = aVar.widget;
            if ((childAt.getVisibility() != 8 || aVar.isGuideline || aVar.isHelper || zIsInEditMode) && !aVar.isInPlaceholder) {
                int iP = fVar.p();
                int iQ = fVar.q();
                int iD = fVar.D() + iP;
                int iR = fVar.r() + iQ;
                childAt.layout(iP, iQ, iD, iR);
                if ((childAt instanceof i) && (content = ((i) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iP, iQ, iD, iR);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).c(this);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        n.f viewWidget = getViewWidget(view);
        if ((view instanceof h) && !(viewWidget instanceof n.i)) {
            a aVar = (a) view.getLayoutParams();
            n.i iVar = new n.i();
            aVar.widget = iVar;
            aVar.isGuideline = USE_CONSTRAINTS_HELPER;
            iVar.M0(aVar.orientation);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.f();
            ((a) view.getLayoutParams()).isHelper = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(bVar)) {
                this.mConstraintHelpers.add(bVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        n.f viewWidget = getViewWidget(view);
        this.mLayoutWidget.L0(viewWidget);
        this.mConstraintHelpers.remove(view);
        this.mVariableDimensionsWidgets.remove(viewWidget);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(attributeSet);
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new n.g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(attributeSet);
    }
}
