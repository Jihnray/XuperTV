package cb;

import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r0 extends j<va.j0> {
    private String b;
    private final String c;
    private final Map<String, Disposable> d;
    private int e;

    public static final class a extends ya.a<GetLiveDataResult> {
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;

        a(String str, int i, boolean z) {
            this.c = str;
            this.d = i;
            this.e = z;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetLiveDataResult getLiveDataResult) {
            kotlin.jvm.internal.k.f(getLiveDataResult, "t");
            super.onNext(getLiveDataResult);
            r0.this.b().remove(this.c);
            if (kotlin.jvm.internal.k.a(getLiveDataResult.getReturnCode(), "304")) {
                r0.this.a().N2(getLiveDataResult, this.d);
                return;
            }
            if (getLiveDataResult.getData() != null) {
                GetLiveDataResultData data = getLiveDataResult.getData();
                kotlin.jvm.internal.k.c(data);
                if (!wa.b.d(data.getChannelList())) {
                    GetLiveDataResultData data2 = getLiveDataResult.getData();
                    kotlin.jvm.internal.k.c(data2);
                    String dataVersion = data2.getDataVersion();
                    if (!(dataVersion == null || dataVersion.length() == 0)) {
                        GetLiveDataResultData data3 = getLiveDataResult.getData();
                        kotlin.jvm.internal.k.c(data3);
                        String dataVersion2 = data3.getDataVersion();
                        kotlin.jvm.internal.k.c(dataVersion2);
                        GetLiveDataResultData data4 = getLiveDataResult.getData();
                        if (wa.b.f(data4 != null ? data4.getExpireTimeStr() : null)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(dataVersion2);
                            sb.append(';');
                            GetLiveDataResultData data5 = getLiveDataResult.getData();
                            sb.append(data5 != null ? data5.getExpireTimeStr() : null);
                            dataVersion2 = sb.toString();
                        }
                        l2.a.a.c(ua.c.b.a(), String.valueOf(this.d), dataVersion2);
                    }
                    r0.this.a().N2(getLiveDataResult, this.d);
                    return;
                }
            }
            if (kotlin.jvm.internal.k.a(getLiveDataResult.getReturnCode(), "0")) {
                GetLiveDataResultData data6 = getLiveDataResult.getData();
                kotlin.jvm.internal.k.c(data6);
                if (wa.b.d(data6.getChannelList())) {
                    r0.this.a().x4("portal100023", this.d);
                    return;
                }
            }
            String returnCode = getLiveDataResult.getReturnCode();
            if (returnCode != null) {
                r0.this.a().x4(returnCode, this.d);
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            r0.this.b().remove(this.c);
            r0.this.a().x4(wa.a.a(th, "eb2", "500", "500"), this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            if (this.e) {
                return;
            }
            if (r0.this.b().values().size() > 5) {
                String str = (String) ud.j.z(r0.this.b().keySet());
                Disposable disposable2 = r0.this.b().get(str);
                if (disposable2 != null && !disposable2.isDisposed()) {
                    disposable2.dispose();
                }
                r0.this.b().remove(str);
            }
            r0.this.b().put(this.c, disposable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(va.j0 j0Var, String str) {
        super(j0Var);
        kotlin.jvm.internal.k.f(j0Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = r0.class.getSimpleName();
        this.d = new LinkedHashMap();
    }

    public static /* synthetic */ void d(r0 r0Var, int i, String str, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        r0Var.c(i, str, z, z2);
    }

    public final Map<String, Disposable> b() {
        return this.d;
    }

    public final void c(int i, String str, boolean z, boolean z2) {
        String str2;
        kotlin.jvm.internal.k.f(str, "dataVersion");
        this.e++;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(',');
        sb.append(this.e);
        String string = sb.toString();
        if (!(!me.l.T(str, new String[]{";"}, false, 0, 6, null).isEmpty()) || me.l.T(str, new String[]{";"}, false, 0, 6, null).size() <= 1) {
            str2 = "";
        } else {
            String str3 = (String) me.l.T(str, new String[]{";"}, false, 0, 6, null).get(0);
            str2 = (String) me.l.T(str, new String[]{";"}, false, 0, 6, null).get(1);
            str = str3;
        }
        wa.b.a(db.f.f.a().M(i, str, str2, this.b), z ? a().N3() : null).subscribe(new a(string, i, z2));
    }

    public /* synthetic */ r0(va.j0 j0Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(j0Var, (i & 2) != 0 ? "ioSchedulers" : str);
    }
}
