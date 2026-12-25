package org.mozilla.intl.chardet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class nsEUCSampler {
    int mTotal = 0;
    int mThreshold = 200;
    int mState = 0;
    public int[] mFirstByteCnt = new int[94];
    public int[] mSecondByteCnt = new int[94];
    public float[] mFirstByteFreq = new float[94];
    public float[] mSecondByteFreq = new float[94];

    void CalFreq() {
        for (int i = 0; i < 94; i++) {
            float[] fArr = this.mFirstByteFreq;
            float f = this.mFirstByteCnt[i];
            int i2 = this.mTotal;
            fArr[i] = f / i2;
            this.mSecondByteFreq[i] = this.mSecondByteCnt[i] / i2;
        }
    }

    float GetScore(float[] fArr, float f, float[] fArr2, float f2) {
        return (f * GetScore(fArr, this.mFirstByteFreq)) + (f2 * GetScore(fArr2, this.mSecondByteFreq));
    }

    public void Reset() {
        this.mTotal = 0;
        this.mState = 0;
        for (int i = 0; i < 94; i++) {
            this.mFirstByteCnt[i] = 0;
            this.mSecondByteCnt[i] = 0;
        }
    }

    boolean EnoughData() {
        return this.mTotal > this.mThreshold;
    }

    boolean GetSomeData() {
        return this.mTotal > 1;
    }

    boolean Sample(byte[] bArr, int i) {
        if (this.mState == 1) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = this.mState;
            if (1 == i4) {
                break;
            }
            if (i4 == 0) {
                byte b = bArr[i3];
                if ((b & 128) != 0) {
                    if (255 == (b & 255) || 161 > (b & 255)) {
                        this.mState = 1;
                    } else {
                        this.mTotal++;
                        int[] iArr = this.mFirstByteCnt;
                        int i5 = (b & 255) - 161;
                        iArr[i5] = iArr[i5] + 1;
                        this.mState = 2;
                    }
                }
            } else if (i4 != 1) {
                if (i4 != 2) {
                    this.mState = 1;
                } else {
                    byte b2 = bArr[i3];
                    if ((b2 & 128) == 0) {
                        this.mState = 1;
                    } else if (255 == (b2 & 255) || 161 > (b2 & 255)) {
                        this.mState = 1;
                    } else {
                        this.mTotal++;
                        int[] iArr2 = this.mSecondByteCnt;
                        int i6 = (b2 & 255) - 161;
                        iArr2[i6] = iArr2[i6] + 1;
                        this.mState = 0;
                    }
                }
            }
            i2++;
            i3++;
        }
        return 1 != this.mState;
    }

    public nsEUCSampler() {
        Reset();
    }

    float GetScore(float[] fArr, float[] fArr2) {
        float f = 0.0f;
        for (int i = 0; i < 94; i++) {
            float f2 = fArr[i] - fArr2[i];
            f += f2 * f2;
        }
        return ((float) Math.sqrt(f)) / 94.0f;
    }
}
