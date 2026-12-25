package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RemoteActionCompatParcelizer {
    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f1141a, 1);
        aVar.D(remoteActionCompat.f1142b, 2);
        aVar.D(remoteActionCompat.f1143c, 3);
        aVar.H(remoteActionCompat.f1144d, 4);
        aVar.z(remoteActionCompat.e, 5);
        aVar.z(remoteActionCompat.f1145f, 6);
    }

    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1141a = (IconCompat) aVar.v(remoteActionCompat.f1141a, 1);
        remoteActionCompat.f1142b = aVar.l(remoteActionCompat.f1142b, 2);
        remoteActionCompat.f1143c = aVar.l(remoteActionCompat.f1143c, 3);
        remoteActionCompat.f1144d = (PendingIntent) aVar.r(remoteActionCompat.f1144d, 4);
        remoteActionCompat.e = aVar.h(remoteActionCompat.e, 5);
        remoteActionCompat.f1145f = aVar.h(remoteActionCompat.f1145f, 6);
        return remoteActionCompat;
    }
}
