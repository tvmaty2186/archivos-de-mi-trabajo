package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nji {
    public static String ycx() {
        String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tt_ver", "old", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_ver", "old", BuildConfig.VERSION_NAME);
        return TextUtils.isEmpty(strZb) ? BuildConfig.VERSION_NAME : strZb;
    }
}
