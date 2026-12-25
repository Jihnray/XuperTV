package com.module.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.module.R;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NetConnectStatusView extends AutoLinearLayout {
    private final td.f a;
    private final td.f b;
    private final td.f c;
    public Map<Integer, View> d = new LinkedHashMap();

    public enum a {
        Default,
        Checking,
        Connected,
        Error
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Checking.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Connected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.Error.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public NetConnectStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = td.g.a(new f(this));
        this.b = td.g.a(new e(this));
        this.c = td.g.a(new d(this));
        setOrientation(1);
        setGravity(1);
        getMTvDelay().setTextColor(-1);
        getMTvDelay().setTextSize(0, bd.b.g(28));
        getMTvDelay().setBackgroundResource(R.drawable.bg_net_check_delay);
        getMTvDelay().setPadding(bd.b.j(16), 0, bd.b.j(16), 0);
        getMTvDelay().setGravity(17);
        getMTvDelay().setVisibility(8);
        addView(getMTvDelay(), new AutoLinearLayout.a(-2, bd.b.g(48)));
        getMIvError().setImageResource(R.mipmap.ic_net_check_error);
        ViewGroup.LayoutParams aVar = new AutoLinearLayout.a(bd.b.j(48), bd.b.g(48));
        getMIvError().setVisibility(8);
        addView(getMIvError(), aVar);
        getMIvConnect().setBackgroundResource(R.mipmap.ic_connecting_default);
        AutoLinearLayout.a aVar2 = new AutoLinearLayout.a(bd.b.j(156), bd.b.g(6));
        ((LinearLayout.LayoutParams) aVar2).topMargin = bd.b.g(23);
        addView(getMIvConnect(), aVar2);
    }

    private final ImageView getMIvConnect() {
        return (ImageView) this.c.getValue();
    }

    private final ImageView getMIvError() {
        return (ImageView) this.b.getValue();
    }

    private final TextView getMTvDelay() {
        return (TextView) this.a.getValue();
    }

    public final void c(a aVar, long j) {
        StringBuilder sb;
        k.f(aVar, "state");
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            getMTvDelay().setVisibility(8);
            getMIvError().setVisibility(8);
            getMTvDelay().setText("");
            if (getMIvConnect().getBackground() instanceof AnimationDrawable) {
                Drawable background = getMIvConnect().getBackground();
                k.d(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background).stop();
            }
            getMIvConnect().setBackgroundResource(R.mipmap.ic_connecting_default);
            return;
        }
        if (i == 2) {
            getMTvDelay().setVisibility(8);
            getMIvError().setVisibility(8);
            getMIvConnect().setBackgroundResource(R.drawable.connecting);
            if (getMIvConnect().getBackground() instanceof AnimationDrawable) {
                Drawable background2 = getMIvConnect().getBackground();
                k.d(background2, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background2).start();
                return;
            }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            getMTvDelay().setVisibility(8);
            getMIvError().setVisibility(0);
            if (getMIvConnect().getBackground() instanceof AnimationDrawable) {
                Drawable background3 = getMIvConnect().getBackground();
                k.d(background3, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background3).stop();
            }
            getMIvConnect().setBackgroundResource(R.mipmap.ic_connecting_default);
            return;
        }
        getMTvDelay().setVisibility(0);
        getMIvError().setVisibility(8);
        TextView mTvDelay = getMTvDelay();
        if (j >= 1000) {
            sb = new StringBuilder();
            sb.append(j / ((long) 1000));
            sb.append('s');
        } else {
            sb = new StringBuilder();
            sb.append(j);
            sb.append("ms");
        }
        mTvDelay.setText(sb.toString());
        if (getMIvConnect().getBackground() instanceof AnimationDrawable) {
            Drawable background4 = getMIvConnect().getBackground();
            k.d(background4, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            ((AnimationDrawable) background4).stop();
        }
        getMIvConnect().setBackgroundResource(R.mipmap.ic_connecting_default);
    }
}
