package ld;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a$o implements Closeable {
    private c a;
    private String b;
    private InputStream c;
    private long d;
    private final Map<String, String> e = new a();
    private final Map<String, String> f = new HashMap();
    private a$n g;
    private boolean h;
    private boolean i;
    private boolean j;

    class a extends HashMap<String, String> {
        a() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String put(String str, String str2) {
            a$o.this.f.put(str == null ? str : str.toLowerCase(), str2);
            return (String) super.put(str, str2);
        }
    }

    private static class b extends FilterOutputStream {
        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            write(new byte[]{(byte) i}, 0, 1);
        }

        public void a() throws IOException {
            ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            write(bArr, 0, bArr.length);
        }

        public b(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (i2 == 0) {
                return;
            }
            ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
            ((FilterOutputStream) this).out.write(bArr, i, i2);
            ((FilterOutputStream) this).out.write("\r\n".getBytes());
        }
    }

    public interface c {
        String getDescription();
    }

    public enum d implements c {
        SWITCH_PROTOCOL(101, "Switching Protocols"),
        OK(200, "OK"),
        CREATED(201, "Created"),
        ACCEPTED(202, "Accepted"),
        NO_CONTENT(204, "No Content"),
        PARTIAL_CONTENT(206, "Partial Content"),
        MULTI_STATUS(207, "Multi-Status"),
        REDIRECT(301, "Moved Permanently"),
        FOUND(302, "Found"),
        REDIRECT_SEE_OTHER(303, "See Other"),
        NOT_MODIFIED(304, "Not Modified"),
        TEMPORARY_REDIRECT(307, "Temporary Redirect"),
        BAD_REQUEST(400, "Bad Request"),
        UNAUTHORIZED(401, "Unauthorized"),
        FORBIDDEN(403, "Forbidden"),
        NOT_FOUND(404, "Not Found"),
        METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
        NOT_ACCEPTABLE(406, "Not Acceptable"),
        REQUEST_TIMEOUT(408, "Request Timeout"),
        CONFLICT(409, "Conflict"),
        GONE(410, "Gone"),
        LENGTH_REQUIRED(411, "Length Required"),
        PRECONDITION_FAILED(412, "Precondition Failed"),
        PAYLOAD_TOO_LARGE(413, "Payload Too Large"),
        UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
        RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
        EXPECTATION_FAILED(417, "Expectation Failed"),
        TOO_MANY_REQUESTS(429, "Too Many Requests"),
        INTERNAL_ERROR(500, "Internal Server Error"),
        NOT_IMPLEMENTED(501, "Not Implemented"),
        SERVICE_UNAVAILABLE(503, "Service Unavailable"),
        UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");

        private final int a;
        private final String b;

        @Override // ld.a$o.c
        public String getDescription() {
            return "" + this.a + " " + this.b;
        }

        d(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    private void q(OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[(int) 16384];
        boolean z = j == -1;
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            int i = this.c.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
            if (i <= 0) {
                return;
            }
            outputStream.write(bArr, 0, i);
            if (!z) {
                j -= (long) i;
            }
        }
    }

    private void r(OutputStream outputStream, long j) throws IOException {
        if (!this.i) {
            q(outputStream, j);
            return;
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        q(gZIPOutputStream, -1L);
        gZIPOutputStream.finish();
    }

    private void w(OutputStream outputStream, long j) throws IOException {
        if (this.g == a$n.HEAD || !this.h) {
            r(outputStream, j);
            return;
        }
        b bVar = new b(outputStream);
        r(bVar, -1L);
        bVar.a();
    }

    public void C(boolean z) {
        this.h = z;
    }

    public void E(boolean z) {
        this.i = z;
    }

    public void O(boolean z) {
        this.j = z;
    }

    public void P(a$n a_n) {
        this.g = a_n;
    }

    public void b(String str, String str2) {
        this.e.put(str, str2);
    }

    public String c(String str) {
        return this.f.get(str.toLowerCase());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public String d() {
        return this.b;
    }

    public boolean g() {
        return "close".equals(c("connection"));
    }

    protected void n(OutputStream outputStream) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            if (this.a == null) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new a$d(this.b).e())), false);
            printWriter.append("HTTP/1.1 ").append((CharSequence) this.a.getDescription()).append(" \r\n");
            String str = this.b;
            if (str != null) {
                j(printWriter, "Content-Type", str);
            }
            if (c("date") == null) {
                j(printWriter, "Date", simpleDateFormat.format(new Date()));
            }
            for (Map.Entry<String, String> entry : this.e.entrySet()) {
                j(printWriter, entry.getKey(), entry.getValue());
            }
            if (c("connection") == null) {
                j(printWriter, "Connection", this.j ? "keep-alive" : "close");
            }
            if (c("content-length") != null) {
                this.i = false;
            }
            if (this.i) {
                j(printWriter, "Content-Encoding", "gzip");
                C(true);
            }
            long jX = this.c != null ? this.d : 0L;
            if (this.g != a$n.HEAD && this.h) {
                j(printWriter, "Transfer-Encoding", "chunked");
            } else if (!this.i) {
                jX = x(printWriter, jX);
            }
            printWriter.append("\r\n");
            printWriter.flush();
            w(outputStream, jX);
            outputStream.flush();
            ld.a.a(this.c);
        } catch (IOException e) {
            ld.a.c().log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    protected long x(PrintWriter printWriter, long j) {
        String strC = c("content-length");
        if (strC != null) {
            try {
                j = Long.parseLong(strC);
            } catch (NumberFormatException unused) {
                ld.a.c().severe("content-length was no number " + strC);
            }
        }
        printWriter.print("Content-Length: " + j + "\r\n");
        return j;
    }

    protected a$o(c cVar, String str, InputStream inputStream, long j) {
        this.a = cVar;
        this.b = str;
        if (inputStream == null) {
            this.c = new ByteArrayInputStream(new byte[0]);
            this.d = 0L;
        } else {
            this.c = inputStream;
            this.d = j;
        }
        this.h = this.d < 0;
        this.j = true;
    }

    protected void j(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }
}
