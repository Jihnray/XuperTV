package av;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import core.request.result.Channel;
import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    public static final Handler a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f223b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f224c = new WeakHashMap();
    public static final WeakHashMap d = new WeakHashMap();
    public static final HashSet e = new HashSet();
    public static volatile boolean f;
    public static final ExecutorService g;

    static {
        SystemClock.elapsedRealtime();
        f = false;
        g = Executors.newSingleThreadExecutor(new c(0));
    }

    public static void a(Channel channel) {
        if (channel == null) {
            return;
        }
        String showChannelName = channel.getShowChannelName();
        if (showChannelName == null || showChannelName.length() == 0) {
            try {
                String strA = q7.a.a(channel);
                if (strA == null) {
                    strA = "";
                }
                channel.setShowChannelName(strA);
            } catch (Throwable unused) {
            }
            try {
                ca.q0.a.h(channel);
            } catch (Throwable unused2) {
            }
        }
    }

    public static String b() {
        try {
            Channel channelV = g7.f.a.v();
            if (channelV != null) {
                return channelV.getChannelCode();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void c(int i, String str, l7.y0 y0Var) {
        boolean zAdd;
        if (y0Var == null) {
            return;
        }
        try {
            g7.f fVar = g7.f.a;
            List listJ = fVar.j(i);
            boolean z = true;
            boolean z2 = (listJ == null || listJ.isEmpty()) ? false : true;
            if (!z2) {
                if (str != null && str.length() != 0) {
                    GetLiveDataResult getLiveDataResult = (GetLiveDataResult) v2.d.a().fromJson(str, GetLiveDataResult.class);
                    GetLiveDataResultData data = getLiveDataResult != null ? getLiveDataResult.getData() : null;
                    listJ = data != null ? data.getChannelList() : null;
                    if (listJ != null && !listJ.isEmpty()) {
                        fVar.M(i, listJ);
                    }
                    return;
                }
                return;
            }
            z = z2;
            if (z) {
                synchronized (f223b) {
                    zAdd = e.add(Integer.valueOf(i));
                }
                if (zAdd) {
                    f("swr_cache_emit", i, listJ.size());
                    a.post(new d(i, y0Var));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean d(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static void e(int i, int i2) {
        if (f) {
            return;
        }
        f = true;
        SystemClock.elapsedRealtime();
    }

    public static void f(String str, int i, int i2) {
        SystemClock.elapsedRealtime();
    }

    public static void g() {
        SystemClock.elapsedRealtime();
        f = false;
        synchronized (f223b) {
            e.clear();
        }
    }

    public static void h(Object obj, int i) {
        try {
            g7.f fVar = g7.f.a;
            if (fVar.o() == i) {
                fVar.e0(false);
            }
        } catch (Throwable unused) {
        }
        if (obj != null) {
            synchronized (f223b) {
                try {
                    WeakHashMap weakHashMap = d;
                    long[] jArr = (long[]) weakHashMap.get(obj);
                    if (jArr != null && jArr[0] == i) {
                        weakHashMap.remove(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void i(int i, Object obj) {
        if (obj == null) {
            return;
        }
        g.execute(new d(obj, i));
    }

    public static void j(Context context, String str, j7.c cVar) {
        if (cVar == null || str == null) {
            return;
        }
        if ("HomeLive".equals(str) || "NewVoiceLive".equals(str)) {
            try {
                g7.f fVar = g7.f.a;
                int iO = fVar.o();
                if (iO == -1 && context != null) {
                    Object objA = l2.a.a.a(context, "all_Column_key", -1);
                    if (objA instanceof Number) {
                        iO = ((Number) objA).intValue();
                    }
                }
                if (iO != -1) {
                    if (fVar.o() == -1) {
                        fVar.Q(iO);
                    }
                    f("early_preload_col", iO, 0);
                    cVar.l0(iO);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String k(String str, String str2) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (str != null && str2 != null) {
            try {
                File file = new File(str.concat(str2));
                if (file.isFile() && file.exists()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"), 65536);
                    try {
                        String line = bufferedReader.readLine();
                        String str3 = TextUtils.isEmpty(line) ? null : line;
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused) {
                        }
                        return str3;
                    } catch (Exception unused2) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        throw th;
                    }
                }
                return null;
            } catch (Exception unused5) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    public static boolean l(Object obj, int i) {
        if (obj == null) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (f223b) {
            try {
                WeakHashMap weakHashMap = d;
                long[] jArr = (long[]) weakHashMap.get(obj);
                if (jArr != null && jArr[0] == i && jElapsedRealtime - jArr[1] < 3500) {
                    return false;
                }
                weakHashMap.put(obj, new long[]{i, jElapsedRealtime});
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean m(Object obj, int i, List list) {
        String channelCode;
        if (obj == null || list == null || list.isEmpty()) {
            return false;
        }
        int size = list.size();
        long jHashCode = size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = list.get(i2);
            jHashCode = (jHashCode * 31) + ((long) ((!(obj2 instanceof Channel) || (channelCode = ((Channel) obj2).getChannelCode()) == null) ? 0 : channelCode.hashCode()));
        }
        synchronized (f223b) {
            try {
                WeakHashMap weakHashMap = f224c;
                long[] jArr = (long[]) weakHashMap.get(obj);
                if (jArr != null && jArr[0] == i && jArr[1] == jHashCode) {
                    return true;
                }
                weakHashMap.put(obj, new long[]{i, jHashCode});
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean n(int i) {
        return g7.f.a.o() == i;
    }
}
