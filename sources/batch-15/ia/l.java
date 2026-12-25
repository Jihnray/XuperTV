package ia;

import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoRelativeLayout;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends androidx.fragment.app.d {
    public static final a P0 = new a(null);
    private static boolean Q0;
    private View D0;
    private View E0;
    private View F0;
    private int G0;
    private ee.a<td.t> K0;
    public Map<Integer, View> O0 = new LinkedHashMap();
    private final String C0 = l.class.getSimpleName();
    private b H0 = b.BOTTOM_RIGHT;
    private final int[] I0 = new int[2];
    private final int[] J0 = new int[2];
    private String L0 = "";
    private String M0 = "";
    private final Html.ImageGetter N0 = new Html.ImageGetter() { // from class: ia.g
        @Override // android.text.Html.ImageGetter
        public final Drawable getDrawable(String str) {
            return l.U9(this.a, str);
        }
    };

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean b(c cVar) {
            return true;
        }

        public final void d(c cVar, boolean z) {
            kotlin.jvm.internal.k.f(cVar, "guideType");
            ca.l1.b.c().h(cVar.toString(), Boolean.valueOf(z));
        }

        public final boolean a() {
            return l.Q0;
        }

        public final void c(boolean z) {
            l.Q0 = z;
        }
    }

    public enum b {
        LEFT,
        RIGHT,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT
    }

    public enum c {
        Subscribe,
        BackIcon,
        EpgRight,
        LiveMenu,
        VodInfoBar,
        VodInfoBarPlayer,
        BackInfoBar,
        AccountSecurity,
        InputPassword,
        PopMenu,
        VodThumbnail,
        PersonalSubtitle,
        VodDetailSubtitle,
        VodPlaySubtitle,
        VodPlayQuality,
        VodDetailQuality,
        VodDownload,
        PersonalCrSwitch,
        LiveSearch,
        GlobalSearch
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    private final void S9(ImageView imageView) {
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, bd.b.g(70));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.start();
        imageView.setOnKeyListener(new View.OnKeyListener() { // from class: ia.k
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return l.T9(objectAnimatorOfFloat, this, view, i, keyEvent);
            }
        });
    }

    public void H9() {
        this.O0.clear();
    }

    public View I9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.O0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        H9();
    }

    private final void L9() {
        if (this.G0 > 0) {
            this.F0 = View.inflate(G6(), this.G0, null);
        }
        View view = this.F0;
        if (view != null) {
            Button button = view != null ? (Button) view.findViewWithTag("mButton") : null;
            View view2 = this.F0;
            TextView textView = view2 != null ? (TextView) view2.findViewWithTag("mTextContent") : null;
            if ((this.M0.length() > 0) && button != null) {
                button.setText(this.M0);
            }
            if ((this.L0.length() > 0) && textView != null) {
                textView.setText(this.L0);
            }
            ((AutoRelativeLayout) I9(R.id.mLayoutRoot)).setOnClickListener(new View.OnClickListener() { // from class: ia.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    l.M9(this.a, view3);
                }
            });
            if (button != null) {
                button.setOnClickListener(new View.OnClickListener() { // from class: ia.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        l.N9(this.a, view3);
                    }
                });
            }
            if (textView != null) {
                textView.setText(Html.fromHtml(String.valueOf(textView.getText()), this.N0, null));
            }
            View view3 = this.F0;
            ImageView imageView = view3 != null ? (ImageView) view3.findViewWithTag("mThumbnailArrow") : null;
            if (imageView != null) {
                S9(imageView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M9(l lVar, View view) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        lVar.n9();
        ee.a<td.t> aVar = lVar.K0;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N9(l lVar, View view) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        lVar.n9();
        ee.a<td.t> aVar = lVar.K0;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q9(l lVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        lVar.n9();
        ee.a<td.t> aVar = lVar.K0;
        if (aVar == null) {
            return true;
        }
        aVar.invoke();
        return true;
    }

    private final void R9() {
        View view = this.E0;
        if (view != null) {
            view.getLocationOnScreen(this.I0);
            View view2 = this.E0;
            if (view2 != null) {
                view2.setDrawingCacheEnabled(true);
            }
            Bitmap drawingCache = view.getDrawingCache();
            int i = R.id.mImgTarget;
            ((ImageView) I9(i)).setImageBitmap(drawingCache);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(view.getWidth(), view.getHeight());
            int[] iArr = this.I0;
            layoutParams.leftMargin = iArr[0];
            layoutParams.topMargin = iArr[1];
            ((ImageView) I9(i)).setLayoutParams(layoutParams);
            i2.b.b(this.C0, "width: " + layoutParams.width + ", height: " + layoutParams.height + ", left: " + layoutParams.leftMargin + ", top: " + layoutParams.topMargin, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T9(ObjectAnimator objectAnimator, l lVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        if (keyEvent.getAction() == 0) {
            if (i != 4 && i != 66) {
                switch (i) {
                }
            }
            objectAnimator.cancel();
            lVar.n9();
            ee.a<td.t> aVar = lVar.K0;
            if (aVar != null) {
                aVar.invoke();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable U9(l lVar, String str) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        Context contextG6 = lVar.G6();
        kotlin.jvm.internal.k.c(contextG6);
        Resources resources = contextG6.getResources();
        Context contextG7 = lVar.G6();
        int identifier = resources.getIdentifier(str, "mipmap", contextG7 != null ? contextG7.getPackageName() : null);
        Context contextG8 = lVar.G6();
        kotlin.jvm.internal.k.c(contextG8);
        Drawable drawable = contextG8.getResources().getDrawable(identifier);
        drawable.setBounds(0, 0, bd.b.j(64), bd.b.g(36));
        return drawable;
    }

    public void B9(androidx.fragment.app.o oVar, String str) {
        kotlin.jvm.internal.k.f(oVar, "manager");
        super.B9(oVar, str);
        Q0 = true;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_guide_base, viewGroup, false);
        this.D0 = viewInflate;
        return viewInflate;
    }

    public final void V9(String str) {
        kotlin.jvm.internal.k.f(str, "text");
        this.M0 = str;
    }

    public final void W9(String str) {
        kotlin.jvm.internal.k.f(str, "text");
        this.L0 = str;
    }

    public final void X9(int i) {
        this.G0 = i;
    }

    public final void Y9(int i, int i2) {
        int[] iArr = this.J0;
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final void Z9(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "direction");
        this.H0 = bVar;
    }

    public final void aa(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.K0 = aVar;
    }

    public final void ba(View view) {
        kotlin.jvm.internal.k.f(view, "view");
        this.E0 = view;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        P9();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        ee.a<td.t> aVar = this.K0;
        if (aVar != null) {
            aVar.invoke();
        }
        Q0 = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Q0 = false;
    }

    private final void O9() {
        L9();
        View view = this.F0;
        if (view != null) {
            ((AutoRelativeLayout) I9(R.id.mLayoutRoot)).addView(view);
            int iG = ad.a.d().g();
            View.MeasureSpec.makeMeasureSpec(iG, Integer.MIN_VALUE);
            view.measure(iG / 2, -1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            switch (d.a[this.H0.ordinal()]) {
                case 1:
                    int measuredHeight = (this.I0[1] - view.getMeasuredHeight()) - bd.b.g(43);
                    int[] iArr = this.J0;
                    layoutParams.topMargin = measuredHeight + iArr[1];
                    layoutParams.rightMargin = iArr[0];
                    layoutParams.addRule(7, ((ImageView) I9(R.id.mImgTarget)).getId());
                    break;
                case 2:
                    int measuredHeight2 = (this.I0[1] - view.getMeasuredHeight()) - bd.b.g(43);
                    int[] iArr2 = this.J0;
                    layoutParams.topMargin = measuredHeight2 + iArr2[1];
                    layoutParams.leftMargin = iArr2[0];
                    layoutParams.addRule(5, ((ImageView) I9(R.id.mImgTarget)).getId());
                    break;
                case 3:
                    int i = R.id.mImgTarget;
                    layoutParams.addRule(3, i);
                    layoutParams.addRule(7, ((ImageView) I9(i)).getId());
                    int iG2 = bd.b.g(43);
                    int[] iArr3 = this.J0;
                    layoutParams.topMargin = iG2 + iArr3[1];
                    layoutParams.rightMargin = iArr3[0];
                    break;
                case 4:
                    int i2 = R.id.mImgTarget;
                    layoutParams.addRule(3, i2);
                    layoutParams.addRule(5, ((ImageView) I9(i2)).getId());
                    int iG3 = bd.b.g(43);
                    int[] iArr4 = this.J0;
                    layoutParams.topMargin = iG3 + iArr4[1];
                    layoutParams.leftMargin = iArr4[0];
                    break;
                case 5:
                    layoutParams.topMargin = this.I0[1] - bd.b.g(43);
                    layoutParams.leftMargin = ((this.I0[0] - view.getMeasuredWidth()) - bd.b.g(43)) + this.J0[1];
                    break;
                case 6:
                    layoutParams.addRule(0, ((ImageView) I9(R.id.mImgTarget)).getId());
                    layoutParams.leftMargin = bd.b.g(43) + this.J0[1];
                    break;
            }
            view.setLayoutParams(layoutParams);
            i2.b.b(this.C0, "addCustomView width: " + view.getMeasuredWidth() + ", height: " + view.getMeasuredHeight(), new Object[0]);
        }
    }

    @TargetApi(AESEncrypter.DEFAULT_KEY_LENGTH)
    private final void P9() {
        R9();
        O9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: ia.h
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return l.Q9(this.a, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    public void n9() {
        super.n9();
        Q0 = false;
    }
}
