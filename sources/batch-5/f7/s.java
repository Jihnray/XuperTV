package f7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import com.live.bean.MatchEventBean;
import core.request.result.TeamEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s extends RecyclerView.h<RecyclerView.f0> {
    private final int b;
    private List<MatchEventBean> a = new ArrayList();
    private final int c = 1;
    private final int d = 2;

    public final void a(List<TeamEvent> list, List<TeamEvent> list2) {
        HashMap map = new HashMap();
        if (list != null) {
            for (TeamEvent teamEvent : list) {
                MatchEventBean matchEventBean = (MatchEventBean) map.get(teamEvent.getEventTime());
                if (matchEventBean == null) {
                    matchEventBean = new MatchEventBean(teamEvent.getEventTime());
                    map.put(teamEvent.getEventTime(), matchEventBean);
                }
                matchEventBean.getATeamEventList().add(teamEvent);
            }
        }
        if (list2 != null) {
            for (TeamEvent teamEvent2 : list2) {
                MatchEventBean matchEventBean2 = (MatchEventBean) map.get(teamEvent2.getEventTime());
                if (matchEventBean2 == null) {
                    matchEventBean2 = new MatchEventBean(teamEvent2.getEventTime());
                    map.put(teamEvent2.getEventTime(), matchEventBean2);
                }
                matchEventBean2.getBTeamEventList().add(teamEvent2);
            }
        }
        this.a.clear();
        for (Map.Entry entry : map.entrySet()) {
            this.a.add((MatchEventBean) entry.getValue());
        }
        Collections.sort(this.a);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.a.size() + 2;
    }

    public int getItemViewType(int i8) {
        if (i8 == 0) {
            return this.b;
        }
        return i8 == getItemCount() + (-1) ? this.d : this.c;
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int i8) {
        kotlin.jvm.internal.k.f(holder, "holder");
        if (getItemViewType(i8) == this.c) {
            ((c) holder).a(this.a.get(i8 - 1));
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int i8) {
        kotlin.jvm.internal.k.f(parent, "parent");
        if (i8 == this.b) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match_event_head, parent, false);
            kotlin.jvm.internal.k.e(viewInflate, "from(parent.context).inf…_event_head,parent,false)");
            return new f(viewInflate);
        }
        if (i8 == this.d) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match_event_footer, parent, false);
            kotlin.jvm.internal.k.e(viewInflate2, "from(parent.context).inf…vent_footer,parent,false)");
            return new f(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match_event_content, parent, false);
        kotlin.jvm.internal.k.e(viewInflate3, "from(parent.context).inf…ent_content,parent,false)");
        return new c(viewInflate3);
    }
}
