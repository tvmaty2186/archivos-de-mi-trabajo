package com.bytedance.sdk.component.adexpress.dj;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    public static boolean ycx(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean zb(String str) {
        return com.bytedance.sdk.component.adexpress.dj.zb() && ycx(str);
    }
}
