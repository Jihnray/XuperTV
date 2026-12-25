package f7;

import android.widget.ImageView;
import android.widget.TextView;
import com.live.R;
import core.request.result.TeamEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t extends c9.c<TeamEvent> {
    public t() {
        super(R.layout.item_match_event_content_item, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x005b */
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public void e(c9.g holder, TeamEvent bean) {
        int i8;
        kotlin.jvm.internal.k.f(holder, "holder");
        kotlin.jvm.internal.k.f(bean, "bean");
        String eventType = bean.getEventType();
        if (eventType != null) {
            switch (eventType) {
                case "1":
                    i8 = R.drawable.icon_match_event_goal;
                    break;
                case "2":
                    i8 = R.drawable.icon_match_yellow_card;
                    break;
                case "3":
                    i8 = R.drawable.icon_match_red_card;
                    break;
                case "4":
                    i8 = R.drawable.icon_match_event_enter;
                    break;
                case "5":
                    i8 = R.drawable.icon_match_event_leave;
                    break;
                default:
                    i8 = R.drawable.shape_match_event_default;
                    break;
            }
        } else {
            i8 = R.drawable.shape_match_event_default;
        }
        ((ImageView) holder.a(R.id.ivIcon)).setImageResource(i8);
        ((TextView) holder.a(R.id.tvName)).setText(bean.getEventName());
    }
}
