package hc;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.titan.ranger.bean.Program;
import com.titans.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends f {
    private String l;
    private Long m;
    private String n;
    private String o;
    private b p;
    private int q;
    private int r;
    private boolean s;

    private void D() {
        this.p.setVisibility(8);
        this.p.setText("");
    }

    private b G() {
        b bVar = new b(getContext());
        bVar.setGravity(17);
        bVar.setShadowLayer(1.0f, 1.0f, 1.0f, getContext().getResources().getColor(R.color.color_b31a1a1a));
        bVar.setTextColor(Color.parseColor("#FFFFFF"));
        bVar.setTextSize(2, C());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = getBottomMargin();
        bVar.setLayoutParams(layoutParams);
        bVar.setText("");
        return bVar;
    }

    private void H() {
        if (this.s && !TextUtils.isEmpty(this.n) && s()) {
            la.e.k(this.p, getCurrentProgress() + 200 + this.m.longValue());
        }
    }

    public void E(boolean z) {
        this.s = z;
    }

    public String getSubtitlePath() {
        return this.n;
    }

    public void setSubtitleBg(int i) {
        b bVar = this.p;
        if (bVar != null) {
            if (i == 1) {
                bVar.setBackgroundColor(-16777216);
            } else {
                bVar.setBackgroundColor(Color.argb(0, 0, 0, 0));
            }
        }
    }

    public void setSubtitleColor(int i) {
        b bVar = this.p;
        if (bVar != null) {
            bVar.setTextColor(getContext().getResources().getColor(i));
        }
    }

    public void setSubtitleStrokeColor(int i) {
        b bVar = this.p;
        if (bVar != null) {
            bVar.setStrokeColor(getContext().getResources().getColor(i));
        }
    }

    public void setSubtitleStrokeWidth(float f) {
        b bVar = this.p;
        if (bVar != null) {
            bVar.setStrokeWidth(f);
        }
    }

    public e(Context context) {
        super(context);
        this.l = "TitanVodVideoView";
        this.m = 0L;
        this.n = "";
        this.o = "";
        this.p = null;
        this.q = 11;
        this.r = 14;
        this.s = true;
        F();
    }

    private int C() {
        if (getResources().getConfiguration().orientation == 2) {
            return this.r;
        }
        return this.q;
    }

    private int getBottomMargin() {
        if (getResources().getConfiguration().orientation == 2) {
            return gc.c.a(getContext(), 70.0f);
        }
        return gc.c.a(getContext(), 25.0f);
    }

    @Override // hc.f
    public void A(Program program, String str, String str2) {
        la.e.j();
        D();
        super.A(program, str, str2);
    }

    public void F() {
        b bVarG = G();
        this.p = bVarG;
        addView(bVarG);
    }

    @Override // hc.f
    public void d(int i, String str, String str2) {
        super.d(i, str, str2);
        if (str.equals("media")) {
            D();
        }
    }

    @Override // hc.f
    public void e(int i, long j, String str) {
        super.e(i, j, str);
        H();
    }

    @Override // hc.f
    public void m(int i, int i2, int i3, String str, String str2) {
        super.m(i, i2, i3, str, str2);
        if (str.equals("media")) {
            la.e.j();
            D();
            if (this.n != null && getTitanContext() != null && this.o.equals(getTitanContext().b())) {
                la.e.l(this.n);
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.p.setTextSize(2, C());
    }

    @Override // hc.f, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        la.e.j();
        super.onDetachedFromWindow();
    }

    public void setSubtitleVisible(boolean z) {
        E(z);
        if (z) {
            b bVar = this.p;
            if (bVar != null) {
                bVar.setVisibility(0);
                return;
            }
            return;
        }
        D();
    }

    public void setSubtitlestime(long j) {
        this.m = Long.valueOf(j);
    }
}
