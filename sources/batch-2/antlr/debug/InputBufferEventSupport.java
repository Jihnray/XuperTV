package antlr.debug;

import java.util.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class InputBufferEventSupport {
    protected static final int CONSUME = 0;
    protected static final int LA = 1;
    protected static final int MARK = 2;
    protected static final int REWIND = 3;
    private InputBufferEvent inputBufferEvent;
    private Vector inputBufferListeners;
    private Object source;

    public void fireEvents(int i, Vector vector) {
        synchronized (this) {
            try {
                if (vector == null) {
                    return;
                }
                Vector vector2 = (Vector) vector.clone();
                if (vector2 != null) {
                    for (int i2 = 0; i2 < vector2.size(); i2++) {
                        fireEvent(i, (ListenerBase) vector2.elementAt(i2));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void refresh(Vector vector) {
        Vector vector2;
        synchronized (vector) {
            vector2 = (Vector) vector.clone();
        }
        if (vector2 != null) {
            for (int i = 0; i < vector2.size(); i++) {
                ((ListenerBase) vector2.elementAt(i)).refresh();
            }
        }
    }

    public void addInputBufferListener(InputBufferListener inputBufferListener) {
        if (this.inputBufferListeners == null) {
            this.inputBufferListeners = new Vector();
        }
        this.inputBufferListeners.addElement(inputBufferListener);
    }

    public void fireConsume(char c9) {
        this.inputBufferEvent.setValues(0, c9, 0);
        fireEvents(0, this.inputBufferListeners);
    }

    public void fireEvent(int i, ListenerBase listenerBase) {
        if (i == 0) {
            ((InputBufferListener) listenerBase).inputBufferConsume(this.inputBufferEvent);
            return;
        }
        if (i == 1) {
            ((InputBufferListener) listenerBase).inputBufferLA(this.inputBufferEvent);
            return;
        }
        if (i == 2) {
            ((InputBufferListener) listenerBase).inputBufferMark(this.inputBufferEvent);
            return;
        }
        if (i == 3) {
            ((InputBufferListener) listenerBase).inputBufferRewind(this.inputBufferEvent);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("bad type ");
        stringBuffer.append(i);
        stringBuffer.append(" for fireEvent()");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public void fireLA(char c9, int i) {
        this.inputBufferEvent.setValues(1, c9, i);
        fireEvents(1, this.inputBufferListeners);
    }

    public void fireMark(int i) {
        this.inputBufferEvent.setValues(2, ' ', i);
        fireEvents(2, this.inputBufferListeners);
    }

    public void fireRewind(int i) {
        this.inputBufferEvent.setValues(3, ' ', i);
        fireEvents(3, this.inputBufferListeners);
    }

    public Vector getInputBufferListeners() {
        return this.inputBufferListeners;
    }

    public void refreshListeners() {
        refresh(this.inputBufferListeners);
    }

    public void removeInputBufferListener(InputBufferListener inputBufferListener) {
        Vector vector = this.inputBufferListeners;
        if (vector != null) {
            vector.removeElement(inputBufferListener);
        }
    }

    public InputBufferEventSupport(Object obj) {
        this.inputBufferEvent = new InputBufferEvent(obj);
        this.source = obj;
    }
}
