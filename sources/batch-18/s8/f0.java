package s8;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import ca.l1;
import com.mine.R;
import com.module.bean.AudioInfoUtil;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends c<m8.u> implements m8.v, View.OnClickListener {
    private boolean B0;
    public Map<Integer, View> C0 = new LinkedHashMap();

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View Q9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.C0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // s8.c
    public void k9() {
        this.C0.clear();
    }

    protected void o9() {
    }

    private final void aa() {
        ba(((Number) l1.b.d().f("key_setting_subtitle_color", 2)).intValue());
    }

    private final void ba(int i) {
        ImageView imageView = (ImageView) Q9(R.id.ivSubtitleColorBlack);
        if (imageView != null) {
            imageView.setVisibility(i == 3 ? 0 : 8);
        }
        ImageView imageView2 = (ImageView) Q9(R.id.ivSubtitleColorYellow);
        if (imageView2 != null) {
            imageView2.setVisibility(i == 1 ? 0 : 8);
        }
        ImageView imageView3 = (ImageView) Q9(R.id.ivSubtitleColorWhite);
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(i != 2 ? 8 : 0);
    }

    private final void ca(boolean z) {
        if (z) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(R.id.mLayoutLanguage);
            if (autoLinearLayout != null) {
                autoLinearLayout.setVisibility(0);
            }
            AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) Q9(R.id.mLayoutSize);
            if (autoLinearLayout2 != null) {
                autoLinearLayout2.setVisibility(0);
            }
            AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) Q9(R.id.mLayoutStyle);
            if (autoLinearLayout3 == null) {
                return;
            }
            autoLinearLayout3.setVisibility(0);
            return;
        }
        AutoLinearLayout autoLinearLayout4 = (AutoLinearLayout) Q9(R.id.mLayoutLanguage);
        if (autoLinearLayout4 != null) {
            autoLinearLayout4.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout5 = (AutoLinearLayout) Q9(R.id.mLayoutSize);
        if (autoLinearLayout5 != null) {
            autoLinearLayout5.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout6 = (AutoLinearLayout) Q9(R.id.mLayoutStyle);
        if (autoLinearLayout6 == null) {
            return;
        }
        autoLinearLayout6.setVisibility(8);
    }

    private final void da() {
        ea(((Number) l1.b.d().f("key_setting_subtitle_size", 1)).intValue());
    }

    private final void ea(int i) {
        ImageView imageView = (ImageView) Q9(R.id.ivSubtitleSizeBig);
        if (imageView != null) {
            imageView.setVisibility(i == 2 ? 0 : 8);
        }
        ImageView imageView2 = (ImageView) Q9(R.id.ivSubtitleSizeSmall);
        if (imageView2 != null) {
            imageView2.setVisibility(i == 3 ? 0 : 8);
        }
        ImageView imageView3 = (ImageView) Q9(R.id.ivSubtitleSizeNormal);
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(i != 1 ? 8 : 0);
    }

    private final void ja() {
        boolean zBooleanValue = ((Boolean) l1.b.d().f("key_setting_subtitle_switch", Boolean.valueOf(AudioInfoUtil.INSTANCE.getSUBTITLE_SWITCH()))).booleanValue();
        i2.b.b("showPlaySettingSubtitle", "subtitleSwitch:" + zBooleanValue, new Object[0]);
        ImageView imageView = (ImageView) Q9(R.id.mIvSwitch);
        if (imageView != null) {
            imageView.setSelected(zBooleanValue);
        }
        ca(zBooleanValue);
    }

    @Override // s8.c
    protected boolean F9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) Q9(R.id.playback_setting_full_screen);
        if (autoFrameLayout != null && autoFrameLayout.hasFocus()) {
            return true;
        }
        AutoFrameLayout autoFrameLayout2 = (AutoFrameLayout) Q9(R.id.playback_setting_audio_es);
        if (autoFrameLayout2 != null && autoFrameLayout2.hasFocus()) {
            return true;
        }
        ImageView imageView = (ImageView) Q9(R.id.mIvSwitch);
        if (imageView != null && imageView.hasFocus()) {
            return true;
        }
        AutoFrameLayout autoFrameLayout3 = (AutoFrameLayout) Q9(R.id.playback_setting_subtitle_western);
        if (autoFrameLayout3 != null && autoFrameLayout3.hasFocus()) {
            return true;
        }
        AutoFrameLayout autoFrameLayout4 = (AutoFrameLayout) Q9(R.id.flSubtitleSizeNormal);
        if (autoFrameLayout4 != null && autoFrameLayout4.hasFocus()) {
            return true;
        }
        AutoFrameLayout autoFrameLayout5 = (AutoFrameLayout) Q9(R.id.flSubtitleColorWhite);
        return autoFrameLayout5 != null && autoFrameLayout5.hasFocus();
    }

    @Override // s8.c
    public boolean H9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(R.id.llContainer);
        return (autoLinearLayout != null ? autoLinearLayout.getFocusedChild() : null) != null;
    }

    @Override // s8.c
    public boolean J9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) Q9(R.id.llContainer);
        return autoLinearLayout != null && autoLinearLayout.getVisibility() == 0;
    }

    @Override // s8.c
    public void M9() {
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) Q9(R.id.playback_setting_full_screen);
        if (autoFrameLayout != null) {
            autoFrameLayout.requestFocus();
        }
    }

    public final void R9() {
        ImageView imageView = (ImageView) Q9(R.id.playback_image_audio_pt);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) Q9(R.id.playback_image_audio_es);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) Q9(R.id.playback_image_audio_en);
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(8);
    }

    public final void S9() {
        ImageView imageView = (ImageView) Q9(R.id.playback_image_full_screen);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) Q9(R.id.playback_image_normal);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) Q9(R.id.playback_image_16_9);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        ImageView imageView4 = (ImageView) Q9(R.id.playback_image_4_3);
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(8);
    }

    public final void T9() {
        ImageView imageView = (ImageView) Q9(R.id.playback_image_subtitle_portugues);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) Q9(R.id.playback_image_subtitle_western);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) Q9(R.id.playback_image_subtitle_english);
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(8);
    }

    /* JADX INFO: renamed from: U9, reason: from bridge method before code generation */
    public m8.u w9() {
        return new o8.w(this, this);
    }

    public final void V9(int i) {
        String strM;
        if (i == 0) {
            strM = "pt";
        } else if (i != 1) {
            strM = i != 2 ? k2.a.a.a().m() : "en";
        } else {
            strM = "es";
        }
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.clearRealAudioMap();
        audioInfoUtil.clearSelectAudio();
        l1.b.d().h("key_setting_play_audio", strM);
    }

    public final void W9(int i) {
        l1.b.d().h("play_ratio", Integer.valueOf(i));
    }

    public final void X9(int i) {
        String strM;
        if (i == 0) {
            strM = "pt";
        } else if (i != 1) {
            strM = i != 2 ? k2.a.a.a().m() : "en";
        } else {
            strM = "es";
        }
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.clearSelectSubTitle();
        audioInfoUtil.clearSelectSwitch();
        l1.f fVar = l1.b;
        fVar.d().h("key_setting_subtitle_switch", Boolean.TRUE);
        fVar.d().h("key_setting_subtitle", strM);
    }

    public final void fa(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        view.setVisibility(0);
    }

    public final void ga() {
        String str = (String) l1.b.d().f("key_setting_play_audio", k2.a.a.a().m());
        i2.b.b("AudioItemAdapter", "play_ratio:" + str, new Object[0]);
        if (me.l.t(str, "pt", false, 2, null) || me.l.t(str, "por", false, 2, null)) {
            ImageView imageView = (ImageView) Q9(R.id.playback_image_audio_pt);
            kotlin.jvm.internal.k.e(imageView, "playback_image_audio_pt");
            fa(imageView);
        } else if (me.l.t(str, "es", false, 2, null) || me.l.t(str, "spa", false, 2, null)) {
            ImageView imageView2 = (ImageView) Q9(R.id.playback_image_audio_es);
            kotlin.jvm.internal.k.e(imageView2, "playback_image_audio_es");
            fa(imageView2);
        } else if (me.l.t(str, "en", false, 2, null) || me.l.t(str, "eng", false, 2, null)) {
            ImageView imageView3 = (ImageView) Q9(R.id.playback_image_audio_en);
            kotlin.jvm.internal.k.e(imageView3, "playback_image_audio_en");
            fa(imageView3);
        }
    }

    public final void ha() {
        int iIntValue = ((Number) l1.b.d().f("play_ratio", 0)).intValue();
        if (iIntValue == 0) {
            ImageView imageView = (ImageView) Q9(R.id.playback_image_normal);
            kotlin.jvm.internal.k.e(imageView, "playback_image_normal");
            fa(imageView);
            return;
        }
        if (iIntValue == 1) {
            ImageView imageView2 = (ImageView) Q9(R.id.playback_image_full_screen);
            kotlin.jvm.internal.k.e(imageView2, "playback_image_full_screen");
            fa(imageView2);
        } else if (iIntValue == 2) {
            ImageView imageView3 = (ImageView) Q9(R.id.playback_image_16_9);
            kotlin.jvm.internal.k.e(imageView3, "playback_image_16_9");
            fa(imageView3);
        } else {
            if (iIntValue != 3) {
                return;
            }
            ImageView imageView4 = (ImageView) Q9(R.id.playback_image_4_3);
            kotlin.jvm.internal.k.e(imageView4, "playback_image_4_3");
            fa(imageView4);
        }
    }

    public final void ia() {
        String str = (String) l1.b.d().f("key_setting_subtitle", k2.a.a.a().m());
        if (me.l.t(str, "pt", false, 2, null)) {
            ImageView imageView = (ImageView) Q9(R.id.playback_image_subtitle_portugues);
            kotlin.jvm.internal.k.e(imageView, "playback_image_subtitle_portugues");
            fa(imageView);
        } else if (me.l.t(str, "es", false, 2, null)) {
            ImageView imageView2 = (ImageView) Q9(R.id.playback_image_subtitle_western);
            kotlin.jvm.internal.k.e(imageView2, "playback_image_subtitle_western");
            fa(imageView2);
        } else if (me.l.t(str, "en", false, 2, null)) {
            ImageView imageView3 = (ImageView) Q9(R.id.playback_image_subtitle_english);
            kotlin.jvm.internal.k.e(imageView3, "playback_image_subtitle_english");
            fa(imageView3);
        }
    }

    public void l9() {
        ((AutoFrameLayout) Q9(R.id.playback_setting_audio_pt)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_audio_es)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_audio_en)).setOnClickListener(this);
        ((ImageView) Q9(R.id.mIvSwitch)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_full_screen)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_normal)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_16_9)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_4_3)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_subtitle_portugues)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_subtitle_western)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.playback_setting_subtitle_english)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleSizeNormal)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleSizeBig)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleSizeSmall)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleColorWhite)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleColorYellow)).setOnClickListener(this);
        ((AutoFrameLayout) Q9(R.id.flSubtitleColorBlack)).setOnClickListener(this);
        ha();
        ga();
        da();
        aa();
        X0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.playback_setting_audio_pt;
        if (numValueOf != null && numValueOf.intValue() == i) {
            V9(0);
            R9();
            ImageView imageView = (ImageView) Q9(R.id.playback_image_audio_pt);
            kotlin.jvm.internal.k.e(imageView, "playback_image_audio_pt");
            fa(imageView);
            return;
        }
        int i2 = R.id.playback_setting_audio_es;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            V9(1);
            R9();
            ImageView imageView2 = (ImageView) Q9(R.id.playback_image_audio_es);
            kotlin.jvm.internal.k.e(imageView2, "playback_image_audio_es");
            fa(imageView2);
            return;
        }
        int i3 = R.id.playback_setting_audio_en;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            V9(2);
            R9();
            ImageView imageView3 = (ImageView) Q9(R.id.playback_image_audio_en);
            kotlin.jvm.internal.k.e(imageView3, "playback_image_audio_en");
            fa(imageView3);
            return;
        }
        int i4 = R.id.mIvSwitch;
        if (numValueOf != null && numValueOf.intValue() == i4) {
            AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
            l1.f fVar = l1.b;
            audioInfoUtil.setSUBTITLE_SWITCH(((Boolean) fVar.d().f("key_setting_subtitle_switch", Boolean.valueOf(audioInfoUtil.getSUBTITLE_SWITCH()))).booleanValue());
            i2.b.b("showPlaySettingSubtitle", "AudioInfoUtil.SUBTITLE_SWITCH " + audioInfoUtil.getSUBTITLE_SWITCH(), new Object[0]);
            audioInfoUtil.setSUBTITLE_SWITCH(true ^ audioInfoUtil.getSUBTITLE_SWITCH());
            ((ImageView) Q9(i4)).setSelected(audioInfoUtil.getSUBTITLE_SWITCH());
            i2.b.b("showPlaySettingSubtitle", "mIvSwitch.isSelected " + audioInfoUtil.getSUBTITLE_SWITCH(), new Object[0]);
            fVar.d().h("key_setting_subtitle_switch", Boolean.valueOf(audioInfoUtil.getSUBTITLE_SWITCH()));
            audioInfoUtil.clearSelectSwitch();
            ca(audioInfoUtil.getSUBTITLE_SWITCH());
            return;
        }
        int i5 = R.id.playback_setting_full_screen;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            W9(1);
            S9();
            ImageView imageView4 = (ImageView) Q9(R.id.playback_image_full_screen);
            kotlin.jvm.internal.k.e(imageView4, "playback_image_full_screen");
            fa(imageView4);
            return;
        }
        int i6 = R.id.playback_setting_normal;
        if (numValueOf != null && numValueOf.intValue() == i6) {
            W9(0);
            S9();
            ImageView imageView5 = (ImageView) Q9(R.id.playback_image_normal);
            kotlin.jvm.internal.k.e(imageView5, "playback_image_normal");
            fa(imageView5);
            return;
        }
        int i7 = R.id.playback_setting_16_9;
        if (numValueOf != null && numValueOf.intValue() == i7) {
            W9(2);
            S9();
            ImageView imageView6 = (ImageView) Q9(R.id.playback_image_16_9);
            kotlin.jvm.internal.k.e(imageView6, "playback_image_16_9");
            fa(imageView6);
            return;
        }
        int i8 = R.id.playback_setting_4_3;
        if (numValueOf != null && numValueOf.intValue() == i8) {
            W9(3);
            S9();
            ImageView imageView7 = (ImageView) Q9(R.id.playback_image_4_3);
            kotlin.jvm.internal.k.e(imageView7, "playback_image_4_3");
            fa(imageView7);
            return;
        }
        int i9 = R.id.playback_setting_subtitle_portugues;
        if (numValueOf != null && numValueOf.intValue() == i9) {
            X9(0);
            T9();
            ImageView imageView8 = (ImageView) Q9(R.id.playback_image_subtitle_portugues);
            kotlin.jvm.internal.k.e(imageView8, "playback_image_subtitle_portugues");
            fa(imageView8);
            return;
        }
        int i10 = R.id.playback_setting_subtitle_western;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            X9(1);
            T9();
            ImageView imageView9 = (ImageView) Q9(R.id.playback_image_subtitle_western);
            kotlin.jvm.internal.k.e(imageView9, "playback_image_subtitle_western");
            fa(imageView9);
            return;
        }
        int i11 = R.id.playback_setting_subtitle_english;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            X9(2);
            T9();
            ImageView imageView10 = (ImageView) Q9(R.id.playback_image_subtitle_english);
            kotlin.jvm.internal.k.e(imageView10, "playback_image_subtitle_english");
            fa(imageView10);
            return;
        }
        int i12 = R.id.flSubtitleSizeNormal;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            Y9(1);
            return;
        }
        int i13 = R.id.flSubtitleSizeBig;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            Y9(2);
            return;
        }
        int i14 = R.id.flSubtitleSizeSmall;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            Y9(3);
            return;
        }
        int i15 = R.id.flSubtitleColorWhite;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            Z9(2);
            return;
        }
        int i16 = R.id.flSubtitleColorYellow;
        if (numValueOf != null && numValueOf.intValue() == i16) {
            Z9(1);
            return;
        }
        int i17 = R.id.flSubtitleColorBlack;
        if (numValueOf != null && numValueOf.intValue() == i17) {
            Z9(3);
        }
    }

    @Override // s8.c
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        return super.onKeyDown(i, keyEvent);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_playsetting;
    }

    private final void X0() {
        ja();
        ga();
        ia();
    }

    private final void Y9(int i) {
        ea(i);
        l1.f fVar = l1.b;
        fVar.d().h("key_setting_subtitle_size", Integer.valueOf(i));
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.clearSubtitleSize();
        audioInfoUtil.clearSelectSwitch();
        fVar.d().h("key_setting_subtitle_switch", Boolean.TRUE);
    }

    private final void Z9(int i) {
        ba(i);
        l1.f fVar = l1.b;
        fVar.d().h("key_setting_subtitle_color", Integer.valueOf(i));
        AudioInfoUtil audioInfoUtil = AudioInfoUtil.INSTANCE;
        audioInfoUtil.clearSubtitleColor();
        audioInfoUtil.clearSelectSwitch();
        fVar.d().h("key_setting_subtitle_switch", Boolean.TRUE);
    }
}
