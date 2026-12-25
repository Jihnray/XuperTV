package av;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j0 {
    public static final ExecutorService a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f239b = false;

    public static void a(Activity activity, JSONObject jSONObject, Bitmap bitmap, Bitmap bitmap2) {
        Typeface typeface;
        Typeface typeface2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        String strTrim = jSONObject.optString("id", "").trim();
        String strTrim2 = jSONObject.optString("badge", "").trim();
        String strTrim3 = jSONObject.optString("title", "").trim();
        String strTrim4 = jSONObject.optString("subtitle", "").trim();
        String strTrim5 = jSONObject.optString("telegram_label", "Telegram").trim();
        String strTrim6 = jSONObject.optString("telegram_handle", "").trim();
        String strTrim7 = jSONObject.optString("telegram_url", "").trim();
        String strTrim8 = jSONObject.optString("donate_label", "Apoyar el proyecto").trim();
        String strTrim9 = jSONObject.optString("donate_handle", "").trim();
        String strTrim10 = jSONObject.optString("donate_url", "").trim();
        String strTrim11 = jSONObject.optString("dismiss_label", "Continuar").trim();
        String strTrim12 = jSONObject.optString("footer_note", "Escaneá con tu celular").trim();
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        Typeface typefaceCreate2 = Typeface.create("sans-serif", 0);
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i5 = displayMetrics.widthPixels;
        int i6 = i5 >= displayMetrics.heightPixels ? 1 : 0;
        boolean[] zArr = {false};
        View[] viewArr = new View[3];
        Runnable[] runnableArr = new Runnable[1];
        d0 d0Var = new d0(activity, runnableArr, viewArr);
        d0Var.requestWindowFeature(1);
        d0Var.setCancelable(true);
        d0Var.setCanceledOnTouchOutside(true);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(-737736435);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(false);
        frameLayout.setFocusableInTouchMode(false);
        frameLayout.setDescendantFocusability(262144);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i6 ^ 1);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(false);
        linearLayout.setFocusableInTouchMode(false);
        linearLayout.setBackgroundColor(-15526372);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Math.min((int) (i5 * (i6 != 0 ? 0.85f : 0.9f)), f(activity, i6 != 0 ? 650.0f : 364.0f)), -2);
        layoutParams2.gravity = 17;
        linearLayout.setLayoutParams(layoutParams2);
        int iF = f(activity, 16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-15526372);
        gradientDrawable.setCornerRadius(iF);
        gradientDrawable.setStroke(f(activity, 1.0f), -14143683);
        linearLayout.setBackground(gradientDrawable);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 21) {
            linearLayout.setElevation(f(activity, 24.0f));
            linearLayout.setOutlineProvider(new e0(iF));
            linearLayout.setClipToOutline(true);
        }
        w wVar = new w(zArr, linearLayout, activity, frameLayout, d0Var);
        runnableArr[0] = wVar;
        d0Var.setOnCancelListener(new f0(zArr));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-15526372);
        linearLayout2.setPadding(f(activity, i6 != 0 ? 28.0f : 20.0f), f(activity, i6 != 0 ? 26.0f : 20.0f), f(activity, i6 != 0 ? 24.0f : 20.0f), f(activity, i6 != 0 ? 24.0f : 18.0f));
        if (i6 != 0) {
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.38f));
        } else {
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        if (TextUtils.isEmpty(strTrim2)) {
            typeface = typefaceCreate;
        } else {
            TextView textView = new TextView(activity);
            textView.setText(strTrim2);
            textView.setTextColor(-7035976);
            textView.setTextSize(2, 11.0f);
            typeface = typefaceCreate;
            textView.setTypeface(typeface);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.bottomMargin = f(activity, 4.0f);
            textView.setLayoutParams(layoutParams3);
            linearLayout2.addView(textView);
        }
        if (!TextUtils.isEmpty(strTrim3)) {
            TextView textView2 = new TextView(activity);
            textView2.setText(strTrim3);
            textView2.setTextColor(-460036);
            textView2.setTextSize(2, i6 != 0 ? 20.0f : 18.0f);
            textView2.setTypeface(typeface);
            if (i7 >= 21) {
                textView2.setLetterSpacing(-0.015f);
            }
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.bottomMargin = f(activity, 5.0f);
            textView2.setLayoutParams(layoutParams4);
            linearLayout2.addView(textView2);
        }
        if (TextUtils.isEmpty(strTrim4)) {
            typeface2 = typefaceCreate2;
        } else {
            TextView textView3 = new TextView(activity);
            textView3.setText(strTrim4);
            textView3.setTextColor(-7035976);
            textView3.setTextSize(2, 12.5f);
            typeface2 = typefaceCreate2;
            textView3.setTypeface(typeface2);
            textView3.setLineSpacing(0.0f, 1.24f);
            textView3.setMaxLines(2);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.bottomMargin = f(activity, i6 != 0 ? 20.0f : 14.0f);
            textView3.setLayoutParams(layoutParams5);
            linearLayout2.addView(textView3);
        }
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackgroundColor(-789258);
        linearLayout3.setGravity(1);
        linearLayout3.setPadding(f(activity, 18.0f), f(activity, i6 != 0 ? 18.0f : 14.0f), f(activity, 18.0f), f(activity, i6 == 0 ? 14.0f : 18.0f));
        if (i6 != 0) {
            i = 0;
            i2 = -1;
            linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            i3 = -2;
        } else {
            i = 0;
            i2 = -1;
            i3 = -2;
            linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(i);
        linearLayout4.setGravity(16);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i2, i3);
        layoutParams6.bottomMargin = f(activity, i6 != 0 ? 14.0f : 10.0f);
        linearLayout4.setLayoutParams(layoutParams6);
        LinearLayout linearLayout5 = new LinearLayout(activity);
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(f(activity, 3.0f), f(activity, 3.0f), f(activity, 3.0f), f(activity, 3.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1775636);
        gradientDrawable2.setCornerRadius(f(activity, 8.0f));
        linearLayout5.setBackground(gradientDrawable2);
        linearLayout5.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(activity);
        textView4.setText("Telegram");
        textView4.setGravity(17);
        textView4.setTextSize(2, 11.5f);
        textView4.setTypeface(typeface);
        textView4.setPadding(f(activity, 8.0f), f(activity, 5.0f), f(activity, 8.0f), f(activity, 5.0f));
        textView4.setClickable(true);
        textView4.setFocusable(false);
        textView4.setFocusableInTouchMode(false);
        textView4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView5 = new TextView(activity);
        textView5.setText("Ceneka");
        textView5.setGravity(17);
        textView5.setTextSize(2, 11.5f);
        textView5.setTypeface(typeface);
        textView5.setPadding(f(activity, 8.0f), f(activity, 5.0f), f(activity, 8.0f), f(activity, 5.0f));
        textView5.setClickable(true);
        textView5.setFocusable(false);
        textView5.setFocusableInTouchMode(false);
        textView5.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout5.addView(textView4);
        linearLayout5.addView(textView5);
        linearLayout4.addView(linearLayout5);
        TextView textView6 = new TextView(activity);
        textView6.setText("✕");
        textView6.setTextColor(-10787726);
        textView6.setTextSize(2, 12.5f);
        textView6.setTypeface(typeface);
        textView6.setGravity(17);
        textView6.setClickable(true);
        textView6.setFocusable(false);
        textView6.setFocusableInTouchMode(false);
        int iF2 = f(activity, 28.0f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iF2, iF2);
        layoutParams7.leftMargin = f(activity, 8.0f);
        textView6.setLayoutParams(layoutParams7);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(-1775636);
        textView6.setBackground(gradientDrawable3);
        textView6.setOnClickListener(new y(wVar, 2));
        linearLayout4.addView(textView6);
        linearLayout3.addView(linearLayout4);
        LinearLayout linearLayout6 = new LinearLayout(activity);
        linearLayout6.setOrientation(1);
        linearLayout6.setGravity(17);
        if (i6 != 0) {
            i4 = -1;
            layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        } else {
            i4 = -1;
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        linearLayout6.setLayoutParams(layoutParams);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int iF3 = f(activity, 10.0f);
        frameLayout2.setPadding(iF3, iF3, iF3, iF3);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(i4);
        gradientDrawable4.setCornerRadius(f(activity, 12.0f));
        gradientDrawable4.setStroke(f(activity, 1.0f), -2498842);
        frameLayout2.setBackground(gradientDrawable4);
        int iF4 = f(activity, i6 != 0 ? 142.0f : 116.0f);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(iF4, iF4));
        frameLayout2.addView(imageView);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.bottomMargin = f(activity, 10.0f);
        frameLayout2.setLayoutParams(layoutParams8);
        linearLayout6.addView(frameLayout2);
        TextView textView7 = new TextView(activity);
        textView7.setTextColor(-15789803);
        textView7.setTextSize(2, 12.5f);
        textView7.setTypeface(typeface);
        textView7.setGravity(17);
        textView7.setMaxLines(1);
        textView7.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.bottomMargin = f(activity, 2.0f);
        textView7.setLayoutParams(layoutParams9);
        linearLayout6.addView(textView7);
        TextView textView8 = new TextView(activity);
        textView8.setText(strTrim12);
        textView8.setTextColor(-10787726);
        textView8.setTextSize(2, 10.5f);
        textView8.setTypeface(typeface2);
        textView8.setGravity(17);
        textView8.setMaxLines(2);
        linearLayout6.addView(textView8);
        linearLayout3.addView(linearLayout6);
        int[] iArr = {-1};
        Typeface typeface3 = typeface2;
        Typeface typeface4 = typeface;
        g0 g0Var = new g0(iArr, activity, textView4, textView5, bitmap, imageView, textView7, strTrim7, strTrim6, textView8, strTrim12, 0);
        g0 g0Var2 = new g0(iArr, activity, textView4, textView5, bitmap2, imageView, textView7, strTrim10, strTrim9, textView8, strTrim12, 1);
        textView4.setOnClickListener(new v(g0Var, 2));
        textView5.setOnClickListener(new v(g0Var2, 0));
        iArr[0] = 0;
        h(activity, textView4, true, -16612153);
        h(activity, textView5, false, -10787726);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
        textView7.setText(g(strTrim7, strTrim6));
        textView8.setText(strTrim12);
        LinearLayout linearLayoutE = e(activity, 1528954881, true, strTrim5, strTrim6, typeface4, typeface3, -13058568, -16612153, g0Var, new w(g0Var, activity, strTrim7, textView8, wVar, 0));
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams10.bottomMargin = f(activity, 10.0f);
        linearLayoutE.setLayoutParams(layoutParams10);
        linearLayout2.addView(linearLayoutE);
        View viewE = e(activity, 1528954882, false, strTrim8, strTrim9, typeface4, typeface3, -13315175, -16411031, g0Var2, new w(g0Var2, activity, strTrim10, textView8, wVar, 1));
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.bottomMargin = f(activity, i6 != 0 ? 18.0f : 14.0f);
        viewE.setLayoutParams(layoutParams11);
        linearLayout2.addView(viewE);
        TextView textView9 = new TextView(activity);
        textView9.setId(1528954883);
        textView9.setText(strTrim11);
        textView9.setTextSize(2, 12.5f);
        textView9.setTypeface(typeface4);
        textView9.setGravity(17);
        textView9.setFocusable(true);
        textView9.setFocusableInTouchMode(true);
        textView9.setClickable(true);
        textView9.setPadding(f(activity, 16.0f), f(activity, 10.0f), f(activity, 16.0f), f(activity, 10.0f));
        textView9.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        d(activity, textView9, false);
        textView9.setOnFocusChangeListener(new x(activity, textView9));
        textView9.setOnClickListener(new y(wVar, 0));
        textView9.setOnKeyListener(new z(wVar, 0));
        linearLayout2.addView(textView9);
        viewArr[0] = linearLayoutE;
        viewArr[1] = viewE;
        viewArr[2] = textView9;
        linearLayoutE.setNextFocusUpId(1528954881);
        linearLayoutE.setNextFocusDownId(1528954882);
        linearLayoutE.setNextFocusLeftId(1528954881);
        linearLayoutE.setNextFocusRightId(1528954881);
        linearLayoutE.setNextFocusForwardId(1528954882);
        viewE.setNextFocusUpId(1528954881);
        viewE.setNextFocusDownId(1528954883);
        viewE.setNextFocusLeftId(1528954882);
        viewE.setNextFocusRightId(1528954882);
        viewE.setNextFocusForwardId(1528954883);
        textView9.setNextFocusUpId(1528954882);
        textView9.setNextFocusDownId(1528954883);
        textView9.setNextFocusLeftId(1528954883);
        textView9.setNextFocusRightId(1528954883);
        textView9.setNextFocusForwardId(1528954881);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(linearLayout3);
        frameLayout.addView(linearLayout);
        frameLayout.setOnClickListener(new y(wVar, 1));
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new a0(linearLayout, strTrim, (bitmap != null ? 1 : 0) + (bitmap2 == null ? 0 : 1), activity));
        d0Var.setContentView(frameLayout);
        Window window = d0Var.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(2);
            window.setLayout(-1, -1);
            View decorView = window.getDecorView();
            if (decorView != null) {
                decorView.setPadding(0, 0, 0, 0);
            }
            if (i7 >= 21) {
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 17;
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
            }
        }
        frameLayout.setAlpha(0.0f);
        linearLayout.setAlpha(0.0f);
        linearLayout.setTranslationY(f(activity, 12.0f));
        d0Var.setOnShowListener(new b0(linearLayoutE, frameLayout, linearLayout, d0Var));
        d0Var.show();
    }

    public static void b(Activity activity, String str, TextView textView, w wVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            activity.startActivity(intent);
            wVar.run();
        } catch (ActivityNotFoundException unused) {
            textView.setTextColor(-16612153);
            textView.setText("Sin navegador en TV — escaneá este QR");
        } catch (Throwable unused2) {
            textView.setTextColor(-16612153);
            textView.setText("Escaneá este QR con tu celular");
        }
    }

    public static void c(Context context, LinearLayout linearLayout, FrameLayout frameLayout, i0 i0Var, TextView textView, TextView textView2, TextView textView3, int i, int i2, boolean z) {
        Paint paint = i0Var.f236b;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f(context, 10.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f(context, 8.0f));
        if (z) {
            gradientDrawable.setColor(-460036);
            gradientDrawable2.setColor((i2 & 16777215) | 520093696);
            paint.setColor(i2);
            i0Var.invalidate();
            textView.setTextColor(-15789803);
            textView2.setTextColor(i2);
            textView3.setTextColor(-15789803);
        } else {
            gradientDrawable.setColor(-14999511);
            gradientDrawable.setStroke(f(context, 1.0f), -14143683);
            gradientDrawable2.setColor((i & 16777215) | 520093696);
            paint.setColor(i);
            i0Var.invalidate();
            textView.setTextColor(-460036);
            textView2.setTextColor(i);
            textView3.setTextColor(-7035976);
        }
        linearLayout.setBackground(gradientDrawable);
        frameLayout.setBackground(gradientDrawable2);
    }

    public static void d(Context context, TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f(context, 10.0f));
        if (z) {
            gradientDrawable.setColor(-460036);
            textView.setTextColor(-15789803);
        } else {
            gradientDrawable.setColor(0);
            gradientDrawable.setStroke(f(context, 1.0f), -14143683);
            textView.setTextColor(-7035976);
        }
        textView.setBackground(gradientDrawable);
    }

    public static LinearLayout e(Activity activity, int i, boolean z, String str, String str2, Typeface typeface, Typeface typeface2, int i2, int i3, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setId(i);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setFocusable(true);
        linearLayout.setFocusableInTouchMode(true);
        linearLayout.setClickable(true);
        linearLayout.setPadding(f(activity, 13.0f), f(activity, 11.0f), f(activity, 13.0f), f(activity, 11.0f));
        FrameLayout frameLayout = new FrameLayout(activity);
        int iF = f(activity, 32.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iF, iF);
        layoutParams.rightMargin = f(activity, 12.0f);
        frameLayout.setLayoutParams(layoutParams);
        i0 i0Var = new i0(activity, z, i2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(f(activity, 16.0f), f(activity, 16.0f));
        layoutParams2.gravity = 17;
        i0Var.setLayoutParams(layoutParams2);
        frameLayout.addView(i0Var);
        linearLayout.addView(frameLayout);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(2, 13.5f);
        textView.setTypeface(typeface);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(activity);
        textView2.setText(str2);
        textView2.setTextSize(2, 11.5f);
        textView2.setTypeface(typeface2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        TextView textView3 = new TextView(activity);
        textView3.setText("›");
        textView3.setTextSize(2, 17.0f);
        textView3.setTypeface(typeface2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = f(activity, 8.0f);
        textView3.setLayoutParams(layoutParams3);
        linearLayout.addView(textView3);
        c(activity, linearLayout, frameLayout, i0Var, textView, textView2, textView3, i2, i3, false);
        linearLayout.setOnFocusChangeListener(new c0(activity, linearLayout, frameLayout, i0Var, textView, textView2, textView3, i2, i3, runnable));
        linearLayout.setOnClickListener(new v(runnable2, 1));
        linearLayout.setOnKeyListener(new z(runnable2, 1));
        return linearLayout;
    }

    public static int f(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    public static String g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2 != null ? str2 : "";
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("https://")) {
            strTrim = strTrim.substring(8);
        } else if (strTrim.startsWith("http://")) {
            strTrim = strTrim.substring(7);
        }
        return strTrim.endsWith("/") ? strTrim.substring(0, strTrim.length() - 1) : strTrim;
    }

    public static void h(Context context, TextView textView, boolean z, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f(context, 6.0f));
        if (z) {
            gradientDrawable.setColor(-1);
            textView.setTextColor(i);
        } else {
            gradientDrawable.setColor(0);
            textView.setTextColor(i);
        }
        textView.setBackground(gradientDrawable);
    }
}
