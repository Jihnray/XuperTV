package g7;

import android.text.TextUtils;
import com.live.db.ChannelList;
import com.live.db.LiveLockedUpDao;
import core.request.result.Channel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j {
    public static final j a;
    private static final String b;
    private static HashMap<String, Disposable> c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        final /* synthetic */ g e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar) {
            super(1);
            this.e = gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            if (j9.d.d.d()) {
                g gVar = this.e;
                if (gVar != null) {
                    gVar.G();
                }
                g gVar2 = this.e;
                if (gVar2 != null) {
                    gVar2.F();
                }
            }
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

    private j() {
    }

    static {
        j jVar = new j();
        a = jVar;
        b = jVar.getClass().getSimpleName();
        c = new HashMap<>();
    }

    public static /* synthetic */ boolean d(j jVar, Channel channel, g gVar, String str, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            str = "LiveFragment";
        }
        return jVar.c(channel, gVar, str);
    }

    public static /* synthetic */ void g(j jVar, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = "LiveFragment";
        }
        jVar.f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ void p(j jVar, ChannelList channelList, g gVar, String str, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            str = "LiveFragment";
        }
        jVar.o(channelList, gVar, str);
    }

    public final boolean c(Channel channel, g gVar, String form) {
        kotlin.jvm.internal.k.f(channel, "channel");
        kotlin.jvm.internal.k.f(form, "form");
        kotlin.jvm.internal.k.a(channel.getRestricted(), "1");
        j jVar = a;
        ChannelList channelListN = jVar.n(channel.getChannelCode());
        if (!j9.d.d.d()) {
            if (channelListN != null) {
                jVar.o(channelListN, gVar, form);
            }
            return false;
        }
        if (channelListN != null) {
            if (e(channelListN, gVar)) {
                return true;
            }
            o(channelListN, gVar, form);
        }
        return false;
    }

    public final void f(String form) {
        kotlin.jvm.internal.k.f(form, "form");
        Disposable disposable = c.get(form);
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            disposable.dispose();
            c.remove(form);
        }
    }

    public final boolean h(String programCode) {
        kotlin.jvm.internal.k.f(programCode, "programCode");
        return LiveLockedUpDao.Companion.getInstance().deleteItemById(programCode);
    }

    public final boolean i(ChannelList channelList) {
        return LiveLockedUpDao.Companion.getInstance().insert(channelList);
    }

    public final ArrayList<ChannelList> m() {
        return LiveLockedUpDao.Companion.getInstance().queryAll();
    }

    public final void o(ChannelList lockedChannel, g gVar, String form) {
        Long lN;
        kotlin.jvm.internal.k.f(lockedChannel, "lockedChannel");
        kotlin.jvm.internal.k.f(form, "form");
        String locked_start_time = lockedChannel.getLocked_start_time();
        String locked_time_zone = lockedChannel.getLocked_time_zone();
        try {
            if (wa.b.c(locked_start_time)) {
                return;
            }
            String curZone = m2.d.i();
            if (TextUtils.isEmpty(locked_time_zone)) {
                kotlin.jvm.internal.k.e(curZone, "curZone");
                locked_time_zone = curZone;
            }
            String strF = m2.d.f("yyyy-MM-dd");
            if (me.l.h(curZone, locked_time_zone, true)) {
                lN = m2.d.n(strF + ' ' + locked_start_time, "yyyy-MM-dd HH:mm");
            } else {
                lN = m2.d.o(curZone, strF + ' ' + locked_start_time, "yyyy-MM-dd HH:mm");
            }
            long jLongValue = lN.longValue() - System.currentTimeMillis();
            if (jLongValue >= 0) {
                j(jLongValue, gVar, form);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean e(ChannelList channelList, g gVar) {
        boolean z;
        boolean z2;
        String locked_start_time = channelList.getLocked_start_time();
        String locked_end_time = channelList.getLocked_end_time();
        String locked_time_zone = channelList.getLocked_time_zone();
        try {
            if (!TextUtils.isEmpty(locked_start_time) && !TextUtils.isEmpty(locked_end_time)) {
                String curZone = m2.d.i();
                if (TextUtils.isEmpty(locked_time_zone)) {
                    kotlin.jvm.internal.k.e(curZone, "curZone");
                    locked_time_zone = curZone;
                }
                String nowTime = new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
                if (!me.l.h(curZone, locked_time_zone, true)) {
                    String strF = m2.d.f("yyyy-MM-dd");
                    locked_start_time = m2.d.p(locked_time_zone, strF + ' ' + locked_start_time, "yyyy-MM-dd HH:mm");
                    kotlin.jvm.internal.k.e(locked_start_time, "transferTimeToLocal(time…startTime\", localPattern)");
                    locked_end_time = m2.d.p(locked_time_zone, strF + ' ' + locked_end_time, "yyyy-MM-dd HH:mm");
                    kotlin.jvm.internal.k.e(locked_end_time, "transferTimeToLocal(time… $endTime\", localPattern)");
                }
                if (locked_start_time.compareTo(locked_end_time) < 0) {
                    kotlin.jvm.internal.k.e(nowTime, "nowTime");
                    if (locked_start_time.compareTo(nowTime) <= 0 && locked_end_time.compareTo(nowTime) >= 0) {
                        if (j9.e.a.b().length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (gVar != null) {
                                gVar.H();
                            }
                        } else if (gVar != null) {
                            gVar.I();
                        }
                        return true;
                    }
                } else {
                    kotlin.jvm.internal.k.e(nowTime, "nowTime");
                    if ((locked_start_time.compareTo(nowTime) <= 0 && nowTime.compareTo("23:59") <= 0) || (locked_start_time.compareTo("00:00") >= 0 && nowTime.compareTo(locked_end_time) <= 0)) {
                        if (j9.e.a.b().length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (gVar != null) {
                                gVar.H();
                            }
                        } else if (gVar != null) {
                            gVar.I();
                        }
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void j(long j2, g gVar, String str) {
        f(str);
        if (gVar == null) {
            return;
        }
        Observable observableCompose = Observable.just("find lock time range, request input password.").delay(j2 / ((long) 1000), TimeUnit.SECONDS).compose(v2.f.b());
        final a aVar = new a(gVar);
        Consumer consumer = new Consumer() { // from class: g7.h
            public final void accept(Object obj) {
                j.k(aVar, obj);
            }
        };
        final b bVar = b.e;
        Disposable lockMonitorDisposable = observableCompose.subscribe(consumer, new Consumer() { // from class: g7.i
            public final void accept(Object obj) {
                j.l(bVar, obj);
            }
        });
        HashMap<String, Disposable> map = c;
        kotlin.jvm.internal.k.e(lockMonitorDisposable, "lockMonitorDisposable");
        map.put(str, lockMonitorDisposable);
    }

    public final ChannelList n(String str) {
        if (wa.b.c(str)) {
            return null;
        }
        LiveLockedUpDao companion = LiveLockedUpDao.Companion.getInstance();
        kotlin.jvm.internal.k.c(str);
        return companion.queryByCode(str);
    }
}
