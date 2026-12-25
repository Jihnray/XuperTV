package h1;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements Closeable {
    private final File a;
    private final File b;
    private final File c;
    private final File d;
    private final int e;
    private long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f142g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f144i;
    private int k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f143h = 0L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f145j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f146l = 0L;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0027b(null));
    private final Callable<Void> n = new a();

    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            synchronized (b.this) {
                if (b.this.f144i == null) {
                    return null;
                }
                b.this.n0();
                if (b.this.Z()) {
                    b.this.k0();
                    b.this.k = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: h1.b$b, reason: collision with other inner class name */
    private static final class ThreadFactoryC0027b implements ThreadFactory {
        private ThreadFactoryC0027b() {
        }

        /* synthetic */ ThreadFactoryC0027b(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {
        private final d a;
        private final boolean[] b;
        private boolean c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        private c(d dVar) {
            this.a = dVar;
            this.b = dVar.e ? null : new boolean[b.this.f142g];
        }

        public void a() {
            b.this.x(this, false);
        }

        public void b() {
            if (this.c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            b.this.x(this, true);
            this.c = true;
        }

        public File f(int i8) {
            File fileK;
            synchronized (b.this) {
                if (this.a.f != this) {
                    throw new IllegalStateException();
                }
                if (!this.a.e) {
                    this.b[i8] = true;
                }
                fileK = this.a.k(i8);
                b.this.a.mkdirs();
            }
            return fileK;
        }
    }

    private final class d {
        private final String a;
        private final long[] b;
        File[] c;
        File[] d;
        private boolean e;
        private c f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f147g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != b.this.f142g) {
                throw m(strArr);
            }
            for (int i8 = 0; i8 < strArr.length; i8++) {
                try {
                    this.b[i8] = Long.parseLong(strArr[i8]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        private d(String str) {
            this.a = str;
            this.b = new long[b.this.f142g];
            this.c = new File[b.this.f142g];
            this.d = new File[b.this.f142g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i8 = 0; i8 < b.this.f142g; i8++) {
                sb.append(i8);
                this.c[i8] = new File(b.this.a, sb.toString());
                sb.append(".tmp");
                this.d[i8] = new File(b.this.a, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File j(int i8) {
            return this.c[i8];
        }

        public File k(int i8) {
            return this.d[i8];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j2 : this.b) {
                sb.append(' ');
                sb.append(j2);
            }
            return sb.toString();
        }
    }

    public final class e {
        private final String a;
        private final long b;
        private final long[] c;
        private final File[] d;

        /* synthetic */ e(b bVar, String str, long j2, File[] fileArr, long[] jArr, a aVar) {
            this(str, j2, fileArr, jArr);
        }

        private e(String str, long j2, File[] fileArr, long[] jArr) {
            this.a = str;
            this.b = j2;
            this.d = fileArr;
            this.c = jArr;
        }

        public File a(int i8) {
            return this.d[i8];
        }
    }

    private synchronized c P(String str, long j2) {
        r();
        d dVar = this.f145j.get(str);
        a aVar = null;
        if (j2 != -1 && (dVar == null || dVar.f147g != j2)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f145j.put(str, dVar);
        } else if (dVar.f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f = cVar;
        this.f144i.append((CharSequence) "DIRTY");
        this.f144i.append(' ');
        this.f144i.append((CharSequence) str);
        this.f144i.append('\n');
        V(this.f144i);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k0() {
        Writer writer = this.f144i;
        if (writer != null) {
            w(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), h1.d.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f142g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.f145j.values()) {
                if (dVar.f != null) {
                    bufferedWriter.write("DIRTY " + dVar.a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.a + dVar.l() + '\n');
                }
            }
            w(bufferedWriter);
            if (this.b.exists()) {
                m0(this.b, this.d, true);
            }
            m0(this.c, this.b, false);
            this.d.delete();
            this.f144i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), h1.d.a));
        } catch (Throwable th) {
            w(bufferedWriter);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x(c cVar, boolean z) {
        d dVar = cVar.a;
        if (dVar.f != cVar) {
            throw new IllegalStateException();
        }
        if (z && !dVar.e) {
            for (int i8 = 0; i8 < this.f142g; i8++) {
                if (!cVar.b[i8]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i8);
                }
                if (!dVar.k(i8).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i9 = 0; i9 < this.f142g; i9++) {
            File fileK = dVar.k(i9);
            if (!z) {
                E(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i9);
                fileK.renameTo(fileJ);
                long j2 = dVar.b[i9];
                long length = fileJ.length();
                dVar.b[i9] = length;
                this.f143h = (this.f143h - j2) + length;
            }
        }
        this.k++;
        dVar.f = null;
        if (dVar.e || z) {
            dVar.e = true;
            this.f144i.append((CharSequence) "CLEAN");
            this.f144i.append(' ');
            this.f144i.append((CharSequence) dVar.a);
            this.f144i.append((CharSequence) dVar.l());
            this.f144i.append('\n');
            if (z) {
                long j8 = this.f146l;
                this.f146l = 1 + j8;
                dVar.f147g = j8;
            }
        } else {
            this.f145j.remove(dVar.a);
            this.f144i.append((CharSequence) "REMOVE");
            this.f144i.append(' ');
            this.f144i.append((CharSequence) dVar.a);
            this.f144i.append('\n');
        }
        V(this.f144i);
        if (this.f143h > this.f || Z()) {
            this.m.submit(this.n);
        }
    }

    public synchronized e Y(String str) {
        r();
        d dVar = this.f145j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.k++;
        this.f144i.append((CharSequence) "READ");
        this.f144i.append(' ');
        this.f144i.append((CharSequence) str);
        this.f144i.append('\n');
        if (Z()) {
            this.m.submit(this.n);
        }
        return new e(this, str, dVar.f147g, dVar.c, dVar.b, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f144i == null) {
            return;
        }
        for (d dVar : new ArrayList(this.f145j.values())) {
            if (dVar.f != null) {
                dVar.f.a();
            }
        }
        n0();
        w(this.f144i);
        this.f144i = null;
    }

    public synchronized boolean l0(String str) {
        r();
        d dVar = this.f145j.get(str);
        if (dVar != null && dVar.f == null) {
            for (int i8 = 0; i8 < this.f142g; i8++) {
                File fileJ = dVar.j(i8);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.f143h -= dVar.b[i8];
                dVar.b[i8] = 0;
            }
            this.k++;
            this.f144i.append((CharSequence) "REMOVE");
            this.f144i.append(' ');
            this.f144i.append((CharSequence) str);
            this.f144i.append('\n');
            this.f145j.remove(str);
            if (Z()) {
                this.m.submit(this.n);
            }
            return true;
        }
        return false;
    }

    private b(File file, int i8, int i9, long j2) {
        this.a = file;
        this.e = i8;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f142g = i9;
        this.f = j2;
    }

    @TargetApi(26)
    private static void V(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Z() {
        int i8 = this.k;
        return i8 >= 2000 && i8 >= this.f145j.size();
    }

    public static b a0(File file, int i8, int i9, long j2) throws IOException {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m0(file2, file3, false);
            }
        }
        b bVar = new b(file, i8, i9, j2);
        if (bVar.b.exists()) {
            try {
                bVar.i0();
                bVar.h0();
                return bVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                bVar.C();
            }
        }
        file.mkdirs();
        b bVar2 = new b(file, i8, i9, j2);
        bVar2.k0();
        return bVar2;
    }

    private void h0() throws IOException {
        E(this.c);
        Iterator<d> it = this.f145j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i8 = 0;
            if (next.f == null) {
                while (i8 < this.f142g) {
                    this.f143h += next.b[i8];
                    i8++;
                }
            } else {
                next.f = null;
                while (i8 < this.f142g) {
                    E(next.j(i8));
                    E(next.k(i8));
                    i8++;
                }
                it.remove();
            }
        }
    }

    private void i0() {
        h1.c cVar = new h1.c(new FileInputStream(this.b), h1.d.a);
        try {
            String strD = cVar.d();
            String strD2 = cVar.d();
            String strD3 = cVar.d();
            String strD4 = cVar.d();
            String strD5 = cVar.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.e).equals(strD3) || !Integer.toString(this.f142g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i8 = 0;
            while (true) {
                try {
                    j0(cVar.d());
                    i8++;
                } catch (EOFException unused) {
                    this.k = i8 - this.f145j.size();
                    if (cVar.c()) {
                        k0();
                    } else {
                        this.f144i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), h1.d.a));
                    }
                    h1.d.a(cVar);
                    return;
                }
            }
        } catch (Throwable th) {
            h1.d.a(cVar);
            throw th;
        }
    }

    private void j0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i8 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i8);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i8);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f145j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i8, iIndexOf2);
        }
        d dVar = this.f145j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f145j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.e = true;
            dVar.f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private static void m0(File file, File file2, boolean z) throws IOException {
        if (z) {
            E(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        while (this.f143h > this.f) {
            l0(this.f145j.entrySet().iterator().next().getKey());
        }
    }

    private void r() {
        if (this.f144i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void w(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public c O(String str) {
        return P(str, -1L);
    }

    private static void E(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public void C() throws IOException {
        close();
        h1.d.b(this.a);
    }
}
