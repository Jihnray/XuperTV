package g7;

import android.text.TextUtils;
import com.live.db.ChannelList;
import com.module.event.PreAllLiveDataEvent;
import core.request.result.CdnListBeanResult;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import core.request.result.LiveAddress;
import core.request.result.UrlListBeanResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f {
    private static boolean A;
    private static Channel B;
    public static final f a;
    private static final String b;
    private static boolean c;
    private static boolean d;
    private static HashMap<Integer, List<Channel>> e;
    private static int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ArrayList<Channel> f125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static ChildColumn f126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ChildColumn f128j;
    private static int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static ChildColumn f129l;
    private static int m;
    private static int n;
    private static ArrayList<Channel> o;
    private static int p;
    private static int q;
    private static boolean r;
    private static int s;
    private static ArrayList<Channel> t;
    private static int u;
    private static int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f130w;
    private static boolean x;
    private static final Map<String, Integer> y;
    private static ArrayList<ChildColumn> z;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        public static final a e = new a();

        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return td.t.a;
        }

        public final void b(Integer num) {
            re.c.d().p(new PreAllLiveDataEvent(f.a.o()));
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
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

    private f() {
    }

    public final boolean l0(Channel channel) {
        String supportBusiness = channel != null ? channel.getSupportBusiness() : null;
        if (!(supportBusiness == null || supportBusiness.length() == 0)) {
            String supportBusiness2 = channel != null ? channel.getSupportBusiness() : null;
            kotlin.jvm.internal.k.c(supportBusiness2);
            if (me.l.t(supportBusiness2, "TVOD", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public final void z() {
    }

    static final class c extends kotlin.jvm.internal.l implements ee.p<Channel, Channel, Integer> {
        public static final c e = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke(Channel channel, Channel channel2) {
            return Integer.valueOf(me.l.e(channel.getName(), channel2.getName(), true));
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.p<Channel, Channel, Integer> {
        public static final d e = new d();

        d() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke(Channel channel, Channel channel2) {
            return Integer.valueOf(me.l.e(channel2.getName(), channel.getName(), true));
        }
    }

    static {
        f fVar = new f();
        a = fVar;
        b = fVar.getClass().getSimpleName();
        d = true;
        e = new HashMap<>();
        f = -1;
        f125g = new ArrayList<>();
        f127i = -1;
        k = -1;
        m = -1;
        n = -1;
        o = new ArrayList<>();
        p = -1;
        q = -1;
        t = new ArrayList<>();
        u = -1;
        v = -1;
        f130w = -1;
        y = new LinkedHashMap();
        z = new ArrayList<>();
    }

    public static /* synthetic */ boolean F(f fVar, String str, boolean z2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z2 = false;
        }
        return fVar.E(str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ObservableEmitter it) {
        kotlin.jvm.internal.k.f(it, "it");
        boolean z2 = true;
        c = true;
        int iIntValue = ((Number) l2.a.a.a(ua.c.b.a(), "all_Column_key", -1)).intValue();
        f130w = iIntValue;
        if (iIntValue != -1) {
            String strF = ca.k.a.f(String.valueOf(f130w));
            if (strF != null && strF.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                GetLiveDataResult getLiveDataResult = (GetLiveDataResult) v2.d.a().fromJson(strF, GetLiveDataResult.class);
                f fVar = a;
                int i8 = f130w;
                GetLiveDataResultData data = getLiveDataResult.getData();
                kotlin.jvm.internal.k.c(data);
                List<Channel> channelList = data.getChannelList();
                kotlin.jvm.internal.k.c(channelList);
                fVar.M(i8, channelList);
                it.onNext(0);
            }
        }
        it.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h0(ee.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i0(ee.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public final boolean A() {
        return !wa.b.e(e);
    }

    public final boolean B() {
        return !wa.b.d(t);
    }

    public final boolean C() {
        return d;
    }

    public final boolean G() {
        return c;
    }

    public final void H() {
        if (f130w == -1) {
            Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: g7.c
                public final void subscribe(ObservableEmitter observableEmitter) {
                    f.I(observableEmitter);
                }
            }).compose(v2.f.b());
            final a aVar = a.e;
            Consumer consumer = new Consumer() { // from class: g7.d
                public final void accept(Object obj) {
                    f.J(aVar, obj);
                }
            };
            final b bVar = b.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: g7.e
                public final void accept(Object obj) {
                    f.K(bVar, obj);
                }
            });
        }
    }

    public final void M(int i8, List<Channel> channelList) {
        kotlin.jvm.internal.k.f(channelList, "channelList");
        e.put(Integer.valueOf(i8), channelList);
    }

    public final void N(Channel channelList, ArrayList<String> definitions, List<CdnListBeanResult> cdnList, boolean z2) {
        List url_list;
        kotlin.jvm.internal.k.f(channelList, "channelList");
        kotlin.jvm.internal.k.f(definitions, "definitions");
        kotlin.jvm.internal.k.f(cdnList, "cdnList");
        definitions.clear();
        List<LiveAddress> liveAddressList = channelList.getLiveAddressList();
        if (liveAddressList == null || !(!liveAddressList.isEmpty())) {
            return;
        }
        boolean z3 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (LiveAddress liveAddress : liveAddressList) {
            if (!TextUtils.isEmpty(liveAddress.getCdnType())) {
                for (CdnListBeanResult cdnListBeanResult : cdnList) {
                    if (kotlin.jvm.internal.k.a(cdnListBeanResult.getCdn_type(), liveAddress.getCdnType()) && (url_list = cdnListBeanResult.getUrl_list()) != null) {
                        Iterator it = url_list.iterator();
                        while (it.hasNext()) {
                            if (kotlin.jvm.internal.k.a(((UrlListBeanResult) it.next()).getTag(), liveAddress.getTag())) {
                                if (!z3 && (liveAddress.getQuality() == null || me.l.i(liveAddress.getQuality(), "1", false, 2, null))) {
                                    definitions.add("HD");
                                    z3 = true;
                                } else if (!z5 && liveAddress.getQuality() != null && me.l.i(liveAddress.getQuality(), "2", false, 2, null)) {
                                    if (!(!definitions.isEmpty())) {
                                        definitions.add("HD+");
                                    } else if (kotlin.jvm.internal.k.a("UHD", definitions.get(0))) {
                                        definitions.add(1, "HD+");
                                    } else {
                                        definitions.add(0, "HD+");
                                    }
                                    z5 = true;
                                } else if (!z6 && liveAddress.getQuality() != null && me.l.i(liveAddress.getQuality(), "3", false, 2, null)) {
                                    definitions.add(0, "UHD");
                                    z6 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void O(ChildColumn childColumn) {
        f128j = childColumn;
    }

    public final void P(int i8) {
        k = i8;
    }

    public final void Q(int i8) {
        f130w = i8;
    }

    public final void R(ChildColumn childColumn) {
        f129l = childColumn;
    }

    public final void S(int i8) {
        m = i8;
    }

    public final void T(ChildColumn childColumn) {
        f126h = childColumn;
    }

    public final void U(int i8) {
        f = i8;
    }

    public final void V(int i8) {
        f127i = i8;
    }

    public final void W(boolean z2) {
        r = z2;
    }

    public final void X(int i8) {
        v = i8;
    }

    public final void Y(int i8) {
        u = i8;
    }

    public final void Z(boolean z2) {
        A = z2;
    }

    public final void a0(boolean z2) {
        d = z2;
    }

    public final void b0(Channel channel) {
        if (k9.a.a.b() && channel == null) {
            return;
        }
        B = channel;
    }

    public final void c0(int i8) {
        s = i8;
    }

    public final void d0(List<Channel> channels) {
        kotlin.jvm.internal.k.f(channels, "channels");
        t.clear();
        t.addAll(channels);
        z();
    }

    public final void e0(boolean z2) {
        c = z2;
    }

    public final boolean f() {
        if (n == -1) {
            return false;
        }
        r = false;
        int iW = w();
        ArrayList arrayList = new ArrayList(x());
        int i8 = u;
        int i9 = v;
        c0(n);
        d0(o);
        u = p;
        v = q;
        n = iW;
        o.clear();
        o.addAll(arrayList);
        p = i8;
        q = i9;
        return true;
    }

    public final boolean f0(int i8, String lastPlayChannelCode, List<Channel> oldChannels, ee.a<? extends List<Channel>> getOriginPlayList, ee.l<? super Integer, td.t> updateIndex) {
        Channel channelV;
        kotlin.jvm.internal.k.f(lastPlayChannelCode, "lastPlayChannelCode");
        kotlin.jvm.internal.k.f(oldChannels, "oldChannels");
        kotlin.jvm.internal.k.f(getOriginPlayList, "getOriginPlayList");
        kotlin.jvm.internal.k.f(updateIndex, "updateIndex");
        int i9 = 0;
        if (!(lastPlayChannelCode.length() > 0) && ((channelV = v()) == null || (lastPlayChannelCode = channelV.getChannelCode()) == null)) {
            lastPlayChannelCode = "";
        }
        g0(i8, oldChannels, getOriginPlayList);
        int size = oldChannels.size();
        while (i9 < size) {
            if (kotlin.jvm.internal.k.a(oldChannels.get(i9).getChannelCode(), lastPlayChannelCode)) {
                updateIndex.invoke(Integer.valueOf(i9));
                return true;
            }
            i9++;
        }
        i9 = -1;
        updateIndex.invoke(Integer.valueOf(i9));
        return true;
    }

    public final boolean g0(int i8, List<Channel> oldChannels, ee.a<? extends List<Channel>> getOriginPlayList) {
        kotlin.jvm.internal.k.f(oldChannels, "oldChannels");
        kotlin.jvm.internal.k.f(getOriginPlayList, "getOriginPlayList");
        if (i8 == 0) {
            List<Channel> list = (List) getOriginPlayList.invoke();
            if (wa.b.d(list)) {
                return false;
            }
            if (list != oldChannels) {
                ArrayList arrayList = (ArrayList) oldChannels;
                arrayList.clear();
                kotlin.jvm.internal.k.c(list);
                arrayList.addAll(list);
            }
        } else if (i8 != 1) {
            final d dVar = d.e;
            Collections.sort(oldChannels, new Comparator() { // from class: g7.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f.i0(dVar, obj, obj2);
                }
            });
        } else {
            final c cVar = c.e;
            Collections.sort(oldChannels, new Comparator() { // from class: g7.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f.h0(cVar, obj, obj2);
                }
            });
        }
        return true;
    }

    public final Integer h(int i8) {
        return !x ? Integer.valueOf(i8 - 1) : y.get(String.valueOf(i8));
    }

    public final ArrayList<Channel> i() {
        if (wa.b.e(e) || e.get(Integer.valueOf(f130w)) == null) {
            return new ArrayList<>();
        }
        List<Channel> list = e.get(Integer.valueOf(f130w));
        kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.Channel>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.Channel> }");
        return (ArrayList) list;
    }

    public final List<Channel> j(int i8) {
        return e.get(Integer.valueOf(i8));
    }

    public final void j0(ArrayList<ChildColumn> categories) {
        kotlin.jvm.internal.k.f(categories, "categories");
        z.clear();
        z.addAll(categories);
    }

    public final void k(ArrayList<Channel> freeColumnList) {
        List channelList;
        kotlin.jvm.internal.k.f(freeColumnList, "freeColumnList");
        if (!eb.e0.a.K() || f == -1) {
            return;
        }
        if (!wa.b.d(f125g)) {
            freeColumnList.clear();
            freeColumnList.addAll(f125g);
            return;
        }
        String strF = ca.k.a.f(String.valueOf(f));
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        GetLiveDataResult getLiveDataResult = (GetLiveDataResult) v2.d.a().fromJson(strF, GetLiveDataResult.class);
        GetLiveDataResultData data = getLiveDataResult.getData();
        if ((data != null ? data.getChannelList() : null) != null) {
            GetLiveDataResultData data2 = getLiveDataResult.getData();
            if (((data2 == null || (channelList = data2.getChannelList()) == null) ? 0 : channelList.size()) > 0) {
                f125g.clear();
                ArrayList<Channel> arrayList = f125g;
                GetLiveDataResultData data3 = getLiveDataResult.getData();
                List channelList2 = data3 != null ? data3.getChannelList() : null;
                kotlin.jvm.internal.k.c(channelList2);
                arrayList.addAll(channelList2);
                freeColumnList.clear();
                freeColumnList.addAll(f125g);
            }
        }
    }

    public final String l() {
        String alias;
        ArrayList<ChildColumn> arrayList = z;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ChildColumn) next).getId() == v) {
                arrayList2.add(next);
            }
        }
        return (wa.b.d(arrayList2) || (alias = ((ChildColumn) arrayList2.get(0)).getAlias()) == null) ? "" : alias;
    }

    public final ChildColumn m() {
        return f128j;
    }

    public final int n() {
        return k;
    }

    public final int o() {
        return f130w;
    }

    public final ChildColumn p() {
        return f129l;
    }

    public final int q() {
        return f;
    }

    public final boolean r() {
        return r;
    }

    public final int s() {
        return v;
    }

    public final int t() {
        return u;
    }

    public final boolean u() {
        return A;
    }

    public final Channel v() {
        int i8;
        Channel channel = B;
        if (channel != null) {
            return channel;
        }
        if (wa.b.d(t) || (i8 = s) < 0 || i8 >= t.size()) {
            return null;
        }
        return t.get(s);
    }

    public final int w() {
        return s;
    }

    public final ArrayList<Channel> x() {
        return t;
    }

    public final Channel y() {
        ArrayList<Channel> arrayList = o;
        if (arrayList != null) {
            return (Channel) ud.j.C(arrayList, n);
        }
        return null;
    }

    public final boolean D() {
        List mosaicChannes;
        Channel channelV = v();
        if (channelV != null) {
            mosaicChannes = channelV.getMosaicChannes();
        } else {
            mosaicChannes = null;
        }
        if (mosaicChannes == null || mosaicChannes.size() != 4) {
            return false;
        }
        return true;
    }

    public final boolean E(String str, boolean z2) {
        Channel channelV;
        if (wa.b.c(str)) {
            return false;
        }
        if (z2) {
            channelV = v.a.P();
        } else {
            channelV = v();
        }
        if (channelV == null || !kotlin.jvm.internal.k.a(str, channelV.getChannelCode())) {
            return false;
        }
        return true;
    }

    public final void L() {
        String restricted;
        Channel channelV = v();
        if (channelV != null) {
            restricted = channelV.getRestricted();
        } else {
            restricted = null;
        }
        if (kotlin.jvm.internal.k.a(restricted, "1")) {
            return;
        }
        r = false;
        n = w();
        o.clear();
        o.addAll(t);
        p = u;
        q = v;
    }

    public final List<Channel> g(int i8) {
        List<Channel> listJ = j(i8);
        ArrayList arrayList = new ArrayList();
        if (!wa.b.d(listJ)) {
            kotlin.jvm.internal.k.c(listJ);
            arrayList.addAll(listJ);
        }
        return arrayList;
    }

    public final void k0(List<Channel> list) {
        if (wa.b.d(list)) {
            return;
        }
        ArrayList<ChannelList> arrayListM = j.a.m();
        if (list != null) {
            for (Channel channel : list) {
                Iterator<T> it = arrayListM.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.k.a(channel.getChannelCode(), ((ChannelList) it.next()).getChannelCode())) {
                        channel.setLock(true);
                    }
                }
            }
        }
    }
}
