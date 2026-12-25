package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, a aVar) {
        aVar.x(false, false);
        aVar.H(((AudioAttributesImplApi21) audioAttributesImplApi26).a, 1);
        aVar.F(((AudioAttributesImplApi21) audioAttributesImplApi26).b, 2);
    }

    public static AudioAttributesImplApi26 read(a aVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        ((AudioAttributesImplApi21) audioAttributesImplApi26).a = g0.a.a(aVar.r(((AudioAttributesImplApi21) audioAttributesImplApi26).a, 1));
        ((AudioAttributesImplApi21) audioAttributesImplApi26).b = aVar.p(((AudioAttributesImplApi21) audioAttributesImplApi26).b, 2);
        return audioAttributesImplApi26;
    }
}
