package ld;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a$c implements Runnable {
    private final InputStream a;
    private final Socket b;
    final /* synthetic */ a c;

    /* JADX WARN: Type inference failed for: r1v5, types: [ld.a$l] */
    @Override // java.lang.Runnable
    public void run() {
        final OutputStream outputStream = null;
        try {
            outputStream = this.b.getOutputStream();
            final a$t a_tA = a.b(this.c).a();
            final a aVar = this.c;
            final InputStream inputStream = this.a;
            final InetAddress inetAddress = this.b.getInetAddress();
            ?? r1 = new a$m(aVar, a_tA, inputStream, outputStream, inetAddress) { // from class: ld.a$l
                private final a$t a;
                private final OutputStream b;
                private final BufferedInputStream c;
                private int d;
                private int e;
                private String f;
                private a$n g;
                private Map<String, List<String>> h;
                private Map<String, String> i;
                private a$f j;
                private String k;
                private String l;
                private String m;
                private String n;
                final /* synthetic */ a o;

                private void h(a$d a_d, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws Throwable {
                    String strGroup;
                    try {
                        int[] iArrM = m(byteBuffer, a_d.a().getBytes());
                        int i = 2;
                        if (iArrM.length < 2) {
                            throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                        }
                        int i2 = 1024;
                        byte[] bArr = new byte[1024];
                        int i3 = 0;
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            int i6 = 1;
                            if (i4 >= iArrM.length - 1) {
                                return;
                            }
                            byteBuffer.position(iArrM[i4]);
                            int iRemaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                            byteBuffer.get(bArr, i3, iRemaining);
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, iRemaining), Charset.forName(a_d.e())), iRemaining);
                            String line = bufferedReader.readLine();
                            if (line == null || !line.contains(a_d.a())) {
                                throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                            }
                            String line2 = bufferedReader.readLine();
                            String str = null;
                            String str2 = null;
                            String strTrim = null;
                            int i7 = 2;
                            while (line2 != null && line2.trim().length() > 0) {
                                Matcher matcher = a.d().matcher(line2);
                                if (matcher.matches()) {
                                    Matcher matcher2 = a.e().matcher(matcher.group(i));
                                    while (matcher2.find()) {
                                        String strGroup2 = matcher2.group(i6);
                                        if ("name".equalsIgnoreCase(strGroup2)) {
                                            strGroup = matcher2.group(2);
                                            str = strGroup;
                                        } else if ("filename".equalsIgnoreCase(strGroup2)) {
                                            String strGroup3 = matcher2.group(2);
                                            if (strGroup3.isEmpty()) {
                                                str2 = strGroup3;
                                            } else if (i5 > 0) {
                                                strGroup = str + String.valueOf(i5);
                                                str2 = strGroup3;
                                                i5++;
                                                str = strGroup;
                                            } else {
                                                i5++;
                                                str2 = strGroup3;
                                            }
                                        }
                                        i6 = 1;
                                    }
                                }
                                Matcher matcher3 = a.f().matcher(line2);
                                if (matcher3.matches()) {
                                    strTrim = matcher3.group(2).trim();
                                }
                                line2 = bufferedReader.readLine();
                                i7++;
                                i = 2;
                                i6 = 1;
                            }
                            int iP = 0;
                            while (true) {
                                int i8 = i7 - 1;
                                if (i7 <= 0) {
                                    break;
                                }
                                iP = p(bArr, iP);
                                i7 = i8;
                            }
                            if (iP >= iRemaining - 4) {
                                throw new a$p(a$o.d.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                            }
                            int i9 = iArrM[i4] + iP;
                            i4++;
                            int i10 = iArrM[i4] - 4;
                            byteBuffer.position(i9);
                            List<String> arrayList = map.get(str);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                map.put(str, arrayList);
                            }
                            if (strTrim == null) {
                                byte[] bArr2 = new byte[i10 - i9];
                                byteBuffer.get(bArr2);
                                arrayList.add(new String(bArr2, a_d.e()));
                            } else {
                                String strO = o(byteBuffer, i9, i10 - i9, str2);
                                if (map2.containsKey(str)) {
                                    int i11 = 2;
                                    while (true) {
                                        if (!map2.containsKey(str + i11)) {
                                            break;
                                        } else {
                                            i11++;
                                        }
                                    }
                                    map2.put(str + i11, strO);
                                } else {
                                    map2.put(str, strO);
                                }
                                arrayList.add(str2);
                            }
                            i2 = 1024;
                            i = 2;
                            i3 = 0;
                        }
                    } catch (a$p e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new a$p(a$o.d.INTERNAL_ERROR, e2.toString());
                    }
                }

                private int k(byte[] bArr, int i) {
                    int i2;
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        if (i4 >= i) {
                            return 0;
                        }
                        byte b = bArr[i3];
                        if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                            return i3 + 4;
                        }
                        if (b == 10 && bArr[i4] == 10) {
                            return i3 + 2;
                        }
                        i3 = i4;
                    }
                }

                private int[] m(ByteBuffer byteBuffer, byte[] bArr) {
                    int[] iArr = new int[0];
                    if (byteBuffer.remaining() < bArr.length) {
                        return iArr;
                    }
                    int length = bArr.length + 4096;
                    byte[] bArr2 = new byte[length];
                    int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
                    byteBuffer.get(bArr2, 0, iRemaining);
                    int length2 = iRemaining - bArr.length;
                    int i = 0;
                    do {
                        for (int i2 = 0; i2 < length2; i2++) {
                            for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                                if (i3 == bArr.length - 1) {
                                    int[] iArr2 = new int[iArr.length + 1];
                                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                                    iArr2[iArr.length] = i + i2;
                                    iArr = iArr2;
                                }
                            }
                        }
                        i += length2;
                        System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
                        length2 = length - bArr.length;
                        if (byteBuffer.remaining() < length2) {
                            length2 = byteBuffer.remaining();
                        }
                        byteBuffer.get(bArr2, bArr.length, length2);
                    } while (length2 > 0);
                    return iArr;
                }

                {
                    this.a = a_tA;
                    this.c = new BufferedInputStream(inputStream, 8192);
                    this.b = outputStream;
                    this.l = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
                    this.m = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "localhost" : inetAddress.getHostName().toString();
                    this.i = new HashMap();
                }

                private void i(String str, Map<String, List<String>> map) {
                    String strTrim;
                    String strL;
                    if (str == null) {
                        this.k = "";
                        return;
                    }
                    this.k = str;
                    StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
                    while (stringTokenizer.hasMoreTokens()) {
                        String strNextToken = stringTokenizer.nextToken();
                        int iIndexOf = strNextToken.indexOf(61);
                        if (iIndexOf >= 0) {
                            strTrim = a.l(strNextToken.substring(0, iIndexOf)).trim();
                            strL = a.l(strNextToken.substring(iIndexOf + 1));
                        } else {
                            strTrim = a.l(strNextToken).trim();
                            strL = "";
                        }
                        List<String> arrayList = map.get(strTrim);
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            map.put(strTrim, arrayList);
                        }
                        arrayList.add(strL);
                    }
                }

                private RandomAccessFile n() {
                    try {
                        return new RandomAccessFile(this.a.a(null).getName(), "rw");
                    } catch (Exception e) {
                        throw new Error(e);
                    }
                }

                private String o(ByteBuffer byteBuffer, int i, int i2, String str) throws Throwable {
                    Throwable th;
                    Exception e;
                    if (i2 <= 0) {
                        return "";
                    }
                    FileOutputStream fileOutputStream = null;
                    try {
                        try {
                            a$s a_sA = this.a.a(str);
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            FileOutputStream fileOutputStream2 = new FileOutputStream(a_sA.getName());
                            try {
                                FileChannel channel = fileOutputStream2.getChannel();
                                byteBufferDuplicate.position(i).limit(i + i2);
                                channel.write(byteBufferDuplicate.slice());
                                String name = a_sA.getName();
                                a.a(fileOutputStream2);
                                return name;
                            } catch (Exception e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream2;
                                throw new Error(e);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                a.a(fileOutputStream);
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }

                private int p(byte[] bArr, int i) {
                    while (bArr[i] != 10) {
                        i++;
                    }
                    return i + 1;
                }

                @Override // ld.a$m
                public final Map<String, String> a() {
                    return this.i;
                }

                @Override // ld.a$m
                @Deprecated
                public final Map<String, String> b() {
                    HashMap map = new HashMap();
                    for (String str : this.h.keySet()) {
                        map.put(str, this.h.get(str).get(0));
                    }
                    return map;
                }

                @Override // ld.a$m
                public void c(Map<String, String> map) throws Throwable {
                    Throwable th;
                    RandomAccessFile randomAccessFileN;
                    ByteArrayOutputStream byteArrayOutputStream;
                    DataOutput dataOutputStream;
                    ByteBuffer map2;
                    RandomAccessFile randomAccessFile = null;
                    try {
                        long jL = l();
                        if (jL < 1024) {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                            randomAccessFileN = null;
                        } else {
                            randomAccessFileN = n();
                            byteArrayOutputStream = null;
                            dataOutputStream = randomAccessFileN;
                        }
                        try {
                            byte[] bArr = new byte[512];
                            while (this.e >= 0 && jL > 0) {
                                int i = this.c.read(bArr, 0, (int) Math.min(jL, 512L));
                                this.e = i;
                                jL -= (long) i;
                                if (i > 0) {
                                    dataOutputStream.write(bArr, 0, i);
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                            } else {
                                map2 = randomAccessFileN.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFileN.length());
                                randomAccessFileN.seek(0L);
                            }
                            if (a$n.POST.equals(this.g)) {
                                a$d a_d = new a$d(this.i.get("content-type"));
                                if (!a_d.f()) {
                                    byte[] bArr2 = new byte[map2.remaining()];
                                    map2.get(bArr2);
                                    String strTrim = new String(bArr2, a_d.e()).trim();
                                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(a_d.b())) {
                                        i(strTrim, this.h);
                                    } else if (strTrim.length() != 0) {
                                        map.put("postData", strTrim);
                                    }
                                } else {
                                    if (a_d.a() == null) {
                                        throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                                    }
                                    h(a_d, map2, this.h, map);
                                }
                            } else if (a$n.PUT.equals(this.g)) {
                                map.put("content", o(map2, 0, map2.limit(), null));
                            }
                            a.a(randomAccessFileN);
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile = randomAccessFileN;
                            a.a(randomAccessFile);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }

                @Override // ld.a$m
                public final a$n d() {
                    return this.g;
                }

                @Override // ld.a$m
                public String e() {
                    return this.k;
                }

                @Override // ld.a$m
                public final String f() {
                    return this.f;
                }

                @Override // ld.a$m
                public final Map<String, List<String>> getParameters() {
                    return this.h;
                }

                /* JADX WARN: Type inference failed for: r0v33, types: [ld.a$f] */
                public void j() {
                    a$o a_oT = null;
                    try {
                        try {
                            try {
                                try {
                                    byte[] bArr = new byte[8192];
                                    boolean z = false;
                                    this.d = 0;
                                    this.e = 0;
                                    this.c.mark(8192);
                                    try {
                                        int i = this.c.read(bArr, 0, 8192);
                                        if (i == -1) {
                                            a.a(this.c);
                                            a.a(this.b);
                                            throw new SocketException("NanoHttpd Shutdown");
                                        }
                                        while (i > 0) {
                                            int i2 = this.e + i;
                                            this.e = i2;
                                            int iK = k(bArr, i2);
                                            this.d = iK;
                                            if (iK > 0) {
                                                break;
                                            }
                                            BufferedInputStream bufferedInputStream = this.c;
                                            int i3 = this.e;
                                            i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                                        }
                                        if (this.d < this.e) {
                                            this.c.reset();
                                            this.c.skip(this.d);
                                        }
                                        this.h = new HashMap();
                                        Map<String, String> map = this.i;
                                        if (map == null) {
                                            this.i = new HashMap();
                                        } else {
                                            map.clear();
                                        }
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                                        HashMap map2 = new HashMap();
                                        g(bufferedReader, map2, this.h, this.i);
                                        String str = this.l;
                                        if (str != null) {
                                            this.i.put("remote-addr", str);
                                            this.i.put("http-client-ip", this.l);
                                        }
                                        a$n a_nA = a$n.a(map2.get("method"));
                                        this.g = a_nA;
                                        if (a_nA == null) {
                                            throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + map2.get("method") + " unhandled.");
                                        }
                                        this.f = map2.get("uri");
                                        this.j = new Iterable<String>(this.o, this.i) { // from class: ld.a$f
                                            private final HashMap<String, String> a = new HashMap<>();
                                            private final ArrayList<a$e> b = new ArrayList<>();
                                            final /* synthetic */ a c;

                                            {
                                                String str2 = map.get("cookie");
                                                if (str2 != null) {
                                                    for (String str3 : str2.split(";")) {
                                                        String[] strArrSplit = str3.trim().split("=");
                                                        if (strArrSplit.length == 2) {
                                                            this.a.put(strArrSplit[0], strArrSplit[1]);
                                                        }
                                                    }
                                                }
                                            }

                                            public void e(a$o a_o) {
                                                Iterator<a$e> it = this.b.iterator();
                                                while (it.hasNext()) {
                                                    a_o.b("Set-Cookie", it.next().a());
                                                }
                                            }

                                            @Override // java.lang.Iterable
                                            public Iterator<String> iterator() {
                                                return this.a.keySet().iterator();
                                            }
                                        };
                                        String str2 = this.i.get("connection");
                                        boolean z2 = "HTTP/1.1".equals(this.n) && (str2 == null || !str2.matches("(?i).*close.*"));
                                        a_oT = this.o.t(this);
                                        if (a_oT == null) {
                                            throw new a$p(a$o.d.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                                        }
                                        String str3 = this.i.get("accept-encoding");
                                        e(a_oT);
                                        a_oT.P(this.g);
                                        if (this.o.x(a_oT) && str3 != null && str3.contains("gzip")) {
                                            z = true;
                                        }
                                        a_oT.E(z);
                                        a_oT.O(z2);
                                        a_oT.n(this.b);
                                        if (!z2 || a_oT.g()) {
                                            throw new SocketException("NanoHttpd Shutdown");
                                        }
                                        a.a(a_oT);
                                        this.a.clear();
                                    } catch (SSLException e) {
                                        throw e;
                                    } catch (IOException unused) {
                                        a.a(this.c);
                                        a.a(this.b);
                                        throw new SocketException("NanoHttpd Shutdown");
                                    }
                                } catch (a$p e2) {
                                    a.q(e2.a(), "text/plain", e2.getMessage()).n(this.b);
                                    a.a(this.b);
                                }
                            } catch (SocketTimeoutException e3) {
                                throw e3;
                            } catch (SSLException e4) {
                                a.q(a$o.d.INTERNAL_ERROR, "text/plain", "SSL PROTOCOL FAILURE: " + e4.getMessage()).n(this.b);
                                a.a(this.b);
                            }
                        } catch (SocketException e5) {
                            throw e5;
                        } catch (IOException e6) {
                            a.q(a$o.d.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e6.getMessage()).n(this.b);
                            a.a(this.b);
                        }
                    } catch (Throwable th) {
                        a.a(null);
                        this.a.clear();
                        throw th;
                    }
                }

                public long l() {
                    if (this.i.containsKey("content-length")) {
                        return Long.parseLong(this.i.get("content-length"));
                    }
                    int i = this.d;
                    int i2 = this.e;
                    if (i < i2) {
                        return i2 - i;
                    }
                    return 0L;
                }

                private void g(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws a$p {
                    String strL;
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            return;
                        }
                        StringTokenizer stringTokenizer = new StringTokenizer(line);
                        if (stringTokenizer.hasMoreTokens()) {
                            map.put("method", stringTokenizer.nextToken());
                            if (stringTokenizer.hasMoreTokens()) {
                                String strNextToken = stringTokenizer.nextToken();
                                int iIndexOf = strNextToken.indexOf(63);
                                if (iIndexOf >= 0) {
                                    i(strNextToken.substring(iIndexOf + 1), map2);
                                    strL = a.l(strNextToken.substring(0, iIndexOf));
                                } else {
                                    strL = a.l(strNextToken);
                                }
                                if (stringTokenizer.hasMoreTokens()) {
                                    this.n = stringTokenizer.nextToken();
                                } else {
                                    this.n = "HTTP/1.1";
                                    a.c().log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                                }
                                String line2 = bufferedReader.readLine();
                                while (line2 != null && !line2.trim().isEmpty()) {
                                    int iIndexOf2 = line2.indexOf(58);
                                    if (iIndexOf2 >= 0) {
                                        map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                                    }
                                    line2 = bufferedReader.readLine();
                                }
                                map.put("uri", strL);
                                return;
                            }
                            throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                        }
                        throw new a$p(a$o.d.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                    } catch (IOException e) {
                        throw new a$p(a$o.d.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
                    }
                }
            };
            while (!this.b.isClosed()) {
                r1.j();
            }
        } catch (Exception e) {
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                a.c().log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
        } finally {
            a.a(outputStream);
            a.a(this.a);
            a.a(this.b);
            this.c.f.b(this);
        }
    }

    public a$c(a aVar, InputStream inputStream, Socket socket) {
        this.c = aVar;
        this.a = inputStream;
        this.b = socket;
    }
}
