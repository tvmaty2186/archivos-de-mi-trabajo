package com.aliyun.sls.android.core.utils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class PrivacyUtils {
    private static boolean enablePrivacy = false;

    private PrivacyUtils() {
    }

    public static boolean isEnablePrivacy() {
        return enablePrivacy;
    }

    public static void setEnablePrivacy(boolean z) {
        enablePrivacy = z;
    }
}
