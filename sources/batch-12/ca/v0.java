package ca;

import android.content.Context;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v0 {
    public static final v0 a = new v0();

    static final class a extends kotlin.jvm.internal.l implements ee.l<td.t, td.t> {
        public static final a e = new a();

        a() {
            super(1);
        }

        public final void b(td.t tVar) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((td.t) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    private v0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final td.t e() {
        GetColumnContentsResultData data;
        List childColumnList;
        GetColumnContentsResultData data2;
        String strF = k.a.f("column_data_10002");
        List childColumnList2 = null;
        GetColumnContentsResult getColumnContentsResult = strF != null ? (GetColumnContentsResult) v2.d.a().fromJson(strF, GetColumnContentsResult.class) : null;
        if (getColumnContentsResult != null && (data2 = getColumnContentsResult.getData()) != null) {
            childColumnList2 = data2.getChildColumnList();
        }
        if (wa.b.g(childColumnList2)) {
            if (getColumnContentsResult != null && (data = getColumnContentsResult.getData()) != null && (childColumnList = data.getChildColumnList()) != null) {
                Iterator it = childColumnList.iterator();
                while (it.hasNext()) {
                    k.a.g(String.valueOf(((ChildColumn) it.next()).getId()), "");
                }
            }
            k.a.g("column_data_10002", "");
        }
        return td.t.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void d(Context context) {
        List<ChildColumn> childColumnList;
        kotlin.jvm.internal.k.f(context, "context");
        ((Number) l2.a.a.a(ua.c.b.a(), "all_Column_key", -1)).intValue();
        Object objA = o9.a.a.a(k9.d.a.h());
        GetColumnContentsResultData getColumnContentsResultData = objA instanceof GetColumnContentsResultData ? (GetColumnContentsResultData) objA : null;
        if (!wa.b.g(getColumnContentsResultData != null ? getColumnContentsResultData.getChildColumnList() : null)) {
            Observable observableObserveOn = Observable.fromCallable(new Callable() { // from class: ca.s0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return v0.e();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final a aVar = a.e;
            Consumer consumer = new Consumer() { // from class: ca.t0
                public final void accept(Object obj) {
                    v0.f(aVar, obj);
                }
            };
            final b bVar = b.e;
            observableObserveOn.subscribe(consumer, new Consumer() { // from class: ca.u0
                public final void accept(Object obj) {
                    v0.g(bVar, obj);
                }
            });
            return;
        }
        if (getColumnContentsResultData == null || (childColumnList = getColumnContentsResultData.getChildColumnList()) == null) {
            return;
        }
        for (ChildColumn childColumn : childColumnList) {
            if (context != null) {
                l2.a.a.c(d9.b.d.a(), String.valueOf(childColumn.getId()), "");
            }
        }
    }

    public final void h(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        int iB = oa.b.b(context);
        if (oa.a.a(context) != iB) {
            d(context);
            oa.a.c(context, iB);
        }
    }
}
