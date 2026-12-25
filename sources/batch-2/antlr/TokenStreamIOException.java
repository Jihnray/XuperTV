package antlr;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TokenStreamIOException extends TokenStreamException {

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    public IOException f205io;

    public TokenStreamIOException(IOException iOException) {
        super(iOException.getMessage());
        this.f205io = iOException;
    }
}
