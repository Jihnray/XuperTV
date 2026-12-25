package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TokenBuffer {
    protected TokenStream input;
    int nMarkers = 0;
    int markerOffset = 0;
    int numToConsume = 0;
    TokenQueue queue = new TokenQueue(1);

    public final void reset() {
        this.nMarkers = 0;
        this.markerOffset = 0;
        this.numToConsume = 0;
        this.queue.reset();
    }

    private final void syncConsume() {
        while (this.numToConsume > 0) {
            if (this.nMarkers > 0) {
                this.markerOffset++;
            } else {
                this.queue.removeFirst();
            }
            this.numToConsume--;
        }
    }

    public final void consume() {
        this.numToConsume++;
    }

    public TokenStream getInput() {
        return this.input;
    }

    public TokenBuffer(TokenStream tokenStream) {
        this.input = tokenStream;
    }

    private final void fill(int i) {
        syncConsume();
        while (true) {
            TokenQueue tokenQueue = this.queue;
            if (tokenQueue.nbrEntries < this.markerOffset + i) {
                tokenQueue.append(this.input.nextToken());
            } else {
                return;
            }
        }
    }

    public final int LA(int i) {
        fill(i);
        return this.queue.elementAt((this.markerOffset + i) - 1).type;
    }

    public final Token LT(int i) {
        fill(i);
        return this.queue.elementAt((this.markerOffset + i) - 1);
    }

    public final int mark() {
        syncConsume();
        this.nMarkers++;
        return this.markerOffset;
    }

    public final void rewind(int i) {
        syncConsume();
        this.markerOffset = i;
        this.nMarkers--;
    }
}
