package j7;

import com.live.bean.EpgDate;
import com.live.db.ReservationList;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface c extends h9.a {
    void N0(Channel channel, s7.s sVar);

    void R2(Channel channel, EpgDate epgDate, EpgProgram epgProgram, ReservationList reservationList);

    void V(ArrayList<EpgDate> arrayList, int i8, boolean z);

    void W0(EpgDate epgDate, EpgProgram epgProgram);

    void i0(EpgProgram epgProgram);

    void j0();

    void k3();

    void l0(int i8);

    void v3(EpgDate epgDate, int i8);
}
