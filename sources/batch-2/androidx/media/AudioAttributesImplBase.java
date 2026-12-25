package androidx.media;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37c;
    public int d;

    static class a implements AudioAttributesImpl.a {
        private int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f39c = 0;
        private int d = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private a c(int i) {
            switch (i) {
                case 0:
                    this.f38b = 1;
                    break;
                case 1:
                    this.f38b = 4;
                    break;
                case 2:
                    this.f38b = 4;
                    break;
                case 3:
                    this.f38b = 2;
                    break;
                case 4:
                    this.f38b = 4;
                    break;
                case 5:
                    this.f38b = 4;
                    break;
                case 6:
                    this.f38b = 1;
                    this.f39c |= 4;
                    break;
                case 7:
                    this.f39c = 1 | this.f39c;
                    this.f38b = 4;
                    break;
                case 8:
                    this.f38b = 4;
                    break;
                case 9:
                    this.f38b = 4;
                    break;
                case 10:
                    this.f38b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.a = AudioAttributesImplBase.e(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl a() {
            return new AudioAttributesImplBase(this.f38b, this.f39c, this.a, this.d);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public a b(int i) {
            if (i == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.d = i;
            return c(i);
        }

        a() {
        }
    }

    public AudioAttributesImplBase() {
        this.a = 0;
        this.f36b = 0;
        this.f37c = 0;
        this.d = -1;
    }

    static int e(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
            case 7:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 2;
            case 8:
                return 3;
            case 9:
            default:
                return 0;
            case 10:
                return 11;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f36b), Integer.valueOf(this.f37c), Integer.valueOf(this.a), Integer.valueOf(this.d)});
    }

    public int a() {
        return this.f36b;
    }

    public int b() {
        int i = this.f37c;
        int iC = c();
        if (iC == 6) {
            i |= 4;
        } else if (iC == 7) {
            i |= 1;
        }
        return i & 273;
    }

    public int c() {
        int i = this.d;
        return i != -1 ? i : AudioAttributesCompat.a(false, this.f37c, this.a);
    }

    public int d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f36b == audioAttributesImplBase.a() && this.f37c == audioAttributesImplBase.b() && this.a == audioAttributesImplBase.d() && this.d == audioAttributesImplBase.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.d != -1) {
            sb.append(" stream=");
            sb.append(this.d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.a));
        sb.append(" content=");
        sb.append(this.f36b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f37c).toUpperCase());
        return sb.toString();
    }

    AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f36b = i;
        this.f37c = i2;
        this.a = i3;
        this.d = i4;
    }
}
