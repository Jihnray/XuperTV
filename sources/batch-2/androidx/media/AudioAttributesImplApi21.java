package androidx.media;

import android.media.AudioAttributes;
import androidx.core.app.p;
import g0.b;
import g0.c;
import g0.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {
    public AudioAttributes a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35b;

    static class a implements AudioAttributesImpl.a {
        final AudioAttributes.Builder a = new AudioAttributes.Builder();

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl a() {
            return new AudioAttributesImplApi21(p.a(this.a));
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public a b(int i) {
            d.a(this.a, i);
            return this;
        }

        a() {
        }
    }

    public AudioAttributesImplApi21() {
        this.f35b = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return b.a(this.a, ((AudioAttributesImplApi21) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return c.a(this.a);
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.a = audioAttributes;
        this.f35b = i;
    }
}
