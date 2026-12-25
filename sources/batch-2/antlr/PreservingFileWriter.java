package antlr;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PreservingFileWriter extends FileWriter {
    protected File target_file;
    protected File tmp_file;

    @Override // java.io.OutputStreamWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th;
        BufferedWriter bufferedWriter;
        BufferedReader bufferedReader;
        try {
            super.close();
            char[] cArr = new char[1024];
            try {
                if (this.target_file.length() == this.tmp_file.length()) {
                    char[] cArr2 = new char[1024];
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.tmp_file));
                    BufferedReader bufferedReader3 = new BufferedReader(new FileReader(this.target_file));
                    boolean z = true;
                    while (z) {
                        int i = bufferedReader2.read(cArr, 0, 1024);
                        if (i != bufferedReader3.read(cArr2, 0, 1024)) {
                            z = false;
                            break;
                        }
                        if (i == -1) {
                            break;
                        }
                        for (int i2 = 0; i2 < i; i2++) {
                            if (cArr[i2] != cArr2[i2]) {
                                z = false;
                                break;
                            }
                        }
                    }
                    bufferedReader2.close();
                    bufferedReader3.close();
                    if (z) {
                        File file = this.tmp_file;
                        if (file == null || !file.exists()) {
                            return;
                        }
                        this.tmp_file.delete();
                        this.tmp_file = null;
                        return;
                    }
                }
                bufferedReader = new BufferedReader(new FileReader(this.tmp_file));
                bufferedWriter = new BufferedWriter(new FileWriter(this.target_file));
                while (true) {
                    try {
                        int i3 = bufferedReader.read(cArr, 0, 1024);
                        if (i3 == -1) {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        } else {
                            bufferedWriter.write(cArr, 0, i3);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException unused3) {
                            }
                        }
                        File file2 = this.tmp_file;
                        if (file2 == null || !file2.exists()) {
                            throw th;
                        }
                        this.tmp_file.delete();
                        this.tmp_file = null;
                        throw th;
                    }
                }
                bufferedReader.close();
                try {
                    bufferedWriter.close();
                } catch (IOException unused4) {
                }
                File file3 = this.tmp_file;
                if (file3 == null || !file3.exists()) {
                    return;
                }
                this.tmp_file.delete();
                this.tmp_file = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedWriter = null;
            bufferedReader = null;
        }
    }

    public PreservingFileWriter(String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".antlr.tmp");
        super(stringBuffer.toString());
        File file = new File(str);
        this.target_file = file;
        String parent = file.getParent();
        if (parent != null) {
            File file2 = new File(parent);
            if (!file2.exists()) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("destination directory of '");
                stringBuffer2.append(str);
                stringBuffer2.append("' doesn't exist");
                throw new IOException(stringBuffer2.toString());
            }
            if (!file2.canWrite()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("destination directory of '");
                stringBuffer3.append(str);
                stringBuffer3.append("' isn't writeable");
                throw new IOException(stringBuffer3.toString());
            }
        }
        if (!this.target_file.exists() || this.target_file.canWrite()) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(str);
            stringBuffer4.append(".antlr.tmp");
            this.tmp_file = new File(stringBuffer4.toString());
            return;
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("cannot write to '");
        stringBuffer5.append(str);
        stringBuffer5.append("'");
        throw new IOException(stringBuffer5.toString());
    }
}
