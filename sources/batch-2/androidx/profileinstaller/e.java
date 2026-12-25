package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private final AssetManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f44b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k.c f45c;
    private final File e;
    private final String f;
    private final String g;
    private final String h;
    private f[] j;
    private byte[] k;
    private boolean i = false;
    private final byte[] d = d();

    private e b(f[] fVarArr, byte[] bArr) {
        try {
            InputStream inputStreamH = h(this.a, this.h);
            if (inputStreamH == null) {
                if (inputStreamH != null) {
                    inputStreamH.close();
                }
                return null;
            }
            try {
                this.j = q.q(inputStreamH, q.o(inputStreamH, q.f54b), bArr, fVarArr);
                inputStreamH.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamH.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.f45c.b(9, e);
        } catch (IOException e2) {
            this.f45c.b(7, e2);
        } catch (IllegalStateException e3) {
            this.j = null;
            this.f45c.b(8, e3);
        }
    }

    private f[] j(InputStream inputStream) {
        try {
            try {
                try {
                    f[] fVarArrW = q.w(inputStream, q.o(inputStream, q.a), this.f);
                    try {
                        inputStream.close();
                        return fVarArrW;
                    } catch (IOException e) {
                        this.f45c.b(7, e);
                        return fVarArrW;
                    }
                } catch (Throwable th) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        this.f45c.b(7, e2);
                    }
                    throw th;
                }
            } catch (IOException e3) {
                this.f45c.b(7, e3);
                inputStream.close();
                return null;
            } catch (IllegalStateException e4) {
                this.f45c.b(8, e4);
                inputStream.close();
                return null;
            }
        } catch (IOException e5) {
            this.f45c.b(7, e5);
        }
    }

    private void c() {
        if (!this.i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24 || i > 33) {
            return null;
        }
        switch (i) {
            case 24:
            case 25:
                return s.e;
            case 26:
                return s.d;
            case 27:
                return s.f62c;
            case 28:
            case 29:
            case 30:
                return s.f61b;
            case 31:
            case 32:
            case 33:
                return s.a;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return h(assetManager, this.g);
        } catch (FileNotFoundException e) {
            this.f45c.b(6, e);
            return null;
        } catch (IOException e2) {
            this.f45c.b(7, e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i, Object obj) {
        this.f45c.b(i, obj);
    }

    private static boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24 || i > 33) {
            return false;
        }
        if (i != 24 && i != 25) {
            switch (i) {
                case 31:
                case 32:
                case 33:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private void l(final int i, final Object obj) {
        this.f44b.execute(new Runnable() { // from class: androidx.profileinstaller.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(i, obj);
            }
        });
    }

    public boolean e() {
        if (this.d == null) {
            l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (this.e.canWrite()) {
            this.i = true;
            return true;
        }
        l(4, null);
        return false;
    }

    public e m() {
        f[] fVarArr = this.j;
        byte[] bArr = this.d;
        if (fVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    q.E(byteArrayOutputStream, bArr);
                    if (!q.B(byteArrayOutputStream, bArr, fVarArr)) {
                        this.f45c.b(5, null);
                        this.j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                this.f45c.b(7, e);
            } catch (IllegalStateException e2) {
                this.f45c.b(8, e2);
            }
        }
        return this;
    }

    public boolean n() {
        byte[] bArr = this.k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.e);
                    try {
                        g.l(byteArrayInputStream, fileOutputStream);
                        l(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.k = null;
                        this.j = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.k = null;
                this.j = null;
                throw th5;
            }
        } catch (FileNotFoundException e) {
            l(6, e);
            this.k = null;
            this.j = null;
            return false;
        } catch (IOException e2) {
            l(7, e2);
            this.k = null;
            this.j = null;
            return false;
        }
    }

    public e(AssetManager assetManager, Executor executor, k.c cVar, String str, String str2, String str3, File file) {
        this.a = assetManager;
        this.f44b = executor;
        this.f45c = cVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.e = file;
    }

    private InputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f45c.a(5, null);
            }
            return null;
        }
    }

    public e i() {
        e eVarB;
        c();
        if (this.d == null) {
            return this;
        }
        InputStream inputStreamF = f(this.a);
        if (inputStreamF != null) {
            this.j = j(inputStreamF);
        }
        f[] fVarArr = this.j;
        if (fVarArr != null && k() && (eVarB = b(fVarArr, this.d)) != null) {
            return eVarB;
        }
        return this;
    }
}
