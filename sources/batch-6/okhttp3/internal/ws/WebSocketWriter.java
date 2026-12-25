package okhttp3.internal.ws;

import java.io.IOException;
import java.util.Random;
import okio.c;
import okio.d;
import okio.f;
import okio.r;
import okio.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class WebSocketWriter {
    boolean activeWriter;
    final c buffer = new c();
    final FrameSink frameSink = new FrameSink();
    final boolean isClient;
    private final c.C0010c maskCursor;
    private final byte[] maskKey;
    final Random random;
    final d sink;
    final c sinkBuffer;
    boolean writerClosed;

    final class FrameSink implements r {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;

        FrameSink() {
        }

        @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.m0(), this.isFirstFrame, true);
            this.closed = true;
            WebSocketWriter.this.activeWriter = false;
        }

        @Override // okio.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.m0(), this.isFirstFrame, false);
            this.isFirstFrame = false;
        }

        @Override // okio.r
        public t timeout() {
            return WebSocketWriter.this.sink.timeout();
        }

        @Override // okio.r
        public void write(c cVar, long j) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter.this.buffer.write(cVar, j);
            boolean z = this.isFirstFrame && this.contentLength != -1 && WebSocketWriter.this.buffer.m0() > this.contentLength - 8192;
            long jC = WebSocketWriter.this.buffer.c();
            if (jC <= 0 || z) {
                return;
            }
            WebSocketWriter.this.writeMessageFrame(this.formatOpcode, jC, this.isFirstFrame, false);
            this.isFirstFrame = false;
        }
    }

    private void writeControlFrame(int i, f fVar) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int iV = fVar.v();
        if (iV > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.sinkBuffer.u(i | 128);
        if (this.isClient) {
            this.sinkBuffer.u(iV | 128);
            this.random.nextBytes(this.maskKey);
            this.sinkBuffer.T(this.maskKey);
            if (iV > 0) {
                long jM0 = this.sinkBuffer.m0();
                this.sinkBuffer.U(fVar);
                this.sinkBuffer.Z(this.maskCursor);
                this.maskCursor.b(jM0);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.u(iV);
            this.sinkBuffer.U(fVar);
        }
        this.sink.flush();
    }

    r newMessageSink(int i, long j) {
        if (this.activeWriter) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.activeWriter = true;
        FrameSink frameSink = this.frameSink;
        frameSink.formatOpcode = i;
        frameSink.contentLength = j;
        frameSink.isFirstFrame = true;
        frameSink.closed = false;
        return frameSink;
    }

    void writeClose(int i, f fVar) {
        f fVarA0 = f.e;
        if (i != 0 || fVar != null) {
            if (i != 0) {
                WebSocketProtocol.validateCloseCode(i);
            }
            c cVar = new c();
            cVar.m(i);
            if (fVar != null) {
                cVar.U(fVar);
            }
            fVarA0 = cVar.a0();
        }
        try {
            writeControlFrame(8, fVarA0);
        } finally {
            this.writerClosed = true;
        }
    }

    void writeMessageFrame(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        this.sinkBuffer.u(i);
        int i2 = this.isClient ? 128 : 0;
        if (j <= 125) {
            this.sinkBuffer.u(((int) j) | i2);
        } else if (j <= 65535) {
            this.sinkBuffer.u(i2 | 126);
            this.sinkBuffer.m((int) j);
        } else {
            this.sinkBuffer.u(i2 | 127);
            this.sinkBuffer.x0(j);
        }
        if (this.isClient) {
            this.random.nextBytes(this.maskKey);
            this.sinkBuffer.T(this.maskKey);
            if (j > 0) {
                long jM0 = this.sinkBuffer.m0();
                this.sinkBuffer.write(this.buffer, j);
                this.sinkBuffer.Z(this.maskCursor);
                this.maskCursor.b(jM0);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.write(this.buffer, j);
        }
        this.sink.l();
    }

    void writePing(f fVar) throws IOException {
        writeControlFrame(9, fVar);
    }

    void writePong(f fVar) throws IOException {
        writeControlFrame(10, fVar);
    }

    WebSocketWriter(boolean z, d dVar, Random random) {
        byte[] bArr;
        if (dVar != null) {
            if (random != null) {
                this.isClient = z;
                this.sink = dVar;
                this.sinkBuffer = dVar.e();
                this.random = random;
                if (z) {
                    bArr = new byte[4];
                } else {
                    bArr = null;
                }
                this.maskKey = bArr;
                this.maskCursor = z ? new c.C0010c() : null;
                return;
            }
            throw new NullPointerException("random == null");
        }
        throw new NullPointerException("sink == null");
    }
}
