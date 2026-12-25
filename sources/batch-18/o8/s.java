package o8;

import android.os.Environment;
import com.module.bean.Album;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s implements m8.m {
    private e9.c a;
    private m8.n b;
    private k8.a c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<List<j8.a>, td.t> {
        a() {
            super(1);
        }

        public final void b(List<j8.a> list) {
            s.this.n().h5(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }
    }

    public void h2() {
    }

    public s(e9.c cVar, m8.n nVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(nVar, "view");
        this.a = cVar;
        this.b = nVar;
        this.c = new k8.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Album album, s sVar, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(sVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        if (album == null) {
            sVar.c.f(k9.d.a.y0());
        } else {
            sVar.c.h(k9.d.a.y0(), album.getContentId());
        }
        if (k2.a.a.a().x()) {
            String strE = m2.c.e();
            kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
            String strM = me.l.m(strE, " ", "", false, 4, null);
            Locale locale = Locale.US;
            kotlin.jvm.internal.k.e(locale, "US");
            String lowerCase = strM.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
            d9.b.a aVar = d9.b.d;
            String path = aVar.a().getDatabasePath("user_vod.db").getPath();
            String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
            String path2 = aVar.a().getDatabasePath("user_vod.db-shm").getPath();
            String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
            String path3 = aVar.a().getDatabasePath("user_vod.db-wal").getPath();
            sVar.c.c(path, str);
            if (new File(path2).exists()) {
                sVar.c.c(path2, str2);
            }
            if (new File(path3).exists()) {
                sVar.c.c(path3, str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(s sVar) {
        kotlin.jvm.internal.k.f(sVar, "this$0");
        List<Album> listL = sVar.c.l(k9.d.a.y0());
        ArrayList arrayList = new ArrayList();
        if (listL != null) {
            for (Album album : listL) {
                if (album.getShelveType().equals("1")) {
                    arrayList.add(new j8.a(album, sVar.c.n(album.getContentId())));
                } else {
                    arrayList.add(new j8.a(album, null, 2, null));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // m8.m
    public void Y1() {
        Observable observableObserveOn = Observable.fromCallable(new Callable() { // from class: o8.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return s.j(this.a);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final a aVar = new a();
        observableObserveOn.subscribe(new Consumer() { // from class: o8.q
            public final void accept(Object obj) {
                s.l(aVar, obj);
            }
        });
    }

    @Override // m8.m
    public void b3(final Album album) {
        Observable.create(new ObservableOnSubscribe() { // from class: o8.r
            public final void subscribe(ObservableEmitter observableEmitter) {
                s.h(album, this, observableEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public final m8.n n() {
        return this.b;
    }

    public void q0() {
        Y1();
    }
}
