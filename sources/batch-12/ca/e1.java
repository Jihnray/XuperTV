package ca;

import android.content.Context;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.module.R$array;
import com.module.R$string;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e1 {
    public static final e1 a = new e1();
    private static String[] b;
    private static String[] c;

    private e1() {
    }

    public static /* synthetic */ String c(e1 e1Var, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = context.getString(R$string.system_busy);
            kotlin.jvm.internal.k.e(str2, "context.getString(R.string.system_busy)");
        }
        return e1Var.b(context, str, str2);
    }

    public static /* synthetic */ String g(e1 e1Var, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return e1Var.f(str, str2, z);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095 */
    /* JADX WARN: Code duplicated, block: B:24:0x009b */
    /* JADX WARN: Code duplicated, block: B:25:0x00ca */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:34:0x00ef */
    /* JADX WARN: Code duplicated, block: B:36:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:37:0x0129 */
    /* JADX WARN: Code duplicated, block: B:39:0x012f */
    public final void a(EditText editText, TextWatcher textWatcher, String str) {
        kotlin.jvm.internal.k.f(editText, "phoneEt");
        kotlin.jvm.internal.k.f(textWatcher, "watcher");
        kotlin.jvm.internal.k.f(str, "country");
        String strM = me.l.m(me.l.m(me.l.m(me.l.f0(editText.getText().toString()).toString(), " ", "", false, 4, null), "(", "", false, 4, null), ")", "", false, 4, null);
        editText.removeTextChangedListener(textWatcher);
        int iHashCode = str.hashCode();
        if (iHashCode != -771733562) {
            if (iHashCode != 49) {
                if (iHashCode != 1696) {
                    if (iHashCode != 1997815692) {
                        if (iHashCode == 2011108078 && str.equals("Canada")) {
                            if (strM.length() >= 4) {
                                StringBuilder sb = new StringBuilder();
                                sb.append('(');
                                String strSubstring = strM.substring(0, 3);
                                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                sb.append(strSubstring);
                                sb.append(')');
                                String strSubstring2 = strM.substring(3);
                                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                                sb.append(strSubstring2);
                                editText.setText(sb.toString());
                                editText.setSelection(strM.length() + 2);
                            } else if (strM.length() < 4) {
                                editText.setText(strM);
                                editText.setSelection(strM.length());
                            }
                        }
                    } else if (str.equals("Brazil")) {
                        if (strM.length() >= 3) {
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring3 = strM.substring(0, 2);
                            kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb2.append(strSubstring3);
                            sb2.append(' ');
                            String strSubstring4 = strM.substring(2);
                            kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String).substring(startIndex)");
                            sb2.append(strSubstring4);
                            editText.setText(sb2.toString());
                            editText.setSelection(strM.length() + 1);
                        } else if (strM.length() < 3) {
                            editText.setText(strM);
                            editText.setSelection(strM.length());
                        }
                    }
                } else if (str.equals("55")) {
                    if (strM.length() >= 3) {
                        StringBuilder sb3 = new StringBuilder();
                        String strSubstring5 = strM.substring(0, 2);
                        kotlin.jvm.internal.k.e(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring5);
                        sb3.append(' ');
                        String strSubstring6 = strM.substring(2);
                        kotlin.jvm.internal.k.e(strSubstring6, "this as java.lang.String).substring(startIndex)");
                        sb3.append(strSubstring6);
                        editText.setText(sb3.toString());
                        editText.setSelection(strM.length() + 1);
                    } else if (strM.length() < 3) {
                        editText.setText(strM);
                        editText.setSelection(strM.length());
                    }
                }
            } else if (str.equals("1")) {
                if (strM.length() >= 4) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('(');
                    String strSubstring7 = strM.substring(0, 3);
                    kotlin.jvm.internal.k.e(strSubstring7, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(strSubstring7);
                    sb4.append(')');
                    String strSubstring8 = strM.substring(3);
                    kotlin.jvm.internal.k.e(strSubstring8, "this as java.lang.String).substring(startIndex)");
                    sb4.append(strSubstring8);
                    editText.setText(sb4.toString());
                    editText.setSelection(strM.length() + 2);
                } else if (strM.length() < 4) {
                    editText.setText(strM);
                    editText.setSelection(strM.length());
                }
            }
        } else if (str.equals("United States of America")) {
            if (strM.length() >= 4) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append('(');
                String strSubstring9 = strM.substring(0, 3);
                kotlin.jvm.internal.k.e(strSubstring9, "this as java.lang.String…ing(startIndex, endIndex)");
                sb5.append(strSubstring9);
                sb5.append(')');
                String strSubstring10 = strM.substring(3);
                kotlin.jvm.internal.k.e(strSubstring10, "this as java.lang.String).substring(startIndex)");
                sb5.append(strSubstring10);
                editText.setText(sb5.toString());
                editText.setSelection(strM.length() + 2);
            } else if (strM.length() < 4) {
                editText.setText(strM);
                editText.setSelection(strM.length());
            }
        }
        editText.addTextChangedListener(textWatcher);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String b(Context context, String str, String str2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "errorCode");
        kotlin.jvm.internal.k.f(str2, "defaultMsg");
        switch (str.hashCode()) {
            case -582900128:
                if (!str.equals("paycore100060")) {
                    return str2;
                }
                String string = context.getString(R$string.frequent_operation_notice);
                kotlin.jvm.internal.k.e(string, "context.getString(R.stri…requent_operation_notice)");
                return string;
            case -396102967:
                if (!str.equals("portal100064")) {
                    return str2;
                }
                String string2 = context.getString(R$string.phone_sms_system_maintenance);
                kotlin.jvm.internal.k.e(string2, "context.getString(R.stri…e_sms_system_maintenance)");
                return string2;
            case -396102966:
                if (!str.equals("portal100065")) {
                    return str2;
                }
                String string3 = context.getString(R$string.phone_sms_limited);
                kotlin.jvm.internal.k.e(string3, "context.getString(R.string.phone_sms_limited)");
                return string3;
            case -396102965:
                if (!str.equals("portal100066")) {
                    return str2;
                }
                break;
            case -396102964:
                if (!str.equals("portal100067")) {
                    return str2;
                }
                String string4 = context.getString(R$string.phone_number_not_exitst);
                kotlin.jvm.internal.k.e(string4, "context.getString(R.stri….phone_number_not_exitst)");
                return string4;
            case -396102963:
                if (!str.equals("portal100068")) {
                    return str2;
                }
                String string5 = context.getString(R$string.phone_sms_already_send);
                kotlin.jvm.internal.k.e(string5, "context.getString(R.string.phone_sms_already_send)");
                return string5;
            case -396102940:
                if (!str.equals("portal100070")) {
                    return str2;
                }
                String string6 = context.getString(R$string.frequent_operation_notice);
                kotlin.jvm.internal.k.e(string6, "context.getString(R.stri…requent_operation_notice)");
                return string6;
            case -396102938:
                if (!str.equals("portal100072")) {
                    return str2;
                }
                break;
            case -396102936:
                if (!str.equals("portal100074")) {
                    return str2;
                }
                String string7 = context.getString(R$string.access_failed);
                kotlin.jvm.internal.k.e(string7, "context.getString(R.string.access_failed)");
                return string7;
            case -396102931:
                if (!str.equals("portal100079")) {
                    return str2;
                }
                String string8 = context.getString(R$string.phone_number_not_exitst);
                kotlin.jvm.internal.k.e(string8, "context.getString(R.stri….phone_number_not_exitst)");
                return string8;
            case -338366941:
                if (!str.equals("aaa100003")) {
                    return str2;
                }
                String string9 = context.getString(R$string.phone_number_not_exitst);
                kotlin.jvm.internal.k.e(string9, "context.getString(R.stri….phone_number_not_exitst)");
                return string9;
            case -338366911:
                if (!str.equals("aaa100012")) {
                    return str2;
                }
                String string10 = context.getString(R$string.change_bind_incorrect_password);
                kotlin.jvm.internal.k.e(string10, "context.getString(R.stri…_bind_incorrect_password)");
                return string10;
            case -338366875:
                if (!str.equals("aaa100027")) {
                    return str2;
                }
                String string11 = context.getString(R$string.access_failed);
                kotlin.jvm.internal.k.e(string11, "context.getString(R.string.access_failed)");
                return string11;
            case -338366874:
                if (!str.equals("aaa100028")) {
                    return str2;
                }
                String string12 = context.getString(R$string.change_email_token_null);
                kotlin.jvm.internal.k.e(string12, "context.getString(R.stri….change_email_token_null)");
                return string12;
            case -338366720:
                if (!str.equals("aaa100077")) {
                    return str2;
                }
                String string13 = context.getString(R$string.email_repeat_notice);
                kotlin.jvm.internal.k.e(string13, "context.getString(R.string.email_repeat_notice)");
                return string13;
            case -338366696:
                if (!str.equals("aaa100080")) {
                    return str2;
                }
                String string14 = context.getString(R$string.account_login_token_invalid);
                kotlin.jvm.internal.k.e(string14, "context.getString(R.stri…ount_login_token_invalid)");
                return string14;
            case -338366665:
                if (!str.equals("aaa100090")) {
                    return str2;
                }
                String string15 = context.getString(R$string.phone_already_bind);
                kotlin.jvm.internal.k.e(string15, "context.getString(R.string.phone_already_bind)");
                return string15;
            default:
                return str2;
        }
        String string16 = context.getString(R$string.phone_verification_code_invalid);
        kotlin.jvm.internal.k.e(string16, "context.getString(R.stri…erification_code_invalid)");
        return string16;
    }

    public final String d(Context context, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "areaCode");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (b == null) {
            b = context.getResources().getStringArray(R$array.nation);
        }
        if (c == null) {
            c = context.getResources().getStringArray(R$array.code);
        }
        String[] strArr = c;
        kotlin.jvm.internal.k.c(strArr);
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            String[] strArr2 = c;
            kotlin.jvm.internal.k.c(strArr2);
            if (TextUtils.equals(strArr2[i], str)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return "";
        }
        String[] strArr3 = b;
        kotlin.jvm.internal.k.c(strArr3);
        if (i >= strArr3.length) {
            return "";
        }
        String[] strArr4 = b;
        kotlin.jvm.internal.k.c(strArr4);
        return strArr4[i];
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075 */
    /* JADX WARN: Code duplicated, block: B:24:0x007c */
    /* JADX WARN: Code duplicated, block: B:31:0x0091 */
    /* JADX WARN: Code duplicated, block: B:33:0x0098 */
    public final String e(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "phoneStr");
        kotlin.jvm.internal.k.f(str2, "country");
        String strM = me.l.m(me.l.m(me.l.m(me.l.f0(str).toString(), " ", "", false, 4, null), "(", "", false, 4, null), ")", "", false, 4, null);
        int iHashCode = str2.hashCode();
        if (iHashCode != -771733562) {
            if (iHashCode != 49) {
                if (iHashCode != 1696) {
                    if (iHashCode != 1997815692) {
                        if (iHashCode == 2011108078 && str2.equals("Canada")) {
                            if (strM.length() <= 5) {
                                return "";
                            }
                        }
                    } else if (str2.equals("Brazil")) {
                        if (strM.length() <= 3) {
                            return "";
                        }
                    }
                } else if (str2.equals("55")) {
                    if (strM.length() <= 3) {
                        return "";
                    }
                }
            } else if (str2.equals("1")) {
                if (strM.length() <= 5) {
                    return "";
                }
            }
        } else if (str2.equals("United States of America")) {
            if (strM.length() <= 5) {
                return "";
            }
        }
        return strM;
    }

    public final String f(String str, String str2, boolean z) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            if (length == 1) {
                sb.append("+000");
            } else if (length == 2) {
                sb.append("+00");
            } else if (length != 3) {
                sb.append("+");
            } else {
                sb.append("+0");
            }
            sb.append(str2 + ' ');
        }
        if (!TextUtils.isEmpty(str)) {
            int length2 = str.length() - 3;
            int i = 0;
            int i2 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i3 = i2 + 1;
                if ((i2 <= length2 + (-1) && length2 + (-3) <= i2) && z) {
                    sb.append("*");
                } else {
                    sb.append(cCharAt);
                }
                i++;
                i2 = i3;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "phoneShow.toString()");
        return string;
    }

    public final String h(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "phoneNumber");
        kotlin.jvm.internal.k.f(str2, "country");
        String strM = me.l.m(me.l.m(me.l.m(str, " ", "", false, 4, null), "(", "", false, 4, null), ")", "", false, 4, null);
        int iHashCode = str2.hashCode();
        if (iHashCode != -771733562) {
            if (iHashCode != 49) {
                if (iHashCode != 1696) {
                    if (iHashCode != 1997815692) {
                        if (iHashCode != 2011108078 || !str2.equals("Canada")) {
                            return strM;
                        }
                    } else if (!str2.equals("Brazil")) {
                        return strM;
                    }
                } else if (!str2.equals("55")) {
                    return strM;
                }
                if (strM.length() < 3) {
                    return strM;
                }
                StringBuilder sb = new StringBuilder();
                String strSubstring = strM.substring(0, 2);
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append(' ');
                String strSubstring2 = strM.substring(2);
                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                return sb.toString();
            }
            if (!str2.equals("1")) {
                return strM;
            }
        } else if (!str2.equals("United States of America")) {
            return strM;
        }
        if (strM.length() < 4) {
            return strM;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        String strSubstring3 = strM.substring(0, 3);
        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(strSubstring3);
        sb2.append(')');
        String strSubstring4 = strM.substring(3);
        kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring4);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087 */
    /* JADX WARN: Code duplicated, block: B:24:0x008d */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc */
    public final void i(EditText editText, String str) {
        kotlin.jvm.internal.k.f(editText, "phoneEt");
        kotlin.jvm.internal.k.f(str, "country");
        String strM = me.l.m(me.l.m(me.l.m(me.l.f0(editText.getText().toString()).toString(), " ", "", false, 4, null), "(", "", false, 4, null), ")", "", false, 4, null);
        int iHashCode = str.hashCode();
        if (iHashCode != -771733562) {
            if (iHashCode != 49) {
                if (iHashCode != 1696) {
                    if (iHashCode != 1997815692) {
                        if (iHashCode == 2011108078 && str.equals("Canada")) {
                            if (strM.length() >= 4) {
                                StringBuilder sb = new StringBuilder();
                                sb.append('(');
                                String strSubstring = strM.substring(0, 3);
                                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                sb.append(strSubstring);
                                sb.append(')');
                                String strSubstring2 = strM.substring(3);
                                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                                sb.append(strSubstring2);
                                strM = sb.toString();
                            }
                        }
                    } else if (str.equals("Brazil")) {
                        if (strM.length() >= 3) {
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring3 = strM.substring(0, 2);
                            kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb2.append(strSubstring3);
                            sb2.append(' ');
                            String strSubstring4 = strM.substring(2);
                            kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String).substring(startIndex)");
                            sb2.append(strSubstring4);
                            strM = sb2.toString();
                        }
                    }
                } else if (str.equals("55")) {
                    if (strM.length() >= 3) {
                        StringBuilder sb3 = new StringBuilder();
                        String strSubstring5 = strM.substring(0, 2);
                        kotlin.jvm.internal.k.e(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring5);
                        sb3.append(' ');
                        String strSubstring6 = strM.substring(2);
                        kotlin.jvm.internal.k.e(strSubstring6, "this as java.lang.String).substring(startIndex)");
                        sb3.append(strSubstring6);
                        strM = sb3.toString();
                    }
                }
            } else if (str.equals("1")) {
                if (strM.length() >= 4) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('(');
                    String strSubstring7 = strM.substring(0, 3);
                    kotlin.jvm.internal.k.e(strSubstring7, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(strSubstring7);
                    sb4.append(')');
                    String strSubstring8 = strM.substring(3);
                    kotlin.jvm.internal.k.e(strSubstring8, "this as java.lang.String).substring(startIndex)");
                    sb4.append(strSubstring8);
                    strM = sb4.toString();
                }
            }
        } else if (str.equals("United States of America")) {
            if (strM.length() >= 4) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append('(');
                String strSubstring9 = strM.substring(0, 3);
                kotlin.jvm.internal.k.e(strSubstring9, "this as java.lang.String…ing(startIndex, endIndex)");
                sb5.append(strSubstring9);
                sb5.append(')');
                String strSubstring10 = strM.substring(3);
                kotlin.jvm.internal.k.e(strSubstring10, "this as java.lang.String).substring(startIndex)");
                sb5.append(strSubstring10);
                strM = sb5.toString();
            }
        }
        editText.setText(strM);
    }

    public final boolean j(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "mobile");
        kotlin.jvm.internal.k.f(str2, "nation");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && TextUtils.isDigitsOnly(str)) {
            if (kotlin.jvm.internal.k.a(str2, "China") ? true : kotlin.jvm.internal.k.a(str2, "86")) {
                if (str.length() == 11) {
                    return Pattern.compile("^1[3|4|5|6|7|8|9][0-9]\\d{8}$").matcher(str).matches();
                }
            } else if (str.length() >= 6 && str.length() <= 17) {
                return true;
            }
        }
        return false;
    }
}
