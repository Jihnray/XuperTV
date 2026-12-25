package org.xutils.http.body;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import me.jessyan.autosize.BuildConfig;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.KeyValue;
import org.xutils.http.BaseParams;
import org.xutils.http.ProgressHandler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MultipartBody implements ProgressBody {
    private static byte[] BOUNDARY_PREFIX_BYTES = "--------7da3d81520810".getBytes();
    private static byte[] END_BYTES = "\r\n".getBytes();
    private static byte[] TWO_DASHES_BYTES = "--".getBytes();
    private byte[] boundaryPostfixBytes;
    private ProgressHandler callBackHandler;
    private String charset;
    private String contentType;
    private long current = 0L;
    private List<KeyValue> multipartParams;
    private long total;

    private class a extends OutputStream {
        final AtomicLong a = new AtomicLong(0L);

        @Override // java.io.OutputStream
        public void write(int i) {
            if (this.a.get() == -1) {
                return;
            }
            this.a.incrementAndGet();
        }

        public a() {
        }

        public void a(File file) {
            if (this.a.get() == -1) {
                return;
            }
            this.a.addAndGet(file.length());
        }

        public void b(InputStream inputStream) {
            if (this.a.get() == -1) {
                return;
            }
            long inputStreamLength = InputStreamBody.getInputStreamLength(inputStream);
            if (inputStreamLength > 0) {
                this.a.addAndGet(inputStreamLength);
            } else {
                this.a.set(-1L);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            if (this.a.get() == -1) {
                return;
            }
            this.a.addAndGet(bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            if (this.a.get() == -1) {
                return;
            }
            this.a.addAndGet(i2);
        }
    }

    private static byte[] buildContentDisposition(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("Content-Disposition: form-data");
        sb.append("; name=\"");
        sb.append(str.replace("\"", "\\\""));
        sb.append("\"");
        if (!TextUtils.isEmpty(str2)) {
            sb.append("; filename=\"");
            sb.append(str2.replace("\"", "\\\""));
            sb.append("\"");
        }
        return sb.toString().getBytes(str3);
    }

    private static byte[] buildContentType(Object obj, String str, String str2) {
        String strReplaceFirst;
        StringBuilder sb = new StringBuilder("Content-Type: ");
        if (!TextUtils.isEmpty(str)) {
            strReplaceFirst = str.replaceFirst("\\/jpg$", "/jpeg");
        } else if (obj instanceof String) {
            strReplaceFirst = "text/plain; charset=" + str2;
        } else {
            strReplaceFirst = "application/octet-stream";
        }
        sb.append(strReplaceFirst);
        return sb.toString().getBytes(str2);
    }

    private void writeEntry(OutputStream outputStream, KeyValue keyValue) throws IOException {
        String name;
        String fileContentType;
        String str = keyValue.key;
        Object obj = keyValue.value;
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        writeLine(outputStream, TWO_DASHES_BYTES, BOUNDARY_PREFIX_BYTES, this.boundaryPostfixBytes);
        if (keyValue instanceof BaseParams.BodyItemWrapper) {
            BaseParams.BodyItemWrapper bodyItemWrapper = (BaseParams.BodyItemWrapper) keyValue;
            name = bodyItemWrapper.fileName;
            fileContentType = bodyItemWrapper.contentType;
        } else {
            name = BuildConfig.FLAVOR;
            fileContentType = null;
        }
        if (obj instanceof File) {
            File file = (File) obj;
            if (TextUtils.isEmpty(name)) {
                name = file.getName();
            }
            if (TextUtils.isEmpty(fileContentType)) {
                fileContentType = FileBody.getFileContentType(file);
            }
            writeLine(outputStream, buildContentDisposition(str, name, this.charset));
            writeLine(outputStream, buildContentType(obj, fileContentType, this.charset));
            writeLine(outputStream, new byte[0][]);
            writeFile(outputStream, file);
            writeLine(outputStream, new byte[0][]);
            return;
        }
        writeLine(outputStream, buildContentDisposition(str, name, this.charset));
        writeLine(outputStream, buildContentType(obj, fileContentType, this.charset));
        writeLine(outputStream, new byte[0][]);
        if (obj instanceof InputStream) {
            writeStreamAndCloseIn(outputStream, (InputStream) obj);
            writeLine(outputStream, new byte[0][]);
            return;
        }
        byte[] bytes = obj instanceof byte[] ? (byte[]) obj : keyValue.getValueStrOrEmpty().getBytes(this.charset);
        writeLine(outputStream, bytes);
        long length = this.current + ((long) bytes.length);
        this.current = length;
        ProgressHandler progressHandler = this.callBackHandler;
        if (progressHandler != null && !progressHandler.updateProgress(this.total, length, false)) {
            throw new Callback.CancelledException("upload stopped!");
        }
    }

    private void writeFile(OutputStream outputStream, File file) {
        if (outputStream instanceof a) {
            ((a) outputStream).a(file);
        } else {
            writeStreamAndCloseIn(outputStream, new FileInputStream(file));
        }
    }

    private void writeLine(OutputStream outputStream, byte[]... bArr) throws IOException {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                outputStream.write(bArr2);
            }
        }
        outputStream.write(END_BYTES);
    }

    private void writeStreamAndCloseIn(OutputStream outputStream, InputStream inputStream) {
        if (outputStream instanceof a) {
            ((a) outputStream).b(inputStream);
            return;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i < 0) {
                    return;
                }
                outputStream.write(bArr, 0, i);
                long j = this.current + ((long) i);
                this.current = j;
                ProgressHandler progressHandler = this.callBackHandler;
                if (progressHandler != null && !progressHandler.updateProgress(this.total, j, false)) {
                    throw new Callback.CancelledException("upload stopped!");
                }
            }
        } finally {
            IOUtil.closeQuietly(inputStream);
        }
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.total;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return this.contentType;
    }

    @Override // org.xutils.http.body.ProgressBody
    public void setProgressHandler(ProgressHandler progressHandler) {
        this.callBackHandler = progressHandler;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        ProgressHandler progressHandler = this.callBackHandler;
        if (progressHandler != null && !progressHandler.updateProgress(this.total, this.current, true)) {
            throw new Callback.CancelledException("upload stopped!");
        }
        Iterator<KeyValue> it = this.multipartParams.iterator();
        while (it.hasNext()) {
            writeEntry(outputStream, it.next());
        }
        byte[] bArr = TWO_DASHES_BYTES;
        writeLine(outputStream, bArr, BOUNDARY_PREFIX_BYTES, this.boundaryPostfixBytes, bArr);
        outputStream.flush();
        ProgressHandler progressHandler2 = this.callBackHandler;
        if (progressHandler2 != null) {
            progressHandler2.updateProgress(this.total, this.current, true);
        }
    }

    public MultipartBody(List<KeyValue> list, String str) {
        this.charset = "UTF-8";
        this.total = 0L;
        if (!TextUtils.isEmpty(str)) {
            this.charset = str;
        }
        this.multipartParams = list;
        generateContentType();
        a aVar = new a();
        try {
            writeTo(aVar);
            this.total = aVar.a.get();
        } catch (IOException unused) {
            this.total = -1L;
        }
    }

    private void generateContentType() {
        String hexString = Double.toHexString(Math.random() * 65535.0d);
        this.boundaryPostfixBytes = hexString.getBytes();
        this.contentType = "multipart/form-data; boundary=" + new String(BOUNDARY_PREFIX_BYTES) + hexString;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.contentType = "multipart/" + str + this.contentType.substring(this.contentType.indexOf(";"));
    }
}
