package com.vod.view;

import android.content.Context;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ca.n1;
import ca.w;
import com.module.R;
import com.titans.entity.CdnType;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.widget.custom.CustomLinearLayout;
import core.request.result.AuthInfoList;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import eb.e0;
import ee.l;
import ee.p;
import gc.d;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;
import me.jessyan.autosize.utils.AutoSizeUtils;
import td.t;
import v2.g;
import yc.m;
import yc.n;
import yc.o;
import yc.q;
import yc.r;
import yc.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NotificationBar extends CustomLinearLayout implements z9.a.InterfaceC0002a, o9.b {
    private final SimpleDateFormat a;
    private final SimpleDateFormat b;
    private z9.a c;
    private z9.b d;
    private l<? super Integer, t> e;
    private l<? super View, t> f;
    private boolean g;
    private Boolean h;
    private String i;
    public Map<Integer, View> j = new LinkedHashMap();

    static final class a extends kotlin.jvm.internal.l implements p<Boolean, UsbDevice, t> {
        a() {
            super(2);
        }

        public final void b(boolean z, UsbDevice usbDevice) {
            String strA;
            UsbInterface usbInterface;
            boolean z2 = false;
            if ((usbDevice != null ? usbDevice.getInterfaceCount() : 0) > 0) {
                int interfaceClass = (usbDevice == null || (usbInterface = usbDevice.getInterface(0)) == null) ? -1 : usbInterface.getInterfaceClass();
                String str = z ? "start" : "stop";
                if (interfaceClass != 3) {
                    if (interfaceClass != 8) {
                        return;
                    }
                    d.b("disk", str);
                    if (!z) {
                        ((LinearLayout) NotificationBar.this.j(R$id.mLayoutDownload)).setVisibility(8);
                        return;
                    } else {
                        w.w(w.a, null, null, null, 7, null);
                        ((LinearLayout) NotificationBar.this.j(R$id.mLayoutDownload)).setVisibility(0);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 21) {
                    if (usbDevice != null && usbDevice.getInterfaceCount() == 1) {
                        z2 = true;
                    }
                    if (z2) {
                        d.b("mouse", str);
                        return;
                    } else {
                        d.b("keyboard", str);
                        return;
                    }
                }
                if (usbDevice != null && (strA = yc.t.a(usbDevice)) != null && me.l.r(strA, "Mouse", true)) {
                    z2 = true;
                }
                if (z2) {
                    d.b("mouse", str);
                } else {
                    d.b("keyboard", str);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Boolean) obj).booleanValue(), (UsbDevice) obj2);
            return t.a;
        }
    }

    public static final class b implements CustomLinearLayout.OnItemFocusChangeListener {
        b() {
        }

        @Override // com.widget.custom.CustomLinearLayout.OnItemFocusChangeListener
        public void onItemFocusChange(View view, boolean z) {
            NotificationBar.this.s(view, z);
        }

        @Override // com.widget.custom.CustomLinearLayout.OnItemFocusChangeListener
        public void onLayoutFocusChange(View view, boolean z) {
            NotificationBar.this.s(view, z);
        }
    }

    public View j(int i) {
        Map<Integer, View> map = this.j;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public NotificationBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Locale locale = Locale.US;
        this.a = new SimpleDateFormat("hh:mm aaa", locale);
        this.b = new SimpleDateFormat("HH:mm", locale);
        this.i = "";
        new k.a(getContext()).a(R$layout.layout_notification_bar, this, new m(this));
    }

    private final void D() {
        if (this.c != null) {
            try {
                getContext().unregisterReceiver(this.c);
            } catch (IllegalArgumentException unused) {
                this.c = null;
            }
        }
    }

    private final void E() {
        z9.b bVar = this.d;
        if (bVar != null) {
            getContext().unregisterReceiver(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(NotificationBar notificationBar, View view, int i, ViewGroup viewGroup) {
        k.f(notificationBar, "this$0");
        k.f(view, "view");
        ViewGroup viewGroup2 = (ViewGroup) view;
        int childCount = viewGroup2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup2.getChildAt(0);
            viewGroup2.removeViewAt(0);
            notificationBar.addView(childAt);
        }
        notificationBar.w();
        notificationBar.g = true;
        Boolean bool = notificationBar.h;
        if (bool != null) {
            notificationBar.m(bool.booleanValue());
        }
        notificationBar.H();
    }

    /* JADX WARN: Unreachable blocks removed: 12, instructions: 15 */
    private final String n(String str) {
        return "Sin límite";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(NotificationBar notificationBar) {
        k.f(notificationBar, "this$0");
        ((LinearLayout) notificationBar.j(R$id.mLlSearch)).setVisibility(0);
        ((LinearLayout) notificationBar.j(R$id.mLlFilter)).setVisibility(0);
        l<? super View, t> lVar = notificationBar.f;
        if (lVar != null) {
            LinearLayout linearLayout = (LinearLayout) notificationBar.j(R$id.mSearchAndFilter);
            k.e(linearLayout, "mSearchAndFilter");
            lVar.invoke(linearLayout);
        }
    }

    private final void r(View view) {
        l<? super Integer, t> lVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.mIvSearch;
        if (numValueOf != null && numValueOf.intValue() == i) {
            l<? super Integer, t> lVar2 = this.e;
            if (lVar2 != null) {
                lVar2.invoke(0);
                return;
            }
            return;
        }
        int i2 = R$id.mIvPersonal;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            l<? super Integer, t> lVar3 = this.e;
            if (lVar3 != null) {
                lVar3.invoke(1);
                return;
            }
            return;
        }
        int i3 = R$id.mImgRecords;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            l<? super Integer, t> lVar4 = this.e;
            if (lVar4 != null) {
                lVar4.invoke(2);
                return;
            }
            return;
        }
        int i4 = R$id.mImgMessage;
        if (numValueOf != null && numValueOf.intValue() == i4) {
            l<? super Integer, t> lVar5 = this.e;
            if (lVar5 != null) {
                lVar5.invoke(3);
                return;
            }
            return;
        }
        int i5 = R$id.mTvMembership;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            l<? super Integer, t> lVar6 = this.e;
            if (lVar6 != null) {
                lVar6.invoke(4);
                return;
            }
            return;
        }
        int i6 = R$id.mIvDownload;
        if (numValueOf != null && numValueOf.intValue() == i6) {
            l<? super Integer, t> lVar7 = this.e;
            if (lVar7 != null) {
                lVar7.invoke(5);
                return;
            }
            return;
        }
        int i7 = R$id.mIvFilter;
        if (numValueOf == null || numValueOf.intValue() != i7 || (lVar = this.e) == null) {
            return;
        }
        lVar.invoke(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(View view, boolean z) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.mIvSearch;
        if (numValueOf != null && numValueOf.intValue() == i) {
            int i2 = R$id.mTvSearch;
            ((TextView) j(i2)).setVisibility(z ? 0 : 8);
            ((TextView) j(i2)).setSelected(z);
            return;
        }
        int i3 = R$id.mImgRecords;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            int i4 = R$id.mTextRecords;
            ((TextView) j(i4)).setVisibility(z ? 0 : 8);
            ((TextView) j(i4)).setSelected(z);
            return;
        }
        int i5 = R$id.mImgMessage;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            int i6 = R$id.mTextMessage;
            ((TextView) j(i6)).setVisibility(z ? 0 : 8);
            ((TextView) j(i6)).setSelected(z);
            return;
        }
        int i7 = R$id.mIvDownload;
        if (numValueOf != null && numValueOf.intValue() == i7) {
            int i8 = R$id.mTvDownload;
            ((TextView) j(i8)).setVisibility(z ? 0 : 8);
            ((TextView) j(i8)).setSelected(z);
            return;
        }
        int i9 = R$id.mIvPersonal;
        if (numValueOf != null && numValueOf.intValue() == i9) {
            int i10 = R$id.mTvPersonal;
            ((TextView) j(i10)).setVisibility(z ? 0 : 8);
            ((TextView) j(i10)).setSelected(z);
            return;
        }
        int i11 = R$id.mIvFilter;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            int i12 = R$id.mTvFilter;
            ((TextView) j(i12)).setVisibility(z ? 0 : 8);
            ((TextView) j(i12)).setSelected(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setListener$lambda$2(NotificationBar notificationBar) {
        k.f(notificationBar, "this$0");
        notificationBar.t();
        if (k2.a.a.a().b0()) {
            notificationBar.u();
        }
    }

    private final void t() {
        if (this.c == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            z9.a aVar = new z9.a();
            this.c = aVar;
            aVar.a(this);
            getContext().registerReceiver(this.c, intentFilter);
        }
    }

    private final void u() {
        if (this.d == null) {
            this.d = new z9.b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            z9.b bVar = this.d;
            if (bVar != null) {
                bVar.a(new a());
            }
            getContext().registerReceiver(this.d, intentFilter);
        }
    }

    private final void w() {
        if (!k2.a.a.a().b0()) {
            ((LinearLayout) j(R$id.mLayoutDownload)).setVisibility(8);
        }
        g.c("registerReceiver", new o(this), false);
        setViewDirection(-2);
        int i = R$id.mIvSearch;
        int i2 = R$id.mImgMessage;
        int i3 = R$id.mTvMembership;
        setChildView((ImageView) j(i), (ImageView) j(R$id.mIvFilter), (ImageView) j(i2), (ImageView) j(R$id.mImgRecords), (TextView) j(i3), (ImageView) j(R$id.mIvDownload), (ImageView) j(R$id.mIvPersonal));
        setOnItemFocusChangeListener(new b());
        setOnItemClickListener(new yc.p(this));
        ((TextView) j(i3)).setOnKeyListener(new q());
        ((ImageView) j(i)).setOnKeyListener(new r(this));
        ((ImageView) j(i2)).setOnKeyListener(new s());
        C();
        o9.a.a.g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(NotificationBar notificationBar, View view) {
        k.f(notificationBar, "this$0");
        notificationBar.r(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(NotificationBar notificationBar, View view, int i, KeyEvent keyEvent) {
        k.f(notificationBar, "this$0");
        return keyEvent.getAction() == 0 && i == 21 && ((TextView) notificationBar.j(R$id.mTvMembership)).getVisibility() == 8;
    }

    public final void C() {
        int i = R$id.mTextTime;
        if (((TextView) j(i)) != null) {
            if (DateFormat.is24HourFormat(getContext())) {
                ((TextView) j(i)).setText(this.b.format(new Date()));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.format(new Date()));
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(AutoSizeUtils.dp2px(getContext(), 16.0f)), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 33);
                ((TextView) j(i)).setText(spannableStringBuilder);
            }
        }
    }

    public final void F() {
        e0 e0Var = e0.a;
        if (!e0Var.M()) {
            ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(8);
        } else if (e0Var.G()) {
            ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(0);
        } else {
            ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(8);
        }
    }

    public final void G() {
        ((LinearLayout) j(R$id.mLayoutDownload)).setVisibility(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 */
    /* JADX WARN: Code duplicated, block: B:25:0x004a */
    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5 */
    public final void H() {
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null && this.g) {
            e0 e0Var = e0.a;
            if (e0Var.M()) {
                String userIdentity = data.getUserIdentity();
                if (userIdentity != null) {
                    switch (userIdentity) {
                        case "2":
                            int i = R$id.mTvMembership;
                            TextView textView = (TextView) j(i);
                            Context context = getContext();
                            k.c(context);
                            textView.setText(context.getString(R$string.personal_join_membership));
                            ((TextView) j(i)).setVisibility(0);
                            break;
                        case "3":
                        case "4":
                            AuthInfoList authInfoListB = e0Var.B();
                            if (authInfoListB != null) {
                                ((TextView) j(R$id.mTvMembership)).setVisibility(8);
                            } else {
                                String serviceType = authInfoListB.getServiceType();
                                if (serviceType == null) {
                                    serviceType = me.l.m("", "\n", " ", false, 4, null);
                                }
                                String invalidTime = authInfoListB.getInvalidTime();
                                if (invalidTime == null) {
                                    invalidTime = "";
                                }
                                String strN = n(invalidTime);
                                int i2 = R$id.mTvMembership;
                                TextView textView2 = (TextView) j(i2);
                                z zVar = z.a;
                                Context context2 = getContext();
                                k.c(context2);
                                String string = context2.getString(R.string.home_plan);
                                k.e(string, "context!!.getString(com.module.R.string.home_plan)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{serviceType, strN}, 2));
                                k.e(str, "format(format, *args)");
                                textView2.setText(str);
                                ((TextView) j(i2)).setVisibility(0);
                            }
                            break;
                        default:
                            int i3 = R$id.mTvMembership;
                            TextView textView3 = (TextView) j(i3);
                            Context context3 = getContext();
                            k.c(context3);
                            textView3.setText(context3.getString(R$string.personal_join_membership));
                            ((TextView) j(i3)).setVisibility(0);
                            break;
                    }
                } else {
                    int i4 = R$id.mTvMembership;
                    TextView textView4 = (TextView) j(i4);
                    Context context4 = getContext();
                    k.c(context4);
                    textView4.setText(context4.getString(R$string.personal_join_membership));
                    ((TextView) j(i4)).setVisibility(0);
                }
                if (e0Var.G()) {
                    ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(0);
                } else {
                    ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(8);
                }
            } else {
                ((ImageView) j(R$id.mIvCouponFlag)).setVisibility(8);
                ((TextView) j(R$id.mTvMembership)).setVisibility(8);
            }
        }
        e0 e0Var2 = e0.a;
        if (!e0Var2.O()) {
            ((ImageView) j(R$id.mIvVipFlag)).setVisibility(8);
            return;
        }
        UserInfo userInfoX = e0Var2.x();
        if (!k.a(userInfoX != null ? userInfoX.getUserIdentity() : null, CdnType.DIGITAL_TYPE_QINIU)) {
            UserInfo userInfoX2 = e0Var2.x();
            if (!k.a(userInfoX2 != null ? userInfoX2.getUserIdentity() : null, CdnType.DIGITAL_TYPE_AWS)) {
                ((ImageView) j(R$id.mIvVipFlag)).setVisibility(8);
                return;
            }
        }
        ((ImageView) j(R$id.mIvVipFlag)).setVisibility(0);
    }

    @Override // o9.b
    public void I0() {
        o9.a.a.i(this);
        post(new n(this));
    }

    @Override // z9.a.InterfaceC0002a
    public void b(int i) {
        if (i == -200) {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_0);
            return;
        }
        if (i == 1) {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_1);
            return;
        }
        if (i == 2) {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_2);
            return;
        }
        if (i == 3) {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_3);
        } else if (i != 4) {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_0);
        } else {
            ((ImageView) j(R$id.mImgWifi)).setImageResource(R$mipmap.ic_wifi_level_4);
        }
    }

    public final void m(boolean z) {
        if (!this.g) {
            this.h = Boolean.valueOf(z);
            return;
        }
        ((ImageView) j(R$id.mIvSearch)).setFocusable(z);
        ((ImageView) j(R$id.mIvFilter)).setFocusable(z);
        ((ImageView) j(R$id.mIvPersonal)).setFocusable(z);
        ((ImageView) j(R$id.mIvDownload)).setFocusable(z);
        ((ImageView) j(R$id.mImgRecords)).setFocusable(z);
        ((ImageView) j(R$id.mImgMessage)).setFocusable(z);
        ((TextView) j(R$id.mTvMembership)).setFocusable(z);
    }

    public final void o() {
        if (this.g) {
            int i = R$id.mTvMembership;
            if (((TextView) j(i)).getVisibility() == 0) {
                ((TextView) j(i)).requestFocus();
            } else {
                requestFocus();
            }
        }
    }

    public final void p() {
        ((ImageView) j(R$id.mImgMessage)).requestFocus();
    }

    public final void setMsgNumber(int i) {
        TextView textView;
        if (i > 0) {
            int i2 = R$id.mTextMsgNumber;
            ((TextView) j(i2)).setText(String.valueOf(i));
            if (((ImageView) j(R$id.mImgMessage)).hasFocus() || (textView = (TextView) j(i2)) == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        int i3 = R$id.mTextMsgNumber;
        TextView textView2 = (TextView) j(i3);
        if (textView2 != null) {
            textView2.setText("");
        }
        TextView textView3 = (TextView) j(i3);
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public final void setOnGuideCallback(l<? super View, t> lVar) {
        k.f(lVar, "callback");
        this.f = lVar;
    }

    public final void setOnIconClickListener(l<? super Integer, t> lVar) {
        k.f(lVar, "listener");
        this.e = lVar;
    }

    public final void setTime(n1.a aVar) {
        k.f(aVar, "timeInfo");
        int i = R$id.mTextTime;
        if (((TextView) j(i)) != null) {
            if (DateFormat.is24HourFormat(getContext())) {
                ((TextView) j(i)).setText(this.b.format(new Date(aVar.a())));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.format(new Date(aVar.a())));
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(AutoSizeUtils.dp2px(getContext(), 16.0f)), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 33);
                ((TextView) j(i)).setText(spannableStringBuilder);
            }
        }
    }

    public final void v() {
        if (this.g) {
            int i = R$id.mLlSearch;
            if (((LinearLayout) j(i)).getVisibility() == 0) {
                ((LinearLayout) j(i)).requestFocus();
            } else {
                requestFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 22) {
            return true;
        }
        return false;
    }

    private final void B() {
        if (m2.l.c(getContext()) && !m2.l.a(getContext())) {
            ((ImageView) j(R$id.mImgWifi)).setVisibility(0);
            ((ImageView) j(R$id.mImgEthernet)).setVisibility(8);
            if (k.a(this.i, "wired")) {
                d.d("wired", "stop");
            }
            d.d("wlan", "start");
            this.i = "wlan";
            return;
        }
        if (!m2.l.c(getContext()) && m2.l.a(getContext())) {
            ((ImageView) j(R$id.mImgWifi)).setVisibility(8);
            ((ImageView) j(R$id.mImgEthernet)).setVisibility(0);
            if (k.a(this.i, "wlan")) {
                d.d("wlan", "stop");
            }
            d.d("wired", "start");
            this.i = "wired";
            return;
        }
        if (!m2.l.c(getContext()) && !m2.l.a(getContext())) {
            ((ImageView) j(R$id.mImgWifi)).setVisibility(0);
            ((ImageView) j(R$id.mImgEthernet)).setVisibility(0);
            if (k.a(this.i, "wired")) {
                d.d("wired", "stop");
            } else if (k.a(this.i, "wlan")) {
                d.d("wlan", "stop");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 21) {
            return true;
        }
        return false;
    }

    @Override // z9.a.InterfaceC0002a
    public void a(NetworkInfo networkInfo) {
        try {
            B();
            if (networkInfo != null && networkInfo.isConnected()) {
                int i = R$id.mImgEthernet;
                ((ImageView) j(i)).setVisibility(0);
                ((ImageView) j(i)).setImageResource(R$mipmap.icon_net_work_on);
            } else {
                ((ImageView) j(R$id.mImgEthernet)).setImageResource(R$mipmap.icon_net_work_off);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        D();
        E();
    }
}
