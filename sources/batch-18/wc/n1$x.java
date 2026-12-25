package wc;

import android.content.Context;
import ca.s1;
import com.module.bean.AudioInfoBean;
import com.module.bean.AudioInfoUtil;
import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;
import com.module.view.MFInfoBar;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$x implements mc.d1 {
    final /* synthetic */ n1 a;

    n1$x(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // mc.d1
    public void a(int i, String str) {
        kotlin.jvm.internal.k.f(str, "language");
        n1.rb(this.a, i);
        n1.qb(this.a, str);
        n1.jb(this.a, true);
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.putSubtitleSwitch(n1.Ea(this.a), true);
        audioInfoUtil.putSelectSubtitle(n1.Ea(this.a), i, str);
        n1 n1Var = this.a;
        if (!n1.va(n1Var, n1.Oa(n1Var))) {
            n1.zb(this.a);
            return;
        }
        ca.o1 o1Var = ca.o1.a;
        Context contextG6 = this.a.G6();
        kotlin.jvm.internal.k.c(contextG6);
        Context contextG7 = this.a.G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string = contextG7.getString(R.string.vod_download_subtitle_fail);
        kotlin.jvm.internal.k.e(string, "context!!.getString(R.st…d_download_subtitle_fail)");
        o1Var.b(contextG6, string, 1, 80);
    }

    @Override // mc.d1
    public void b(boolean z) {
        n1.jb(this.a, z);
        AudioInfoUtil.INSTANCE.putSubtitleSwitch(n1.Ea(this.a), n1.Ca(this.a));
        this.a.ld();
    }

    @Override // mc.d1
    public void c(int i, AudioInfoBean audioInfoBean) {
        String language;
        DefinitionBean definitionBeanSb = this.a.Sb();
        if (definitionBeanSb != null) {
            hc.e eVar = null;
            if (definitionBeanSb.getSelectSourceIndex() != i) {
                definitionBeanSb.setSelectSourceIndex(i);
                SourceBean selectSource = definitionBeanSb.getSelectSource();
                n1 n1Var = this.a;
                AudioInfoBean selectAduio = definitionBeanSb.getSelectSource().getSelectAduio();
                if (selectAduio == null || (language = selectAduio.getLanguage()) == null) {
                    language = "";
                }
                n1.gb(n1Var, language);
                n1.Nc(this.a, false, 1, null);
                MFInfoBar mFInfoBar = (MFInfoBar) this.a.sa(R.id.mInfoBar);
                if (mFInfoBar != null) {
                    mFInfoBar.setStatus(1);
                }
                n1.yb(this.a, true);
                hc.e eVarRa = n1.Ra(this.a);
                if (eVarRa == null) {
                    kotlin.jvm.internal.k.u("mVideoView");
                } else {
                    eVar = eVarRa;
                }
                eVar.setMedia(selectSource.getContentId());
            } else {
                AudioInfoBean selectAduio2 = definitionBeanSb.getSelectSource().getSelectAduio();
                String language2 = selectAduio2 != null ? selectAduio2.getLanguage() : null;
                int selectAudio = definitionBeanSb.getSelectSource().getSelectAudio();
                n1.gb(this.a, String.valueOf(language2));
                if (wa.b.f(language2)) {
                    hc.e eVarRa2 = n1.Ra(this.a);
                    if (eVarRa2 == null) {
                        kotlin.jvm.internal.k.u("mVideoView");
                    } else {
                        eVar = eVarRa2;
                    }
                    kotlin.jvm.internal.k.c(language2);
                    eVar.x(language2, selectAudio);
                }
            }
            AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
            audioInfoUtil.putRealAudioMap(n1.Ea(this.a), n1.za(this.a));
            audioInfoUtil.putAduioRecord(n1.Ea(this.a), definitionBeanSb);
            s1.f(this.a.G6(), this.a.g7(R.string.switching_audio_tip), new int[0]);
        }
    }

    @Override // mc.d1
    public void d(int i) {
        i2.b.b("selectSubtitle", "clickColor:" + i, new Object[0]);
        n1.hb(this.a, i);
        n1.jb(this.a, true);
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.putSubtitleColor(n1.Ea(this.a), n1.Aa(this.a));
        audioInfoUtil.putSubtitleSwitch(n1.Ea(this.a), true);
        this.a.dd();
    }

    @Override // mc.d1
    public void e(int i) {
        i2.b.b("selectSubtitle", "clickSize:" + i, new Object[0]);
        n1.ib(this.a, i);
        n1.jb(this.a, true);
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.putSubtitleSize(n1.Ea(this.a), n1.Ba(this.a));
        audioInfoUtil.putSubtitleSwitch(n1.Ea(this.a), true);
        this.a.hd();
    }
}
