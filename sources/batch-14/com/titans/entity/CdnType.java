package com.titans.entity;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CdnType {
    public static final String DIGITAL_TYPE_AWS = "4";
    public static final String DIGITAL_TYPE_ICDN = "1";
    public static final String DIGITAL_TYPE_PCDN = "5";
    public static final String DIGITAL_TYPE_PEERSTAR = "6";
    public static final String DIGITAL_TYPE_QINIU = "3";
    public static final String DIGITAL_TYPE_WANGSU = "2";
    public static final CdnType INSTANCE = new CdnType();
    public static final String TYPE_AWS = "aws";
    public static final String TYPE_ICDN = "icdn";
    public static final String TYPE_PCDN = "pcdn";
    public static final String TYPE_PEERSTAR = "peerstar";
    public static final String TYPE_QINIU = "qiniu";
    public static final String TYPE_WANGSU = "wangsu";

    private CdnType() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 */
    public final String transform(String str) {
        k.f(str, "cdnDigital");
        switch (str.hashCode()) {
            case 49:
                if (str.equals(DIGITAL_TYPE_ICDN)) {
                    return TYPE_ICDN;
                }
                return TYPE_AWS;
            case 50:
                if (str.equals(DIGITAL_TYPE_WANGSU)) {
                    return TYPE_WANGSU;
                }
                return TYPE_AWS;
            case 51:
                if (str.equals(DIGITAL_TYPE_QINIU)) {
                    return TYPE_QINIU;
                }
                return TYPE_AWS;
            case 52:
            default:
                return TYPE_AWS;
            case 53:
                if (str.equals(DIGITAL_TYPE_PCDN)) {
                    return TYPE_PCDN;
                }
                return TYPE_AWS;
            case 54:
                if (str.equals(DIGITAL_TYPE_PEERSTAR)) {
                    return TYPE_PEERSTAR;
                }
                return TYPE_AWS;
        }
    }

    public final String transformOnDetectNull(String str) {
        k.f(str, "cdnDigital");
        return str.length() == 0 ? "lslb" : transform(str);
    }
}
