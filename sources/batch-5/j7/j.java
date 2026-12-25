package j7;

import com.titan.ranger.bean.Media;
import core.request.result.EpgProgram;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface j {

    public static final class a {
        public static /* synthetic */ void a(j jVar, String str, boolean z, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAuthError");
            }
            if ((i8 & 2) != 0) {
                z = false;
            }
            jVar.I2(str, z);
        }
    }

    void I2(String str, boolean z);

    void O();

    void n3(List<Media> list);

    void y(int i8);

    EpgProgram z4();
}
