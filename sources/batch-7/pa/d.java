package pa;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;
import me.l;
import okhttp3.Dns;
import td.t;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements Dns {
    private static d f;
    private static Context g;
    private static e h;
    private final String a;
    private final td.f b;
    private final td.f c;
    private pa.a d;
    public static final a e = new a(null);
    private static final Set<String> i = new LinkedHashSet();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void b(Context context, e eVar) {
            k.f(context, "context");
            k.f(eVar, "httpDnsCallback");
            d.g = context.getApplicationContext();
            d.h = eVar;
        }

        public final d a() {
            if (d.f == null) {
                synchronized (d.class) {
                    if (d.f == null) {
                        d.f = new d(null);
                    }
                    t tVar = t.a;
                }
            }
            d dVar = d.f;
            k.c(dVar);
            return dVar;
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.g gVar) {
        this();
    }

    private final boolean f(String str) {
        try {
            if (TextUtils.isDigitsOnly(l.m(l.m(str, ".", "", false, 4, null), ":", "", false, 4, null))) {
                return true;
            }
            return false;
        } catch (MalformedURLException unused) {
        }
    }

    private final List<InetAddress> l(String str) {
        try {
            pa.a aVar = this.d;
            String[] strArrE = aVar != null ? aVar.e(str) : null;
            if (strArrE != null && strArrE.length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (strArrE != null) {
                for (String str2 : strArrE) {
                    InetAddress[] allByName = InetAddress.getAllByName(str2);
                    k.e(allByName, "getAllByName(it)");
                    arrayList.addAll(ud.d.a(allByName));
                }
            }
            return arrayList;
        } catch (IOException e2) {
            Log.w(this.a, "query http dns exception and exception info is " + e2.getLocalizedMessage());
            e2.printStackTrace();
            return null;
        }
    }

    private d() {
        this.a = d.class.getSimpleName();
        this.b = td.g.a(b.e);
        this.c = td.g.a(c.e);
        this.d = new pa.a(com.qiniu.android.dns.a.d, new g[]{new ra.a()}, h());
    }

    private final List<InetAddress> g(List<? extends InetAddress> list, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                j.l();
            }
            byte[] address = ((InetAddress) next).getAddress();
            if (address != null && address.length == 4) {
                z zVar = z.a;
                String str3 = String.format("%03d.%03d.%03d.%03d", Arrays.copyOf(new Object[]{Integer.valueOf(address[0] & 255), Integer.valueOf(address[1] & 255), Integer.valueOf(address[2] & 255), Integer.valueOf(address[3] & 255)}, 4));
                k.e(str3, "format(format, *args)");
                boolean z2 = (("192.168.000.000".compareTo(str3) <= 0 && "192.168.255.255".compareTo(str3) >= 0) || TextUtils.equals(str3, "127.000.000.001") || TextUtils.equals(str3, "000.000.000.000") || TextUtils.equals(str3, "255.255.255.255")) ? false : true;
                if (!z2) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    String str4 = String.format("%d.%d.%d.%d(%d/%d)", Arrays.copyOf(new Object[]{Integer.valueOf(address[0] & 255), Integer.valueOf(address[1] & 255), Integer.valueOf(address[2] & 255), Integer.valueOf(address[3] & 255), Integer.valueOf(i3), Integer.valueOf(size)}, 6));
                    k.e(str4, "format(format, *args)");
                    sb.append(str4);
                }
                z = z2;
            }
            if (z) {
                arrayList.add(next);
            }
            i2 = i3;
        }
        List<InetAddress> listU = j.U(arrayList);
        if (sb.length() > 0) {
            String string = sb.toString();
            k.e(string, "filterDnsResult.toString()");
            n(str, str2, string);
        }
        return listU;
    }

    private final f h() {
        Context context = g;
        File cacheDir = context != null ? context.getCacheDir() : null;
        if (cacheDir != null) {
            String absolutePath = cacheDir.getAbsolutePath();
            if (!(absolutePath == null || absolutePath.length() == 0)) {
                return new qa.a(cacheDir.getAbsolutePath());
            }
        }
        return new qa.b();
    }

    private final boolean i() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    private final boolean j() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final void m(String str, String str2, String str3, String str4) {
        String str5 = str + str2 + str3;
        Set<String> set = i;
        if (set.contains(str5)) {
            return;
        }
        set.add(str5);
        HashMap map = new HashMap();
        map.put("dns_type", str);
        map.put("domain|DES", str2);
        map.put("mapper", str3);
        map.put("resolver", str4);
        e eVar = h;
        if (eVar != null) {
            eVar.b(map);
        }
    }

    private final void n(String str, String str2, String str3) {
        v2.g.c("exception-dns", new c(str, str2, this, str3), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(String str, String str2, d dVar, String str3) {
        String str4;
        k.f(str, "$type");
        k.f(str2, "$hostname");
        k.f(dVar, "this$0");
        k.f(str3, "$mapper");
        if (k.a(str, "system")) {
            str4 = ta.d.a("net.dns1", "") + ',' + ta.d.a("net.dns2", "");
        } else {
            str4 = "google";
        }
        e eVar = h;
        String strA = eVar != null ? eVar.a(str2) : null;
        if (!(strA == null || strA.length() == 0)) {
            str2 = strA;
        }
        dVar.m(str, str2, str3, str4);
    }

    public final List<InetAddress> k(String str) throws UnknownHostException {
        k.f(str, "hostname");
        List<InetAddress> listL = l(str);
        if (listL == null) {
            throw new UnknownHostException("unknown host name(" + str + ')');
        }
        if (!listL.isEmpty()) {
            listL = g(listL, "http", str);
        }
        if (!listL.isEmpty()) {
            return listL;
        }
        throw new UnknownHostException("unknown host name(" + str + ')');
    }

    public List<InetAddress> lookup(String str) throws UnknownHostException {
        List<InetAddress> listL;
        k.f(str, "hostname");
        try {
            List listLookup = Dns.SYSTEM.lookup(str);
            if (listLookup == null || listLookup.isEmpty()) {
                throw new UnknownHostException("system dns lookup empty list.(" + str + ')');
            }
            if (f(str)) {
                k.e(listLookup, "lookupList");
                return listLookup;
            }
            if (j()) {
                k.e(listLookup, "lookupList");
                listLookup = g(listLookup, "system", str);
                if (listLookup.isEmpty()) {
                    throw new UnknownHostException("system dns lookup empty list.(" + str + ')');
                }
            }
            k.e(listLookup, "lookupList");
            return listLookup;
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            if (this.d == null || f(str)) {
                throw e2;
            }
            if (!i() || (listL = l(str)) == null) {
                throw new UnknownHostException("unknown host name(" + str + ')');
            }
            if (true ^ listL.isEmpty()) {
                listL = g(listL, "http", str);
            }
            if (!listL.isEmpty()) {
                return listL;
            }
            throw new UnknownHostException("unknown host name(" + str + ')');
        }
    }
}
