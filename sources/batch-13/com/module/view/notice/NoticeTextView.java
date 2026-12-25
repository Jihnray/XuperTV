package com.module.view.notice;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.module.R;
import com.module.view.AutoFocusedTextView;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import ka.a;
import ka.b;
import kotlin.jvm.internal.k;
import m2.c;
import org.model.notice.NoticeManagerNew;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NoticeTextView extends AutoFocusedTextView {
    private final String b;
    private int c;
    private boolean d;
    public Map<Integer, View> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        this.e = new LinkedHashMap();
        this.b = "NoticeTextView";
        j(this, context, attributeSet, 0, 4, null);
    }

    static /* synthetic */ void j(NoticeTextView noticeTextView, Context context, AttributeSet attributeSet, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        noticeTextView.i(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(NoticeTextView noticeTextView) {
        k.f(noticeTextView, "this$0");
        noticeTextView.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(NoticeTextView noticeTextView) {
        k.f(noticeTextView, "this$0");
        NoticeManagerNew.getInstance().setChannelTextView(noticeTextView, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(NoticeTextView noticeTextView) {
        k.f(noticeTextView, "this$0");
        noticeTextView.l();
    }

    public final int getMNoticeType() {
        return this.c;
    }

    public final boolean getMParentDuplicateVisibility() {
        return this.d;
    }

    public final void l() {
        int i = this.c;
        if (i == 0) {
            NoticeManagerNew sysTextView = NoticeManagerNew.getInstance().setSysTextView(this);
            String strH = c.h(getContext());
            int iL = c.l(getContext());
            e0 e0Var = e0.a;
            sysTextView.start(strH, iL, e0Var.v(), e0Var.o(), "es");
            return;
        }
        if (i != 1) {
            return;
        }
        NoticeManagerNew noticeManagerNew = NoticeManagerNew.getInstance();
        String strH2 = c.h(getContext());
        int iL2 = c.l(getContext());
        e0 e0Var2 = e0.a;
        noticeManagerNew.start(strH2, iL2, e0Var2.v(), e0Var2.o(), "es");
        post(new b(this));
    }

    public final void n() {
        setText("");
        setVisibility(8);
        NoticeManagerNew.getInstance().closeNotice();
        g.c("notice service", new ka.c(this), false);
    }

    public final void setChannelNotice(String str) {
        if (str != null) {
            NoticeManagerNew.getInstance().setChannelName(str);
        }
    }

    public final void setMNoticeType(int i) {
        this.c = i;
    }

    public final void setMParentDuplicateVisibility(boolean z) {
        this.d = z;
    }

    private final void i(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.c0, i, i);
        k.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…fStyleAttr, defStyleAttr)");
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.NoticeTextView_noticeType, 0);
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NoticeTextView_parentDuplicateVisibility, false);
        typedArrayObtainStyledAttributes.recycle();
        this.c = i2;
        g.c("notice service", new a(this), false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.d) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).setVisibility(i);
            }
        }
    }
}
