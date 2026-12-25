package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r {
    private static final androidx.concurrent.futures.c<c> a = androidx.concurrent.futures.c.q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f55b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f56c = null;

    static class b {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f57b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f58c;
        final long d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f57b == bVar.f57b && this.f58c == bVar.f58c && this.a == bVar.a && this.d == bVar.d;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f57b), Long.valueOf(this.f58c), Integer.valueOf(this.a), Long.valueOf(this.d));
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        b(int i, int i2, long j, long j2) {
            this.a = i;
            this.f57b = i2;
            this.f58c = j;
            this.d = j2;
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.a);
                dataOutputStream.writeInt(this.f57b);
                dataOutputStream.writeLong(this.f58c);
                dataOutputStream.writeLong(this.d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    public static class c {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f59b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f60c;

        c(int i, boolean z, boolean z2) {
            this.a = i;
            this.f60c = z2;
            this.f59b = z;
        }
    }

    private static c b(int i, boolean z, boolean z2) {
        c cVar = new c(i, z, z2);
        f56c = cVar;
        a.o(cVar);
        return f56c;
    }

    static c c(Context context, boolean z) {
        b bVarA;
        int i;
        c cVar;
        c cVar2;
        if (!z && (cVar2 = f56c) != null) {
            return cVar2;
        }
        synchronized (f55b) {
            if (!z && (cVar = f56c) != null) {
                return cVar;
            }
            int i2 = Build.VERSION.SDK_INT;
            int i3 = 0;
            if (i2 >= 28 && i2 != 30) {
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                boolean z2 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z4 = file2.exists() && length2 > 0;
                try {
                    long jA = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarA = b.a(file3);
                        } catch (IOException unused) {
                            return b(131072, z2, z4);
                        }
                    } else {
                        bVarA = null;
                    }
                    if (bVarA != null && bVarA.f58c == jA && (i = bVarA.f57b) != 2) {
                        i3 = i;
                    } else if (z2) {
                        i3 = 1;
                    } else if (z4) {
                        i3 = 2;
                    }
                    if (z && z4 && i3 != 1) {
                        i3 = 2;
                    }
                    if (bVarA != null && bVarA.f57b == 2 && i3 == 1 && length < bVarA.d) {
                        i3 = 3;
                    }
                    b bVar = new b(1, i3, jA, length2);
                    if (bVarA == null || !bVarA.equals(bVar)) {
                        try {
                            bVar.b(file3);
                        } catch (IOException unused2) {
                            i3 = 196608;
                        }
                    }
                    return b(i3, z2, z4);
                } catch (PackageManager.NameNotFoundException unused3) {
                    return b(65536, z2, z4);
                }
            }
            return b(262144, false, false);
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return a.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }
}
