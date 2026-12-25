package pa;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private static final String j = "a";
    private final g[] a;
    private final f b;
    private final ta.c<String, i[]> c;
    private final sa.a d;
    private final h e;
    private volatile com.qiniu.android.dns.a f;
    private volatile int g;
    private volatile boolean h;
    private ConcurrentHashMap<String, Object> i;

    private static class b implements h {
        private b() {
        }

        @Override // pa.h
        public String[] a(String[] strArr) {
            return strArr;
        }
    }

    public a(com.qiniu.android.dns.a aVar, g[] gVarArr, f fVar) {
        this(aVar, gVarArr, fVar, null);
    }

    private synchronized Object b(String str) {
        Object obj = this.i.get(str);
        if (obj != null) {
            return obj;
        }
        Object obj2 = new Object();
        this.i.put(str, obj2);
        return obj2;
    }

    private static String[] i(i[] iVarArr) {
        if (iVarArr == null || iVarArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(iVarArr.length);
        for (i iVar : iVarArr) {
            arrayList.add(iVar.a);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean l(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || str.contains("-")) {
            return false;
        }
        try {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf != -1 && Integer.parseInt(str.substring(0, iIndexOf)) > 255) {
                return false;
            }
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(46, i);
            if (iIndexOf2 != -1 && Integer.parseInt(str.substring(i, iIndexOf2)) > 255) {
                return false;
            }
            int i2 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(46, i2);
            return iIndexOf3 == -1 || Integer.parseInt(str.substring(i2, iIndexOf3)) <= 255 || Integer.parseInt(str.substring(iIndexOf3 + 1, str.length() - 1)) <= 255 || str.charAt(str.length() - 1) == '.';
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public a(com.qiniu.android.dns.a aVar, g[] gVarArr, f fVar, h hVar) {
        this.d = new sa.a();
        this.f = null;
        this.g = 0;
        this.h = false;
        this.i = new ConcurrentHashMap<>(24);
        this.f = aVar == null ? com.qiniu.android.dns.a.d : aVar;
        this.a = (g[]) gVarArr.clone();
        this.b = fVar;
        this.c = new ta.c<>();
        this.e = hVar == null ? new b() : hVar;
    }

    private void a() {
        synchronized (this.c) {
            this.c.clear();
        }
    }

    private void c() {
        synchronized (this.a) {
            if (!this.h) {
                try {
                    ta.c<String, i[]> cVarLoad = this.b.load();
                    if (cVarLoad != null && cVarLoad.size() != 0) {
                        synchronized (this.c) {
                            this.c.putAll(cVarLoad);
                        }
                        this.h = true;
                        return;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                this.h = true;
            }
        }
    }

    private static void j(i[] iVarArr) {
        if (iVarArr == null || iVarArr.length <= 1) {
            return;
        }
        i iVar = iVarArr[0];
        System.arraycopy(iVarArr, 1, iVarArr, 0, iVarArr.length - 1);
        iVarArr[iVarArr.length - 1] = iVar;
    }

    private static i[] k(i[] iVarArr) {
        ArrayList arrayList = new ArrayList(iVarArr.length);
        for (i iVar : iVarArr) {
            if (iVar != null && iVar.b == 1) {
                arrayList.add(iVar);
            }
        }
        return (i[]) arrayList.toArray(new i[arrayList.size()]);
    }

    public String[] e(String str) {
        return f(new pa.b(str));
    }

    public String[] f(pa.b bVar) throws IOException {
        if (bVar == null) {
            throw new IOException("null domain");
        }
        String str = bVar.a;
        if (str == null || str.trim().length() == 0) {
            throw new IOException("empty domain " + bVar.a);
        }
        if (l(bVar.a)) {
            return new String[]{bVar.a};
        }
        String[] strArrG = g(bVar);
        return (strArrG == null || strArrG.length <= 1) ? strArrG : this.e.a(strArrG);
    }

    private String[] g(pa.b bVar) {
        i[] iVarArrH = h(bVar);
        if (iVarArrH != null && iVarArrH.length != 0) {
            return i(iVarArrH);
        }
        return null;
    }

    private i[] h(pa.b bVar) {
        i[] iVarArrA;
        c();
        synchronized (b(bVar.a)) {
            synchronized (this.c) {
                IOException e = null;
                if (this.c.size() != 0) {
                    iVarArrA = this.c.get(bVar.a);
                    if (iVarArrA != null && iVarArrA.length != 0) {
                        if (!iVarArrA[0].a()) {
                            if (iVarArrA.length > 1) {
                                j(iVarArrA);
                            }
                            ta.b.b(j, "hit httpdns cache");
                            return iVarArrA;
                        }
                        iVarArrA = null;
                    }
                    throw th;
                }
                iVarArrA = null;
                int i = this.g;
                int i2 = 0;
                while (true) {
                    g[] gVarArr = this.a;
                    if (i2 >= gVarArr.length) {
                        break;
                    }
                    try {
                        try {
                            iVarArrA = gVarArr[(i + i2) % gVarArr.length].a(bVar, this.f);
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Exception e3) {
                        IOException iOException = new IOException(e3);
                        e3.printStackTrace();
                        e = iOException;
                    }
                    if (iVarArrA != null && iVarArrA.length != 0) {
                        break;
                    }
                    synchronized (this.a) {
                        if (this.g == i) {
                            this.g++;
                            if (this.g == this.a.length) {
                                this.g = 0;
                            }
                        }
                    }
                    i2++;
                    throw th;
                }
                if (iVarArrA != null && iVarArrA.length != 0) {
                    i[] iVarArrK = k(iVarArrA);
                    if (iVarArrK.length != 0) {
                        synchronized (this.c) {
                            this.c.put(bVar.a, iVarArrK);
                            this.b.a(this.c);
                        }
                        return iVarArrK;
                    }
                    throw new UnknownHostException("no A records");
                }
                if (e == null) {
                    throw new UnknownHostException(bVar.a);
                }
                throw e;
            }
        }
    }

    public void d(com.qiniu.android.dns.a aVar) {
        a();
        if (aVar == null) {
            aVar = com.qiniu.android.dns.a.d;
        }
        this.f = aVar;
        synchronized (this.a) {
            this.g = 0;
        }
    }
}
