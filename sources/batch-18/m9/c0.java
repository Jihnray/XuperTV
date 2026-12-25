package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import ca.s1;
import cb.q2;
import com.module.R;
import com.module.ui.activity.WebActivity;
import com.module.view.AutoRadioGroup;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserFeedBackResult;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import va.r1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 extends e9.e implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, DialogInterface.OnKeyListener, r1 {
    public static final a M0 = new a(null);
    private static c0 N0;
    public Map<Integer, View> L0 = new LinkedHashMap();
    private final String F0 = c0.class.getSimpleName();
    private String G0 = "vod";
    private String H0 = "";
    private String I0 = "";
    private String J0 = "";
    private final q2 K0 = new q2(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final c0 b(String str, String str2) {
            kotlin.jvm.internal.k.f(str, "bussinessType");
            kotlin.jvm.internal.k.f(str2, "programName");
            c(new c0());
            c0 c0VarA = a();
            kotlin.jvm.internal.k.c(c0VarA);
            c0VarA.G0 = str;
            c0 c0VarA2 = a();
            kotlin.jvm.internal.k.c(c0VarA2);
            c0VarA2.H0 = str2;
            c0 c0VarA3 = a();
            kotlin.jvm.internal.k.c(c0VarA3);
            return c0VarA3;
        }

        public final c0 a() {
            return c0.N0;
        }

        public final void c(c0 c0Var) {
            c0.N0 = c0Var;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return m2.m.c(str, bd.b.j(280), bd.b.j(280));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        c() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            ImageView imageView;
            if (bitmap == null || (imageView = (ImageView) c0.this.I9(R.id.ivVodQrCode)) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static /* synthetic */ String P9(c0 c0Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return c0Var.O9(z);
    }

    @Override // va.r1
    public void A0(UserFeedBackResult userFeedBackResult) {
        kotlin.jvm.internal.k.f(userFeedBackResult, "bean");
    }

    public void C9() {
        this.L0.clear();
    }

    @Override // va.r1
    public void E5(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public View I9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.L0;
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
        C9();
    }

    private final void N9() {
        String customer;
        String mobile;
        String email;
        if (TextUtils.isEmpty(this.I0)) {
            Context contextG6 = G6();
            Context contextG7 = G6();
            kotlin.jvm.internal.k.c(contextG7);
            s1.h(contextG6, contextG7.getString(R.string.feedback_back_no_selete_tip), new int[]{0});
            return;
        }
        if (TextUtils.isEmpty(this.H0)) {
            this.H0 = "empty";
        }
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.x() != null) {
            UserInfo userInfoX = e0Var.x();
            if ((userInfoX != null ? userInfoX.getUserId() : null) != null) {
                String strO9 = O9(false);
                ua.c.a aVar = ua.c.b;
                String strValueOf = String.valueOf(m2.c.l(aVar.a()));
                String strJ = k2.a.a.a().j(aVar.a());
                String strK = m2.c.k();
                UserInfo userInfoX2 = e0Var.x();
                String str = (userInfoX2 == null || (email = userInfoX2.getEmail()) == null) ? "" : email;
                UserInfo userInfoX3 = e0Var.x();
                String str2 = (userInfoX3 == null || (mobile = userInfoX3.getMobile()) == null) ? "" : mobile;
                UserInfo userInfoX4 = e0Var.x();
                String str3 = (userInfoX4 == null || (customer = userInfoX4.getCustomer()) == null) ? "" : customer;
                String strY = e0Var.y();
                q2 q2Var = this.K0;
                String str4 = this.I0;
                String str5 = this.H0;
                kotlin.jvm.internal.k.e(strK, "sysVersion");
                q2Var.b(strO9, str4, str, str2, strValueOf, strJ, strY, strK, str5, str3);
            }
        }
        s1.h(G6(), g7(R.string.feedback_submit_success), new int[]{0});
        m9();
    }

    private final String O9(boolean z) {
        String str = this.G0;
        int iHashCode = str.hashCode();
        if (iHashCode == 116939) {
            return !str.equals("vod") ? "" : "6";
        }
        if (iHashCode != 3015911) {
            return (iHashCode == 3322092 && str.equals("live")) ? "7" : "";
        }
        return (str.equals("back") && !z) ? "10" : "";
    }

    private final void Q9() {
        if (Build.VERSION.SDK_INT == 19) {
            int childCount = ((AutoRadioGroup) I9(R.id.feedback_vod_grp)).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((AutoRadioGroup) I9(R.id.feedback_vod_grp)).getChildAt(i);
                RadioButton radioButton = childAt instanceof RadioButton ? (RadioButton) childAt : null;
                if (radioButton != null) {
                    radioButton.setButtonDrawable(new ColorDrawable(0));
                }
            }
        }
        ((Button) I9(R.id.vod_feedback_submit)).setOnClickListener(this);
        int i2 = R.id.fb_btn_vod_abnormal_exit;
        ((RadioButton) I9(i2)).setOnCheckedChangeListener(this);
        int i3 = R.id.fb_btn_vod_blank_screen_or_video_not_sync;
        ((RadioButton) I9(i3)).setOnCheckedChangeListener(this);
        int i4 = R.id.fb_btn_vod_audio_and_video_not_sync;
        ((RadioButton) I9(i4)).setOnCheckedChangeListener(this);
        int i5 = R.id.fb_btn_vod_not_play;
        ((RadioButton) I9(i5)).setOnCheckedChangeListener(this);
        int i6 = R.id.fb_btn_vod_repeat_play;
        ((RadioButton) I9(i6)).setOnCheckedChangeListener(this);
        int i7 = R.id.fb_btn_vod_image_resolution_not_suitable;
        ((RadioButton) I9(i7)).setOnCheckedChangeListener(this);
        int i8 = R.id.fb_btn_vod_resolution_too_low;
        ((RadioButton) I9(i8)).setOnCheckedChangeListener(this);
        int i9 = R.id.fb_btn_vod_program_details_error;
        ((RadioButton) I9(i9)).setOnCheckedChangeListener(this);
        int i10 = R.id.fb_btn_sync_error;
        ((RadioButton) I9(i10)).setOnCheckedChangeListener(this);
        int i11 = R.id.fb_btn_vod_others;
        ((RadioButton) I9(i11)).setOnCheckedChangeListener(this);
        ((RadioButton) I9(i2)).setChecked(true);
        ((RadioButton) I9(i3)).setChecked(false);
        ((RadioButton) I9(i4)).setChecked(false);
        ((RadioButton) I9(i5)).setChecked(false);
        ((RadioButton) I9(i6)).setChecked(false);
        ((RadioButton) I9(i7)).setChecked(false);
        ((RadioButton) I9(i8)).setChecked(false);
        ((RadioButton) I9(i9)).setChecked(false);
        ((RadioButton) I9(i10)).setChecked(false);
        ((RadioButton) I9(i11)).setChecked(false);
        RadioButton radioButton2 = (RadioButton) I9(i2);
        kotlin.jvm.internal.k.e(radioButton2, "fb_btn_vod_abnormal_exit");
        T9(radioButton2);
        RadioButton radioButton3 = (RadioButton) I9(i3);
        kotlin.jvm.internal.k.e(radioButton3, "fb_btn_vod_blank_screen_or_video_not_sync");
        T9(radioButton3);
        RadioButton radioButton4 = (RadioButton) I9(i4);
        kotlin.jvm.internal.k.e(radioButton4, "fb_btn_vod_audio_and_video_not_sync");
        T9(radioButton4);
        RadioButton radioButton5 = (RadioButton) I9(i5);
        kotlin.jvm.internal.k.e(radioButton5, "fb_btn_vod_not_play");
        T9(radioButton5);
        RadioButton radioButton6 = (RadioButton) I9(i6);
        kotlin.jvm.internal.k.e(radioButton6, "fb_btn_vod_repeat_play");
        T9(radioButton6);
        RadioButton radioButton7 = (RadioButton) I9(i7);
        kotlin.jvm.internal.k.e(radioButton7, "fb_btn_vod_image_resolution_not_suitable");
        T9(radioButton7);
        RadioButton radioButton8 = (RadioButton) I9(i8);
        kotlin.jvm.internal.k.e(radioButton8, "fb_btn_vod_resolution_too_low");
        T9(radioButton8);
        RadioButton radioButton9 = (RadioButton) I9(i9);
        kotlin.jvm.internal.k.e(radioButton9, "fb_btn_vod_program_details_error");
        T9(radioButton9);
        RadioButton radioButton10 = (RadioButton) I9(i10);
        kotlin.jvm.internal.k.e(radioButton10, "fb_btn_sync_error");
        T9(radioButton10);
        RadioButton radioButton11 = (RadioButton) I9(i11);
        kotlin.jvm.internal.k.e(radioButton11, "fb_btn_vod_others");
        T9(radioButton11);
        int i12 = R.id.mTvVodHelpCenter;
        ((TextView) I9(i12)).setPaintFlags(8);
        ((TextView) I9(i12)).getPaint().setAntiAlias(true);
        ((TextView) I9(i12)).setOnClickListener(this);
    }

    private final void R9() {
        ((Button) I9(R.id.vod_feedback_submit)).requestFocus();
    }

    private final void T9(final RadioButton radioButton) {
        radioButton.setOnTouchListener(new View.OnTouchListener() { // from class: m9.b0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return c0.U9(radioButton, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U9(RadioButton radioButton, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(radioButton, "$radioButton");
        if (motionEvent.getAction() == 1) {
            radioButton.setChecked(!radioButton.isChecked());
        }
        return true;
    }

    private final void V9() {
        String strM;
        String email;
        GetAuthInfoResultData data;
        String showFlag;
        String str = "";
        try {
            String strEncode = URLEncoder.encode(this.H0, "UTF-8");
            kotlin.jvm.internal.k.e(strEncode, "encode(mProgramName, \"UTF-8\")");
            strM = me.l.m(strEncode, "+", "%20", false, 4, null);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            strM = "";
        }
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Object[] objArr = new Object[10];
        objArr[0] = k9.d.a.o();
        Context contextG6 = G6();
        objArr[1] = contextG6 != null ? k2.a.a.a().j(contextG6) : null;
        eb.e0 e0Var = eb.e0.a;
        objArr[2] = e0Var.o();
        objArr[3] = Locale.getDefault().getLanguage();
        objArr[4] = Integer.valueOf(m2.c.l(G6()));
        UserInfo userInfoX = e0Var.x();
        if (userInfoX == null || (email = userInfoX.getEmail()) == null) {
            email = "";
        }
        objArr[5] = email;
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG != null && (data = getAuthInfoResultG.getData()) != null && (showFlag = data.getShowFlag()) != null) {
            str = showFlag;
        }
        objArr[6] = str;
        objArr[7] = Long.valueOf(new Date().getTime());
        objArr[8] = strM;
        objArr[9] = P9(this, false, 1, null);
        String str2 = String.format("http://%s/#/feedback?appId=%s&userId=%s&lang=%s&appVersion=%s&email=%s&tvType=1&userType=%s&timeStamp=%s&programName=%s&editType=%s", Arrays.copyOf(objArr, 10));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        Observable observableJust = Observable.just(str2);
        final b bVar = b.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: m9.y
            public final Object apply(Object obj) {
                return c0.W9(bVar, obj);
            }
        }).compose(N3()).compose(v2.f.a());
        final c cVar = new c();
        Consumer consumer = new Consumer() { // from class: m9.z
            public final void accept(Object obj) {
                c0.X9(cVar, obj);
            }
        };
        final d dVar = d.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: m9.a0
            public final void accept(Object obj) {
                c0.Y9(dVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap W9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.feedback_dialog_common, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        S9();
        Q9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setOnKeyListener(this);
        }
        V9();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        kotlin.jvm.internal.k.f(compoundButton, "buttonView");
        if (z) {
            if (compoundButton instanceof RadioButton) {
                this.I0 = ((RadioButton) compoundButton).getText().toString();
            }
            this.J0 = compoundButton.getText().toString();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context contextG6;
        String userType;
        GetAuthInfoResultData data;
        if (kotlin.jvm.internal.k.a((Button) I9(R.id.vod_feedback_submit), view)) {
            N9();
        }
        if (!kotlin.jvm.internal.k.a((TextView) I9(R.id.mTvVodHelpCenter), view) || (contextG6 = G6()) == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("http://");
        sb2.append(k9.d.a.o());
        sb2.append("/#/tv-help?appId=");
        k2.b bVarA = k2.a.a.a();
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        sb2.append(bVarA.j(contextG7));
        sb2.append("&lang=");
        sb2.append(Locale.getDefault().getLanguage());
        sb2.append("&userType=");
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG == null || (data = getAuthInfoResultG.getData()) == null || (userType = data.getUserType()) == null) {
            userType = "";
        }
        sb2.append(userType);
        sb2.append("&timestamp=");
        sb2.append(new Date().getTime());
        sb2.append("&portalCode=");
        sb2.append(eb.e0.a.s());
        WebActivity.I.a(contextG6, sb2.toString());
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 21) {
            Dialog dialogP9 = p9();
            if (dialogP9 != null ? dialogP9.isShowing() : false) {
                R9();
                return true;
            }
        } else if (i == 22) {
            Dialog dialogP10 = p9();
            if (dialogP10 != null ? dialogP10.isShowing() : false) {
                R9();
                return true;
            }
        } else if (i == 82) {
            Dialog dialogP11 = p9();
            if (dialogP11 != null ? dialogP11.isShowing() : false) {
                m9();
                return true;
            }
        }
        return false;
    }

    private final void S9() {
        WindowManager.LayoutParams attributes;
        Window window;
        Window window2;
        View decorView;
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window2 = dialogP9.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        Dialog dialogP10 = p9();
        Window window3 = null;
        if (dialogP10 != null && (window = dialogP10.getWindow()) != null) {
            attributes = window.getAttributes();
        } else {
            attributes = null;
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -1;
        }
        if (attributes != null) {
            Dialog dialogP11 = p9();
            if (dialogP11 != null) {
                window3 = dialogP11.getWindow();
            }
            if (window3 != null) {
                window3.setAttributes(attributes);
            }
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }
}
