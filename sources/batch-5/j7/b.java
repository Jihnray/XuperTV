package j7;

import com.request.bean.ChannelEpg;
import core.request.result.Channel;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b bVar, ArrayList arrayList, boolean z, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setChannelData");
            }
            if ((i8 & 2) != 0) {
                z = false;
            }
            bVar.x5(arrayList, z);
        }
    }

    void D2(ArrayList<Channel> arrayList);

    void E2();

    void H3(int i8);

    void L2(int i8, boolean z);

    void Z1(int i8);

    void c6(HashMap<String, ChannelEpg> map);

    void g2(int i8, boolean z);

    void x5(ArrayList<Channel> arrayList, boolean z);
}
