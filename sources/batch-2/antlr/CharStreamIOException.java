package antlr;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CharStreamIOException extends CharStreamException {

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    public IOException f204io;

    public CharStreamIOException(IOException iOException) {
        super(iOException.getMessage());
        this.f204io = iOException;
    }
}
