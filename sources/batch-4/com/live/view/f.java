package com.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import ca.q0;
import com.live.R$color;
import com.live.R$drawable;
import com.live.R$id;
import com.live.R$layout;
import com.zhy.autolayout.AutoFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f extends AutoFrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f387d = 0;
    private int a;
    public Map<Integer, View> b;
    public static final a c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f388e = 1;

    public f(Context context) {
        this(context, null);
    }

    public View a(int i) {
        Map<Integer, View> map = this.b;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a() {
            return f.f388e;
        }

        public final int b() {
            return f.f387d;
        }
    }

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void h(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "no");
        kotlin.jvm.internal.k.f(str2, "name");
        int i = this.a;
        if (i == f387d) {
            int i2 = R$id.mPlayerNo;
            ((TextView) a(i2)).setTextColor(getResources().getColor(R$color.color_font_main));
            ((TextView) a(i2)).setBackgroundResource(R$drawable.bg_visit_player_no);
        } else if (i == f388e) {
            int i3 = R$id.mPlayerNo;
            ((TextView) a(i3)).setTextColor(getResources().getColor(R$color.color_1a1a1a));
            ((TextView) a(i3)).setBackgroundResource(R$drawable.bg_home_player_no);
        }
        ((TextView) a(R$id.mPlayerNo)).setText(str);
        ((TextView) a(R$id.mPlayerName)).setText(str2);
        if (wa.b.c(str3)) {
            ((ImageView) a(R$id.mIvPlayer)).setImageResource(R$drawable.ic_line_up_player_default);
            return;
        }
        q0 q0Var = q0.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.c(str3);
        ImageView imageView = (ImageView) a(R$id.mIvPlayer);
        kotlin.jvm.internal.k.e(imageView, "mIvPlayer");
        q0Var.x(context, str3, imageView, Integer.valueOf(R$drawable.ic_line_up_player_default), Integer.valueOf(bd.b.j(40)));
    }

    public final void setTeamType(int i) {
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new LinkedHashMap();
        this.a = f387d;
        setClipToPadding(false);
        setClipChildren(false);
        LayoutInflater.from(context).inflate(R$layout.layout_line_up_player, this);
    }
}
