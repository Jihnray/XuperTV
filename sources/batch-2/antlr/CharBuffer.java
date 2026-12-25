package antlr;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CharBuffer extends InputBuffer {
    transient Reader input;

    public CharBuffer(Reader reader) {
        this.input = reader;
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
