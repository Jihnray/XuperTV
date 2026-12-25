package j7;

import com.live.bean.EpgDate;
import com.live.db.ReservationList;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.EpgProgram;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface d {
    void A5(Channel channel, EpgDate epgDate, EpgProgram epgProgram, ReservationList reservationList);

    void B0(ArrayList<EpgProgram> arrayList, int i8);

    void G();

    void N0(int i8);

    void N5(ArrayList<ChildColumn> arrayList);

    void m6(boolean z);

    void p4(ArrayList<EpgProgram> arrayList);

    void r1(boolean z);

    void t3();

    void x0();
}
