package org.mozilla.intl.chardet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nsPSMDetector {
    public static final int ALL = 0;
    public static final int CHINESE = 2;
    public static final int JAPANESE = 1;
    public static final int KOREAN = 5;
    public static final int MAX_VERIFIERS = 16;
    public static final int NO_OF_LANGUAGES = 6;
    public static final int SIMPLIFIED_CHINESE = 3;
    public static final int TRADITIONAL_CHINESE = 4;
    int mClassItems;
    boolean mClassRunSampler;
    boolean mDone;
    int[] mItemIdx;
    int mItems;
    boolean mRunSampler;
    nsEUCSampler mSampler;
    byte[] mState;
    nsEUCStatistics[] mStatisticsData;
    nsVerifier[] mVerifier;

    public nsPSMDetector() {
        this.mSampler = new nsEUCSampler();
        this.mState = new byte[16];
        this.mItemIdx = new int[16];
        initVerifiers(0);
        Reset();
    }

    public boolean HandleData(byte[] bArr, int i) {
        int i2;
        for (int i3 = 0; i3 < i; i3++) {
            byte b = bArr[i3];
            int i4 = 0;
            while (true) {
                i2 = this.mItems;
                if (i4 >= i2) {
                    break;
                }
                byte nextState = nsVerifier.getNextState(this.mVerifier[this.mItemIdx[i4]], b, this.mState[i4]);
                if (nextState == 2) {
                    Report(this.mVerifier[this.mItemIdx[i4]].charset());
                    this.mDone = true;
                    return true;
                }
                if (nextState == 1) {
                    int i5 = this.mItems - 1;
                    this.mItems = i5;
                    if (i4 < i5) {
                        int[] iArr = this.mItemIdx;
                        iArr[i4] = iArr[i5];
                        byte[] bArr2 = this.mState;
                        bArr2[i4] = bArr2[i5];
                    }
                } else {
                    this.mState[i4] = nextState;
                    i4++;
                }
            }
            if (i2 <= 1) {
                if (1 == i2) {
                    Report(this.mVerifier[this.mItemIdx[0]].charset());
                }
                this.mDone = true;
                return true;
            }
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < this.mItems; i8++) {
                if (!this.mVerifier[this.mItemIdx[i8]].isUCS2() && !this.mVerifier[this.mItemIdx[i8]].isUCS2()) {
                    i6++;
                    i7 = i8;
                }
            }
            if (1 == i6) {
                Report(this.mVerifier[this.mItemIdx[i7]].charset());
                this.mDone = true;
                return true;
            }
        }
        if (this.mRunSampler) {
            Sample(bArr, i);
        }
        return this.mDone;
    }

    public abstract void Report(String str);

    public void Sample(byte[] bArr, int i) {
        Sample(bArr, i, false);
    }

    public void initVerifiers(int i) {
        if (i < 0 || i >= 6) {
            i = 0;
        }
        this.mVerifier = null;
        this.mStatisticsData = null;
        if (i == 4) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsBIG5Verifier(), new nsISO2022CNVerifier(), new nsEUCTWVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
            nsEUCStatistics[] nseucstatisticsArr = new nsEUCStatistics[7];
            nseucstatisticsArr[1] = new Big5Statistics();
            nseucstatisticsArr[3] = new EUCTWStatistics();
            this.mStatisticsData = nseucstatisticsArr;
        } else if (i == 5) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsEUCKRVerifier(), new nsISO2022KRVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
        } else if (i == 3) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsGB2312Verifier(), new nsGB18030Verifier(), new nsISO2022CNVerifier(), new nsHZVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
        } else if (i == 1) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsSJISVerifier(), new nsEUCJPVerifier(), new nsISO2022JPVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
        } else if (i == 2) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsGB2312Verifier(), new nsGB18030Verifier(), new nsBIG5Verifier(), new nsISO2022CNVerifier(), new nsHZVerifier(), new nsEUCTWVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
            nsEUCStatistics[] nseucstatisticsArr2 = new nsEUCStatistics[10];
            nseucstatisticsArr2[1] = new GB2312Statistics();
            nseucstatisticsArr2[3] = new Big5Statistics();
            nseucstatisticsArr2[6] = new EUCTWStatistics();
            this.mStatisticsData = nseucstatisticsArr2;
        } else if (i == 0) {
            this.mVerifier = new nsVerifier[]{new nsUTF8Verifier(), new nsSJISVerifier(), new nsEUCJPVerifier(), new nsISO2022JPVerifier(), new nsEUCKRVerifier(), new nsISO2022KRVerifier(), new nsBIG5Verifier(), new nsEUCTWVerifier(), new nsGB2312Verifier(), new nsGB18030Verifier(), new nsISO2022CNVerifier(), new nsHZVerifier(), new nsCP1252Verifier(), new nsUCS2BEVerifier(), new nsUCS2LEVerifier()};
            nsEUCStatistics[] nseucstatisticsArr3 = new nsEUCStatistics[15];
            nseucstatisticsArr3[2] = new EUCJPStatistics();
            nseucstatisticsArr3[4] = new EUCKRStatistics();
            nseucstatisticsArr3[6] = new Big5Statistics();
            nseucstatisticsArr3[7] = new EUCTWStatistics();
            nseucstatisticsArr3[8] = new GB2312Statistics();
            this.mStatisticsData = nseucstatisticsArr3;
        }
        this.mClassRunSampler = this.mStatisticsData != null;
        this.mClassItems = this.mVerifier.length;
    }

    public void DataEnd() {
        if (this.mDone) {
            return;
        }
        if (this.mItems == 2) {
            if (this.mVerifier[this.mItemIdx[0]].charset().equals("GB18030")) {
                Report(this.mVerifier[this.mItemIdx[1]].charset());
                this.mDone = true;
            } else if (this.mVerifier[this.mItemIdx[1]].charset().equals("GB18030")) {
                Report(this.mVerifier[this.mItemIdx[0]].charset());
                this.mDone = true;
            }
        }
        if (this.mRunSampler) {
            Sample(null, 0, true);
        }
    }

    public void Reset() {
        this.mRunSampler = this.mClassRunSampler;
        this.mDone = false;
        this.mItems = this.mClassItems;
        for (int i = 0; i < this.mItems; i++) {
            this.mState[i] = 0;
            this.mItemIdx[i] = i;
        }
        this.mSampler.Reset();
    }

    public void Sample(byte[] bArr, int i, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.mItems; i4++) {
            nsEUCStatistics[] nseucstatisticsArr = this.mStatisticsData;
            int i5 = this.mItemIdx[i4];
            if (nseucstatisticsArr[i5] != null) {
                i2++;
            }
            if (!this.mVerifier[i5].isUCS2() && !this.mVerifier[this.mItemIdx[i4]].charset().equals("GB18030")) {
                i3++;
            }
        }
        boolean z2 = i2 > 1;
        this.mRunSampler = z2;
        if (z2) {
            this.mRunSampler = this.mSampler.Sample(bArr, i);
            if (((z && this.mSampler.GetSomeData()) || this.mSampler.EnoughData()) && i2 == i3) {
                this.mSampler.CalFreq();
                int i6 = -1;
                float f = 0.0f;
                int i7 = 0;
                for (int i8 = 0; i8 < this.mItems; i8++) {
                    nsEUCStatistics[] nseucstatisticsArr2 = this.mStatisticsData;
                    int i9 = this.mItemIdx[i8];
                    if (nseucstatisticsArr2[i9] != null && !this.mVerifier[i9].charset().equals("Big5")) {
                        float fGetScore = this.mSampler.GetScore(this.mStatisticsData[this.mItemIdx[i8]].mFirstByteFreq(), this.mStatisticsData[this.mItemIdx[i8]].mFirstByteWeight(), this.mStatisticsData[this.mItemIdx[i8]].mSecondByteFreq(), this.mStatisticsData[this.mItemIdx[i8]].mSecondByteWeight());
                        int i10 = i7 + 1;
                        if (i7 == 0 || f > fGetScore) {
                            i6 = i8;
                            f = fGetScore;
                        }
                        i7 = i10;
                    }
                }
                if (i6 >= 0) {
                    Report(this.mVerifier[this.mItemIdx[i6]].charset());
                    this.mDone = true;
                }
            }
        }
    }

    public String[] getProbableCharsets() {
        int i = this.mItems;
        if (i <= 0) {
            return new String[]{"nomatch"};
        }
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < this.mItems; i2++) {
            strArr[i2] = this.mVerifier[this.mItemIdx[i2]].charset();
        }
        return strArr;
    }

    public nsPSMDetector(int i) {
        this.mSampler = new nsEUCSampler();
        this.mState = new byte[16];
        this.mItemIdx = new int[16];
        initVerifiers(i);
        Reset();
    }

    public nsPSMDetector(int i, nsVerifier[] nsverifierArr, nsEUCStatistics[] nseucstatisticsArr) {
        this.mSampler = new nsEUCSampler();
        this.mState = new byte[16];
        this.mItemIdx = new int[16];
        this.mClassRunSampler = nseucstatisticsArr != null;
        this.mStatisticsData = nseucstatisticsArr;
        this.mVerifier = nsverifierArr;
        this.mClassItems = i;
        Reset();
    }
}
