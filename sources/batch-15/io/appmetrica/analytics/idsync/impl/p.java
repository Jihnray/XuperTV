package io.appmetrica.analytics.idsync.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.idsync.internal.model.Preconditions;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p {
    public final ServiceContext a;
    public final B b;
    public final SystemTimeProvider c = new SystemTimeProvider();
    public final q d;
    public final s e;
    public final i f;

    public static final void a(y yVar, p pVar) {
        if (yVar.b) {
            B b = pVar.b;
            String str = yVar.a;
            b.d.put(str, new z(str, pVar.c.currentTimeMillis(), yVar.d ? 2 : 4));
            b.a.putString(b.c, b.b.fromModel(ud.j.S(b.d.values())));
            i iVar = pVar.f;
            ModuleSelfReporter selfReporter = iVar.a.getSelfReporter();
            iVar.b.getClass();
            selfReporter.reportEvent("id_sync", j.a(yVar));
        }
    }

    public p(ServiceContext serviceContext, B b) {
        this.a = serviceContext;
        this.b = b;
        this.d = new q(serviceContext.getNetworkContext().getSslSocketFactoryProvider(), this);
        this.e = new s(serviceContext);
        this.f = new i(serviceContext);
    }

    public static final void a(p pVar, RequestConfig requestConfig) {
        t c0017a;
        s sVar = pVar.e;
        Preconditions preconditions = requestConfig.getPreconditions();
        sVar.getClass();
        if (r.a[preconditions.getNetworkType().ordinal()] == 1) {
            c0017a = new C0018b(sVar.a);
        } else {
            c0017a = new C0017a();
        }
        if (c0017a.a()) {
            q qVar = pVar.d;
            qVar.getClass();
            Request.Builder builder = new Request.Builder(requestConfig.getUrl());
            for (Map.Entry<String, List<String>> entry : requestConfig.getHeaders().entrySet()) {
                builder.addHeader(entry.getKey(), ud.j.G(entry.getValue(), ", ", null, null, 0, null, null, 62, null));
            }
            Response responseExecute = new NetworkClient.Builder().withSslSocketFactory(qVar.a.getSslSocketFactory()).withUseCaches(false).withInstanceFollowRedirects(true).withMaxResponseSize(102400).build().newCall(builder.build()).execute();
            qVar.b.a(new y(requestConfig.getType(), responseExecute.isCompleted(), responseExecute.getUrl(), requestConfig.getValidResponseCodes().contains(Integer.valueOf(responseExecute.getCode())), responseExecute.getCode(), (responseExecute.getResponseData().length == 0) ^ true ? responseExecute.getResponseData() : responseExecute.getErrorData(), responseExecute.getHeaders()));
        }
    }

    public final void a(y yVar) {
        this.a.getExecutorProvider().getModuleExecutor().execute(new pd.b(yVar, this));
    }

    public final void a(RequestConfig requestConfig) {
        long resendIntervalForValidResponse;
        if (TextUtils.isEmpty(requestConfig.getType()) || TextUtils.isEmpty(requestConfig.getUrl()) || !(!requestConfig.getValidResponseCodes().isEmpty())) {
            return;
        }
        z zVar = (z) this.b.d.get(requestConfig.getType());
        if (zVar != null) {
            long jCurrentTimeMillis = this.c.currentTimeMillis();
            int iA = v.a(zVar.c);
            if (iA != 1) {
                resendIntervalForValidResponse = iA != 3 ? 0L : requestConfig.getResendIntervalForInvalidResponse();
            } else {
                resendIntervalForValidResponse = requestConfig.getResendIntervalForValidResponse();
            }
            if (jCurrentTimeMillis - zVar.b < resendIntervalForValidResponse) {
                return;
            }
        }
        this.a.getExecutorProvider().getSupportIOExecutor().execute(new pd.a(this, requestConfig));
    }
}
