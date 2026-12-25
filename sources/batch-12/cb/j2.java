package cb;

import android.text.TextUtils;
import com.dcs.bean.OwnHttpException;
import core.request.converterFactory.bean.ResultException;
import core.request.result.GetSlbInfoBeanResult;
import core.request.result.GetSlbInfoBeanResultData;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.text.ParseException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j2 extends j<va.s0> {
    private final String b;
    private long c;
    private long d;
    private Disposable e;
    private boolean f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Long, ObservableSource<? extends GetSlbInfoBeanResult>> {
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String[] g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, String[] strArr, String str3, String str4, boolean z) {
            super(1);
            this.e = str;
            this.f = str2;
            this.g = strArr;
            this.h = str3;
            this.i = str4;
            this.j = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends GetSlbInfoBeanResult> invoke(Long l) {
            kotlin.jvm.internal.k.f(l, "it");
            db.f fVarA = db.f.f.a();
            String str = this.e;
            String str2 = this.f;
            String[] strArr = this.g;
            String str3 = this.h;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.i;
            if (str4 == null) {
                str4 = "";
            }
            return fVarA.g0(str, str2, strArr, str3, str4, this.j);
        }
    }

    public static final class b extends ya.a<GetSlbInfoBeanResult> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String[] e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;

        b(String str, String str2, String[] strArr, String str3, String str4, boolean z) {
            this.c = str;
            this.d = str2;
            this.e = strArr;
            this.f = str3;
            this.g = str4;
            this.h = z;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetSlbInfoBeanResult getSlbInfoBeanResult) {
            kotlin.jvm.internal.k.f(getSlbInfoBeanResult, "t");
            super.onNext(getSlbInfoBeanResult);
            j2.this.g(getSlbInfoBeanResult, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            boolean z = true;
            eb.z.a.p(true);
            if (!j2.this.f) {
                j2.this.d = 3900L;
                j2.i(j2.this, this.c, this.d, this.e, this.f, this.g, false, false, 96, null);
            }
            j2.this.f = true;
            try {
                String returnCode = "";
                if (th instanceof OwnHttpException) {
                    int iCode = ((OwnHttpException) th).code();
                    if (iCode == 400 || iCode == 401 || iCode == 500 || iCode == 503) {
                        int iCode2 = ((OwnHttpException) th).code();
                        if (iCode2 == 400) {
                            returnCode = "20600";
                        } else if (iCode2 == 401) {
                            returnCode = "20800";
                        } else if (iCode2 == 500) {
                            returnCode = "20700";
                        } else if (iCode2 == 503) {
                            returnCode = "20900";
                        }
                    } else {
                        returnCode = "25500";
                    }
                } else {
                    if (!(th instanceof ConnectException ? true : th instanceof SocketTimeoutException)) {
                        z = th instanceof TimeoutException;
                    }
                    if (z) {
                        returnCode = "25100";
                    } else if (th instanceof ParseException) {
                        returnCode = "25500";
                    } else if (th instanceof ResultException) {
                        returnCode = ((ResultException) th).getReturnCode();
                    }
                }
                if (TextUtils.isDigitsOnly(returnCode)) {
                    eb.p pVar = eb.p.a;
                    kotlin.jvm.internal.k.e(returnCode, "errCode");
                    pVar.b(Integer.parseInt(returnCode));
                } else {
                    eb.p.a.b(20900);
                }
                va.s0 s0VarA = j2.this.a();
                kotlin.jvm.internal.k.e(returnCode, "errCode");
                s0VarA.V0(returnCode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            j2.this.e = disposable;
        }
    }

    public final void g(GetSlbInfoBeanResult getSlbInfoBeanResult, String str, String str2, String[] strArr, String str3, String str4, boolean z) {
        Integer error_code;
        kotlin.jvm.internal.k.f(getSlbInfoBeanResult, "t");
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "lang");
        kotlin.jvm.internal.k.f(strArr, "liveCodeList");
        GetSlbInfoBeanResultData data = getSlbInfoBeanResult.getData();
        long j = 60;
        if (wa.b.f(data != null ? data.getInvalidTime() : null)) {
            try {
                GetSlbInfoBeanResultData data2 = getSlbInfoBeanResult.getData();
                kotlin.jvm.internal.k.c(data2);
                String invalidTime = data2.getInvalidTime();
                kotlin.jvm.internal.k.c(invalidTime);
                j = Long.parseLong(invalidTime);
            } catch (Exception unused) {
            }
            this.d = j - 1800;
        }
        this.f = false;
        if (this.d <= 0) {
            this.d = j;
        }
        i(this, str, str2, strArr, str3, str4, false, false, 96, null);
        GetSlbInfoBeanResultData data3 = getSlbInfoBeanResult.getData();
        if ((data3 == null || (error_code = data3.getError_code()) == null || error_code.intValue() != 0) ? false : true) {
            GetSlbInfoBeanResultData data4 = getSlbInfoBeanResult.getData();
            if (!wa.b.d(data4 != null ? data4.getCdn_list() : null)) {
                eb.z.a.q(getSlbInfoBeanResult.getData(), false, z);
                va.s0 s0VarA = a();
                GetSlbInfoBeanResultData data5 = getSlbInfoBeanResult.getData();
                kotlin.jvm.internal.k.c(data5);
                s0VarA.l3(data5);
                return;
            }
        }
        eb.z.a.p(true);
        GetSlbInfoBeanResultData data6 = getSlbInfoBeanResult.getData();
        Integer error_code2 = data6 != null ? data6.getError_code() : null;
        int iIntValue = 20900;
        if (error_code2 != null) {
            GetSlbInfoBeanResultData data7 = getSlbInfoBeanResult.getData();
            kotlin.jvm.internal.k.c(data7);
            Integer error_code3 = data7.getError_code();
            kotlin.jvm.internal.k.c(error_code3);
            int iIntValue2 = error_code3.intValue();
            if (iIntValue2 == 400) {
                iIntValue = 20600;
            } else if (iIntValue2 == 401) {
                iIntValue = 20800;
            } else if (iIntValue2 == 500) {
                iIntValue = 20700;
            } else if (iIntValue2 != 503) {
                GetSlbInfoBeanResultData data8 = getSlbInfoBeanResult.getData();
                kotlin.jvm.internal.k.c(data8);
                Integer error_code4 = data8.getError_code();
                kotlin.jvm.internal.k.c(error_code4);
                iIntValue = error_code4.intValue();
            }
        }
        eb.p.a.b(iIntValue);
        a().V0(String.valueOf(iIntValue));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(va.s0 s0Var) {
        super(s0Var);
        kotlin.jvm.internal.k.f(s0Var, "view");
        this.b = j2.class.getSimpleName();
        this.c = 1800L;
    }

    public static /* synthetic */ void i(j2 j2Var, String str, String str2, String[] strArr, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        j2Var.h(str, str2, strArr, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource j(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    public final void h(String str, String str2, String[] strArr, String str3, String str4, boolean z, boolean z2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "lang");
        kotlin.jvm.internal.k.f(strArr, "liveCodeList");
        Observable observableTimer = Observable.timer(this.d, TimeUnit.SECONDS);
        final a aVar = new a(str, str2, strArr, str3, str4, z2);
        Observable observableFlatMap = observableTimer.flatMap(new Function() { // from class: cb.i2
            public final Object apply(Object obj) {
                return j2.j(aVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(observableFlatMap, "type: String, lang: Stri…pProxy)\n                }");
        wa.b.a(observableFlatMap, a().N3()).subscribe(new b(str, str2, strArr, str3, str4, z));
    }

    public final void k() {
        this.c = 1800L;
        this.d = 0L;
        this.f = false;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
