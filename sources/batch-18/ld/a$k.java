package ld;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a$k implements a$u {
    final /* synthetic */ a a;

    private a$k(a aVar) {
        this.a = aVar;
    }

    @Override // ld.a$u
    public a$t a() {
        return new a$t() { // from class: ld.a$j
            private final File a;
            private final List<a$s> b;

            @Override // ld.a$t
            public a$s a(String str) {
                a$s a_s = new a$s(this.a) { // from class: ld.a$i
                    private final File a;
                    private final OutputStream b;

                    @Override // ld.a$s
                    public void delete() throws Exception {
                        a.a(this.b);
                        if (this.a.delete()) {
                            return;
                        }
                        throw new Exception("could not delete temporary file: " + this.a.getAbsolutePath());
                    }

                    @Override // ld.a$s
                    public String getName() {
                        return this.a.getAbsolutePath();
                    }

                    {
                        File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
                        this.a = fileCreateTempFile;
                        this.b = new FileOutputStream(fileCreateTempFile);
                    }
                };
                this.b.add(a_s);
                return a_s;
            }

            @Override // ld.a$t
            public void clear() {
                Iterator<a$s> it = this.b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().delete();
                    } catch (Exception e) {
                        a.c().log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                this.b.clear();
            }

            {
                File file = new File(System.getProperty("java.io.tmpdir"));
                this.a = file;
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
            }
        };
    }
}
