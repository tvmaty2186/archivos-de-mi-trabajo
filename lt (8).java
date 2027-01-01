package com.bytedance.sdk.openadsdk.oty.zb;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.ifb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    public static boolean ycx(View view, boolean z, int i2) {
        if (view == null) {
            return false;
        }
        return ifb.ycx(view, z ? 30 : 50, i2, false);
    }

    public static boolean ycx(View view, int i2) {
        return ycx(view, false, i2);
    }
}
