package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.db.DBUtils;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0185vh implements UnderlyingNetworkTask {
    public final Y4 a;
    public final LinkedHashMap b;
    public m7 c;
    public k9 d;
    public final M6 e;
    public List f;
    public int g;
    public int h;
    public int i;
    public C0162uh j;
    public final a3 k;
    public final PublicLogger l;
    public final yo m;
    public final Sa n;
    public final ah o;
    public final FullUrlFormer p;
    public final C0272zb q;
    public final RequestDataHolder r;
    public final ResponseDataHolder s;
    public final SendingDataTaskHelper t;
    public int u;
    public boolean v;

    public C0185vh(Y4 y4, ah ahVar, C0272zb c0272zb, FullUrlFormer<lh> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this(y4, ahVar, c0272zb, fullUrlFormer, requestDataHolder, responseDataHolder, y4.i(), y4.p(), y4.u(), requestBodyEncrypter);
    }

    public final k9 a(C0162uh c0162uh, List list, lh lhVar) {
        k9 k9Var = new k9();
        c9 c9Var = new c9();
        c9Var.a = WrapUtils.getOrDefaultIfEmpty(this.c.b, lhVar.getUuid());
        c9Var.b = WrapUtils.getOrDefaultIfEmpty(this.c.a, lhVar.getDeviceId());
        this.g = CodedOutputByteBufferNano.computeMessageSize(4, c9Var) + this.g;
        k9Var.b = c9Var;
        C0060pn c0060pnC = C0026oa.I.C();
        C0117sh c0117sh = new C0117sh(this, k9Var);
        synchronized (c0060pnC) {
            c0060pnC.a.a(c0117sh);
        }
        k9Var.a = (h9[]) c0162uh.a.toArray(new h9[0]);
        k9Var.c = a(c0162uh.c);
        k9Var.e = (String[]) list.toArray(new String[0]);
        Set set = lhVar.x;
        String[] strArr = (String[]) set.toArray(new String[0]);
        k9Var.f = new byte[strArr.length][];
        for (int i = 0; i < set.size(); i++) {
            k9Var.f[i] = StringUtils.getUTF8Bytes(strArr[i]);
        }
        return k9Var;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z) {
        String strA;
        if (z) {
            a(false);
        } else if (this.s.getResponseCode() == 400) {
            a(true);
        }
        if (z) {
            for (int i = 0; i < this.j.a.size(); i++) {
                for (f9 f9Var : ((h9) this.j.a.get(i)).c) {
                    if (f9Var != null && (strA = Rf.a(f9Var)) != null) {
                        this.l.info(strA, new Object[0]);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(Throwable th) {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.v = true;
        this.a.e.a();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        this.v = true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final String description() {
        return "ReportTask_" + ApiKeyUtils.createPartialApiKey(this.a.b.b);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.p;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RequestDataHolder getRequestDataHolder() {
        return this.r;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final ResponseDataHolder getResponseDataHolder() {
        return this.s;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((lh) this.a.k.a()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final SSLSocketFactory getSslSocketFactory() {
        ((Bl) C0026oa.I.z()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        Cursor cursorRawQuery;
        int iOptInt;
        M6 m6 = this.a.e;
        m6.getClass();
        ArrayList arrayList = new ArrayList();
        m6.a.lock();
        try {
            SQLiteDatabase readableDatabase = m6.c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(AbstractC0175v5.b, null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    } catch (Throwable unused) {
                        try {
                            arrayList = new ArrayList();
                            mo.a(cursorRawQuery);
                            m6.a.unlock();
                        } catch (Throwable th) {
                            mo.a(cursorRawQuery);
                            m6.a.unlock();
                            throw th;
                        }
                    }
                }
            } else {
                cursorRawQuery = null;
            }
            mo.a(cursorRawQuery);
            m6.a.unlock();
        } catch (Throwable unused2) {
            cursorRawQuery = null;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ContentValues contentValues2 = (ContentValues) arrayList.get(0);
        this.b.clear();
        for (Map.Entry<String, Object> entry : contentValues2.valueSet()) {
            this.b.put(entry.getKey(), entry.getValue().toString());
        }
        String asString = contentValues2.getAsString("report_request_parameters");
        if (TextUtils.isEmpty(asString)) {
            m7 m7Var = new m7();
            this.c = m7Var;
            this.o.c = m7Var;
        } else {
            try {
                m7 m7Var2 = new m7(new gb(asString));
                this.c = m7Var2;
                this.o.c = m7Var2;
            } catch (Throwable unused3) {
                m7 m7Var3 = new m7();
                this.c = m7Var3;
                this.o.c = m7Var3;
            }
        }
        lh config = this.q.getConfig();
        List list = config.w;
        if (mo.a((Collection) list)) {
            return false;
        }
        this.p.setHosts(config.q);
        if (!config.u() || mo.a((Collection) this.p.getAllHosts())) {
            this.v = true;
            return false;
        }
        this.f = null;
        C0162uh c0162uhA = a(config);
        this.j = c0162uhA;
        if (c0162uhA.a.isEmpty()) {
            return false;
        }
        yo yoVar = this.m;
        synchronized (yoVar) {
            iOptInt = yoVar.a.a().optInt("report_request_id", -1);
        }
        int i = iOptInt + 1;
        this.u = i;
        this.o.e = i;
        k9 k9VarA = a(this.j, list, config);
        this.d = k9VarA;
        this.f = this.j.b;
        this.t.prepareAndSetPostData(MessageNano.toByteArray(k9VarA));
        return true;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
        this.t.onPerformRequest();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        return this.t.isResponseValid();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
        ((l5) this.a.p).d.set(false);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
        this.a.e.a();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
        ((l5) this.a.p).d.set(true);
        if (this.v) {
            ((l5) this.a.p).f();
        }
    }

    public C0185vh(Y4 y4, ah ahVar, C0272zb c0272zb, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, M6 m6, PublicLogger publicLogger, yo yoVar, RequestBodyEncrypter requestBodyEncrypter) {
        this(y4, publicLogger, m6, ahVar, yoVar, c0272zb, new a3(1024000, "event value in ReportTask", publicLogger), AbstractC0242y1.a(), fullUrlFormer, requestDataHolder, responseDataHolder, requestBodyEncrypter);
    }

    public C0185vh(Y4 y4, PublicLogger publicLogger, M6 m6, ah ahVar, yo yoVar, C0272zb c0272zb, a3 a3Var, Rj rj, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.b = new LinkedHashMap();
        this.g = 0;
        this.h = 0;
        this.i = -1;
        this.v = false;
        this.t = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.o = ahVar;
        this.a = y4;
        this.e = m6;
        this.l = publicLogger;
        this.k = a3Var;
        this.m = yoVar;
        this.q = c0272zb;
        this.n = rj;
        this.r = requestDataHolder;
        this.s = responseDataHolder;
        this.p = fullUrlFormer;
    }

    public static Z8[] a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        Z8[] z8Arr = new Z8[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Z8 z8 = new Z8();
                z8.a = next;
                z8.b = jSONObject.getString(next);
                z8Arr[i] = z8;
            } catch (Throwable unused) {
            }
            i++;
        }
        return z8Arr;
    }

    public final void a(boolean z) {
        yo yoVar = this.m;
        int i = this.u;
        synchronized (yoVar) {
            zo zoVar = yoVar.a;
            zoVar.a(zoVar.a().put("report_request_id", i));
        }
        h9[] h9VarArr = this.d.a;
        for (int i2 = 0; i2 < h9VarArr.length; i2++) {
            try {
                h9 h9Var = h9VarArr[i2];
                long jLongValue = ((Long) this.f.get(i2)).longValue();
                Wk wk = (Wk) Qf.b.get(h9Var.b.c);
                if (wk == null) {
                    wk = Wk.FOREGROUND;
                }
                this.e.a(jLongValue, wk.a, h9Var.c.length, z);
                Qf.a(h9Var);
            } catch (Throwable unused) {
            }
        }
        M6 m6 = this.e;
        long jA = this.a.j.a();
        m6.b.lock();
        try {
            if (AbstractC0222x5.a.booleanValue()) {
                m6.d();
            }
            SQLiteDatabase writableDatabase = m6.c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete("sessions", AbstractC0175v5.c, new String[]{String.valueOf(jA)});
            }
        } catch (Throwable unused2) {
        }
        m6.b.unlock();
    }

    public final C0162uh a(lh lhVar) {
        boolean th;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList3 = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = a();
            if (cursorA != null) {
                JSONObject jSONObject2 = jSONObject;
                i0 i0Var = null;
                while (cursorA.moveToNext() && this.h < 100) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        DBUtils.cursorRowToContentValues(cursorA, contentValues);
                        C0129t7 model = new C0153u7(null, 1, null).toModel(contentValues);
                        Long l = model.a;
                        if (l != null) {
                            s7 s7Var = model.d;
                            j9 j9VarA = Qf.a(s7Var.a, s7Var.b, s7Var.c);
                            String locale = lhVar.getLocale();
                            Wk wk = model.b;
                            g9 g9Var = new g9();
                            g9Var.a = j9VarA;
                            g9Var.b = locale;
                            if (wk != null) {
                                Integer num = (Integer) Qf.a.get(wk);
                                g9Var.c = num != null ? num.intValue() : 0;
                            }
                            int iComputeUInt64Size = this.g + CodedOutputByteBufferNano.computeUInt64Size(1, Long.MAX_VALUE);
                            this.g = iComputeUInt64Size;
                            int iComputeMessageSize = iComputeUInt64Size + CodedOutputByteBufferNano.computeMessageSize(2, g9Var);
                            this.g = iComputeMessageSize;
                            if (iComputeMessageSize >= 250880) {
                                break;
                            }
                            C0139th c0139thA = a(l.longValue(), g9Var, lhVar, arrayList3, arrayList.size());
                            if (c0139thA == null) {
                                continue;
                            } else {
                                if (i0Var == null) {
                                    i0Var = c0139thA.b;
                                } else {
                                    if (!i0Var.equals(c0139thA.b)) {
                                        break;
                                    }
                                    break;
                                }
                                arrayList2.add(l);
                                arrayList.add(c0139thA.a);
                                if (!TextUtils.isEmpty(c0139thA.b.a)) {
                                    try {
                                        jSONObject2 = new JSONObject(c0139thA.b.a);
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (c0139thA.c) {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorA;
                        jSONObject = jSONObject2;
                        try {
                            arrayList3.add(th);
                            mo.a(cursor);
                        } catch (Throwable th3) {
                            mo.a(cursor);
                            throw th3;
                        }
                    }
                }
                jSONObject = jSONObject2;
            }
            mo.a(cursorA);
        } catch (Throwable th4) {
            th = th4;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.n.reportError("protobuf_serialization_error", (Throwable) it.next());
        }
        return new C0162uh(arrayList, arrayList2, jSONObject);
    }

    public static i0 a(ContentValues contentValues) {
        f7 model = new g7(null, 1, null).toModel(contentValues);
        return new i0((String) WrapUtils.getOrDefault(model.g.g, ""), ((Long) WrapUtils.getOrDefault(model.g.h, 0L)).longValue());
    }

    /* JADX WARN: Code duplicated, block: B:71:0x010e */
    public final C0139th a(long j, g9 g9Var, lh lhVar, ArrayList arrayList, int i) {
        boolean th;
        Cursor cursorA;
        boolean z;
        C0139th c0139th;
        boolean th2;
        f9 f9VarA;
        int iComputeMessageSize;
        V8 v8;
        h9 h9Var = new h9();
        h9Var.a = j;
        h9Var.b = g9Var;
        Wk wk = (Wk) Qf.b.get(g9Var.c);
        if (wk == null) {
            wk = Wk.FOREGROUND;
        }
        try {
            cursorA = a(j, wk);
            if (cursorA != null) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    i0 i0Var = null;
                    while (true) {
                        z = false;
                        if (!cursorA.moveToNext() || this.h >= 100) {
                            break;
                        }
                        ContentValues contentValues = new ContentValues();
                        DBUtils.cursorRowToContentValues(cursorA, contentValues);
                        try {
                            O8 o8 = new O8(contentValues);
                            cb cbVar = o8.h;
                            if (cbVar != null) {
                                v8 = (V8) Qf.d.get(cbVar);
                            } else {
                                Map map = Qf.a;
                                v8 = null;
                            }
                            if (v8 == null) {
                                v8 = V8.i;
                            }
                            try {
                                f9VarA = v8.a(o8, lhVar);
                            } catch (Throwable th3) {
                                th2 = th3;
                                arrayList.add(th2);
                                f9VarA = null;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                        }
                        if (f9VarA != null) {
                            i0 i0VarA = a(contentValues);
                            if (i0Var == null) {
                                if (this.i < 0) {
                                    try {
                                        Z8[] z8ArrA = a(new JSONObject(i0VarA.a));
                                        if (z8ArrA != null) {
                                            iComputeMessageSize = 0;
                                            for (Z8 z8 : z8ArrA) {
                                                iComputeMessageSize += CodedOutputByteBufferNano.computeMessageSize(7, z8);
                                            }
                                        } else {
                                            iComputeMessageSize = 0;
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    this.i = iComputeMessageSize;
                                    this.g += iComputeMessageSize;
                                }
                                i0Var = i0VarA;
                            } else if (!i0Var.equals(i0VarA)) {
                                z = true;
                                break;
                            }
                            a3 a3Var = this.k;
                            byte[] bArr = f9VarA.e;
                            a3Var.getClass();
                            byte[] bArrA = a3Var.a(bArr);
                            byte[] bArr2 = f9VarA.e;
                            if (bArr2 != bArrA) {
                                f9VarA.i = ((bArr2 == null ? 0 : bArr2.length) - (bArrA == null ? 0 : bArrA.length)) + f9VarA.i;
                                f9VarA.e = bArrA;
                            }
                            this.g += CodedOutputByteBufferNano.computeMessageSize(3, f9VarA);
                            if (arrayList2.isEmpty() && i == 0) {
                                if (this.g >= 1048576) {
                                    break;
                                }
                            } else if (this.g >= 250880) {
                                break;
                            }
                        }
                        arrayList2.add(f9VarA);
                        this.h++;
                    }
                    if (arrayList2.size() > 0) {
                        h9Var.c = (f9[]) arrayList2.toArray(new f9[arrayList2.size()]);
                        c0139th = new C0139th(h9Var, i0Var, z);
                    } else {
                        c0139th = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        arrayList.add(th);
                        return null;
                    } finally {
                        mo.a(cursorA);
                    }
                }
            } else {
                c0139th = null;
            }
            mo.a(cursorA);
            return c0139th;
        } catch (Throwable th6) {
            th = th6;
            cursorA = null;
        }
    }

    public final Cursor a() {
        Cursor cursorQuery;
        M6 m6 = this.e;
        LinkedHashMap linkedHashMap = this.b;
        m6.a.lock();
        try {
            SQLiteDatabase readableDatabase = m6.c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorQuery = readableDatabase.query("sessions", null, M6.a(linkedHashMap), M6.a(new String[]{Long.toString(0L)}, linkedHashMap), null, null, "id ASC", null);
            } else {
                cursorQuery = null;
            }
        } catch (Throwable unused) {
        }
        m6.a.unlock();
        return cursorQuery;
    }

    public final Cursor a(long j, Wk wk) {
        Cursor cursorQuery;
        M6 m6 = this.e;
        m6.a.lock();
        try {
            SQLiteDatabase readableDatabase = m6.c.getReadableDatabase();
            if (readableDatabase != null) {
                cursorQuery = readableDatabase.query("events", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j), Integer.toString(wk.a)}, null, null, "number_in_session ASC", null);
            } else {
                cursorQuery = null;
            }
        } catch (Throwable unused) {
        }
        m6.a.unlock();
        return cursorQuery;
    }
}
