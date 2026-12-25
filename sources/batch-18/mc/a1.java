package mc;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.module.db.UmengPush;
import com.vod.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a1 extends c9.b<UmengPush> {
    public a1() {
        super(R.layout.item_message_list, null, 2, null);
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public void b(c9.h hVar, UmengPush umengPush) {
        Resources resources;
        String title;
        Resources resources2;
        String str;
        Resources resources3;
        String string;
        Resources resources4;
        kotlin.jvm.internal.k.f(hVar, "holder");
        kotlin.jvm.internal.k.f(umengPush, "bean");
        String string2 = null;
        String str2 = "";
        if (kotlin.jvm.internal.k.a(umengPush.getMessageType(), UmengPush.TYPE_UPGRADE)) {
            int i = R.id.mTextMessageTitle;
            Context contextE = e();
            if (contextE != null && (resources4 = contextE.getResources()) != null) {
                string2 = resources4.getString(R.string.push_update_title);
            }
            hVar.e(i, string2);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            Context contextE2 = e();
            kotlin.jvm.internal.k.c(contextE2);
            String string3 = contextE2.getString(R.string.push_update_text);
            kotlin.jvm.internal.k.e(string3, "mContext!!.getString(R.string.push_update_text)");
            Object[] objArr = new Object[1];
            String title2 = umengPush.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            objArr[0] = title2;
            title = String.format(string3, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.k.e(title, "format(format, *args)");
        } else {
            if (kotlin.jvm.internal.k.a(umengPush.getType(), "1")) {
                int i2 = R.id.mTextMessageTitle;
                Context contextE3 = e();
                if (contextE3 != null && (resources2 = contextE3.getResources()) != null) {
                    string2 = resources2.getString(R.string.push_program_title);
                }
                hVar.e(i2, string2);
            } else {
                int i3 = R.id.mTextMessageTitle;
                Context contextE4 = e();
                if (contextE4 != null && (resources = contextE4.getResources()) != null) {
                    string2 = resources.getString(R.string.push_dram_title);
                }
                hVar.e(i3, string2);
            }
            title = umengPush.getTitle();
            if (title == null) {
                title = "";
            }
        }
        int i4 = R.id.mTextMessageContent;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(title);
        String text = umengPush.getText();
        if (text == null) {
            text = "";
        }
        sb2.append(text);
        hVar.e(i4, sb2.toString());
        if (umengPush.getMessageTime() != null) {
            String messageTime = umengPush.getMessageTime();
            kotlin.jvm.internal.k.e(messageTime, "bean.messageTime");
            List listT = me.l.T(messageTime, new String[]{" "}, false, 0, 6, null);
            if (listT.size() >= 2) {
                str = ((String) listT.get(0)) + "  " + ((String) listT.get(1));
            } else {
                String messageTime2 = umengPush.getMessageTime();
                kotlin.jvm.internal.k.e(messageTime2, "bean.messageTime");
                str = messageTime2;
            }
        } else {
            str = "";
        }
        hVar.e(R.id.mTextMessageTime, str);
        if (kotlin.jvm.internal.k.a(UmengPush.ALREADY_READ, umengPush.getStatus())) {
            int i5 = R.id.mIvStatus;
            hVar.f(i5, true);
            ((ImageView) hVar.c(i5)).setImageResource(R.mipmap.bg_message_read_flag);
        } else {
            hVar.f(R.id.mIvStatus, false);
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<font color='#c4c4c4'>[</font><font color='#ffaa00'>ok</font><font color='#c4c4c4'>]</font><font color='#c4c4c4'>");
        Context contextE5 = e();
        if (contextE5 != null && (resources3 = contextE5.getResources()) != null && (string = resources3.getString(R.string.more_char)) != null) {
            str2 = string;
        }
        sb3.append(str2);
        sb3.append("</font>");
        ((TextView) hVar.c(R.id.mTextMoreHint)).setText(Html.fromHtml(sb3.toString()));
    }

    public final void i(ListView listView, int i) {
        kotlin.jvm.internal.k.f(listView, "listView");
        ((UmengPush) getItem(i)).setStatus(UmengPush.ALREADY_READ);
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        boolean z = false;
        if (firstVisiblePosition <= i && i <= lastVisiblePosition) {
            z = true;
        }
        if (z) {
            Object tag = listView.getChildAt(i - firstVisiblePosition).getTag();
            kotlin.jvm.internal.k.d(tag, "null cannot be cast to non-null type com.module.adapter.ListItemViewHolder");
            c9.h hVar = (c9.h) tag;
            int i2 = R.id.mIvStatus;
            hVar.f(i2, true);
            ((ImageView) hVar.c(i2)).setImageResource(R.mipmap.bg_message_read_flag);
        }
    }

    public final int h() {
        Iterator it = c().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!kotlin.jvm.internal.k.a(UmengPush.ALREADY_READ, ((UmengPush) it.next()).getStatus())) {
                i++;
            }
        }
        return i;
    }
}
