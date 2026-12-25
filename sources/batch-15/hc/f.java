package hc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import bc.m0;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Program;
import com.titans.bean.AudioTrack;
import ec.l;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f extends FrameLayout implements zb.b, zb.c {
    private final String a;
    private float b;
    private int c;
    private dc.a d;
    private dc.b e;
    private ec.a f;
    private boolean g;
    private boolean h;
    private Boolean i;
    private String j;
    public Map<Integer, View> k;

    public final void B() {
        String strB;
        this.g = false;
        dc.b bVar = this.e;
        if (bVar != null && (strB = bVar.b()) != null) {
            m0.l.a().k0(this.c, strB);
        }
        dc.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.e();
        }
        if (k.a(this.i, Boolean.TRUE)) {
            this.i = Boolean.FALSE;
        }
    }

    public void b(int i, String str, Object obj, String str2) {
        k.f(str, "event");
        k.f(obj, "data");
        k.f(str2, "app_ctx");
    }

    public final void setPlayerStateChangeListener(fc.a aVar) {
        k.f(aVar, "stateChangeListener");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context);
        k.f(context, "context");
        this.k = new LinkedHashMap();
        this.a = "TitanVideoView";
        this.j = "";
        r();
    }

    private final dc.b o() {
        return new dc.e();
    }

    private final dc.a p() {
        dc.c cVar = new dc.c();
        cVar.f(this.c);
        return cVar;
    }

    public static /* synthetic */ void z(f fVar, yb.b bVar, Integer num, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPlayerType");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        fVar.y(bVar, num, z);
    }

    public void A(Program program, String str, String str2) {
        String strB;
        k.f(program, "program");
        k.f(str, "programCode");
        k.f(str2, "extra");
        dc.b bVar = this.e;
        if (bVar != null && (strB = bVar.b()) != null) {
            m0.l.a().k0(this.c, strB);
            dc.b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.e();
            }
        }
        n(program.getBuss(), str);
        dc.b bVar3 = this.e;
        if (bVar3 != null) {
            k.c(bVar3);
            bVar3.c(program);
            dc.b bVar4 = this.e;
            k.c(bVar4);
            bVar4.d(str);
        }
        dc.a aVar = this.d;
        if (aVar != null) {
            Context context = getContext();
            k.e(context, "context");
            aVar.a(context, dc.d.a.a());
        }
        this.g = false;
        Log.i(this.a, "prepareProgram");
        m0.l.a().P(this.c, str, program, str2);
    }

    public void a(int i, String str, Status status, long j) {
        ec.a aVar;
        ec.a aVar2;
        ec.a aVar3;
        ec.a aVar4;
        ec.a aVar5;
        k.f(str, "event");
        k.f(status, "status");
        dc.b bVar = this.e;
        if ((bVar != null ? bVar.b() : null) == null) {
            dc.b bVar2 = this.e;
            if ((bVar2 != null ? bVar2.a() : null) == null) {
            }
        }
        switch (str.hashCode()) {
            case -1881608627:
                if (str.equals("short_prepare_error") && (aVar = this.f) != null) {
                    aVar.s3(j);
                }
                break;
            case -1689439142:
                str.equals("license_expiring");
                break;
            case -843230256:
                if (str.equals("cast_prepare_error") && (aVar2 = this.f) != null) {
                    aVar2.G5(j);
                }
                break;
            case 730889939:
                if (str.equals("auth_expiring") && (aVar3 = this.f) != null) {
                    aVar3.F5();
                }
                break;
            case 1601094581:
                if (str.equals("media_prepare_error") && (aVar4 = this.f) != null) {
                    aVar4.W1();
                }
                break;
            case 1948221757:
                if (str.equals("cast_prepared") && (aVar5 = this.f) != null) {
                    aVar5.Z2(status);
                }
                break;
        }
    }

    public void c(int i, String str) {
        ec.a aVar;
        k.f(str, "name");
        dc.b bVar = this.e;
        if (k.a(str, bVar != null ? bVar.b() : null) && (aVar = this.f) != null) {
            aVar.Q1();
        }
    }

    public void d(int i, String str, String str2) {
        ec.a aVar;
        k.f(str, "type");
        k.f(str2, "name");
        dc.b bVar = this.e;
        if (k.a(str2, bVar != null ? bVar.b() : null)) {
            if (k.a(str, "media")) {
                ec.a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.C2();
                    return;
                }
                return;
            }
            if (!k.a(str, "ad") || (aVar = this.f) == null) {
                return;
            }
            aVar.r2();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.b;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    public void e(int i, long j, String str) {
        ec.a aVar;
        k.f(str, "name");
        dc.b bVar = this.e;
        if (!k.a(str, bVar != null ? bVar.b() : null) || !s() || this.h || (aVar = this.f) == null) {
            return;
        }
        aVar.P3(j);
    }

    public void f(int i, String str, String str2, int i2, String str3) {
        k.f(str, "obj");
        k.f(str2, "action");
        k.f(str3, "name");
        dc.b bVar = this.e;
        if (k.a(str3, bVar != null ? bVar.b() : null)) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1123989362) {
                if (str.equals("probe_net")) {
                    if (k.a(str2, "show")) {
                        ec.a aVar = this.f;
                        if (aVar != null) {
                            aVar.t6();
                            return;
                        }
                        return;
                    }
                    ec.a aVar2 = this.f;
                    if (aVar2 != null) {
                        aVar2.B2();
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 61512610) {
                if (str.equals("buffering")) {
                    if (k.a(str2, "show")) {
                        this.h = true;
                        ec.a aVar3 = this.f;
                        if (aVar3 != null) {
                            aVar3.k4();
                            return;
                        }
                        return;
                    }
                    this.h = false;
                    ec.a aVar4 = this.f;
                    if (aVar4 != null) {
                        aVar4.j4();
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 96784904 && str.equals("error")) {
                if (!k.a(str2, "show")) {
                    ec.a aVar5 = this.f;
                    if (aVar5 != null) {
                        aVar5.I0();
                        return;
                    }
                    return;
                }
                if (i2 == 13) {
                    ec.a aVar6 = this.f;
                    if (aVar6 != null && aVar6.k1()) {
                        return;
                    }
                }
                ec.a aVar7 = this.f;
                if (aVar7 != null) {
                    aVar7.V1(i2);
                }
            }
        }
    }

    public xb.d g(xb.c cVar, String str) {
        ec.a aVar;
        k.f(cVar, "playStatus");
        k.f(str, "name");
        dc.b bVar = this.e;
        if (k.a(str, bVar != null ? bVar.b() : null) && (aVar = this.f) != null) {
            return aVar.P5(getAudioTracks());
        }
        return null;
    }

    public final List<AudioTrack> getAudioTracks() {
        xb.c cVarF = m0.l.a().F(this.c);
        ArrayList<xb.b> arrayListF = cVarF != null ? cVarF.f() : null;
        ArrayList arrayList = new ArrayList();
        if (!(arrayListF == null || arrayListF.isEmpty())) {
            for (xb.b bVar : arrayListF) {
                if (k.a(bVar.d(), "audio")) {
                    arrayList.add(new AudioTrack(bVar.b(), bVar.c()));
                }
            }
        }
        return arrayList;
    }

    public final long getCurrentProgress() {
        return m0.l.a().E(this.c);
    }

    public final long getDuration() {
        xb.c cVarF = m0.l.a().F(this.c);
        if (cVarF != null) {
            return cVarF.c();
        }
        return 0L;
    }

    public final dc.a getMPlayer() {
        return this.d;
    }

    public final xb.c getPlayStatus() {
        return m0.l.a().F(this.c);
    }

    public final dc.b getTitanContext() {
        return this.e;
    }

    public void h(int i, long j, String str) {
        ec.a aVar;
        k.f(str, "name");
        dc.b bVar = this.e;
        if (k.a(str, bVar != null ? bVar.b() : null) && (aVar = this.f) != null) {
            aVar.W0(j);
        }
    }

    public void i(boolean z, Bitmap bitmap, String str) {
        k.f(str, "name");
        dc.b bVar = this.e;
        if (k.a(str, bVar != null ? bVar.b() : null)) {
            if (!z || bitmap == null) {
                ec.a aVar = this.f;
                if (aVar != null) {
                    aVar.z1();
                    return;
                }
                return;
            }
            ec.a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.b2(bitmap);
            }
        }
    }

    public void j(int i, int i2, String str, String str2) {
        String strB;
        k.f(str, "player");
        k.f(str2, "name");
        dc.b bVar = this.e;
        if (k.a(str2, bVar != null ? bVar.b() : null)) {
            switch (i2) {
                case 1101:
                case 1102:
                case 1103:
                    if (dc.d.a.d() && this.i == null && !k.a(this.j, str2)) {
                        yb.b bVar2 = yb.b.c;
                        if (k.a(str, bVar2.e())) {
                            bVar2 = yb.b.d;
                        }
                        this.j = str2;
                        z(this, bVar2, Integer.valueOf(i2), false, 4, null);
                        gc.b bVar3 = gc.b.a;
                        xb.c playStatus = getPlayStatus();
                        if (playStatus == null || (strB = playStatus.b()) == null) {
                            strB = "";
                        }
                        bVar3.o(strB, str2, bVar2);
                        break;
                    }
                    break;
            }
        }
    }

    public void k(String str, String str2, long j) {
        k.f(str, "adName");
        k.f(str2, "path");
        ec.a aVar = this.f;
        if (aVar != null) {
            aVar.k(str, str2, j);
        }
    }

    public void l(boolean z, String str) {
        k.f(str, "name");
        dc.b bVar = this.e;
        if (k.a(str, bVar != null ? bVar.b() : null)) {
            if (z) {
                ec.a aVar = this.f;
                if (aVar != null) {
                    aVar.i3();
                    return;
                }
                return;
            }
            ec.a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.u4();
            }
        }
    }

    public void m(int i, int i2, int i3, String str, String str2) {
        ec.a aVar;
        String strB;
        k.f(str, "type");
        k.f(str2, "name");
        dc.b bVar = this.e;
        if (k.a(str2, bVar != null ? bVar.b() : null)) {
            dc.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.e(i2, i3);
            }
            if (!k.a(str, "media")) {
                if (!k.a(str, "ad") || (aVar = this.f) == null) {
                    return;
                }
                aVar.a2();
                return;
            }
            this.g = true;
            ec.a aVar3 = this.f;
            if (aVar3 != null) {
                aVar3.S();
            }
            if (k.a(this.i, Boolean.TRUE)) {
                this.i = Boolean.FALSE;
                gc.b bVar2 = gc.b.a;
                xb.c playStatus = getPlayStatus();
                if (playStatus == null || (strB = playStatus.b()) == null) {
                    strB = "";
                }
                bVar2.m(strB, str2);
            }
        }
    }

    public final void n(String str, String str2) {
        gc.b bVar;
        yb.b bVarC;
        k.f(str, "buss");
        k.f(str2, "programCode");
        if (dc.d.a.d() && bVar.b() != (bVarC = (bVar = gc.b.a).c(str, str2))) {
            z(this, bVarC, null, false, 6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        dc.a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
        l.a.h(this, this);
        super.onDetachedFromWindow();
    }

    public final xb.d q(String str, int i) {
        k.f(str, "lang");
        List<AudioTrack> audioTracks = getAudioTracks();
        if (audioTracks.isEmpty()) {
            return null;
        }
        if (k.a(audioTracks.get(0).getLang(), "") || me.l.r(audioTracks.get(0).getLang(), "und", true) || me.l.r(audioTracks.get(0).getLang(), CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE, true) || me.l.r(audioTracks.get(0).getLang(), StringUtils.UNDEFINED, true)) {
            if (i < audioTracks.size()) {
                return new xb.d(0, audioTracks.get(i).getTrackId(), 0, 5, null);
            }
            return null;
        }
        if (i < audioTracks.size() && me.l.o(audioTracks.get(i).getLang(), str, false, 2, null)) {
            return new xb.d(0, audioTracks.get(i).getTrackId(), 0, 5, null);
        }
        for (AudioTrack audioTrack : audioTracks) {
            if (me.l.o(audioTrack.getLang(), str, false, 2, null)) {
                return new xb.d(0, audioTrack.getTrackId(), 0, 5, null);
            }
        }
        return null;
    }

    public final boolean s() {
        return m0.l.a().J(this.c);
    }

    public final void setAspectRatio(int i) {
        dc.a aVar = this.d;
        if (aVar != null) {
            aVar.setAspectRatio(i);
        }
    }

    public final void setIsPip(boolean z) {
        this.c = z ? 1 : 0;
        dc.a aVar = this.d;
        if (aVar != null) {
            aVar.f(z ? 1 : 0);
        }
    }

    public final void setMPlayer(dc.a aVar) {
        this.d = aVar;
    }

    public final void setMedia(String str) {
        String strB;
        k.f(str, "mediaCode");
        this.g = false;
        dc.b bVar = this.e;
        if (bVar == null || (strB = bVar.b()) == null) {
            return;
        }
        m0.l.a().a0(this.c, strB, str);
    }

    public final void setMediaCast(String str) {
        Program programA;
        k.f(str, "mediaCode");
        this.g = false;
        dc.b bVar = this.e;
        if (bVar == null || (programA = bVar.a()) == null) {
            return;
        }
        m0.l.a().a0(this.c, programA.getName(), str);
    }

    public final void setPlayerListener(ec.a aVar) {
        k.f(aVar, "playerListener");
        this.f = aVar;
    }

    public final void setPollingPeriod(int i) {
        m0.l.a().c0(this.c, "polling_period", i);
    }

    public final void setRadius(float f) {
        this.b = f;
    }

    public final void setThumbnail(int i) {
        m0.l.a().c0(this.c, "thumbnail", i);
    }

    public final void setVolume(int i) {
        m0.l.a().c0(this.c, "volume", i);
    }

    public final boolean t() {
        return this.g;
    }

    public final void u() {
        String strB;
        Log.i(this.a, "pause player");
        dc.b bVar = this.e;
        if (bVar == null || (strB = bVar.b()) == null) {
            return;
        }
        m0.l.a().M(this.c, strB);
    }

    public final void v() {
        String strB;
        dc.b bVar = this.e;
        if (bVar == null || (strB = bVar.b()) == null) {
            return;
        }
        m0.l.a().R(this.c, strB);
    }

    public final void w(long j) {
        String strB;
        dc.b bVar = this.e;
        if (bVar == null || (strB = bVar.b()) == null) {
            return;
        }
        m0.l.a().T(this.c, strB, j);
    }

    public final boolean x(String str, int i) {
        k.f(str, "lang");
        List<AudioTrack> audioTracks = getAudioTracks();
        if (!audioTracks.isEmpty()) {
            if (!k.a(audioTracks.get(0).getLang(), "") && !me.l.r(audioTracks.get(0).getLang(), "und", true) && !me.l.r(audioTracks.get(0).getLang(), CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE, true) && !me.l.r(audioTracks.get(0).getLang(), StringUtils.UNDEFINED, true)) {
                if (i < audioTracks.size() && me.l.o(audioTracks.get(i).getLang(), str, false, 2, null)) {
                    new xb.d(0, audioTracks.get(i).getTrackId(), 0, 5, null);
                    m0.l.a().c0(this.c, "audio", audioTracks.get(i).getTrackId());
                    return true;
                }
                for (AudioTrack audioTrack : audioTracks) {
                    if (me.l.o(audioTrack.getLang(), str, false, 2, null)) {
                        m0.l.a().c0(this.c, "audio", audioTrack.getTrackId());
                        return true;
                    }
                }
            } else if (i < audioTracks.size()) {
                m0.l.a().c0(this.c, "audio", audioTracks.get(i).getTrackId());
                return true;
            }
        }
        return false;
    }

    public final void y(yb.b bVar, Integer num, boolean z) {
        k.f(bVar, "type");
        gc.b.a.n(bVar);
        if (z) {
            this.i = Boolean.TRUE;
        }
        Context applicationContext = bVar == yb.b.e ? getContext().getApplicationContext() : null;
        dc.a aVar = this.d;
        if (aVar != null) {
            aVar.d(this.c, bVar.e(), applicationContext, num);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        dc.a aVar = this.d;
        if (aVar != null) {
            aVar.c(this);
        }
        l.a.d(this, this);
    }

    public final void r() {
        this.d = p();
        this.e = o();
        dc.d dVar = dc.d.a;
        if (!dVar.d()) {
            z(this, yb.b.c, null, false, 6, null);
        }
        setPollingPeriod(dVar.b());
    }

    public final void setAudio(int i) {
        xb.a aVarA;
        xb.c playStatus = getPlayStatus();
        boolean z = false;
        if (playStatus != null && (aVarA = playStatus.a()) != null && aVarA.a() == i) {
            z = true;
        }
        if (z) {
            return;
        }
        m0.l.a().c0(this.c, "audio", i);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        View renderView;
        super.setVisibility(i);
        dc.a aVar = this.d;
        if (aVar != null) {
            renderView = aVar.getRenderView();
        } else {
            renderView = null;
        }
        if (renderView != null) {
            renderView.setVisibility(i);
        }
    }
}
