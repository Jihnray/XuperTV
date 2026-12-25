package antlr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ByteBuffer extends InputBuffer {
    transient InputStream input;

    public ByteBuffer(InputStream inputStream) {
        this.input = inputStream;
    }

    @Override // antlr.InputBuffer
    public void fill(int i) throws CharStreamIOException {
        try {
            syncConsume();
            while (true) {
                CharQueue charQueue = this.queue;
                if (charQueue.nbrEntries < this.markerOffset + i) {
                    charQueue.append((char) this.input.read());
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            throw new CharStreamIOException(e);
        }
    }
}
