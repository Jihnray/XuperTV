package antlr.debug;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class GuessingEvent extends Event {
    private int guessing;

    public GuessingEvent(Object obj) {
        super(obj);
    }

    public GuessingEvent(Object obj, int i) {
        super(obj, i);
    }

    public int getGuessing() {
        return this.guessing;
    }

    void setGuessing(int i) {
        this.guessing = i;
    }

    void setValues(int i, int i2) {
        super.setValues(i);
        setGuessing(i2);
    }
}
