package s8;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mine.R;
import com.module.ui.activity.WebActivity;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.ConfigInfoBean;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q extends s8.c<m8.k> implements m8.l {
    private boolean C0;
    public Map<Integer, View> D0 = new LinkedHashMap();
    private final String B0 = "FeedBackFragment";

    static final class a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("extra_url", this.e);
            kotlin.jvm.internal.k.e(intentPutExtra, "it.putExtra(WebActivity.EXTRA_URL, url)");
            return intentPutExtra;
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
            return m2.m.c(str, bd.b.j(420), bd.b.j(420));
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        c() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            if (bitmap != null) {
                ((ImageView) q.this.U9(R.id.setting_feedback_scan_qr)).setImageBitmap(bitmap);
            }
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

    @Override // s8.c
    protected boolean F9() {
        return false;
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View U9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.D0;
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

    /* JADX WARN: Code duplicated, block: B:145:0x029d */
    /* JADX WARN: Code duplicated, block: B:161:0x02cf */
    /* JADX WARN: Code duplicated, block: B:70:0x0184 */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7 */
    @Override // m8.l
    public void b0(String str) {
        String str2;
        String strSubstring;
        String strSubstring2;
        String str3;
        String strSubstring3;
        String strSubstring4;
        kotlin.jvm.internal.k.f(str, "bean");
        ca.k.a.g("Properties", str);
        Object objFromJson = v2.d.a().fromJson(str, ConfigInfoBean.class);
        kotlin.jvm.internal.k.e(objFromJson, "jsoner.fromJson(bean, ConfigInfoBean::class.java)");
        ConfigInfoBean configInfoBean = (ConfigInfoBean) objFromJson;
        ca.w wVar = ca.w.a;
        wVar.R(true);
        wVar.N(true);
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) U9(R.id.mLayoutFeedback);
        if (autoLinearLayout != null && autoLinearLayout.getVisibility() == 0) {
            if (wa.b.f(configInfoBean.getOfficialWebsiteLink())) {
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) U9(R.id.tvWebTips);
                if (autoLinearLayout2 != null) {
                    autoLinearLayout2.setVisibility(0);
                }
                TextView textView = (TextView) U9(R.id.mTvWebsite);
                if (textView != null) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = a7().getString(R.string.feedback_offical_website);
                    kotlin.jvm.internal.k.e(string, "resources.getString(R.st…feedback_offical_website)");
                    String str4 = String.format(string, Arrays.copyOf(new Object[]{configInfoBean.getOfficialWebsiteLink()}, 1));
                    kotlin.jvm.internal.k.e(str4, "format(format, *args)");
                    textView.setText(Html.fromHtml(str4));
                }
            } else {
                TextView textView2 = (TextView) U9(R.id.mTvWebsite);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
            if (wa.b.f(configInfoBean.getCustomerEmail())) {
                AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) U9(R.id.mTvEmailTips);
                if (autoLinearLayout3 != null) {
                    autoLinearLayout3.setVisibility(0);
                }
                TextView textView3 = (TextView) U9(R.id.mTvEmail);
                if (textView3 != null) {
                    kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                    String string2 = a7().getString(R.string.feedback_email);
                    kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.feedback_email)");
                    String str5 = String.format(string2, Arrays.copyOf(new Object[]{configInfoBean.getCustomerEmail()}, 1));
                    kotlin.jvm.internal.k.e(str5, "format(format, *args)");
                    textView3.setText(Html.fromHtml(str5));
                }
            } else {
                TextView textView4 = (TextView) U9(R.id.mTvEmail);
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            if (wa.b.f(configInfoBean.getWhatsAppA())) {
                AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.llWhatsAppTips);
                if (autoRelativeLayout != null) {
                    autoRelativeLayout.setVisibility(0);
                }
                String whatsAppA = configInfoBean.getWhatsAppA();
                Integer numValueOf = whatsAppA != null ? Integer.valueOf(me.l.C(whatsAppA, "/“", 0, false, 6, null)) : null;
                Integer numValueOf2 = whatsAppA != null ? Integer.valueOf(me.l.C(whatsAppA, "”/", 0, false, 6, null)) : null;
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    if (whatsAppA == null) {
                        strSubstring4 = null;
                    } else {
                        String str6 = whatsAppA.length() > 0 ? whatsAppA : null;
                        if (str6 == null) {
                            strSubstring4 = null;
                        } else {
                            int iA = je.d.a(numValueOf != null ? numValueOf.intValue() + 2 : 0, 0);
                            if (iA > iIntValue || iIntValue > str6.length()) {
                                strSubstring4 = null;
                            } else {
                                strSubstring4 = str6.substring(iA, iIntValue);
                                kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    str3 = strSubstring4;
                } else {
                    str3 = null;
                }
                if (whatsAppA == null) {
                    strSubstring3 = null;
                } else {
                    if (!(whatsAppA.length() > 0)) {
                        whatsAppA = null;
                    }
                    if (whatsAppA != null) {
                        strSubstring3 = whatsAppA.substring(je.d.f(numValueOf2 != null ? numValueOf2.intValue() + 2 : 0, 0, whatsAppA.length()), whatsAppA.length());
                        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring3 = null;
                    }
                }
                TextView textView5 = (TextView) U9(R.id.tvWhatsApp);
                if (textView5 != null) {
                    textView5.setText(str3 != null ? me.l.m(str3, "“", "", false, 4, null) : null);
                }
                TextView textView6 = (TextView) U9(R.id.tvWhatsAppTime);
                if (textView6 != null) {
                    textView6.setText(strSubstring3 != null ? me.l.m(strSubstring3, "“", "", false, 4, null) : null);
                }
            } else {
                AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.llWhatsAppTips);
                if (autoRelativeLayout2 != null) {
                    autoRelativeLayout2.setVisibility(8);
                }
                TextView textView7 = (TextView) U9(R.id.tvWhatsApp);
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                TextView textView8 = (TextView) U9(R.id.tvWhatsAppTime);
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            }
            if (!wa.b.f(configInfoBean.getWhatsAppB())) {
                AutoRelativeLayout autoRelativeLayout3 = (AutoRelativeLayout) U9(R.id.llWhatsAppTipsTwo);
                if (autoRelativeLayout3 != null) {
                    autoRelativeLayout3.setVisibility(8);
                }
                TextView textView9 = (TextView) U9(R.id.tvWhatsAppTwo);
                if (textView9 != null) {
                    textView9.setVisibility(8);
                }
                TextView textView10 = (TextView) U9(R.id.tvWhatsAppTimeTwo);
                if (textView10 == null) {
                    return;
                }
                textView10.setVisibility(8);
                return;
            }
            AutoRelativeLayout autoRelativeLayout4 = (AutoRelativeLayout) U9(R.id.llWhatsAppTipsTwo);
            if (autoRelativeLayout4 != null) {
                autoRelativeLayout4.setVisibility(0);
            }
            String whatsAppB = configInfoBean.getWhatsAppB();
            Integer numValueOf3 = whatsAppB != null ? Integer.valueOf(me.l.C(whatsAppB, "/“", 0, false, 6, null)) : null;
            Integer numValueOf4 = whatsAppB != null ? Integer.valueOf(me.l.C(whatsAppB, "”/", 0, false, 6, null)) : null;
            if (numValueOf4 != null) {
                int iIntValue2 = numValueOf4.intValue();
                if (whatsAppB == null) {
                    strSubstring2 = null;
                } else {
                    String str7 = whatsAppB.length() > 0 ? whatsAppB : null;
                    if (str7 == null) {
                        strSubstring2 = null;
                    } else {
                        int iA2 = je.d.a(numValueOf3 != null ? numValueOf3.intValue() + 2 : 0, 0);
                        if (iA2 > iIntValue2 || iIntValue2 > str7.length()) {
                            strSubstring2 = null;
                        } else {
                            strSubstring2 = str7.substring(iA2, iIntValue2);
                            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        }
                    }
                }
                str2 = strSubstring2;
            } else {
                str2 = null;
            }
            if (whatsAppB == null) {
                strSubstring = null;
            } else {
                if (!(whatsAppB.length() > 0)) {
                    whatsAppB = null;
                }
                if (whatsAppB != null) {
                    strSubstring = whatsAppB.substring(je.d.f(numValueOf4 != null ? numValueOf4.intValue() + 2 : 0, 0, whatsAppB.length()), whatsAppB.length());
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = null;
                }
            }
            TextView textView11 = (TextView) U9(R.id.tvWhatsAppTwo);
            if (textView11 != null) {
                textView11.setText(str2 != null ? me.l.m(str2, "“", "", false, 4, null) : null);
            }
            TextView textView12 = (TextView) U9(R.id.tvWhatsAppTimeTwo);
            if (textView12 == null) {
                return;
            }
            textView12.setText(strSubstring != null ? me.l.m(strSubstring, "“", "", false, 4, null) : null);
        }
    }

    @Override // s8.c
    public void k9() {
        this.D0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(q qVar, View view) {
        String userType;
        GetAuthInfoResultData data;
        kotlin.jvm.internal.k.f(qVar, "this$0");
        Context contextG6 = qVar.G6();
        if (contextG6 == null || !ca.c0.g(contextG6)) {
            return;
        }
        String strO = k9.d.a.o();
        String strJ = k2.a.a.a().j(contextG6);
        String language = Locale.getDefault().getLanguage();
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG == null || (data = getAuthInfoResultG.getData()) == null || (userType = data.getUserType()) == null) {
            userType = "";
        }
        ca.y.d(ca.y.a, contextG6, WebActivity.class, null, new a("http://" + strO + "/#/tv-help?appId=" + strJ + "&lang=" + language + "&userType=" + userType + "&timestamp=" + new Date().getTime() + "&portalCode=" + eb.e0.a.s()), 2, null);
    }

    private final void W9() {
        String email;
        GetAuthInfoResultData data;
        String showFlag;
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Object[] objArr = new Object[8];
        objArr[0] = k9.d.a.o();
        Context contextG6 = G6();
        objArr[1] = contextG6 != null ? k2.a.a.a().j(contextG6) : null;
        eb.e0 e0Var = eb.e0.a;
        objArr[2] = e0Var.o();
        objArr[3] = Locale.getDefault().getLanguage();
        objArr[4] = Integer.valueOf(m2.c.l(G6()));
        UserInfo userInfoX = e0Var.x();
        String str = "";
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
        String str2 = String.format("http://%s/#/feedback?appId=%s&userId=%s&lang=%s&appVersion=%s&email=%s&tvType=1&userType=%s&timeStamp=%s", Arrays.copyOf(objArr, 8));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        Observable observableJust = Observable.just(str2);
        final b bVar = b.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: s8.n
            public final Object apply(Object obj) {
                return q.X9(bVar, obj);
            }
        }).compose(N3()).compose(v2.f.a());
        final c cVar = new c();
        Consumer consumer = new Consumer() { // from class: s8.o
            public final void accept(Object obj) {
                q.Y9(cVar, obj);
            }
        };
        final d dVar = d.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: s8.p
            public final void accept(Object obj) {
                q.Z9(dVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap X9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0254 */
    /* JADX WARN: Code duplicated, block: B:149:0x0287 */
    /* JADX WARN: Code duplicated, block: B:58:0x011e */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 */
    private final void aa() {
        String str;
        String strSubstring;
        String strSubstring2;
        String str2;
        String strSubstring3;
        String strSubstring4;
        ca.w wVar = ca.w.a;
        if (TextUtils.isEmpty(wVar.u())) {
            ((m8.k) u9()).getConfig();
            return;
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) U9(R.id.mLayoutFeedback);
        if (autoLinearLayout != null && autoLinearLayout.getVisibility() == 0) {
            String strY = wVar.y();
            if (wa.b.f(strY)) {
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) U9(R.id.tvWebTips);
                if (autoLinearLayout2 != null) {
                    autoLinearLayout2.setVisibility(0);
                }
                TextView textView = (TextView) U9(R.id.mTvWebsite);
                if (textView != null) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String string = a7().getString(R.string.feedback_offical_website);
                    kotlin.jvm.internal.k.e(string, "resources.getString(R.st…feedback_offical_website)");
                    String str3 = String.format(string, Arrays.copyOf(new Object[]{strY}, 1));
                    kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                    textView.setText(Html.fromHtml(str3));
                }
            } else {
                TextView textView2 = (TextView) U9(R.id.mTvWebsite);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
            if (wa.b.f(wVar.I())) {
                AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.llWhatsAppTips);
                if (autoRelativeLayout != null) {
                    autoRelativeLayout.setVisibility(0);
                }
                Log.d(this.B0, "getConfig ; EmailUtil.whatsAppA:" + wVar.I());
                String strI = wVar.I();
                Integer numValueOf = strI != null ? Integer.valueOf(me.l.C(strI, "/“", 0, false, 6, null)) : null;
                Integer numValueOf2 = strI != null ? Integer.valueOf(me.l.C(strI, "”/", 0, false, 6, null)) : null;
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    if (strI == null) {
                        strSubstring4 = null;
                    } else {
                        String str4 = strI.length() > 0 ? strI : null;
                        if (str4 == null) {
                            strSubstring4 = null;
                        } else {
                            int iA = je.d.a(numValueOf != null ? numValueOf.intValue() + 2 : 0, 0);
                            if (iA > iIntValue || iIntValue > str4.length()) {
                                strSubstring4 = null;
                            } else {
                                strSubstring4 = str4.substring(iA, iIntValue);
                                kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    str2 = strSubstring4;
                } else {
                    str2 = null;
                }
                if (strI == null) {
                    strSubstring3 = null;
                } else {
                    if (!(strI.length() > 0)) {
                        strI = null;
                    }
                    if (strI != null) {
                        strSubstring3 = strI.substring(je.d.f(numValueOf2 != null ? numValueOf2.intValue() + 2 : 0, 0, strI.length()), strI.length());
                        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring3 = null;
                    }
                }
                TextView textView3 = (TextView) U9(R.id.tvWhatsApp);
                if (textView3 != null) {
                    textView3.setText(str2 != null ? me.l.m(str2, "“", "", false, 4, null) : null);
                }
                TextView textView4 = (TextView) U9(R.id.tvWhatsAppTime);
                if (textView4 != null) {
                    textView4.setText(strSubstring3 != null ? me.l.m(strSubstring3, "“", "", false, 4, null) : null);
                }
            } else {
                AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.llWhatsAppTips);
                if (autoRelativeLayout2 != null) {
                    autoRelativeLayout2.setVisibility(8);
                }
                TextView textView5 = (TextView) U9(R.id.tvWhatsApp);
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
                TextView textView6 = (TextView) U9(R.id.tvWhatsAppTime);
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
            }
            if (wa.b.f(wVar.J())) {
                AutoRelativeLayout autoRelativeLayout3 = (AutoRelativeLayout) U9(R.id.llWhatsAppTipsTwo);
                if (autoRelativeLayout3 != null) {
                    autoRelativeLayout3.setVisibility(0);
                }
                Log.d(this.B0, "getConfig ; EmailUtil.whatsAppB:" + wVar.J());
                String strJ = wVar.J();
                Integer numValueOf3 = strJ != null ? Integer.valueOf(me.l.C(strJ, "/“", 0, false, 6, null)) : null;
                Integer numValueOf4 = strJ != null ? Integer.valueOf(me.l.C(strJ, "”/", 0, false, 6, null)) : null;
                if (numValueOf4 != null) {
                    int iIntValue2 = numValueOf4.intValue();
                    if (strJ == null) {
                        strSubstring2 = null;
                    } else {
                        String str5 = strJ.length() > 0 ? strJ : null;
                        if (str5 == null) {
                            strSubstring2 = null;
                        } else {
                            int iA2 = je.d.a(numValueOf3 != null ? numValueOf3.intValue() + 2 : 0, 0);
                            if (iA2 > iIntValue2 || iIntValue2 > str5.length()) {
                                strSubstring2 = null;
                            } else {
                                strSubstring2 = str5.substring(iA2, iIntValue2);
                                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    str = strSubstring2;
                } else {
                    str = null;
                }
                if (strJ == null) {
                    strSubstring = null;
                } else {
                    if (!(strJ.length() > 0)) {
                        strJ = null;
                    }
                    if (strJ != null) {
                        strSubstring = strJ.substring(je.d.f(numValueOf4 != null ? numValueOf4.intValue() + 2 : 0, 0, strJ.length()), strJ.length());
                        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = null;
                    }
                }
                TextView textView7 = (TextView) U9(R.id.tvWhatsAppTwo);
                if (textView7 != null) {
                    textView7.setText(str != null ? me.l.m(str, "“", "", false, 4, null) : null);
                }
                TextView textView8 = (TextView) U9(R.id.tvWhatsAppTimeTwo);
                if (textView8 != null) {
                    textView8.setText(strSubstring != null ? me.l.m(strSubstring, "“", "", false, 4, null) : null);
                }
            } else {
                AutoRelativeLayout autoRelativeLayout4 = (AutoRelativeLayout) U9(R.id.llWhatsAppTipsTwo);
                if (autoRelativeLayout4 != null) {
                    autoRelativeLayout4.setVisibility(8);
                }
                TextView textView9 = (TextView) U9(R.id.tvWhatsAppTwo);
                if (textView9 != null) {
                    textView9.setVisibility(8);
                }
                TextView textView10 = (TextView) U9(R.id.tvWhatsAppTimeTwo);
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
            }
            AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) U9(R.id.mTvEmailTips);
            if (autoLinearLayout3 != null) {
                autoLinearLayout3.setVisibility(0);
            }
            TextView textView11 = (TextView) U9(R.id.mTvEmail);
            if (textView11 == null) {
                return;
            }
            kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
            String string2 = a7().getString(R.string.feedback_email);
            kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.feedback_email)");
            String str6 = String.format(string2, Arrays.copyOf(new Object[]{wVar.u()}, 1));
            kotlin.jvm.internal.k.e(str6, "format(format, *args)");
            textView11.setText(Html.fromHtml(str6));
        }
    }

    @Override // m8.l
    public void B(int i) {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) U9(R.id.llWhatsAppTips);
        if (autoRelativeLayout != null) {
            autoRelativeLayout.setVisibility(8);
        }
        AutoRelativeLayout autoRelativeLayout2 = (AutoRelativeLayout) U9(R.id.llWhatsAppTipsTwo);
        if (autoRelativeLayout2 != null) {
            autoRelativeLayout2.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) U9(R.id.mTvEmailTips);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) U9(R.id.tvWebTips);
        if (autoLinearLayout2 == null) {
            return;
        }
        autoLinearLayout2.setVisibility(8);
    }

    @Override // s8.c
    public boolean J9() {
        TextView textView = (TextView) U9(R.id.mTvHelpCenter);
        return textView != null && textView.getVisibility() == 0;
    }

    @Override // s8.c
    public void M9() {
        TextView textView = (TextView) U9(R.id.mTvHelpCenter);
        if (textView != null) {
            textView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: ba, reason: from bridge method before code generation */
    public m8.k w9() {
        return new o8.o(this, this);
    }

    public void l9() {
        int i = R.id.mTvHelpCenter;
        ((TextView) U9(i)).setPaintFlags(8);
        ((TextView) U9(i)).getPaint().setAntiAlias(true);
        ((TextView) U9(i)).setOnClickListener(new View.OnClickListener() { // from class: s8.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.V9(this.a, view);
            }
        });
        W9();
    }

    public boolean v9() {
        return this.C0;
    }

    public int y9() {
        return R.layout.fragment_feedback;
    }

    public void e8() {
        super.e8();
        aa();
    }
}
