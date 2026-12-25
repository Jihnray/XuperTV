package v6;

import com.live.ui.activity.LiveNewVoiceSearchActivity;
import com.module.event.ChangeListToAllChannelEvent;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.FinishVoiceLiveEvent;
import com.module.event.GetAllLiveDataSuccessEvent;
import com.module.event.GetChildLiveDataSuccessEvent;
import com.module.event.GetLiveDataSuccessEvent;
import com.module.event.GetLiveFavoriteSucEvent;
import com.module.event.HideContentFragmentEvent;
import com.module.event.HideLockViewEvent;
import com.module.event.LiveFullScreenEvent;
import com.module.event.LiveGuideShow;
import com.module.event.LockChannelEvent;
import com.module.event.LockMonitorEvent;
import com.module.event.PlaySelectedChannelListEvent;
import com.module.event.PreAllLiveDataEvent;
import com.module.event.RefreshLockEvent;
import com.module.event.RequestLiveColumnSuccessEvent;
import com.module.event.SelectAllChannelTabEvent;
import com.module.event.SetVoiceSearchLiveDataEvent;
import com.module.event.ShowGuideEvent;
import com.module.event.ShowLiveInfoBarEvent;
import com.module.event.StopLiveStreamEvent;
import com.module.event.ToStartPlayBackEvent;
import com.module.event.ToStartPlayEvent;
import com.module.event.ToStartPlayVoiceSearchEvent;
import com.module.event.UpdateLiveNoticeEvent;
import com.module.event.UpdatePlayIndexItemEvent;
import com.module.event.UpdateRestrictStateEvent;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p7.e1;
import p7.k0;
import p7.s1;
import p7.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements te.d {
    private static final Map<Class<?>, te.c> a = new HashMap();

    static {
        b(new te.b(LiveNewVoiceSearchActivity.class, true, new te.e[]{new te.e("finishVioceMsg", FinishVoiceLiveEvent.class)}));
        ThreadMode threadMode = ThreadMode.MAIN;
        b(new te.b(s1.class, true, new te.e[]{new te.e("getFavListSucMessage", GetLiveFavoriteSucEvent.class), new te.e("lockChannel", LockChannelEvent.class, threadMode), new te.e("getLiveDataSuccess", GetLiveDataSuccessEvent.class, threadMode), new te.e("toStartPlay", ToStartPlayEvent.class), new te.e("toStartPlayBack", ToStartPlayBackEvent.class), new te.e("hideContent", HideContentFragmentEvent.class), new te.e("showInfoBar", ShowLiveInfoBarEvent.class), new te.e("toStartPlayVoiceSearch", ToStartPlayVoiceSearchEvent.class, threadMode, 0, true), new te.e("findLockChannel", LockMonitorEvent.class, threadMode), new te.e("changeUserAccountSuccess", ChangeUserAccountSuccessEvent.class, threadMode), new te.e("updateLiveNotice", UpdateLiveNoticeEvent.class), new te.e("stopLiveStream", StopLiveStreamEvent.class, threadMode), new te.e("liveGuideShow", LiveGuideShow.class)}));
        b(new te.b(e1.class, true, new te.e[]{new te.e("requestLiveColumnSuccess", RequestLiveColumnSuccessEvent.class, threadMode, 0, true), new te.e("changeListToAllChannel", ChangeListToAllChannelEvent.class), new te.e("changeUserAccountSuccess", ChangeUserAccountSuccessEvent.class, threadMode), new te.e("updateRestrictStateEvent", UpdateRestrictStateEvent.class, threadMode), new te.e("EventShowGuide", ShowGuideEvent.class, threadMode), new te.e("selectChannelTab", SelectAllChannelTabEvent.class, threadMode)}));
        b(new te.b(k0.class, true, new te.e[]{new te.e("getAllChannelData", GetAllLiveDataSuccessEvent.class, threadMode, 0, true), new te.e("preAllLiveDataMessage", PreAllLiveDataEvent.class, threadMode, 0, true), new te.e("getChildChannelData", GetChildLiveDataSuccessEvent.class, threadMode, 0, true), new te.e("setLockStatus", RefreshLockEvent.class, threadMode), new te.e("hideLockView", HideLockViewEvent.class, threadMode), new te.e("getFavListSucMessage", GetLiveFavoriteSucEvent.class), new te.e("updatePlayIndexItem", UpdatePlayIndexItemEvent.class), new te.e("playCurrentChannel", PlaySelectedChannelListEvent.class, threadMode), new te.e("setVoiceSearchLiveData", SetVoiceSearchLiveDataEvent.class, ThreadMode.POSTING, 0, true), new te.e("EventShowGuide", ShowGuideEvent.class, threadMode)}));
        b(new te.b(t.class, true, new te.e[]{new te.e("liveFullScreenEvent", LiveFullScreenEvent.class, threadMode), new te.e("getAllChannelData", GetAllLiveDataSuccessEvent.class, threadMode, 0, true), new te.e("preAllLiveDataMessage", PreAllLiveDataEvent.class, threadMode, 0, true), new te.e("updatePlayIndexItem", UpdatePlayIndexItemEvent.class)}));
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
