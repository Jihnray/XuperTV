package q1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements k1.d<ByteBuffer> {
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public boolean a(ByteBuffer byteBuffer, File file, k1.h hVar) {
        try {
            f2.a.f(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
