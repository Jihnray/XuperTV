package com.module.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.module.R;
import com.module.childlock.view.MarqueTextView;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DialogBottomBar extends AutoRelativeLayout {
    public Map<Integer, View> a;

    public enum a {
        SUCCESS,
        FAIL
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public View d(int i) {
        Map<Integer, View> map = this.a;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        this.a = new LinkedHashMap();
        f();
    }

    public final void e() {
        ((MarqueTextView) d(R.id.mTextNotify)).setText("");
        setVisibility(8);
    }

    public final void g(String str, a aVar) {
        k.f(str, "msg");
        k.f(aVar, "type");
        setVisibility(0);
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            ((AutoRelativeLayout) d(R.id.mLayoutBottomBar)).setBackgroundResource(R.drawable.bg_notify_success);
            ((ImageView) d(R.id.mImageNotify)).setImageResource(R.drawable.icon_notify_success);
            ((MarqueTextView) d(R.id.mTextNotify)).setTextColor(getResources().getColor(R.color.color_ffffff));
        } else if (i == 2) {
            ((AutoRelativeLayout) d(R.id.mLayoutBottomBar)).setBackgroundResource(R.drawable.bg_notify_error);
            ((ImageView) d(R.id.mImageNotify)).setImageResource(R.mipmap.icon_notify_error);
            ((MarqueTextView) d(R.id.mTextNotify)).setTextColor(getResources().getColor(R.color.color_333333));
        }
        ((MarqueTextView) d(R.id.mTextNotify)).setText(str);
    }

    public final void h(String str, a aVar) {
        k.f(str, "msg");
        k.f(aVar, "type");
        setVisibility(0);
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            ((AutoRelativeLayout) d(R.id.mLayoutBottomBar)).setBackgroundResource(R.drawable.bg_notify_login);
            ((ImageView) d(R.id.mImageNotify)).setImageResource(R.drawable.icon_notify_success_login);
            ((MarqueTextView) d(R.id.mTextNotify)).setTextColor(getResources().getColor(R.color.color_ffffff));
        } else if (i == 2) {
            ((AutoRelativeLayout) d(R.id.mLayoutBottomBar)).setBackgroundResource(R.drawable.bg_notify_login);
            ((ImageView) d(R.id.mImageNotify)).setImageResource(R.mipmap.icon_notify_error_login);
            ((MarqueTextView) d(R.id.mTextNotify)).setTextColor(getResources().getColor(R.color.color_FF3737));
        }
        ((MarqueTextView) d(R.id.mTextNotify)).setText(str);
    }

    private final void f() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_dialog_bottom_bar, (ViewGroup) this, true);
    }
}
