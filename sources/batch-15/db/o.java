package db;

import android.content.Context;
import com.request.bean.SubtitleDownloadFinishEvent;
import core.request.bean.SubTitleFileList;
import core.request.bean.SubTitleItemData;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import td.q;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o {
    public static final a b = new a(null);
    private final String a = o.class.getSimpleName();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a(Context context, String str, String str2, String str3, String str4, td.l<Boolean, String> lVar) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(str, "contentId");
            kotlin.jvm.internal.k.f(lVar, "download2Usb");
            if (((Boolean) lVar.c()).booleanValue()) {
                if (((CharSequence) lVar.d()).length() > 0) {
                    return ((String) lVar.d()) + "/subtitles/" + str + '_' + str4 + '_' + str2 + '.' + str3;
                }
            }
            StringBuilder sb = new StringBuilder();
            File externalCacheDir = ua.c.b.a().getExternalCacheDir();
            sb.append(externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
            sb.append("/sub/");
            sb.append(str);
            sb.append('/');
            sb.append(str4);
            sb.append('/');
            sb.append(str2);
            sb.append('.');
            sb.append(str3);
            return sb.toString();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<SubTitleItemData, HashMap<String, SubTitleFileList>> {
        final /* synthetic */ Context f;
        final /* synthetic */ String g;
        final /* synthetic */ td.l<Boolean, String> h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str, td.l<Boolean, String> lVar) {
            super(1);
            this.f = context;
            this.g = str;
            this.h = lVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final HashMap<String, SubTitleFileList> invoke(SubTitleItemData subTitleItemData) {
            kotlin.jvm.internal.k.f(subTitleItemData, "it");
            return o.this.s(this.f, this.g, subTitleItemData, this.h);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<HashMap<String, SubTitleFileList>, Boolean> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(HashMap<String, SubTitleFileList> map) {
            kotlin.jvm.internal.k.f(map, "it");
            return Boolean.valueOf(map.size() > 0);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<HashMap<String, SubTitleFileList>, ObservableSource<? extends Map.Entry<String, SubTitleFileList>>> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends Map.Entry<String, SubTitleFileList>> invoke(HashMap<String, SubTitleFileList> map) {
            kotlin.jvm.internal.k.f(map, "it");
            return Observable.fromIterable(map.entrySet());
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Map.Entry<String, SubTitleFileList>, Boolean> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Map.Entry<String, SubTitleFileList> entry) {
            kotlin.jvm.internal.k.f(entry, "it");
            entry.getValue().setDownloadFinished(false);
            entry.getValue().setDownloadError(false);
            String key = entry.getKey();
            kotlin.jvm.internal.k.e(key, "it.key");
            String str = key;
            if (kotlin.jvm.internal.k.a("srt", entry.getValue().getFileType())) {
                File file = new File(str);
                if (!file.exists()) {
                    return Boolean.TRUE;
                }
                if (file.length() == 0) {
                    boolean zDelete = file.delete();
                    if (!zDelete) {
                        entry.getValue().setDownloadFinished(true);
                        entry.getValue().setDownloadError(true);
                    }
                    return Boolean.valueOf(zDelete);
                }
                String strC = m2.j.c(file);
                if ((strC == null || strC.length() == 0) || !strC.equals(entry.getValue().getMd5())) {
                    boolean zDelete2 = file.delete();
                    if (!zDelete2) {
                        entry.getValue().setDownloadFinished(true);
                        entry.getValue().setDownloadError(true);
                    }
                    return Boolean.valueOf(zDelete2);
                }
            }
            entry.getValue().setDownloadFinished(true);
            entry.getValue().setDownloadError(false);
            return Boolean.FALSE;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Map.Entry<String, SubTitleFileList>, ObservableSource<? extends Boolean>> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends Boolean> invoke(Map.Entry<String, SubTitleFileList> entry) {
            kotlin.jvm.internal.k.f(entry, "it");
            db.e eVarA = db.e.e.a();
            String str = this.e;
            SubTitleFileList value = entry.getValue();
            kotlin.jvm.internal.k.e(value, "it.value");
            String key = entry.getKey();
            kotlin.jvm.internal.k.e(key, "it.key");
            return eVarA.j(str, value, key, 2);
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Boolean, t> {
        g() {
            super(1);
        }

        public final void b(Boolean bool) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        final /* synthetic */ td.l<Boolean, String> f;
        final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(td.l<Boolean, String> lVar, String str) {
            super(1);
            this.f = lVar;
            this.g = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            if (((Boolean) this.f.c()).booleanValue()) {
                return;
            }
            re.c.d().m(new SubtitleDownloadFinishEvent(this.g, true));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(o oVar, Context context, String str, List list, td.l lVar, int i, Object obj) {
        if ((i & 8) != 0) {
            lVar = q.a(Boolean.FALSE, "");
        }
        oVar.i(context, str, list, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap k(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (HashMap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource m(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource o(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(o oVar, td.l lVar, String str) {
        kotlin.jvm.internal.k.f(oVar, "this$0");
        kotlin.jvm.internal.k.f(lVar, "$download2Usb");
        kotlin.jvm.internal.k.f(str, "$contentId");
        if (((Boolean) lVar.c()).booleanValue()) {
            return;
        }
        re.c.d().m(new SubtitleDownloadFinishEvent(str, false, 2, null));
    }

    public final void i(Context context, final String str, List<SubTitleItemData> list, final td.l<Boolean, String> lVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(list, "subTitleList");
        kotlin.jvm.internal.k.f(lVar, "download2Usb");
        Observable observableFromIterable = Observable.fromIterable(list);
        final b bVar = new b(context, str, lVar);
        Observable map = observableFromIterable.map(new Function() { // from class: db.g
            public final Object apply(Object obj) {
                return o.k(bVar, obj);
            }
        });
        final c cVar = c.e;
        Observable observableFilter = map.filter(new Predicate() { // from class: db.h
            public final boolean test(Object obj) {
                return o.l(cVar, obj);
            }
        });
        final d dVar = d.e;
        Observable observableFlatMap = observableFilter.flatMap(new Function() { // from class: db.i
            public final Object apply(Object obj) {
                return o.m(dVar, obj);
            }
        });
        final e eVar = e.e;
        Observable observableSubscribeOn = observableFlatMap.filter(new Predicate() { // from class: db.j
            public final boolean test(Object obj) {
                return o.n(eVar, obj);
            }
        }).subscribeOn(Schedulers.io());
        final f fVar = new f(str);
        Observable observableFlatMap2 = observableSubscribeOn.flatMap(new Function() { // from class: db.k
            public final Object apply(Object obj) {
                return o.o(fVar, obj);
            }
        });
        final g gVar = new g();
        Consumer consumer = new Consumer() { // from class: db.l
            public final void accept(Object obj) {
                o.p(gVar, obj);
            }
        };
        final h hVar = new h(lVar, str);
        observableFlatMap2.subscribe(consumer, new Consumer() { // from class: db.m
            public final void accept(Object obj) {
                o.q(hVar, obj);
            }
        }, new Action() { // from class: db.n
            public final void run() {
                o.r(this.a, lVar, str);
            }
        });
    }

    public final HashMap<String, SubTitleFileList> s(Context context, String str, SubTitleItemData subTitleItemData, td.l<Boolean, String> lVar) {
        String strSubstring;
        String strE0;
        String strSubstring2;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(subTitleItemData, "subTitleItemData");
        kotlin.jvm.internal.k.f(lVar, "download2Usb");
        HashMap<String, SubTitleFileList> map = new HashMap<>();
        String language = subTitleItemData.getLanguage();
        List<SubTitleFileList> file = subTitleItemData.getFile();
        if (file != null) {
            for (SubTitleFileList subTitleFileList : file) {
                String fileType = subTitleFileList.getFileType();
                String url = subTitleFileList.getUrl();
                String str2 = null;
                if (url != null && me.l.t(url, "srt", false, 2, null)) {
                    if (url != null) {
                        strSubstring2 = url.substring(me.l.H(url, "/", 0, false, 6, null) + 1);
                        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    } else {
                        strSubstring2 = null;
                    }
                    if (strSubstring2 != null && strSubstring2.length() >= 4) {
                        strE0 = strSubstring2.substring(0, strSubstring2.length() - 4);
                        kotlin.jvm.internal.k.e(strE0, "this as java.lang.String…ing(startIndex, endIndex)");
                        str2 = strE0;
                    }
                } else {
                    if (url != null) {
                        strSubstring = url.substring(me.l.H(url, "preview/", 0, false, 6, null) + 8);
                        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    } else {
                        strSubstring = null;
                    }
                    if (strSubstring != null && me.l.t(strSubstring, "?", false, 2, null)) {
                        strE0 = me.l.e0(strSubstring, "?", null, 2, null);
                        str2 = strE0;
                    }
                }
                map.put(b.a(context, str, language, fileType, str2, lVar), subTitleFileList);
            }
        }
        return map;
    }
}
