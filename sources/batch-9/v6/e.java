package v6;

import com.module.event.AutoPlayNextEpisodeEvent;
import com.module.event.FinishVodDetailEvent;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.module.event.RecommendGetSucEvent;
import com.module.event.RefreshTableTitleEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.ShowErrorMsgEvent;
import com.module.event.StopVodPlayEvent;
import com.module.event.StopWhenPlayVoiceLiveEvent;
import com.module.event.SubtitleSelectEvent;
import com.module.event.TimeChangedEvent;
import com.module.event.UsbChangedEvent;
import com.request.bean.SubtitleDownloadErrorEvent;
import com.request.bean.SubtitleDownloadFinishEvent;
import com.vod.ui.activity.VodDetailsActivity;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import uc.v1;
import wc.g;
import wc.j;
import wc.n1;
import wc.o;
import wc.r;
import wc.u;
import wc.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e implements te.d {
    private static final Map<Class<?>, te.c> a = new HashMap();

    static {
        ThreadMode threadMode = ThreadMode.MAIN;
        b(new te.b(VodDetailsActivity.class, true, new te.e[]{new te.e("onEventSubtitleSelect", SubtitleSelectEvent.class), new te.e("onEventAutoPlayNextEpisodeEvent", AutoPlayNextEpisodeEvent.class), new te.e("onEventFinish", FinishVodDetailEvent.class), new te.e("stopWhenPlayVoiceLive", StopWhenPlayVoiceLiveEvent.class, threadMode)}));
        b(new te.b(r.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(j.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(o.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(n1.class, true, new te.e[]{new te.e("stopVodPlayMessage", StopVodPlayEvent.class, threadMode), new te.e("subTitleDowmloadCompleteMessage", SubtitleDownloadFinishEvent.class, threadMode), new te.e("handleSubtitleDownloadFailReport", SubtitleDownloadErrorEvent.class, threadMode)}));
        b(new te.b(g.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(x.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(v1.class, true, new te.e[]{new te.e("onEventTimeChanged", TimeChangedEvent.class, threadMode), new te.e("refreshUerInfoDisplayMessage", RefreshUerInfoDisplayEvent.class), new te.e("handleExchangeSuccess", h2.b.class), new te.e("onEventShowErrorMsg", ShowErrorMsgEvent.class, threadMode, 0, true), new te.e("handleMessageUpdateEvent", MsgUnReadSizeUpdateEvent.class, threadMode), new te.e("refreshTableMessage", RefreshTableTitleEvent.class, threadMode, 0, true), new te.e("onEventUsbChanged", UsbChangedEvent.class, threadMode)}));
        b(new te.b(u.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
        b(new te.b(wc.c.class, true, new te.e[]{new te.e("onRecommendGetSucMessage", RecommendGetSucEvent.class)}));
    }

    private static void b(te.c cVar) {
        a.put(cVar.c(), cVar);
    }

    public te.c a(Class<?> cls) {
        te.c cVar = a.get(cls);
        if (cVar != null) {
            return cVar;
        }
        return null;
    }
}
