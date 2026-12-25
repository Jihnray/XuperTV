package s8;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import ca.s1;
import com.mine.R;
import com.module.event.AccountLogoutEvent;
import com.module.event.AuthAndSlbRefreshSource;
import com.module.event.RefreshAuthAndSlbEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.AuthInfoList;
import core.request.result.UserInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends c<m8.c> implements m8.d, View.OnClickListener {
    public Map<Integer, View> C0 = new LinkedHashMap();
    private boolean B0 = true;

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View Q9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.C0;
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

    public void k9() {
        this.C0.clear();
    }

    protected void o9() {
    }

    /* JADX WARN: Unreachable blocks removed: 12, instructions: 15 */
    private final String S9(String str) {
        return "Sin límite";
    }

    private final String U9(String str) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            int iC = me.l.C(str, "@", 0, false, 6, null);
            int i = 0;
            int i2 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i3 = i2 + 1;
                if (i2 <= iC + (-1) && iC + (-3) <= i2) {
                    sb2.append("*");
                } else {
                    sb2.append(cCharAt);
                }
                i++;
                i2 = i3;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.k.e(string, "emailShow.toString()");
        return string;
    }

    private final boolean W9() {
        int i = R.id.mBtChangePwd;
        TextView textView = (TextView) Q9(i);
        if (!(textView != null && textView.getVisibility() == 0)) {
            return false;
        }
        TextView textView2 = (TextView) Q9(i);
        if (textView2 != null) {
            textView2.requestFocus();
        }
        return true;
    }

    private final boolean X9() {
        int i = R.id.mBtReemCode;
        TextView textView = (TextView) Q9(i);
        boolean z = false;
        if (textView != null && textView.isShown()) {
            z = true;
        }
        if (!z) {
            return W9();
        }
        TextView textView2 = (TextView) Q9(i);
        if (textView2 != null) {
            textView2.requestFocus();
        }
        return true;
    }

    private final boolean Y9() {
        int i = R.id.mTvReemCode;
        TextView textView = (TextView) Q9(i);
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = (TextView) Q9(i);
            if (textView2 != null) {
                textView2.requestFocus();
            }
            return true;
        }
        int i2 = R.id.mBtnRefreshAuth;
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(i2);
        if (!(autoLinearLayout != null && autoLinearLayout.getVisibility() == 0)) {
            return false;
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) Q9(i2);
        if (autoLinearLayout2 != null) {
            autoLinearLayout2.requestFocus();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:108:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:111:0x01be */
    /* JADX WARN: Code duplicated, block: B:112:0x01c3 */
    /* JADX WARN: Code duplicated, block: B:115:0x01ca */
    /* JADX WARN: Code duplicated, block: B:118:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:119:0x01e3 */
    /* JADX WARN: Code duplicated, block: B:122:0x01ee */
    /* JADX WARN: Code duplicated, block: B:125:0x0201 */
    /* JADX WARN: Code duplicated, block: B:127:0x0207 */
    /* JADX WARN: Code duplicated, block: B:136:0x0228 */
    /* JADX WARN: Code duplicated, block: B:140:0x0236 */
    /* JADX WARN: Code duplicated, block: B:144:0x0244 */
    /* JADX WARN: Code duplicated, block: B:148:0x0290 */
    /* JADX WARN: Code duplicated, block: B:152:0x029f */
    /* JADX WARN: Code duplicated, block: B:153:0x02a4 */
    /* JADX WARN: Code duplicated, block: B:160:0x02b9 */
    /* JADX WARN: Code duplicated, block: B:164:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:168:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:172:0x0321 */
    /* JADX WARN: Code duplicated, block: B:176:0x032f */
    /* JADX WARN: Code duplicated, block: B:180:0x037c */
    /* JADX WARN: Code duplicated, block: B:181:0x0381 */
    /* JADX WARN: Code duplicated, block: B:189:0x0397 */
    /* JADX WARN: Code duplicated, block: B:193:0x03a5 */
    /* JADX WARN: Code duplicated, block: B:197:0x03b3 */
    /* JADX WARN: Code duplicated, block: B:201:0x03ff */
    /* JADX WARN: Code duplicated, block: B:205:0x040d */
    /* JADX WARN: Code duplicated, block: B:209:0x0459 */
    /* JADX WARN: Code duplicated, block: B:213:0x0467 */
    /* JADX WARN: Code duplicated, block: B:217:0x04b3 */
    /* JADX WARN: Code duplicated, block: B:221:0x04c2 */
    /* JADX WARN: Code duplicated, block: B:222:0x04c7 */
    /* JADX WARN: Code duplicated, block: B:229:0x04dd */
    /* JADX WARN: Code duplicated, block: B:233:0x04eb */
    /* JADX WARN: Code duplicated, block: B:237:0x04f9 */
    /* JADX WARN: Code duplicated, block: B:241:0x0545 */
    /* JADX WARN: Code duplicated, block: B:245:0x0553 */
    /* JADX WARN: Code duplicated, block: B:249:0x059f */
    /* JADX WARN: Code duplicated, block: B:253:0x05ad */
    /* JADX WARN: Code duplicated, block: B:257:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:261:0x0607 */
    /* JADX WARN: Code duplicated, block: B:265:0x0654 */
    /* JADX WARN: Code duplicated, block: B:266:0x0659 */
    /* JADX WARN: Code duplicated, block: B:269:0x0662 */
    /* JADX WARN: Code duplicated, block: B:273:0x0670 */
    /* JADX WARN: Code duplicated, block: B:277:0x067e */
    /* JADX WARN: Code duplicated, block: B:281:0x068b */
    /* JADX WARN: Code duplicated, block: B:282:0x0690 */
    /* JADX WARN: Code duplicated, block: B:284:0x0696 */
    /* JADX WARN: Code duplicated, block: B:287:0x069f */
    /* JADX WARN: Code duplicated, block: B:290:0x06a8 */
    /* JADX WARN: Code duplicated, block: B:293:0x06b3 */
    /* JADX WARN: Code duplicated, block: B:297:0x06c1 */
    /* JADX WARN: Code duplicated, block: B:301:0x06cf */
    /* JADX WARN: Code duplicated, block: B:305:0x06dd */
    /* JADX WARN: Code duplicated, block: B:309:0x071b */
    /* JADX WARN: Code duplicated, block: B:310:0x0720 */
    /* JADX WARN: Code duplicated, block: B:313:0x072b */
    /* JADX WARN: Code duplicated, block: B:317:0x073a */
    /* JADX WARN: Code duplicated, block: B:318:0x073f */
    /* JADX WARN: Code duplicated, block: B:321:0x0748 */
    /* JADX WARN: Code duplicated, block: B:325:0x0756 */
    /* JADX WARN: Code duplicated, block: B:329:0x0764 */
    /* JADX WARN: Code duplicated, block: B:333:0x0770 */
    /* JADX WARN: Code duplicated, block: B:43:0x00af */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9 */
    /* JADX WARN: Unreachable blocks removed: 24, instructions: 56 */
    private final void Z9() {
        String userId;
        String mobile;
        String areaCode;
        String areaCode2;
        String bindMobile;
        String email;
        String bindMail;
        String hasPwd;
        int i;
        AutoRelativeLayout autoRelativeLayout;
        TextView textView;
        UserInfo userInfoX;
        String userIdentity;
        TextView textView2;
        AutoRelativeLayout autoRelativeLayout2;
        AutoLinearLayout autoLinearLayout;
        AutoLinearLayout autoLinearLayout2;
        TextView textView3;
        TextView textView4;
        AuthInfoList authInfoListB;
        AutoLinearLayout autoLinearLayout3;
        AutoLinearLayout autoLinearLayout4;
        AutoLinearLayout autoLinearLayout5;
        TextView textView5;
        AutoLinearLayout autoLinearLayout6;
        TextView textView6;
        TextView textView7;
        List listE;
        Integer numValueOf;
        AutoRelativeLayout autoRelativeLayout3;
        AutoLinearLayout autoLinearLayout7;
        AutoLinearLayout autoLinearLayout8;
        TextView textView8;
        AutoLinearLayout autoLinearLayout9;
        AutoLinearLayout autoLinearLayout10;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        TextView textView13;
        TextView textView14;
        TextView textView15;
        TextView textView16;
        AutoLinearLayout autoLinearLayout11;
        AutoLinearLayout autoLinearLayout12;
        TextView textView17;
        TextView textView18;
        TextView textView19;
        TextView textView20;
        TextView textView21;
        TextView textView22;
        TextView textView23;
        AutoLinearLayout autoLinearLayout13;
        AutoLinearLayout autoLinearLayout14;
        TextView textView24;
        TextView textView25;
        TextView textView26;
        TextView textView27;
        AutoLinearLayout autoLinearLayout15;
        AutoLinearLayout autoLinearLayout16;
        TextView textView28;
        TextView textView29;
        TextView textView30;
        TextView textView31;
        ImageView imageView;
        AutoLinearLayout autoLinearLayout17 = (AutoLinearLayout) Q9(R.id.mLayoutRefreshAuth);
        if (autoLinearLayout17 != null) {
            autoLinearLayout17.setVisibility(0);
        }
        AutoLinearLayout autoLinearLayout18 = (AutoLinearLayout) Q9(R.id.mBtnRefreshAuth);
        if (autoLinearLayout18 != null) {
            autoLinearLayout18.setVisibility(0);
        }
        int i2 = R.id.mTvReemCode;
        TextView textView32 = (TextView) Q9(i2);
        if (textView32 != null) {
            textView32.setVisibility(8);
        }
        eb.e0 e0Var = eb.e0.a;
        if (kotlin.jvm.internal.k.a(e0Var.d(), "6")) {
            userId = e0Var.y();
        } else {
            UserInfo userInfoX2 = e0Var.x();
            userId = userInfoX2 != null ? userInfoX2.getUserId() : null;
        }
        String strValueOf = String.valueOf(userId);
        TextView textView33 = (TextView) Q9(R.id.mTvUserName);
        if (textView33 != null) {
            textView33.setText(k2.a.a.a().b(strValueOf));
        }
        if (e0Var.O()) {
            UserInfo userInfoX3 = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX3 != null ? userInfoX3.getUserIdentity() : null, "3")) {
                imageView = (ImageView) Q9(R.id.mIvAccountPhoto);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.bg_personal_head);
                    td.t tVar = td.t.a;
                }
            } else {
                UserInfo userInfoX4 = e0Var.x();
                if (kotlin.jvm.internal.k.a(userInfoX4 != null ? userInfoX4.getUserIdentity() : null, "4")) {
                    imageView = (ImageView) Q9(R.id.mIvAccountPhoto);
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.bg_personal_head);
                        td.t tVar2 = td.t.a;
                    }
                } else {
                    ImageView imageView2 = (ImageView) Q9(R.id.mIvAccountPhoto);
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.color.transparent);
                        td.t tVar3 = td.t.a;
                    }
                }
            }
        } else {
            ImageView imageView3 = (ImageView) Q9(R.id.mIvAccountPhoto);
            if (imageView3 != null) {
                imageView3.setImageResource(R.color.transparent);
                td.t tVar4 = td.t.a;
            }
        }
        if (TextUtils.isEmpty(e0Var.o())) {
            TextView textView34 = (TextView) Q9(R.id.mTvLogout);
            if (textView34 != null) {
                textView34.setVisibility(8);
            }
            TextView textView35 = (TextView) Q9(R.id.mTvLoginOther);
            if (textView35 != null) {
                textView35.setVisibility(8);
            }
        } else if (kotlin.jvm.internal.k.a(e0Var.o(), e0Var.j())) {
            TextView textView36 = (TextView) Q9(R.id.mTvLoginOther);
            if (textView36 != null) {
                textView36.setText(g7(R.string.account_login_another));
            }
            TextView textView37 = (TextView) Q9(R.id.mTvLogout);
            if (textView37 != null) {
                textView37.setVisibility(8);
            }
        } else {
            int i3 = R.id.mTvLogout;
            TextView textView38 = (TextView) Q9(i3);
            if (textView38 != null) {
                textView38.setVisibility(0);
            }
            TextView textView39 = (TextView) Q9(i3);
            if (textView39 != null) {
                textView39.setText(g7(R.string.account_logout));
            }
            TextView textView40 = (TextView) Q9(R.id.mTvLoginOther);
            if (textView40 != null) {
                textView40.setText(g7(R.string.account_login_another));
            }
        }
        if (e0Var.O()) {
            UserInfo userInfoX5 = e0Var.x();
            String userIdentity2 = userInfoX5 != null ? userInfoX5.getUserIdentity() : null;
            if (userIdentity2 != null) {
                int iHashCode = userIdentity2.hashCode();
                if (iHashCode != 49) {
                    if (iHashCode != 50) {
                        i = R.id.mLayoutPackage;
                        autoRelativeLayout = (AutoRelativeLayout) Q9(i);
                        if (autoRelativeLayout != null) {
                            autoRelativeLayout.setVisibility(0);
                        }
                        textView = (TextView) Q9(i2);
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        userInfoX = e0Var.x();
                        if (userInfoX != null) {
                            userIdentity = userInfoX.getUserIdentity();
                        } else {
                            userIdentity = null;
                        }
                        if (kotlin.jvm.internal.k.a(userIdentity, "2")) {
                            textView31 = (TextView) Q9(R.id.mTvMembership);
                            if (textView31 != null) {
                                textView31.setText(a7().getString(R.string.my_account_vip_has_expired));
                            }
                        } else {
                            textView2 = (TextView) Q9(R.id.mTvMembership);
                            if (textView2 != null) {
                                textView2.setText(a7().getString(R.string.my_account_vip));
                            }
                        }
                        if (e0Var.M()) {
                            listE = e0Var.e();
                            numValueOf = listE != null ? Integer.valueOf(listE.size()) : null;
                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                autoLinearLayout15 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout15 != null) {
                                    autoLinearLayout15.setVisibility(0);
                                }
                                autoLinearLayout16 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout16 != null) {
                                    autoLinearLayout16.setVisibility(8);
                                }
                                int i4 = R.id.mTvExpiresTimeA;
                                textView28 = (TextView) Q9(i4);
                                if (textView28 != null) {
                                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                                    String string = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string, "resources.getString(R.st…ount_package_valid_until)");
                                    String str = String.format(string, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                                    textView28.setText(Html.fromHtml(str));
                                }
                                textView29 = (TextView) Q9(i4);
                                if (textView29 != null) {
                                    textView29.setVisibility(0);
                                }
                                textView30 = (TextView) Q9(R.id.mTvExpiresTimeB);
                                if (textView30 != null) {
                                    textView30.setVisibility(8);
                                }
                            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                                autoLinearLayout13 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout13 != null) {
                                    autoLinearLayout13.setVisibility(0);
                                }
                                autoLinearLayout14 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout14 != null) {
                                    autoLinearLayout14.setVisibility(8);
                                }
                                int i5 = R.id.mTvExpiresTimeA;
                                textView24 = (TextView) Q9(i5);
                                if (textView24 != null) {
                                    kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                                    String string2 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…ount_package_valid_until)");
                                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                                    textView24.setText(Html.fromHtml(str2));
                                }
                                textView25 = (TextView) Q9(i5);
                                if (textView25 != null) {
                                    textView25.setVisibility(0);
                                }
                                int i6 = R.id.mTvExpiresTimeB;
                                textView26 = (TextView) Q9(i6);
                                if (textView26 != null) {
                                    kotlin.jvm.internal.z zVar3 = kotlin.jvm.internal.z.a;
                                    String string3 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…ount_package_valid_until)");
                                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                                    textView26.setText(Html.fromHtml(str3));
                                }
                                textView27 = (TextView) Q9(i6);
                                if (textView27 != null) {
                                    textView27.setVisibility(0);
                                }
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                autoLinearLayout11 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout11 != null) {
                                    autoLinearLayout11.setVisibility(0);
                                }
                                autoLinearLayout12 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout12 != null) {
                                    autoLinearLayout12.setVisibility(0);
                                }
                                int i7 = R.id.mTvExpiresTimeA;
                                textView17 = (TextView) Q9(i7);
                                if (textView17 != null) {
                                    kotlin.jvm.internal.z zVar4 = kotlin.jvm.internal.z.a;
                                    String string4 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string4, "resources.getString(R.st…ount_package_valid_until)");
                                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str4, "format(format, *args)");
                                    textView17.setText(Html.fromHtml(str4));
                                }
                                textView18 = (TextView) Q9(i7);
                                if (textView18 != null) {
                                    textView18.setVisibility(0);
                                }
                                int i8 = R.id.mTvExpiresTimeB;
                                textView19 = (TextView) Q9(i8);
                                if (textView19 != null) {
                                    kotlin.jvm.internal.z zVar5 = kotlin.jvm.internal.z.a;
                                    String string5 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string5, "resources.getString(R.st…ount_package_valid_until)");
                                    String str5 = String.format(string5, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str5, "format(format, *args)");
                                    textView19.setText(Html.fromHtml(str5));
                                }
                                textView20 = (TextView) Q9(i8);
                                if (textView20 != null) {
                                    textView20.setVisibility(0);
                                }
                                int i9 = R.id.mTvExpiresTimeC;
                                textView21 = (TextView) Q9(i9);
                                if (textView21 != null) {
                                    kotlin.jvm.internal.z zVar6 = kotlin.jvm.internal.z.a;
                                    String string6 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string6, "resources.getString(R.st…ount_package_valid_until)");
                                    String str6 = String.format(string6, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(2)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(2)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str6, "format(format, *args)");
                                    textView21.setText(Html.fromHtml(str6));
                                }
                                textView22 = (TextView) Q9(i9);
                                if (textView22 != null) {
                                    textView22.setVisibility(0);
                                }
                                textView23 = (TextView) Q9(R.id.mTvExpiresTimeD);
                                if (textView23 != null) {
                                    textView23.setVisibility(8);
                                }
                            } else if (numValueOf == null && numValueOf.intValue() == 4) {
                                autoLinearLayout9 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout9 != null) {
                                    autoLinearLayout9.setVisibility(0);
                                }
                                autoLinearLayout10 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout10 != null) {
                                    autoLinearLayout10.setVisibility(0);
                                }
                                int i10 = R.id.mTvExpiresTimeA;
                                textView9 = (TextView) Q9(i10);
                                if (textView9 != null) {
                                    kotlin.jvm.internal.z zVar7 = kotlin.jvm.internal.z.a;
                                    String string7 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string7, "resources.getString(R.st…ount_package_valid_until)");
                                    String str7 = String.format(string7, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str7, "format(format, *args)");
                                    textView9.setText(Html.fromHtml(str7));
                                }
                                textView10 = (TextView) Q9(i10);
                                if (textView10 != null) {
                                    textView10.setVisibility(0);
                                }
                                int i11 = R.id.mTvExpiresTimeB;
                                textView11 = (TextView) Q9(i11);
                                if (textView11 != null) {
                                    kotlin.jvm.internal.z zVar8 = kotlin.jvm.internal.z.a;
                                    String string8 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string8, "resources.getString(R.st…ount_package_valid_until)");
                                    String str8 = String.format(string8, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str8, "format(format, *args)");
                                    textView11.setText(Html.fromHtml(str8));
                                }
                                textView12 = (TextView) Q9(i11);
                                if (textView12 != null) {
                                    textView12.setVisibility(0);
                                }
                                int i12 = R.id.mTvExpiresTimeC;
                                textView13 = (TextView) Q9(i12);
                                if (textView13 != null) {
                                    kotlin.jvm.internal.z zVar9 = kotlin.jvm.internal.z.a;
                                    String string9 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string9, "resources.getString(R.st…ount_package_valid_until)");
                                    String str9 = String.format(string9, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(2)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(2)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str9, "format(format, *args)");
                                    textView13.setText(Html.fromHtml(str9));
                                }
                                textView14 = (TextView) Q9(i12);
                                if (textView14 != null) {
                                    textView14.setVisibility(0);
                                }
                                int i13 = R.id.mTvExpiresTimeD;
                                textView15 = (TextView) Q9(i13);
                                if (textView15 != null) {
                                    kotlin.jvm.internal.z zVar10 = kotlin.jvm.internal.z.a;
                                    String string10 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string10, "resources.getString(R.st…ount_package_valid_until)");
                                    String str10 = String.format(string10, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(3)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(3)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str10, "format(format, *args)");
                                    textView15.setText(Html.fromHtml(str10));
                                }
                                textView16 = (TextView) Q9(i13);
                                if (textView16 != null) {
                                    textView16.setVisibility(0);
                                }
                            } else {
                                autoRelativeLayout3 = (AutoRelativeLayout) Q9(i);
                                if (autoRelativeLayout3 != null) {
                                    autoRelativeLayout3.setVisibility(0);
                                }
                                autoLinearLayout7 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout7 != null) {
                                    autoLinearLayout7.setVisibility(8);
                                }
                                autoLinearLayout8 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout8 != null) {
                                    autoLinearLayout8.setVisibility(8);
                                }
                                textView8 = (TextView) Q9(i2);
                                if (textView8 != null) {
                                    textView8.setVisibility(8);
                                }
                            }
                        } else if (e0Var.N()) {
                            textView4 = (TextView) Q9(i2);
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            authInfoListB = e0Var.B();
                            if (authInfoListB != null) {
                                autoLinearLayout5 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout5 != null) {
                                    autoLinearLayout5.setVisibility(0);
                                }
                                textView5 = (TextView) Q9(R.id.mTvExpiresTimeB);
                                if (textView5 != null) {
                                    textView5.setVisibility(8);
                                }
                                autoLinearLayout6 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout6 != null) {
                                    autoLinearLayout6.setVisibility(8);
                                }
                                int i14 = R.id.mTvExpiresTimeA;
                                textView6 = (TextView) Q9(i14);
                                if (textView6 != null) {
                                    kotlin.jvm.internal.z zVar11 = kotlin.jvm.internal.z.a;
                                    String string11 = a7().getString(R.string.my_account_membership);
                                    kotlin.jvm.internal.k.e(string11, "resources.getString(R.st…ng.my_account_membership)");
                                    String str11 = String.format(string11, Arrays.copyOf(new Object[]{S9(String.valueOf(authInfoListB.getInvalidTime()))}, 1));
                                    kotlin.jvm.internal.k.e(str11, "format(format, *args)");
                                    textView6.setText(Html.fromHtml(str11));
                                }
                                textView7 = (TextView) Q9(i14);
                                if (textView7 != null) {
                                    textView7.setVisibility(0);
                                }
                            } else {
                                autoLinearLayout3 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout3 != null) {
                                    autoLinearLayout3.setVisibility(8);
                                }
                                autoLinearLayout4 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout4 != null) {
                                    autoLinearLayout4.setVisibility(8);
                                }
                            }
                        } else {
                            autoRelativeLayout2 = (AutoRelativeLayout) Q9(i);
                            if (autoRelativeLayout2 != null) {
                                autoRelativeLayout2.setVisibility(8);
                            }
                            autoLinearLayout = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                            if (autoLinearLayout != null) {
                                autoLinearLayout.setVisibility(8);
                            }
                            autoLinearLayout2 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                            if (autoLinearLayout2 != null) {
                                autoLinearLayout2.setVisibility(8);
                            }
                            textView3 = (TextView) Q9(i2);
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                        }
                    } else {
                        i = R.id.mLayoutPackage;
                        autoRelativeLayout = (AutoRelativeLayout) Q9(i);
                        if (autoRelativeLayout != null) {
                            autoRelativeLayout.setVisibility(0);
                        }
                        textView = (TextView) Q9(i2);
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        userInfoX = e0Var.x();
                        if (userInfoX != null) {
                            userIdentity = userInfoX.getUserIdentity();
                        } else {
                            userIdentity = null;
                        }
                        if (kotlin.jvm.internal.k.a(userIdentity, "2")) {
                            textView31 = (TextView) Q9(R.id.mTvMembership);
                            if (textView31 != null) {
                                textView31.setText(a7().getString(R.string.my_account_vip_has_expired));
                            }
                        } else {
                            textView2 = (TextView) Q9(R.id.mTvMembership);
                            if (textView2 != null) {
                                textView2.setText(a7().getString(R.string.my_account_vip));
                            }
                        }
                        if (e0Var.M()) {
                            listE = e0Var.e();
                            if (listE != null) {
                            }
                            if (numValueOf != null) {
                                autoLinearLayout15 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout15 != null) {
                                    autoLinearLayout15.setVisibility(0);
                                }
                                autoLinearLayout16 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout16 != null) {
                                    autoLinearLayout16.setVisibility(8);
                                }
                                int i15 = R.id.mTvExpiresTimeA;
                                textView28 = (TextView) Q9(i15);
                                if (textView28 != null) {
                                    kotlin.jvm.internal.z zVar12 = kotlin.jvm.internal.z.a;
                                    String string12 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string12, "resources.getString(R.st…ount_package_valid_until)");
                                    String str12 = String.format(string12, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str12, "format(format, *args)");
                                    textView28.setText(Html.fromHtml(str12));
                                }
                                textView29 = (TextView) Q9(i15);
                                if (textView29 != null) {
                                    textView29.setVisibility(0);
                                }
                                textView30 = (TextView) Q9(R.id.mTvExpiresTimeB);
                                if (textView30 != null) {
                                    textView30.setVisibility(8);
                                }
                            } else if (numValueOf != null) {
                                autoLinearLayout13 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout13 != null) {
                                    autoLinearLayout13.setVisibility(0);
                                }
                                autoLinearLayout14 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout14 != null) {
                                    autoLinearLayout14.setVisibility(8);
                                }
                                int i16 = R.id.mTvExpiresTimeA;
                                textView24 = (TextView) Q9(i16);
                                if (textView24 != null) {
                                    kotlin.jvm.internal.z zVar13 = kotlin.jvm.internal.z.a;
                                    String string13 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string13, "resources.getString(R.st…ount_package_valid_until)");
                                    String str13 = String.format(string13, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str13, "format(format, *args)");
                                    textView24.setText(Html.fromHtml(str13));
                                }
                                textView25 = (TextView) Q9(i16);
                                if (textView25 != null) {
                                    textView25.setVisibility(0);
                                }
                                int i17 = R.id.mTvExpiresTimeB;
                                textView26 = (TextView) Q9(i17);
                                if (textView26 != null) {
                                    kotlin.jvm.internal.z zVar14 = kotlin.jvm.internal.z.a;
                                    String string14 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string14, "resources.getString(R.st…ount_package_valid_until)");
                                    String str14 = String.format(string14, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str14, "format(format, *args)");
                                    textView26.setText(Html.fromHtml(str14));
                                }
                                textView27 = (TextView) Q9(i17);
                                if (textView27 != null) {
                                    textView27.setVisibility(0);
                                }
                            } else if (numValueOf != null) {
                                autoLinearLayout11 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout11 != null) {
                                    autoLinearLayout11.setVisibility(0);
                                }
                                autoLinearLayout12 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout12 != null) {
                                    autoLinearLayout12.setVisibility(0);
                                }
                                int i18 = R.id.mTvExpiresTimeA;
                                textView17 = (TextView) Q9(i18);
                                if (textView17 != null) {
                                    kotlin.jvm.internal.z zVar15 = kotlin.jvm.internal.z.a;
                                    String string15 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string15, "resources.getString(R.st…ount_package_valid_until)");
                                    String str15 = String.format(string15, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str15, "format(format, *args)");
                                    textView17.setText(Html.fromHtml(str15));
                                }
                                textView18 = (TextView) Q9(i18);
                                if (textView18 != null) {
                                    textView18.setVisibility(0);
                                }
                                int i19 = R.id.mTvExpiresTimeB;
                                textView19 = (TextView) Q9(i19);
                                if (textView19 != null) {
                                    kotlin.jvm.internal.z zVar16 = kotlin.jvm.internal.z.a;
                                    String string16 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string16, "resources.getString(R.st…ount_package_valid_until)");
                                    String str16 = String.format(string16, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str16, "format(format, *args)");
                                    textView19.setText(Html.fromHtml(str16));
                                }
                                textView20 = (TextView) Q9(i19);
                                if (textView20 != null) {
                                    textView20.setVisibility(0);
                                }
                                int i20 = R.id.mTvExpiresTimeC;
                                textView21 = (TextView) Q9(i20);
                                if (textView21 != null) {
                                    kotlin.jvm.internal.z zVar17 = kotlin.jvm.internal.z.a;
                                    String string17 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string17, "resources.getString(R.st…ount_package_valid_until)");
                                    String str17 = String.format(string17, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(2)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(2)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str17, "format(format, *args)");
                                    textView21.setText(Html.fromHtml(str17));
                                }
                                textView22 = (TextView) Q9(i20);
                                if (textView22 != null) {
                                    textView22.setVisibility(0);
                                }
                                textView23 = (TextView) Q9(R.id.mTvExpiresTimeD);
                                if (textView23 != null) {
                                    textView23.setVisibility(8);
                                }
                            } else if (numValueOf == null) {
                                autoRelativeLayout3 = (AutoRelativeLayout) Q9(i);
                                if (autoRelativeLayout3 != null) {
                                    autoRelativeLayout3.setVisibility(0);
                                }
                                autoLinearLayout7 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout7 != null) {
                                    autoLinearLayout7.setVisibility(8);
                                }
                                autoLinearLayout8 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout8 != null) {
                                    autoLinearLayout8.setVisibility(8);
                                }
                                textView8 = (TextView) Q9(i2);
                                if (textView8 != null) {
                                    textView8.setVisibility(8);
                                }
                            } else {
                                autoLinearLayout9 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout9 != null) {
                                    autoLinearLayout9.setVisibility(0);
                                }
                                autoLinearLayout10 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout10 != null) {
                                    autoLinearLayout10.setVisibility(0);
                                }
                                int i110 = R.id.mTvExpiresTimeA;
                                textView9 = (TextView) Q9(i110);
                                if (textView9 != null) {
                                    kotlin.jvm.internal.z zVar18 = kotlin.jvm.internal.z.a;
                                    String string18 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string18, "resources.getString(R.st…ount_package_valid_until)");
                                    String str18 = String.format(string18, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(0)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(0)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str18, "format(format, *args)");
                                    textView9.setText(Html.fromHtml(str18));
                                }
                                textView10 = (TextView) Q9(i110);
                                if (textView10 != null) {
                                    textView10.setVisibility(0);
                                }
                                int i111 = R.id.mTvExpiresTimeB;
                                textView11 = (TextView) Q9(i111);
                                if (textView11 != null) {
                                    kotlin.jvm.internal.z zVar19 = kotlin.jvm.internal.z.a;
                                    String string19 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string19, "resources.getString(R.st…ount_package_valid_until)");
                                    String str19 = String.format(string19, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(1)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(1)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str19, "format(format, *args)");
                                    textView11.setText(Html.fromHtml(str19));
                                }
                                textView12 = (TextView) Q9(i111);
                                if (textView12 != null) {
                                    textView12.setVisibility(0);
                                }
                                int i112 = R.id.mTvExpiresTimeC;
                                textView13 = (TextView) Q9(i112);
                                if (textView13 != null) {
                                    kotlin.jvm.internal.z zVar20 = kotlin.jvm.internal.z.a;
                                    String string20 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string20, "resources.getString(R.st…ount_package_valid_until)");
                                    String str20 = String.format(string20, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(2)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(2)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str20, "format(format, *args)");
                                    textView13.setText(Html.fromHtml(str20));
                                }
                                textView14 = (TextView) Q9(i112);
                                if (textView14 != null) {
                                    textView14.setVisibility(0);
                                }
                                int i113 = R.id.mTvExpiresTimeD;
                                textView15 = (TextView) Q9(i113);
                                if (textView15 != null) {
                                    kotlin.jvm.internal.z zVar110 = kotlin.jvm.internal.z.a;
                                    String string110 = a7().getString(R.string.my_account_package_valid_until);
                                    kotlin.jvm.internal.k.e(string110, "resources.getString(R.st…ount_package_valid_until)");
                                    String str110 = String.format(string110, Arrays.copyOf(new Object[]{((AuthInfoList) listE.get(3)).getServiceType(), S9(String.valueOf(((AuthInfoList) listE.get(3)).getInvalidTime()))}, 2));
                                    kotlin.jvm.internal.k.e(str110, "format(format, *args)");
                                    textView15.setText(Html.fromHtml(str110));
                                }
                                textView16 = (TextView) Q9(i113);
                                if (textView16 != null) {
                                    textView16.setVisibility(0);
                                }
                            }
                        } else if (e0Var.N()) {
                            textView4 = (TextView) Q9(i2);
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            authInfoListB = e0Var.B();
                            if (authInfoListB != null) {
                                autoLinearLayout5 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout5 != null) {
                                    autoLinearLayout5.setVisibility(0);
                                }
                                textView5 = (TextView) Q9(R.id.mTvExpiresTimeB);
                                if (textView5 != null) {
                                    textView5.setVisibility(8);
                                }
                                autoLinearLayout6 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout6 != null) {
                                    autoLinearLayout6.setVisibility(8);
                                }
                                int i114 = R.id.mTvExpiresTimeA;
                                textView6 = (TextView) Q9(i114);
                                if (textView6 != null) {
                                    kotlin.jvm.internal.z zVar111 = kotlin.jvm.internal.z.a;
                                    String string111 = a7().getString(R.string.my_account_membership);
                                    kotlin.jvm.internal.k.e(string111, "resources.getString(R.st…ng.my_account_membership)");
                                    String str111 = String.format(string111, Arrays.copyOf(new Object[]{S9(String.valueOf(authInfoListB.getInvalidTime()))}, 1));
                                    kotlin.jvm.internal.k.e(str111, "format(format, *args)");
                                    textView6.setText(Html.fromHtml(str111));
                                }
                                textView7 = (TextView) Q9(i114);
                                if (textView7 != null) {
                                    textView7.setVisibility(0);
                                }
                            } else {
                                autoLinearLayout3 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                                if (autoLinearLayout3 != null) {
                                    autoLinearLayout3.setVisibility(8);
                                }
                                autoLinearLayout4 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                                if (autoLinearLayout4 != null) {
                                    autoLinearLayout4.setVisibility(8);
                                }
                            }
                        } else {
                            autoRelativeLayout2 = (AutoRelativeLayout) Q9(i);
                            if (autoRelativeLayout2 != null) {
                                autoRelativeLayout2.setVisibility(8);
                            }
                            autoLinearLayout = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
                            if (autoLinearLayout != null) {
                                autoLinearLayout.setVisibility(8);
                            }
                            autoLinearLayout2 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
                            if (autoLinearLayout2 != null) {
                                autoLinearLayout2.setVisibility(8);
                            }
                            textView3 = (TextView) Q9(i2);
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                        }
                    }
                } else if (userIdentity2.equals("1")) {
                    AutoRelativeLayout autoRelativeLayout4 = (AutoRelativeLayout) Q9(R.id.mLayoutPackage);
                    if (autoRelativeLayout4 != null) {
                        autoRelativeLayout4.setVisibility(8);
                    }
                    TextView textView41 = (TextView) Q9(i2);
                    if (textView41 != null) {
                        textView41.setVisibility(0);
                    }
                }
            }
        } else {
            AutoRelativeLayout autoRelativeLayout5 = (AutoRelativeLayout) Q9(R.id.mLayoutPackage);
            if (autoRelativeLayout5 != null) {
                autoRelativeLayout5.setVisibility(8);
            }
            AutoLinearLayout autoLinearLayout19 = (AutoLinearLayout) Q9(R.id.mLayoutPackageA);
            if (autoLinearLayout19 != null) {
                autoLinearLayout19.setVisibility(8);
            }
            AutoLinearLayout autoLinearLayout20 = (AutoLinearLayout) Q9(R.id.mLayoutPackageB);
            if (autoLinearLayout20 != null) {
                autoLinearLayout20.setVisibility(8);
            }
            TextView textView42 = (TextView) Q9(i2);
            if (textView42 != null) {
                textView42.setVisibility(8);
            }
        }
        UserInfo userInfoX6 = e0Var.x();
        if ((userInfoX6 == null || (hasPwd = userInfoX6.getHasPwd()) == null || !hasPwd.equals("1")) ? false : true) {
            TextView textView43 = (TextView) Q9(R.id.mTvPwd);
            if (textView43 != null) {
                textView43.setText(a7().getString(R.string.my_count_pwd_has_set));
            }
            TextView textView44 = (TextView) Q9(R.id.mTvNotSetPwd);
            if (textView44 != null) {
                textView44.setVisibility(8);
            }
            TextView textView45 = (TextView) Q9(R.id.mBtChangePwd);
            if (textView45 != null) {
                textView45.setVisibility(0);
            }
            TextView textView46 = (TextView) Q9(R.id.mBtForgetPwd);
            if (textView46 != null) {
                textView46.setVisibility(0);
            }
        } else {
            TextView textView47 = (TextView) Q9(R.id.mTvPwd);
            if (textView47 != null) {
                textView47.setText(a7().getString(R.string.my_count_pwd_not_set));
            }
            TextView textView48 = (TextView) Q9(R.id.mTvNotSetPwd);
            if (textView48 != null) {
                textView48.setVisibility(0);
            }
            TextView textView49 = (TextView) Q9(R.id.mBtChangePwd);
            if (textView49 != null) {
                textView49.setVisibility(8);
            }
            TextView textView50 = (TextView) Q9(R.id.mBtForgetPwd);
            if (textView50 != null) {
                textView50.setVisibility(8);
            }
        }
        UserInfo userInfoX7 = e0Var.x();
        if ((userInfoX7 == null || (bindMail = userInfoX7.getBindMail()) == null || !bindMail.equals("1")) ? false : true) {
            TextView textView51 = (TextView) Q9(R.id.mTvEmail);
            if (textView51 != null) {
                kotlin.jvm.internal.z zVar21 = kotlin.jvm.internal.z.a;
                String string21 = a7().getString(R.string.my_account_mail_has_bind);
                kotlin.jvm.internal.k.e(string21, "resources.getString(R.st…my_account_mail_has_bind)");
                Object[] objArr = new Object[1];
                UserInfo userInfoX8 = e0Var.x();
                if (userInfoX8 == null || (email = userInfoX8.getEmail()) == null) {
                    email = "";
                }
                objArr[0] = U9(email);
                String str21 = String.format(string21, Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.k.e(str21, "format(format, *args)");
                textView51.setText(str21);
            }
            TextView textView52 = (TextView) Q9(R.id.mTvChangeEmail);
            if (textView52 != null) {
                textView52.setText(a7().getString(R.string.my_account_btn_change_email));
            }
            TextView textView53 = (TextView) Q9(R.id.mTvBindGiftMail);
            if (textView53 != null) {
                textView53.setVisibility(8);
            }
        } else {
            TextView textView54 = (TextView) Q9(R.id.mTvBindGiftMail);
            if (textView54 != null) {
                textView54.setVisibility(8);
            }
            TextView textView55 = (TextView) Q9(R.id.mTvEmail);
            if (textView55 != null) {
                textView55.setText(a7().getString(R.string.my_count_mail_no_bind));
            }
            TextView textView56 = (TextView) Q9(R.id.mTvChangeEmail);
            if (textView56 != null) {
                textView56.setText(a7().getString(R.string.my_account_btn_bind_email));
            }
        }
        UserInfo userInfoX9 = e0Var.x();
        if ((userInfoX9 == null || (bindMobile = userInfoX9.getBindMobile()) == null || !bindMobile.equals("1")) ? false : true) {
            TextView textView57 = (TextView) Q9(R.id.mTvPhone);
            if (textView57 != null) {
                kotlin.jvm.internal.z zVar22 = kotlin.jvm.internal.z.a;
                String string22 = a7().getString(R.string.my_account_mobile_has_bind);
                kotlin.jvm.internal.k.e(string22, "resources.getString(R.st…_account_mobile_has_bind)");
                Object[] objArr2 = new Object[1];
                ca.e1 e1Var = ca.e1.a;
                UserInfo userInfoX10 = e0Var.x();
                if (userInfoX10 == null || (mobile = userInfoX10.getMobile()) == null) {
                    mobile = "";
                }
                UserInfo userInfoX11 = e0Var.x();
                if (userInfoX11 == null || (areaCode = userInfoX11.getAreaCode()) == null) {
                    areaCode = "";
                }
                String strH = e1Var.h(mobile, areaCode);
                UserInfo userInfoX12 = e0Var.x();
                objArr2[0] = ca.e1.g(e1Var, strH, (userInfoX12 == null || (areaCode2 = userInfoX12.getAreaCode()) == null) ? "" : areaCode2, false, 4, null);
                String str22 = String.format(string22, Arrays.copyOf(objArr2, 1));
                kotlin.jvm.internal.k.e(str22, "format(format, *args)");
                textView57.setText(str22);
            }
            TextView textView58 = (TextView) Q9(R.id.mTvChangePhone);
            if (textView58 != null) {
                textView58.setText(a7().getString(R.string.my_account_btn_change_phone));
            }
            TextView textView59 = (TextView) Q9(R.id.mTvBindGiftPhone);
            if (textView59 != null) {
                textView59.setVisibility(8);
            }
        } else {
            TextView textView60 = (TextView) Q9(R.id.mTvBindGiftPhone);
            if (textView60 != null) {
                textView60.setVisibility(8);
            }
            TextView textView61 = (TextView) Q9(R.id.mTvPhone);
            if (textView61 != null) {
                textView61.setText(a7().getString(R.string.my_account_mobile_no_bind));
            }
            TextView textView62 = (TextView) Q9(R.id.mTvChangePhone);
            if (textView62 != null) {
                textView62.setText(a7().getString(R.string.my_account_btn_bind_phone));
            }
        }
        ba();
    }

    private final void aa() {
        ((TextView) Q9(R.id.mTvLoginOther)).setOnClickListener(this);
        ((TextView) Q9(R.id.mTvLogout)).setOnClickListener(this);
        ((TextView) Q9(R.id.mTvReemCode)).setOnClickListener(this);
        ((AutoLinearLayout) Q9(R.id.mBtnRefreshAuth)).setOnClickListener(this);
        ((TextView) Q9(R.id.mBtReemCode)).setOnClickListener(this);
        ((TextView) Q9(R.id.mBtChangePwd)).setOnClickListener(this);
        ((TextView) Q9(R.id.mBtForgetPwd)).setOnClickListener(this);
        ((TextView) Q9(R.id.mTvChangeEmail)).setOnClickListener(this);
        ((TextView) Q9(R.id.mTvChangePhone)).setOnClickListener(this);
    }

    private final void ba() {
        int i = R.id.mBtnRefreshAuth;
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(i);
        ViewGroup.LayoutParams layoutParams = autoLinearLayout != null ? autoLinearLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        TextView textView = (TextView) Q9(R.id.mTvReemCode);
        int iJ = textView != null && textView.getVisibility() == 0 ? bd.b.j(40) : 0;
        if (marginLayoutParams.leftMargin != iJ) {
            marginLayoutParams.leftMargin = iJ;
            AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) Q9(i);
            if (autoLinearLayout2 == null) {
                return;
            }
            autoLinearLayout2.setLayoutParams(marginLayoutParams);
        }
    }

    protected boolean F9() {
        TextView textView = (TextView) Q9(R.id.mTvLoginOther);
        if (textView != null && textView.hasFocus()) {
            return true;
        }
        TextView textView2 = (TextView) Q9(R.id.mTvChangeEmail);
        if (textView2 != null && textView2.hasFocus()) {
            return true;
        }
        TextView textView3 = (TextView) Q9(R.id.mTvChangePhone);
        if (textView3 != null && textView3.hasFocus()) {
            return true;
        }
        TextView textView4 = (TextView) Q9(R.id.mTvLogout);
        if (textView4 != null && textView4.hasFocus()) {
            return true;
        }
        TextView textView5 = (TextView) Q9(R.id.mBtChangePwd);
        if (textView5 != null && textView5.hasFocus()) {
            return true;
        }
        TextView textView6 = (TextView) Q9(R.id.mTvReemCode);
        if (textView6 != null && textView6.hasFocus()) {
            return true;
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(R.id.mBtnRefreshAuth);
        if (autoLinearLayout != null && autoLinearLayout.hasFocus()) {
            return true;
        }
        TextView textView7 = (TextView) Q9(R.id.mBtReemCode);
        return textView7 != null && textView7.hasFocus();
    }

    public boolean H9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) Q9(R.id.mRootLayout);
        return (autoFrameLayout != null ? autoFrameLayout.getFocusedChild() : null) != null;
    }

    public boolean J9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) Q9(R.id.mRootLayout);
        return autoFrameLayout != null && autoFrameLayout.getVisibility() == 0;
    }

    public void M9() {
        int i = R.id.mTvLogout;
        TextView textView = (TextView) Q9(i);
        boolean z = false;
        if (textView != null && textView.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            TextView textView2 = (TextView) Q9(i);
            if (textView2 != null) {
                textView2.requestFocus();
                return;
            }
            return;
        }
        TextView textView3 = (TextView) Q9(R.id.mTvLoginOther);
        if (textView3 != null) {
            textView3.requestFocus();
        }
    }

    /* JADX INFO: renamed from: T9, reason: from bridge method before code generation */
    public m8.c w9() {
        return new o8.b(this, this);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void accountLogout(AccountLogoutEvent accountLogoutEvent) {
        kotlin.jvm.internal.k.f(accountLogoutEvent, "event");
        LoadingView loadingView = (LoadingView) Q9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(0);
        }
        ((m8.c) u9()).N();
    }

    public void e() {
        sb.c.r(ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144), this, null, 2, null);
    }

    public final void g() {
        if (eb.e0.a.x() == null) {
            LoadingView loadingView = (LoadingView) Q9(R.id.mLoadingView);
            if (loadingView == null) {
                return;
            }
            loadingView.setVisibility(0);
            return;
        }
        LoadingView loadingView2 = (LoadingView) Q9(R.id.mLoadingView);
        if (loadingView2 != null) {
            loadingView2.setVisibility(8);
        }
        if (k2.a.a.a().H()) {
            Z9();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void h0(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        if (z6() != null) {
            androidx.fragment.app.e eVarZ6 = z6();
            if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || r7()) {
                return;
            }
            switch (str.hashCode()) {
                case -396103032:
                    if (str.equals("portal100041")) {
                        return;
                    }
                    break;
                case -396103031:
                    if (str.equals("portal100042")) {
                        return;
                    }
                    break;
                case -338366812:
                    if (str.equals("aaa100048")) {
                        return;
                    }
                    break;
            }
            if (z6() instanceof com.module.basemvp.a) {
                androidx.fragment.app.e eVarZ7 = z6();
                kotlin.jvm.internal.k.d(eVarZ7, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
                com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ7, str, false, null, null, null, null, null, 126, null);
            }
        }
    }

    @re.m
    public final void handleExchangeSuccess(h2.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "event");
        if (k7() && n9() && eb.e0.a.x() != null) {
            ((m8.c) u9()).g2();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mTvLoginOther;
        if (numValueOf != null && numValueOf.intValue() == i) {
            if (!eb.e0.a.D()) {
                V9();
                return;
            }
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarF6 = F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            String string = a7().getString(com.module.R.string.my_count_login_other_tips);
            kotlin.jvm.internal.k.e(string, "resources.getString(\n   …y_count_login_other_tips)");
            String string2 = a7().getString(com.module.R.string.dialog_close);
            kotlin.jvm.internal.k.e(string2, "resources.getString(com.…le.R.string.dialog_close)");
            String string3 = a7().getString(com.module.R.string.account_login_another);
            kotlin.jvm.internal.k.e(string3, "resources.getString(com.…ng.account_login_another)");
            ca.d1.j(d1Var, oVarF6, string, string2, string3, false, new d(this), false, null, false, 448, null);
            return;
        }
        int i2 = R.id.mTvLogout;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            r8.c cVar = new r8.c();
            Context contextG6 = G6();
            kotlin.jvm.internal.k.d(contextG6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) contextG6).a4();
            kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
            cVar.B9(oVarA4, "AccountLogoutDialog");
            return;
        }
        int i3 = R.id.mTvReemCode;
        boolean z = true;
        if (numValueOf == null || numValueOf.intValue() != i3) {
            int i4 = R.id.mBtReemCode;
            if (numValueOf == null || numValueOf.intValue() != i4) {
                z = false;
            }
        }
        if (z) {
            new ib.d(z6(), com.swlauthnew.R.style.dialog, eb.e0.a.o()).show();
            return;
        }
        int i5 = R.id.mBtnRefreshAuth;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            re.c.d().m(new RefreshAuthAndSlbEvent(AuthAndSlbRefreshSource.MANUAL_REFRESH));
            return;
        }
        int i6 = R.id.mBtChangePwd;
        if (numValueOf != null && numValueOf.intValue() == i6) {
            n2.c cVar2 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar2 != null) {
                androidx.fragment.app.o oVarF7 = F6();
                kotlin.jvm.internal.k.e(oVarF7, "childFragmentManager");
                cVar2.g(oVarF7);
                return;
            }
            return;
        }
        int i7 = R.id.mBtForgetPwd;
        if (numValueOf != null && numValueOf.intValue() == i7) {
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "1")) {
                UserInfo userInfoX2 = e0Var.x();
                if (!kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "1")) {
                    s1.h(G6(), g7(R.string.personal_please_link_email), new int[0]);
                    return;
                }
            }
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF8 = F6();
                kotlin.jvm.internal.k.e(oVarF8, "childFragmentManager");
                aa.a.a.b(aVar, oVarF8, false, 2, null);
                return;
            }
            return;
        }
        int i8 = R.id.mTvChangeEmail;
        if (numValueOf != null && numValueOf.intValue() == i8) {
            UserInfo userInfoX3 = eb.e0.a.x();
            if (me.l.i(userInfoX3 != null ? userInfoX3.getBindMail() : null, "1", false, 2, null)) {
                n2.c cVar3 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
                if (cVar3 != null) {
                    androidx.fragment.app.o oVarF9 = F6();
                    kotlin.jvm.internal.k.e(oVarF9, "childFragmentManager");
                    cVar3.f(oVarF9);
                    return;
                }
                return;
            }
            n2.c cVar4 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar4 != null) {
                androidx.fragment.app.o oVarF10 = F6();
                kotlin.jvm.internal.k.e(oVarF10, "childFragmentManager");
                n2.c.a.a(cVar4, oVarF10, new b(this), false, 4, null);
                return;
            }
            return;
        }
        int i9 = R.id.mTvChangePhone;
        if (numValueOf != null && numValueOf.intValue() == i9) {
            UserInfo userInfoX4 = eb.e0.a.x();
            if (me.l.i(userInfoX4 != null ? userInfoX4.getBindMobile() : null, "1", false, 2, null)) {
                n2.c cVar5 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
                if (cVar5 != null) {
                    androidx.fragment.app.o oVarF11 = F6();
                    kotlin.jvm.internal.k.e(oVarF11, "childFragmentManager");
                    cVar5.j(oVarF11);
                    return;
                }
                return;
            }
            n2.c cVar6 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar6 != null) {
                androidx.fragment.app.o oVarF12 = F6();
                kotlin.jvm.internal.k.e(oVarF12, "childFragmentManager");
                n2.c.a.b(cVar6, oVarF12, false, new c(this), 2, null);
            }
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        TextView textView;
        TextView textView2;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        Log.d("AccountFragment", "onKeyDown;keyCode:" + i);
        boolean z = false;
        if (i == 22) {
            TextView textView3 = (TextView) Q9(R.id.mTvReemCode);
            if (textView3 != null && textView3.hasFocus()) {
                int i2 = R.id.mBtnRefreshAuth;
                AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(i2);
                if (autoLinearLayout != null && autoLinearLayout.getVisibility() == 0) {
                    AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) Q9(i2);
                    if (autoLinearLayout2 != null) {
                        autoLinearLayout2.requestFocus();
                    }
                    return true;
                }
            }
            AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) Q9(R.id.mBtnRefreshAuth);
            if (autoLinearLayout3 != null && autoLinearLayout3.hasFocus()) {
                W9();
                return true;
            }
            TextView textView4 = (TextView) Q9(R.id.mBtChangePwd);
            if (textView4 != null && textView4.hasFocus()) {
                z = true;
            }
            if (z && (textView2 = (TextView) Q9(R.id.mBtForgetPwd)) != null) {
                textView2.requestFocus();
            }
            return true;
        }
        if (i == 21) {
            AutoLinearLayout autoLinearLayout4 = (AutoLinearLayout) Q9(R.id.mBtnRefreshAuth);
            if (autoLinearLayout4 != null && autoLinearLayout4.hasFocus()) {
                int i3 = R.id.mTvReemCode;
                TextView textView5 = (TextView) Q9(i3);
                if (textView5 != null && textView5.getVisibility() == 0) {
                    TextView textView6 = (TextView) Q9(i3);
                    if (textView6 != null) {
                        textView6.requestFocus();
                    }
                    return true;
                }
            }
        }
        if (i == 20) {
            TextView textView7 = (TextView) Q9(R.id.mTvLoginOther);
            if ((textView7 != null && textView7.hasFocus()) && Y9()) {
                return true;
            }
            AutoLinearLayout autoLinearLayout5 = (AutoLinearLayout) Q9(R.id.mBtnRefreshAuth);
            if ((autoLinearLayout5 != null && autoLinearLayout5.hasFocus()) && X9()) {
                return true;
            }
        }
        if (i != 19 || !((TextView) Q9(R.id.mTvLoginOther)).hasFocus()) {
            return super.onKeyDown(i, keyEvent);
        }
        int i4 = R.id.mTvLogout;
        TextView textView8 = (TextView) Q9(i4);
        if (textView8 != null && textView8.getVisibility() == 0) {
            z = true;
        }
        if (z && (textView = (TextView) Q9(i4)) != null) {
            textView.requestFocus();
        }
        return true;
    }

    @re.m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        kotlin.jvm.internal.k.f(refreshUerInfoDisplayEvent, "event");
        if (k7() && n9()) {
            g();
        }
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_account;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V9() {
        ((m8.c) u9()).R1();
        n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
        if (cVar != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            cVar.c(oVarO6, true, new a(this));
        }
    }

    public void H4() {
        s1.h(G6(), g7(R.string.account_logout_failed), new int[0]);
        LoadingView loadingView = (LoadingView) Q9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(8);
        }
    }

    public void O3() {
        g();
        z0.h.E(z0.h.q.a(), "", null, 2, null);
    }

    public void l9() {
        aa();
        g();
    }
}
