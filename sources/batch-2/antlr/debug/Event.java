package antlr.debug;

import java.util.EventObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class Event extends EventObject {
    private int type;

    public Event(Object obj) {
        super(obj);
    }

    public Event(Object obj, int i) {
        super(obj);
        setType(i);
    }

    public int getType() {
        return this.type;
    }

    void setType(int i) {
        this.type = i;
    }

    void setValues(int i) {
        setType(i);
    }
}
