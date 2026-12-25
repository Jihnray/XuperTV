package g7;

import android.content.Context;
import android.text.TextUtils;
import ca.q0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.live.bean.EpgDate;
import com.live.bean.ReserveDate;
import com.live.db.LiveEpgDao;
import com.live.db.LiveReserveDao;
import com.live.db.ReservationList;
import com.module.event.ToStartPlayBackEvent;
import com.request.bean.ChannelEpg;
import core.request.bean.BackProgram;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v implements bb.a {
    public static final v a;
    private static final String b;
    private static String c;
    private static HashMap<String, ChannelEpg> d;
    private static final ArrayList<EpgProgram> e;
    private static final ArrayList<k<HashMap<String, ChannelEpg>>> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Channel f133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Channel f134j;
    private static int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f135l;
    private static HashMap<String, BackProgram> m;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<EpgProgram>, td.t> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.e = str;
        }

        public final void b(ArrayList<EpgProgram> it) {
            v vVar = v.a;
            kotlin.jvm.internal.k.e(it, "it");
            vVar.r0(it);
            re.c.d().m(new ToStartPlayBackEvent(this.e));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<String, ArrayList<ChannelEpg>> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<ChannelEpg> invoke(String it) {
            kotlin.jvm.internal.k.f(it, "it");
            StringBuilder sb = new StringBuilder();
            String strSubstring = it.substring(0, 4);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append('-');
            String strSubstring2 = it.substring(4, 6);
            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            sb.append('-');
            String strSubstring3 = it.substring(6, 8);
            kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring3);
            return v.a.F(sb.toString(), it);
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<ArrayList<ChannelEpg>, HashMap<String, ChannelEpg>> {
        public static final g e = new g();

        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final HashMap<String, ChannelEpg> invoke(ArrayList<ChannelEpg> epgList) {
            kotlin.jvm.internal.k.f(epgList, "epgList");
            HashMap<String, ChannelEpg> map = new HashMap<>(epgList.size());
            for (ChannelEpg downloadEpg : epgList) {
                downloadEpg.setEpgJson(null);
                if (!wa.b.c(downloadEpg.getChannelCode()) && !wa.b.d(downloadEpg.getProgramList())) {
                    String channelCode = downloadEpg.getChannelCode();
                    kotlin.jvm.internal.k.c(channelCode);
                    kotlin.jvm.internal.k.e(downloadEpg, "downloadEpg");
                    map.put(channelCode, downloadEpg);
                }
            }
            return map;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<HashMap<String, ChannelEpg>, td.t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((HashMap) obj);
            return td.t.a;
        }

        public final void b(HashMap<String, ChannelEpg> it) {
            synchronized (v.c) {
                kotlin.jvm.internal.k.e(it, "it");
                v.d = it;
                td.t tVar = td.t.a;
            }
            if (wa.b.d(v.f)) {
                return;
            }
            Iterator it2 = v.f.iterator();
            while (it2.hasNext()) {
                ((k) it2.next()).I0(v.d);
            }
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final i e = new i();

        i() {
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

    private v() {
    }

    public final ArrayList<ReservationList> c0() {
        y(false);
        String date = m2.d.f("yyyy-MM-dd HH:mm");
        kotlin.jvm.internal.k.e(date, "date");
        String strSubstring = date.substring(0, 10);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring2 = date.substring(11);
        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        ArrayList<ReservationList> arrayListQueryReserveNotifyList = LiveReserveDao.INSTANCE.queryReserveNotifyList(strSubstring, strSubstring2);
        kotlin.jvm.internal.k.e(arrayListQueryReserveNotifyList, "INSTANCE.queryReserveNotifyList(curDate, curTime)");
        return arrayListQueryReserveNotifyList;
    }

    public static final class c extends TypeToken<List<? extends EpgProgram>> {
        c() {
        }
    }

    public static final class d extends TypeToken<ArrayList<EpgProgram>> {
        d() {
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.p<EpgProgram, EpgProgram, Integer> {
        public static final e e = new e();

        e() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke(EpgProgram epgProgram, EpgProgram epgProgram2) {
            int iCompareTo;
            String startTime = epgProgram.getStartTime();
            if (startTime != null) {
                String startTime2 = epgProgram2.getStartTime();
                if (startTime2 == null) {
                    startTime2 = "";
                }
                iCompareTo = startTime.compareTo(startTime2);
            } else {
                iCompareTo = 0;
            }
            return Integer.valueOf(iCompareTo);
        }
    }

    static {
        v vVar = new v();
        a = vVar;
        b = vVar.getClass().getSimpleName();
        c = "";
        d = new HashMap<>();
        e = new ArrayList<>();
        f = new ArrayList<>();
        f131g = -1;
        k = -1;
        m = new HashMap<>();
    }

    private final void A0() {
        i0.a.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<ChannelEpg> F(String str, String str2) {
        ArrayList<ChannelEpg> queryChannelEpgs = new LiveEpgDao().queryByDate(str);
        if (wa.b.d(queryChannelEpgs)) {
            return new ArrayList<>();
        }
        Gson gsonA = v2.d.a();
        kotlin.jvm.internal.k.e(queryChannelEpgs, "queryChannelEpgs");
        for (ChannelEpg channelEpg : queryChannelEpgs) {
            if (!wa.b.c(channelEpg.getEpgJson())) {
                Object objFromJson = gsonA.fromJson(channelEpg.getEpgJson(), new d().getType());
                if (wa.b.g((List) objFromJson)) {
                    kotlin.jvm.internal.k.c(objFromJson);
                    ArrayList arrayList = (ArrayList) objFromJson;
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (-1 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(size);
                        kotlin.jvm.internal.k.e(obj, "epgPrograms!![index]");
                        EpgProgram epgProgram = (EpgProgram) obj;
                        String endTime = epgProgram.getEndTime();
                        if (endTime == null) {
                            endTime = "";
                        }
                        if (str2.compareTo(endTime) > 0) {
                            arrayList.remove(epgProgram);
                        } else {
                            epgProgram.setType("1");
                        }
                    }
                    channelEpg.setProgramList(arrayList);
                }
            }
        }
        return queryChannelEpgs;
    }

    private final void g0(Gson gson, LiveEpgDao liveEpgDao, ArrayList<ChannelEpg> arrayList, HashMap<String, ArrayList<EpgProgram>> map, ChannelEpg channelEpg, String str) {
        if (channelEpg == null) {
            return;
        }
        ArrayList programList = channelEpg.getProgramList();
        if (programList != null) {
            ud.j.n(programList, new Comparator() { // from class: g7.u
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return v.h0((EpgProgram) obj, (EpgProgram) obj2);
                }
            });
        }
        ArrayList<EpgProgram> programList2 = channelEpg.getProgramList();
        if (programList2 != null) {
            for (EpgProgram epgProgram : programList2) {
                if (epgProgram.getYearAndDate().compareTo(str) >= 0) {
                    ArrayList<EpgProgram> arrayList2 = map.get(epgProgram.getDate());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(56);
                        map.put(epgProgram.getDate(), arrayList2);
                    }
                    arrayList2.add(epgProgram);
                }
            }
        }
        for (Map.Entry<String, ArrayList<EpgProgram>> entry : map.entrySet()) {
            ArrayList<EpgProgram> value = entry.getValue();
            kotlin.jvm.internal.k.e(value, "entry.value");
            ArrayList<EpgProgram> arrayList3 = value;
            if (wa.b.g(arrayList3)) {
                ChannelEpg channelEpgE = h7.a.e();
                channelEpgE.setChannelCode(channelEpg.getChannelCode());
                channelEpgE.setEpgDate(entry.getKey());
                channelEpgE.setEpgJson(gson.toJson(arrayList3));
                arrayList.add(channelEpgE);
            }
        }
        liveEpgDao.insertChannelEpg(arrayList);
    }

    private final void i0(File file) throws Throwable {
        final LiveEpgDao liveEpgDao = new LiveEpgDao();
        liveEpgDao.deleteTable();
        final Gson gsonA = v2.d.a();
        final String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        final ArrayList arrayList = new ArrayList(8);
        final HashMap map = new HashMap(16);
        try {
            new h7.b().c(file, new h7.d() { // from class: g7.p
                @Override // h7.d
                public final void a(ChannelEpg channelEpg) {
                    v.j0(gsonA, liveEpgDao, arrayList, map, str, channelEpg);
                }
            });
            h7.c.h();
            h7.a.h();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(Gson gson, LiveEpgDao liveEpgDao, ArrayList saveEpgList, HashMap everyDayEpg, String today, ChannelEpg channelEpg) {
        kotlin.jvm.internal.k.f(liveEpgDao, "$liveEpgDao");
        kotlin.jvm.internal.k.f(saveEpgList, "$saveEpgList");
        kotlin.jvm.internal.k.f(everyDayEpg, "$everyDayEpg");
        v vVar = a;
        kotlin.jvm.internal.k.e(gson, "gson");
        kotlin.jvm.internal.k.e(today, "today");
        vVar.g0(gson, liveEpgDao, saveEpgList, everyDayEpg, channelEpg, today);
        h7.c.j(channelEpg.getProgramList());
        h7.a.i(channelEpg);
        Iterator it = saveEpgList.iterator();
        while (it.hasNext()) {
            h7.a.i((ChannelEpg) it.next());
        }
        saveEpgList.clear();
        a.x(everyDayEpg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ArrayList arrayList, int i8, ObservableEmitter it) {
        kotlin.jvm.internal.k.f(it, "it");
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int i9 = 0;
            for (Object obj : arrayList) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    ud.j.l();
                }
                EpgProgram epgProgram = (EpgProgram) obj;
                if (i9 >= i8 && a.V(epgProgram) == 0) {
                    arrayList2.add(epgProgram);
                }
                i9 = i10;
            }
        }
        it.onNext(arrayList2);
        it.onComplete();
    }

    private final void s0(ArrayList<ReservationList> arrayList) {
        int iG = m2.d.g();
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ReservationList reservationList = arrayList.get(i8);
            kotlin.jvm.internal.k.e(reservationList, "reservationLists[i]");
            ReservationList reservationList2 = reservationList;
            String time = reservationList2.getTime();
            if (time != null && time.length() == 11) {
                String strSubstring = time.substring(0, 5);
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                Integer numValueOf = Integer.valueOf(me.l.m(strSubstring, ":", "", false, 4, null));
                String strSubstring2 = time.substring(6, time.length());
                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Integer numValueOf2 = Integer.valueOf(me.l.m(strSubstring2, ":", "", false, 4, null));
                if (numValueOf.intValue() > numValueOf2.intValue()) {
                    if (iG >= numValueOf.intValue() || iG < numValueOf2.intValue()) {
                        reservationList2.setPlaying(true);
                    }
                } else if (iG >= numValueOf.intValue() && iG < numValueOf2.intValue()) {
                    reservationList2.setPlaying(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u0(ee.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    private final void v0() {
        if (!bb.d.a.k()) {
            D();
            return;
        }
        String curTime = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
        synchronized (c) {
            kotlin.jvm.internal.k.e(curTime, "curTime");
            String strSubstring = curTime.substring(0, 8);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (kotlin.jvm.internal.k.a(c, strSubstring)) {
                ArrayList<k<HashMap<String, ChannelEpg>>> arrayList = f;
                if (wa.b.d(arrayList)) {
                    return;
                }
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).I0(d);
                }
                return;
            }
            c = strSubstring;
            td.t tVar = td.t.a;
            Observable observableJust = Observable.just(curTime);
            final f fVar = f.e;
            Observable map = observableJust.map(new Function() { // from class: g7.l
                public final Object apply(Object obj) {
                    return v.w0(fVar, obj);
                }
            });
            final g gVar = g.e;
            Observable observableCompose = map.map(new Function() { // from class: g7.m
                public final Object apply(Object obj) {
                    return v.x0(gVar, obj);
                }
            }).compose(v2.f.b());
            final h hVar = h.e;
            Consumer consumer = new Consumer() { // from class: g7.n
                public final void accept(Object obj) {
                    v.y0(hVar, obj);
                }
            };
            final i iVar = i.e;
            observableCompose.subscribe(consumer, new Consumer() { // from class: g7.o
                public final void accept(Object obj) {
                    v.z0(iVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList w0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap x0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (HashMap) tmp0.invoke(obj);
    }

    private final boolean y(boolean z) {
        String curDate = m2.d.f("yyyyMMddHHmm");
        LiveReserveDao liveReserveDao = LiveReserveDao.INSTANCE;
        kotlin.jvm.internal.k.e(curDate, "curDate");
        boolean zDeleteExpireData = liveReserveDao.deleteExpireData(Long.parseLong(curDate));
        if (z) {
            A0();
        }
        return zDeleteExpireData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final boolean A(String date) {
        kotlin.jvm.internal.k.f(date, "date");
        boolean zDeleteByDate = LiveReserveDao.INSTANCE.deleteByDate(date);
        A0();
        return zDeleteByDate;
    }

    public final void B(ReservationList reservationList) {
        if (reservationList == null) {
            return;
        }
        LiveReserveDao.INSTANCE.deleteItemById(reservationList.getChannelCode(), reservationList.getContent(), reservationList.getTime());
        A0();
    }

    public final void B0(k<HashMap<String, ChannelEpg>> callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        ArrayList<k<HashMap<String, ChannelEpg>>> arrayList = f;
        if (arrayList.contains(callback)) {
            arrayList.remove(callback);
        }
    }

    public final void C(Channel channel, EpgProgram epgProgram) {
        LiveReserveDao liveReserveDao = LiveReserveDao.INSTANCE;
        String channelCode = channel != null ? channel.getChannelCode() : null;
        String programName = epgProgram != null ? epgProgram.getProgramName() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(epgProgram != null ? epgProgram.getStart() : null);
        sb.append('-');
        sb.append(epgProgram != null ? epgProgram.getStop() : null);
        liveReserveDao.deleteItemById(channelCode, programName, sb.toString());
    }

    public final void C0(ReservationList reserve) {
        kotlin.jvm.internal.k.f(reserve, "reserve");
        LiveReserveDao.INSTANCE.updateItemByDCT(reserve.getChannelCode(), reserve.getDate(), reserve.getContent(), reserve.getTime(), reserve.isRestore());
        A0();
    }

    public final void D() {
        bb.d.a.s();
    }

    public final void D0(ReservationList reserve) {
        kotlin.jvm.internal.k.f(reserve, "reserve");
        LiveReserveDao.INSTANCE.updateNotifyByDCT(reserve.getChannelCode(), reserve.getDate(), reserve.getContent(), reserve.getTime(), reserve.isNotified());
    }

    public final boolean G() {
        return f135l;
    }

    public final Channel H() {
        return f133i;
    }

    public final String I() {
        String str = f132h;
        return str == null ? "" : str;
    }

    public final int J() {
        return f131g;
    }

    public final int K() {
        return k;
    }

    public final ArrayList<EpgProgram> L(String str) {
        ArrayList<EpgProgram> backProgramList;
        if (str == null) {
            return new ArrayList<>();
        }
        BackProgram backProgram = m.get(str);
        return (backProgram == null || (backProgramList = backProgram.getBackProgramList()) == null) ? new ArrayList<>() : backProgramList;
    }

    public final long M(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        BackProgram backProgram = m.get(channelCode);
        if (backProgram != null) {
            return backProgram.getRequestTime();
        }
        return 0L;
    }

    public final ArrayList<EpgProgram> N(String str, EpgDate epgDate) {
        ArrayList<EpgProgram> arrayList = new ArrayList<>();
        if (!bb.d.a.k()) {
            D();
            return arrayList;
        }
        if (!wa.b.c(str) && epgDate != null) {
            List<EpgProgram> listE = E(str, epgDate.getYearInfo());
            String str2 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
            if (wa.b.g(listE) && listE != null) {
                for (EpgProgram epgProgram : listE) {
                    String endTime = epgProgram.getEndTime();
                    if (endTime == null) {
                        endTime = "";
                    }
                    if (str2.compareTo(endTime) < 0) {
                        arrayList.add(epgProgram);
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList<EpgProgram> O(EpgDate epgDate, List<EpgProgram> epgPrograms) {
        kotlin.jvm.internal.k.f(epgPrograms, "epgPrograms");
        ArrayList<EpgProgram> arrayList = new ArrayList<>();
        String strF = m2.d.f("yyyy-MM-dd");
        if (epgDate != null && !wa.b.d(epgPrograms) && strF.compareTo(epgDate.getYearInfo()) >= 0) {
            String str = strF + new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            for (EpgProgram epgProgram : epgPrograms) {
                if (kotlin.jvm.internal.k.a(epgProgram.getDate(), epgDate.getYearInfo())) {
                    if (str.compareTo(epgProgram.getDate() + epgProgram.getStart()) > 0) {
                        if (str.compareTo(epgProgram.getDate() + epgProgram.getStop()) > 0) {
                            arrayList.add(epgProgram);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final Channel P() {
        return f134j;
    }

    public final ArrayList<EpgProgram> Q() {
        return e;
    }

    public final void R(Context context, int i8) {
        kotlin.jvm.internal.k.f(context, "context");
        bb.d dVar = bb.d.a;
        dVar.i(context, i8);
        dVar.v(this);
    }

    public final void S(Channel channel, EpgDate epgDate, EpgProgram epg) {
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epg, "epg");
        if (channel == null) {
            return;
        }
        LiveReserveDao liveReserveDao = LiveReserveDao.INSTANCE;
        String channelCode = channel.getChannelCode();
        String name = channel.getName();
        String yearInfo = epgDate.getYearInfo();
        String str = epg.getStart() + '-' + epg.getStop();
        String programName = epg.getProgramName();
        if (programName == null) {
            programName = "";
        }
        liveReserveDao.insert(new ReservationList(channelCode, name, yearInfo, str, programName, q0.a.i(channel.getPosterList(), q0.a.d), 1));
        A0();
    }

    public final boolean U() {
        return bb.d.a.j();
    }

    public final int V(EpgProgram epgResultData) {
        kotlin.jvm.internal.k.f(epgResultData, "epgResultData");
        long time = new Date().getTime();
        String date = epgResultData.getDate();
        String start = epgResultData.getStart();
        String str = date + ' ' + start;
        String str2 = date + ' ' + epgResultData.getStop();
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
            long time2 = simpleDateFormat.parse(str).getTime();
            long time3 = simpleDateFormat.parse(str2).getTime();
            if (time2 > time3) {
                time3 += 86400000;
            }
            if (time3 < time) {
                return 0;
            }
            if (time < time2 || time > time3) {
                return time < time2 ? 2 : 0;
            }
            return 1;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final void X(d0 callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        i0.a.h(callback);
    }

    public final ArrayList<EpgProgram> Y(String str) {
        ArrayList<EpgProgram> arrayList = new ArrayList<>();
        if (!bb.d.a.k()) {
            return arrayList;
        }
        String curTime = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
        StringBuilder sb = new StringBuilder();
        kotlin.jvm.internal.k.e(curTime, "curTime");
        String strSubstring = curTime.substring(0, 4);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append('-');
        String strSubstring2 = curTime.substring(4, 6);
        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        sb.append('-');
        String strSubstring3 = curTime.substring(6, 8);
        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring3);
        List<EpgProgram> listE = E(str, sb.toString());
        if (wa.b.g(listE)) {
            kotlin.jvm.internal.k.c(listE);
            for (EpgProgram epgProgram : listE) {
                if (!wa.b.c(epgProgram.getProgramName())) {
                    String startTime = epgProgram.getStartTime();
                    if (startTime == null) {
                        startTime = "";
                    }
                    if (curTime.compareTo(startTime) >= 0) {
                        String endTime = epgProgram.getEndTime();
                        if (endTime == null) {
                            endTime = "";
                        }
                        if (curTime.compareTo(endTime) <= 0) {
                            arrayList.add(epgProgram);
                        }
                    }
                    String startTime2 = epgProgram.getStartTime();
                    if (curTime.compareTo(startTime2 != null ? startTime2 : "") < 0) {
                        arrayList.add(epgProgram);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList<EpgDate> Z(long j2, boolean z) {
        ArrayList<EpgDate> arrayList = new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        for (int i8 = z ? -6 : 0; i8 < 7; i8++) {
            String yearInfo = simpleDateFormat.format(new Date(((long) (i8 * 24 * 3600000)) + j2));
            kotlin.jvm.internal.k.e(yearInfo, "yearInfo");
            String strSubstring = yearInfo.substring(5);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            arrayList.add(new EpgDate(strSubstring, yearInfo));
        }
        return arrayList;
    }

    public void a(File epgFile) throws Throwable {
        kotlin.jvm.internal.k.f(epgFile, "epgFile");
        if (epgFile.exists()) {
            try {
                i0(epgFile);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a0(List<EpgProgram> epgPrograms, String str) {
        kotlin.jvm.internal.k.f(epgPrograms, "epgPrograms");
        if (wa.b.d(epgPrograms) || wa.b.c(str)) {
            return;
        }
        for (EpgProgram epgProgram : epgPrograms) {
            if (LiveReserveDao.INSTANCE.queryById(str, epgProgram.getProgramName(), epgProgram.getStart() + '-' + epgProgram.getStop(), epgProgram.getDate())) {
                epgProgram.setFlag(1);
            } else {
                epgProgram.setFlag(0);
            }
        }
    }

    public final ArrayList<ReservationList> b0(EpgDate epgDate, EpgProgram epg) {
        kotlin.jvm.internal.k.f(epgDate, "epgDate");
        kotlin.jvm.internal.k.f(epg, "epg");
        ArrayList<ReservationList> arrayListQueryStartTime = LiveReserveDao.INSTANCE.queryStartTime(epg.getStart(), epgDate.getYearInfo());
        kotlin.jvm.internal.k.e(arrayListQueryStartTime, "INSTANCE.queryStartTime(…tart(), epgDate.yearInfo)");
        return arrayListQueryStartTime;
    }

    public final ArrayList<ReserveDate> d0(long j2) {
        ArrayList<ReserveDate> arrayList = new ArrayList<>();
        for (int i8 = 0; i8 < 7; i8++) {
            Date date = new Date(((long) (i8 * 24 * 3600000)) + j2);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            String strValueOf = String.valueOf(calendar.get(1));
            String strValueOf2 = String.valueOf(calendar.get(2) + 1);
            String strValueOf3 = String.valueOf(calendar.get(5));
            Integer numValueOf = Integer.valueOf(strValueOf2);
            kotlin.jvm.internal.k.e(numValueOf, "valueOf(month)");
            if (numValueOf.intValue() < 10) {
                strValueOf2 = '0' + strValueOf2;
            }
            Integer numValueOf2 = Integer.valueOf(strValueOf3);
            kotlin.jvm.internal.k.e(numValueOf2, "valueOf(day)");
            if (numValueOf2.intValue() < 10) {
                strValueOf3 = '0' + strValueOf3;
            }
            arrayList.add(new ReserveDate(strValueOf2 + '-' + strValueOf3, strValueOf + '-' + strValueOf2 + '-' + strValueOf3));
        }
        return arrayList;
    }

    public final ArrayList<ReservationList> e0(String date) {
        kotlin.jvm.internal.k.f(date, "date");
        y(false);
        ArrayList reserveList = LiveReserveDao.INSTANCE.queryByDate(date);
        s0(reserveList);
        kotlin.jvm.internal.k.e(reserveList, "reserveList");
        return reserveList;
    }

    public final void f0(k<HashMap<String, ChannelEpg>> callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        ArrayList<k<HashMap<String, ChannelEpg>>> arrayList = f;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
        v0();
    }

    public final void k0(boolean z) {
        f135l = z;
    }

    public final void l0(Channel backChannel) {
        kotlin.jvm.internal.k.f(backChannel, "backChannel");
        f133i = backChannel;
    }

    public final void m0(String backChannelCode) {
        kotlin.jvm.internal.k.f(backChannelCode, "backChannelCode");
        f132h = backChannelCode;
    }

    public final void n0(int i8) {
        f131g = i8;
    }

    public final void o0(int i8) {
        k = i8;
    }

    public void onFinished() {
        if (wa.b.d(f)) {
            return;
        }
        v0();
    }

    public final void p0(String channelCode, ArrayList<EpgProgram> epgPrograms) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        kotlin.jvm.internal.k.f(epgPrograms, "epgPrograms");
        m.put(channelCode, new BackProgram(channelCode, epgPrograms, System.currentTimeMillis()));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:38:0x0110 */
    public final ArrayList<EpgProgram> q(List<EpgProgram> epgPrograms) {
        String strSubstring;
        String strSubstring2;
        kotlin.jvm.internal.k.f(epgPrograms, "epgPrograms");
        ArrayList<EpgProgram> arrayList = new ArrayList<>();
        if (wa.b.d(epgPrograms)) {
            return arrayList;
        }
        for (EpgProgram epgProgram : epgPrograms) {
            if (!kotlin.jvm.internal.k.a(epgProgram.getType(), "1")) {
                String start = epgProgram.getStart();
                String stop = epgProgram.getStop();
                if (!kotlin.jvm.internal.k.a(epgProgram.getType(), "0") || !a.T(epgProgram)) {
                    if (!wa.b.c(start) && !wa.b.c(stop)) {
                        String date = epgProgram.getDate();
                        eb.d0 d0Var = eb.d0.a;
                        String strF = d0Var.f(date + ' ' + start, "yyyy-MM-dd HH:mm");
                        if (!wa.b.c(strF)) {
                            String strF2 = d0Var.f(date + ' ' + stop, "yyyy-MM-dd HH:mm");
                            if (!wa.b.c(strF2)) {
                                String strSubstring3 = strF.substring(0, 10);
                                kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                String strSubstring4 = strF2.substring(0, 10);
                                kotlin.jvm.internal.k.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                                if (kotlin.jvm.internal.k.a(strSubstring3, strSubstring4)) {
                                    String strSubstring5 = strF.substring(0, 10);
                                    kotlin.jvm.internal.k.e(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                                    epgProgram.setDate(strSubstring5);
                                    String strSubstring6 = strF.substring(11);
                                    kotlin.jvm.internal.k.e(strSubstring6, "this as java.lang.String).substring(startIndex)");
                                    epgProgram.setStart(strSubstring6);
                                    String strSubstring7 = strF2.substring(11);
                                    kotlin.jvm.internal.k.e(strSubstring7, "this as java.lang.String).substring(startIndex)");
                                    epgProgram.setStop(strSubstring7);
                                    arrayList.add(epgProgram);
                                } else {
                                    String strSubstring8 = strF.substring(0, 10);
                                    kotlin.jvm.internal.k.e(strSubstring8, "this as java.lang.String…ing(startIndex, endIndex)");
                                    epgProgram.setDate(strSubstring8);
                                    String strSubstring9 = strF.substring(11);
                                    kotlin.jvm.internal.k.e(strSubstring9, "this as java.lang.String).substring(startIndex)");
                                    epgProgram.setStart(strSubstring9);
                                    epgProgram.setStop("23:59");
                                    arrayList.add(epgProgram);
                                    StringBuilder sb = new StringBuilder();
                                    String endTime = epgProgram.getEndTime();
                                    String str = "";
                                    if (endTime != null) {
                                        strSubstring = endTime.substring(0, 4);
                                        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        if (strSubstring == null) {
                                            strSubstring = "";
                                        }
                                    } else {
                                        strSubstring = "";
                                    }
                                    sb.append(strSubstring);
                                    sb.append('-');
                                    String endTime2 = epgProgram.getEndTime();
                                    if (endTime2 != null) {
                                        strSubstring2 = endTime2.substring(4, 6);
                                        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                        if (strSubstring2 == null) {
                                            strSubstring2 = "";
                                        }
                                    } else {
                                        strSubstring2 = "";
                                    }
                                    sb.append(strSubstring2);
                                    sb.append('-');
                                    String endTime3 = epgProgram.getEndTime();
                                    if (endTime3 != null) {
                                        String strSubstring10 = endTime3.substring(6, 8);
                                        kotlin.jvm.internal.k.e(strSubstring10, "this as java.lang.String…ing(startIndex, endIndex)");
                                        if (strSubstring10 != null) {
                                            str = strSubstring10;
                                        }
                                    }
                                    sb.append(str);
                                    sb.append(' ');
                                    sb.append(stop);
                                    String strF3 = d0Var.f(sb.toString(), "yyyy-MM-dd HH:mm");
                                    String strSubstring11 = strF3.substring(11);
                                    kotlin.jvm.internal.k.e(strSubstring11, "this as java.lang.String).substring(startIndex)");
                                    if (!kotlin.jvm.internal.k.a(strSubstring11, "00:00")) {
                                        EpgProgram epgProgramClone = epgProgram.clone();
                                        String strSubstring12 = strF3.substring(0, 10);
                                        kotlin.jvm.internal.k.e(strSubstring12, "this as java.lang.String…ing(startIndex, endIndex)");
                                        epgProgramClone.setDate(strSubstring12);
                                        epgProgramClone.setStart("00:00");
                                        String strSubstring13 = strF3.substring(11);
                                        kotlin.jvm.internal.k.e(strSubstring13, "this as java.lang.String).substring(startIndex)");
                                        epgProgramClone.setStop(strSubstring13);
                                        arrayList.add(epgProgramClone);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void q0(Channel channel) {
        f134j = channel;
    }

    public final void r0(ArrayList<EpgProgram> playingEpgs) {
        kotlin.jvm.internal.k.f(playingEpgs, "playingEpgs");
        ArrayList<EpgProgram> arrayList = e;
        arrayList.clear();
        if (wa.b.d(playingEpgs)) {
            return;
        }
        arrayList.addAll(playingEpgs);
    }

    public final void v() {
        i0.a.f();
    }

    public final void w(String str) {
        BackProgram backProgram;
        ArrayList backProgramList;
        if (str == null || (backProgram = m.get(str)) == null || (backProgramList = backProgram.getBackProgramList()) == null) {
            return;
        }
        backProgramList.clear();
    }

    public final void z(ReservationList reserve) {
        kotlin.jvm.internal.k.f(reserve, "reserve");
        LiveReserveDao.INSTANCE.deleteItemByDCT(reserve.getChannelCode(), reserve.getDate(), reserve.getContent(), reserve.getTime());
        A0();
    }

    private final List<EpgProgram> E(String str, String str2) {
        ChannelEpg channelEpgQueryByCodeAndDate;
        if (!wa.b.c(str) && (channelEpgQueryByCodeAndDate = new LiveEpgDao().queryByCodeAndDate(str, str2)) != null && !wa.b.c(channelEpgQueryByCodeAndDate.getEpgJson())) {
            try {
                Object objFromJson = v2.d.a().fromJson(channelEpgQueryByCodeAndDate.getEpgJson(), new c().getType());
                kotlin.jvm.internal.k.e(objFromJson, "getJsoner().fromJson(cha…t<EpgProgram>>() {}.type)");
                List<EpgProgram> list = (List) objFromJson;
                if (wa.b.d(list)) {
                    return null;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((EpgProgram) it.next()).setType("1");
                }
                return list;
            } catch (JsonSyntaxException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    private final boolean T(EpgProgram epgProgram) {
        String date = epgProgram.getDate();
        String start = epgProgram.getStart();
        String stop = epgProgram.getStop();
        if (TextUtils.isEmpty(stop) || TextUtils.isEmpty(date) || TextUtils.isEmpty(start)) {
            return true;
        }
        if (!TextUtils.isEmpty(stop) && kotlin.jvm.internal.k.a(stop, "00:00")) {
            return false;
        }
        String startTime = epgProgram.getStartTime();
        String str = "";
        if (startTime == null) {
            startTime = "";
        }
        String endTime = epgProgram.getEndTime();
        if (endTime != null) {
            str = endTime;
        }
        if (startTime.compareTo(str) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h0(EpgProgram epgProgram, EpgProgram epgProgram2) {
        String startTime = epgProgram.getStartTime();
        String str = "";
        if (startTime == null) {
            startTime = "";
        }
        String startTime2 = epgProgram2.getStartTime();
        if (startTime2 != null) {
            str = startTime2;
        }
        return startTime.compareTo(str);
    }

    private final void x(HashMap<String, ArrayList<EpgProgram>> map) {
        if (map.size() <= 0) {
            return;
        }
        Collection<ArrayList<EpgProgram>> collectionValues = map.values();
        kotlin.jvm.internal.k.e(collectionValues, "everyDayEpg.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (wa.b.g(arrayList)) {
                arrayList.clear();
            }
        }
    }

    public final boolean W(String str) {
        String channelCode;
        if (wa.b.c(str)) {
            return false;
        }
        Channel channel = f134j;
        if (channel != null) {
            channelCode = channel.getChannelCode();
        } else {
            channelCode = null;
        }
        if (!kotlin.jvm.internal.k.a(str, channelCode)) {
            return false;
        }
        return true;
    }

    public final void r(final ArrayList<EpgProgram> arrayList, final int i8, String str) {
        if (wa.b.d(arrayList)) {
            return;
        }
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: g7.q
            public final void subscribe(ObservableEmitter observableEmitter) {
                v.s(arrayList, i8, observableEmitter);
            }
        }).compose(v2.f.b());
        final a aVar = new a(str);
        Consumer consumer = new Consumer() { // from class: g7.r
            public final void accept(Object obj) {
                v.t(aVar, obj);
            }
        };
        final b bVar = b.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: g7.s
            public final void accept(Object obj) {
                v.u(bVar, obj);
            }
        });
    }

    public final void t0(List<EpgProgram> list) {
        if (wa.b.d(list)) {
            return;
        }
        try {
            final e eVar = e.e;
            Collections.sort(list, new Comparator() { // from class: g7.t
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return v.u0(eVar, obj, obj2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
