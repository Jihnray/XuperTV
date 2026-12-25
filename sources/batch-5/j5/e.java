package j5;

import e5.p;
import g5.a0;
import g5.b0;
import h5.g;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import l5.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private static final Charset d = Charset.forName("UTF-8");
    private static final int e = 15;
    private static final g f = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Comparator<? super File> f179g = new Comparator() { // from class: j5.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e.u((File) obj, (File) obj2);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FilenameFilter f180h = new FilenameFilter() { // from class: j5.d
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return e.v(file, str);
        }
    };
    private final AtomicInteger a = new AtomicInteger(0);
    private final f b;
    private final i c;

    private static long h(long j2) {
        return j2 * 1000;
    }

    private static String o(String str) {
        return str.substring(0, e);
    }

    private static String A(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i8 = fileInputStream.read(bArr);
                if (i8 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), d);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i8);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void B(File file, a0.d dVar, String str) {
        try {
            g gVar = f;
            F(this.b.g(str), gVar.E(gVar.D(A(file)).m(dVar)));
        } catch (IOException e2) {
            b5.f.f().l("Could not synthesize final native report file for " + file, e2);
        }
    }

    private void C(String str, long j2) {
        boolean z;
        List<File> listP = this.b.p(str, f180h);
        if (listP.isEmpty()) {
            b5.f.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listP.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(f.g(A(next)));
                    if (z || s(next.getName())) {
                        z = true;
                    }
                } catch (IOException e2) {
                    b5.f.f().l("Could not add event to report for " + next, e2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            D(this.b.o(str, "report"), arrayList, j2, z, f5.i.j(str, this.b));
            return;
        }
        b5.f.f().k("Could not parse event files for session " + str);
    }

    private void D(File file, List<a0.e.d> list, long j2, boolean z, String str) {
        try {
            g gVar = f;
            a0 a0VarL = gVar.D(A(file)).n(j2, z, str).l(b0.e(list));
            a0.e eVarJ = a0VarL.j();
            if (eVarJ == null) {
                return;
            }
            F(z ? this.b.j(eVarJ.h()) : this.b.l(eVarJ.h()), gVar.E(a0VarL));
        } catch (IOException e2) {
            b5.f.f().l("Could not synthesize final report file for " + file, e2);
        }
    }

    private int E(String str, int i8) {
        List<File> listP = this.b.p(str, new FilenameFilter() { // from class: j5.a
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.t(file, str2);
            }
        });
        Collections.sort(listP, new Comparator() { // from class: j5.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.x((File) obj, (File) obj2);
            }
        });
        return f(listP, i8);
    }

    private static void F(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void G(File file, String str, long j2) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j2));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SortedSet<String> e(String str) {
        this.b.b();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() <= 8) {
            return sortedSetP;
        }
        while (sortedSetP.size() > 8) {
            String strLast = sortedSetP.last();
            b5.f.f().b("Removing session over cap: " + strLast);
            this.b.c(strLast);
            sortedSetP.remove(strLast);
        }
        return sortedSetP;
    }

    private void g() {
        int i8 = this.c.b().a.b;
        List<File> listN = n();
        int size = listN.size();
        if (size <= i8) {
            return;
        }
        Iterator<File> it = listN.subList(i8, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static String m(int i8, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i8)) + (z ? "_" : "");
    }

    private List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.k());
        arrayList.addAll(this.b.h());
        Comparator<? super File> comparator = f179g;
        Collections.sort(arrayList, comparator);
        List<File> listM = this.b.m();
        Collections.sort(listM, comparator);
        arrayList.addAll(listM);
        return arrayList;
    }

    private static boolean s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean v(File file, String str) {
        return str.startsWith("event");
    }

    public void i() {
        j(this.b.m());
        j(this.b.k());
        j(this.b.h());
    }

    public void l(String str, a0.d dVar) {
        File fileO = this.b.o(str, "report");
        b5.f.f().b("Writing native session report for " + str + " to file: " + fileO);
        B(fileO, dVar, str);
    }

    public SortedSet<String> p() {
        return new TreeSet(this.b.d()).descendingSet();
    }

    public long q(String str) {
        return this.b.o(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.b.m().isEmpty() && this.b.k().isEmpty() && this.b.h().isEmpty()) ? false : true;
    }

    public void y(a0.e.d dVar, String str, boolean z) {
        int i8 = this.c.b().a.a;
        try {
            F(this.b.o(str, m(this.a.getAndIncrement(), z)), f.h(dVar));
        } catch (IOException e2) {
            b5.f.f().l("Could not persist event for session " + str, e2);
        }
        E(str, i8);
    }

    public e(f fVar, i iVar) {
        this.b = fVar;
        this.c = iVar;
    }

    private static int f(List<File> list, int i8) {
        int size = list.size();
        for (File file : list) {
            if (size <= i8) {
                return size;
            }
            f.s(file);
            size--;
        }
        return size;
    }

    private void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int u(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int x(File file, File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    public void k(String str, long j2) {
        for (String str2 : e(str)) {
            b5.f.f().i("Finalizing report for session " + str2);
            C(str2, j2);
            this.b.c(str2);
        }
        g();
    }

    public List<p> w() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(p.a(f.D(A(file)), file.getName(), file));
            } catch (IOException e2) {
                b5.f.f().l("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void z(a0 a0Var) {
        a0.e eVarJ = a0Var.j();
        if (eVarJ == null) {
            b5.f.f().b("Could not get session for report");
            return;
        }
        String strH = eVarJ.h();
        try {
            F(this.b.o(strH, "report"), f.E(a0Var));
            G(this.b.o(strH, "start-time"), "", eVarJ.k());
        } catch (IOException e2) {
            b5.f.f().c("Could not persist report for session " + strH, e2);
        }
    }
}
