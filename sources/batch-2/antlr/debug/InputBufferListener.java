package antlr.debug;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface InputBufferListener extends ListenerBase {
    void inputBufferConsume(InputBufferEvent inputBufferEvent);

    void inputBufferLA(InputBufferEvent inputBufferEvent);

    void inputBufferMark(InputBufferEvent inputBufferEvent);

    void inputBufferRewind(InputBufferEvent inputBufferEvent);
}
